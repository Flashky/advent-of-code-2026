package com.adventofcode.flashk.day09;

import module java.base;
import com.adventofcode.flashk.common.Vector2;
import org.apache.commons.collections4.CollectionUtils;

public class PeacefulParlor {

    private static final char OBSTRUCTION = '#';
    private static final char DAMAGED = '.';
    private static final char VERTICAL_TRACE = '|';
    private static final char HORIZONTAL_TRACE = '-';
    private static final char CORNER_BELOW_TO_RIGHT_TRACE = 'F';
    private static final char CORNER_BELOW_TO_LEFT_TRACE = '7';
    private static final char CORNER_ABOVE_TO_RIGHT_TRACE = 'L';
    private static final char CORNER_ABOVE_TO_LEFT_TRACE = 'J';

    private final Map<Character, Map<Character, Set<Character>>> leftRightMap = new HashMap<>();
    private final Map<Character, Map<Character, Set<Character>>> topBottomMap = new HashMap<>();

    private final char[][] map;
    private final int rows;
    private final int cols;
    private final Map<Character,Integer> tilePrintTimes = new HashMap<>();

    public PeacefulParlor(char[][] input) {
        // Map
        this.map = input;
        this.rows = input.length;
        this.cols = input[0].length;

        // Times
        this.tilePrintTimes.put(VERTICAL_TRACE, 2);
        this.tilePrintTimes.put(HORIZONTAL_TRACE, 3);
        this.tilePrintTimes.put(CORNER_BELOW_TO_RIGHT_TRACE, 5);
        this.tilePrintTimes.put(CORNER_BELOW_TO_LEFT_TRACE, 7);
        this.tilePrintTimes.put(CORNER_ABOVE_TO_RIGHT_TRACE, 11);
        this.tilePrintTimes.put(CORNER_ABOVE_TO_LEFT_TRACE, 13);

        // Subsets for translation maps
        Set<Character> vSet = Set.of(VERTICAL_TRACE);
        Set<Character> hSet = Set.of(HORIZONTAL_TRACE);

        Set<Character> flSet = Set.of(CORNER_BELOW_TO_RIGHT_TRACE, CORNER_ABOVE_TO_RIGHT_TRACE);
        Set<Character> j7Set = Set.of(CORNER_BELOW_TO_LEFT_TRACE, CORNER_ABOVE_TO_LEFT_TRACE);
        Set<Character> f7Set = Set.of(CORNER_BELOW_TO_RIGHT_TRACE, CORNER_BELOW_TO_LEFT_TRACE);
        Set<Character> ljSet = Set.of(CORNER_ABOVE_TO_RIGHT_TRACE, CORNER_ABOVE_TO_LEFT_TRACE);

        Set<Character> flvSet = Set.of(CORNER_BELOW_TO_RIGHT_TRACE, CORNER_ABOVE_TO_RIGHT_TRACE, VERTICAL_TRACE);
        Set<Character> j7hSet = Set.of(CORNER_BELOW_TO_LEFT_TRACE, CORNER_ABOVE_TO_LEFT_TRACE, HORIZONTAL_TRACE);
        Set<Character> j7vMap = Set.of(CORNER_BELOW_TO_LEFT_TRACE, CORNER_ABOVE_TO_LEFT_TRACE, VERTICAL_TRACE);
        Set<Character> flhMap = Set.of(CORNER_BELOW_TO_RIGHT_TRACE, CORNER_ABOVE_TO_RIGHT_TRACE, HORIZONTAL_TRACE);
        Set<Character> f7hSet = Set.of(CORNER_BELOW_TO_RIGHT_TRACE, CORNER_BELOW_TO_LEFT_TRACE, HORIZONTAL_TRACE);
        Set<Character> ljvSet = Set.of(CORNER_ABOVE_TO_RIGHT_TRACE, CORNER_ABOVE_TO_LEFT_TRACE, VERTICAL_TRACE);
        Set<Character> ljhSet = Set.of(CORNER_ABOVE_TO_RIGHT_TRACE, CORNER_ABOVE_TO_LEFT_TRACE, HORIZONTAL_TRACE);
        Set<Character> f7vSet = Set.of(CORNER_BELOW_TO_RIGHT_TRACE, CORNER_BELOW_TO_LEFT_TRACE, VERTICAL_TRACE);

        Set<Character> allSet = Set.of(VERTICAL_TRACE, HORIZONTAL_TRACE,
                CORNER_BELOW_TO_RIGHT_TRACE, CORNER_BELOW_TO_LEFT_TRACE,
                CORNER_ABOVE_TO_RIGHT_TRACE, CORNER_ABOVE_TO_LEFT_TRACE);

        // Map for {|}, {F,L} and {F,L,|} subsets
        Map<Character, Set<Character>> flvMap = new HashMap<>();
        flvMap.put(OBSTRUCTION, vSet);
        flvMap.put(HORIZONTAL_TRACE, flSet);
        flvMap.put(VERTICAL_TRACE, vSet);
        flvMap.put(CORNER_BELOW_TO_RIGHT_TRACE, vSet);
        flvMap.put(CORNER_BELOW_TO_LEFT_TRACE, flSet);
        flvMap.put(CORNER_ABOVE_TO_RIGHT_TRACE, vSet);
        flvMap.put(CORNER_ABOVE_TO_LEFT_TRACE, flSet);
        flvMap.put(DAMAGED, flvSet);

        // Map for {-}, {7,J}, and {7,J,-} subsets
        Map<Character, Set<Character>> j7Map = new HashMap<>();
        j7Map.put(OBSTRUCTION, j7Set);
        j7Map.put(HORIZONTAL_TRACE, hSet);
        j7Map.put(VERTICAL_TRACE, j7Set);
        j7Map.put(CORNER_BELOW_TO_RIGHT_TRACE, j7Set);
        j7Map.put(CORNER_BELOW_TO_LEFT_TRACE, hSet);
        j7Map.put(CORNER_ABOVE_TO_RIGHT_TRACE, j7Set);
        j7Map.put(CORNER_ABOVE_TO_LEFT_TRACE, hSet);
        j7Map.put(DAMAGED, j7hSet);

        // Map for {7,J,|}, {F,L,-}, and {F,L,7,J,|,-} subsets
        Map<Character, Set<Character>> leftRightDamagedMap = new HashMap<>();
        leftRightDamagedMap.put(OBSTRUCTION, j7vMap);
        leftRightDamagedMap.put(HORIZONTAL_TRACE, flhMap);
        leftRightDamagedMap.put(VERTICAL_TRACE, j7vMap);
        leftRightDamagedMap.put(CORNER_BELOW_TO_RIGHT_TRACE, j7vMap);
        leftRightDamagedMap.put(CORNER_BELOW_TO_LEFT_TRACE, flhMap);
        leftRightDamagedMap.put(CORNER_ABOVE_TO_RIGHT_TRACE, j7vMap);
        leftRightDamagedMap.put(CORNER_ABOVE_TO_LEFT_TRACE, flhMap);
        leftRightDamagedMap.put(DAMAGED, allSet);

        // Map for  {-} , {F,7} and {F,7,-} and subsets
        Map<Character, Set<Character>> f7Map = new HashMap<>();
        f7Map.put(OBSTRUCTION, hSet);
        f7Map.put(HORIZONTAL_TRACE, hSet);
        f7Map.put(VERTICAL_TRACE, f7Set);
        f7Map.put(CORNER_BELOW_TO_RIGHT_TRACE, hSet);
        f7Map.put(CORNER_BELOW_TO_LEFT_TRACE, hSet);
        f7Map.put(CORNER_ABOVE_TO_RIGHT_TRACE, f7Set);
        f7Map.put(CORNER_ABOVE_TO_LEFT_TRACE, f7Set);
        f7Map.put(DAMAGED, f7hSet);

        // Map for {|}, {L,J} and {L,J,V} subsets
        Map<Character, Set<Character>> ljvMap = new HashMap<>();
        ljvMap.put(OBSTRUCTION, ljSet);
        ljvMap.put(HORIZONTAL_TRACE, ljSet);
        ljvMap.put(VERTICAL_TRACE, vSet);
        ljvMap.put(CORNER_BELOW_TO_RIGHT_TRACE, ljSet);
        ljvMap.put(CORNER_BELOW_TO_LEFT_TRACE, ljSet);
        ljvMap.put(CORNER_ABOVE_TO_RIGHT_TRACE, vSet);
        ljvMap.put(CORNER_ABOVE_TO_LEFT_TRACE, vSet);
        ljvMap.put(DAMAGED, ljvSet);

        // Map for {L,J,-}, {F,7,|}, and {F,L,7,J,|,-} subsets
        Map<Character, Set<Character>> topBottomDamagedMap = new HashMap<>();
        topBottomDamagedMap.put(OBSTRUCTION, ljhSet);
        topBottomDamagedMap.put(HORIZONTAL_TRACE, ljhSet);
        topBottomDamagedMap.put(VERTICAL_TRACE, f7vSet);
        topBottomDamagedMap.put(CORNER_BELOW_TO_RIGHT_TRACE, ljhSet);
        topBottomDamagedMap.put(CORNER_BELOW_TO_LEFT_TRACE, ljhSet);
        topBottomDamagedMap.put(CORNER_ABOVE_TO_RIGHT_TRACE, f7vSet);
        topBottomDamagedMap.put(CORNER_ABOVE_TO_LEFT_TRACE, f7vSet);
        topBottomDamagedMap.put(DAMAGED, allSet);

        // Map for left-right translation
        leftRightMap.put(OBSTRUCTION, flvMap);
        leftRightMap.put(HORIZONTAL_TRACE, j7Map);
        leftRightMap.put(VERTICAL_TRACE, flvMap);
        leftRightMap.put(CORNER_BELOW_TO_RIGHT_TRACE, j7Map);
        leftRightMap.put(CORNER_BELOW_TO_LEFT_TRACE, flvMap);
        leftRightMap.put(CORNER_ABOVE_TO_RIGHT_TRACE, j7Map);
        leftRightMap.put(CORNER_ABOVE_TO_LEFT_TRACE, flvMap);
        leftRightMap.put(DAMAGED, leftRightDamagedMap);

        // Map for top-bottom translation
        topBottomMap.put(OBSTRUCTION, f7Map);
        topBottomMap.put(HORIZONTAL_TRACE, f7Map);
        topBottomMap.put(VERTICAL_TRACE, ljvMap);
        topBottomMap.put(CORNER_BELOW_TO_RIGHT_TRACE, ljvMap);
        topBottomMap.put(CORNER_BELOW_TO_LEFT_TRACE, ljvMap);
        topBottomMap.put(CORNER_ABOVE_TO_RIGHT_TRACE, f7Map);
        topBottomMap.put(CORNER_ABOVE_TO_LEFT_TRACE, f7Map);
        topBottomMap.put(DAMAGED, topBottomDamagedMap);

    }

    public long solveA() {
        deduce();
        return calculateTotalPrintTime();
    }

    public long solveB() {
        // Para resolver la parte 2 del problema, habría que partir de la solución de la parte 1.
        deduce();

        // Ahora habría que buscar los caminos de cada tile dañado y ver si hay un camino que conecte todos los tiles dañados
        // en un bucle cerrado.

        // En cada una de las casillas restantes, hay una y solo una posible solución válida entre: [F,7,L,J,|,-].
        // Posible algoritmo de backtracking:
        // 1. Para cada tile dañado, obtener los candidatos posibles usando getCandidates(row, col)
        // 2. Aplicar backtracking para probar cada candidato y ver si se puede formar un bucle cerrado que conecte todos los tiles dañados.

        // Diviendo el problema en dos partes:
        // 1. Necesito una función que verifique si hay un bucle cerrado en el mapa actual.
        // 2. Necesito una función que pruebe cada candidato para cada tile dañado y verifique si se puede formar un bucle cerrado.
        // 3. Una función para escoger el punto de inicio.

        Set<Vector2> damagedPositions = findDamagedPositions();

        // Análisis de input:
        // - 17 elementos en el sample.
        // - 32 elementos en el sample larger.
        // - 1932 elementos en el input.

        // En el peor de los casos, cada elemento tendría que comprobar 6 candidatos, lo que nos daría un total de 6^1932 combinaciones posibles.
        // Sin embargo, es posible que muchas veces haya únicamente 2-3 candidatos, reduciendo el número de combinaciones.
        // Aún así, el número de combinaciones puede que sea demasiado grande para un algoritmo de backtracking simple.

        // La función solución sigue siendo exactamente la misma
        return calculateTotalPrintTime();
    }

    private Set<Vector2> findDamagedPositions() {
        Set<Vector2> damagedPositions = new HashSet<>();
        for(int row = 0; row < rows; row++) {
            for(int col = 0; col < cols; col++) {
                if(map[row][col] == DAMAGED) {
                    damagedPositions.add(new Vector2(col, row));
                }
            }
        }
        return damagedPositions;
    }

    private void deduce() {

        boolean mapHasModified;
        do {
            mapHasModified = false;

            // Algoritmo de búsqueda de traces - Si encuentra una hay que poner mapHasModified = true
            for(int row = 0; row < rows; row++) {
                for (int col = 0; col < cols; col++) {
                    if(map[row][col] == DAMAGED) {
                        Set<Character> candidates = getCandidates(row, col);
                        if(candidates.size() == 1) {
                            map[row][col] = candidates.stream().findFirst().get();
                            mapHasModified = true;
                        }
                    }
                }
            }

        } while(mapHasModified);

    }

    private Set<Character> getCandidates(int row, int col) {

        int leftCol = col - 1;
        int rightCol = col + 1;
        int topRow = row - 1;
        int bottomRow = row + 1;

        Character leftSearch = (isInbounds(row, leftCol)) ? map[row][leftCol] : OBSTRUCTION;
        Character rightSearch = (isInbounds(row, rightCol)) ? map[row][rightCol] : OBSTRUCTION;
        Character topSearch = (isInbounds(topRow, col)) ? map[topRow][col] : OBSTRUCTION;
        Character bottomSearch = (isInbounds(bottomRow, col)) ? map[bottomRow][col] : OBSTRUCTION;

        Set<Character> leftRightCandidates = leftRightMap.get(leftSearch).getOrDefault(rightSearch, Collections.emptySet());
        Set<Character> topBottomCandidates = topBottomMap.get(topSearch).getOrDefault(bottomSearch, Collections.emptySet());

        return new HashSet<>(CollectionUtils.intersection(leftRightCandidates, topBottomCandidates));


    }


    private long calculateTotalPrintTime() {
        long result = 0;
        for(int row = 0; row < rows; row++) {
            for(int col = 0; col < cols; col++) {
                if(map[row][col] != OBSTRUCTION && map[row][col] != DAMAGED) {
                    result += calculateTilePrintTime(row, col);
                }
            }
        }
        return result;
    }

    private long calculateTilePrintTime(int row, int col) {
        long tilePrintTime = tilePrintTimes.get(map[row][col]);
        long positionFactor = 1L + row + (1000L *col);
        return positionFactor * tilePrintTime;
    }

    private boolean isInbounds(int row, int col) {
        return (row >= 0 && row < rows && col >= 0 && col < cols);
    }


    /**
     * Builds hash string based on the adjacent tiles, using OBSTRUCTION for out-of-bounds positions
     * @param row tile row
     * @param col tile column
     * @return hash string
     */
    private String generateHash(int row, int col) {

        String left;
        String right;
        String top;
        String bottom;

        // Left-right
        if(col == 0) {
            left = String.valueOf(OBSTRUCTION);
            right = String.valueOf(map[row][col+1]);
        } else if(col+1 == cols) {
            left = String.valueOf(map[row][col-1]);
            right = String.valueOf(OBSTRUCTION);
        } else {
            left = String.valueOf(map[row][col-1]);
            right = String.valueOf(map[row][col+1]);
        }

        if(row == 0) {
            top = String.valueOf(OBSTRUCTION);
            bottom = String.valueOf(map[row+1][col]);
        } else if(row+1 == rows){
            top = String.valueOf(map[row-1][col]);
            bottom = String.valueOf(OBSTRUCTION);
        } else {
            top = String.valueOf(map[row-1][col]);
            bottom = String.valueOf(map[row+1][col]);
        }

        return left + right + top + bottom;

    }
}

