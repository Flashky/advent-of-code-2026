package com.adventofcode.flashk.day07;

import static java.lang.IO.println;

import module java.base;
import com.adventofcode.flashk.common.Vector2;

public class LavaFlows {

    private static final Pattern AT_LOCATION = Pattern.compile("(\\w*) is at ([-]?\\d+,[-]?\\d+)");
    private static final Pattern IS_FROM_LOCATION = Pattern.compile("(\\w*) is ([+-]?\\d+,[+-]?\\d+) from (\\w*)");
    private static final Pattern BETWEEN_LOCATION = Pattern.compile("(\\w*) is between (\\w*) and (\\w*)");
    private final Map<String, Location> locationsById = new HashMap<>();
    private final Set<String> differentLocations = new HashSet<>();

    public LavaFlows(List<String> inputs) {
        for(String input : inputs) {

            if(input.contains("at")) {
                Matcher matcher = AT_LOCATION.matcher(input);
                if(matcher.find()) {
                    String id = matcher.group(1);
                    Vector2 position = new Vector2(matcher.group(2));
                    locationsById.put(id, new Location(id, position));
                    differentLocations.add(id);
                }
            } else if(input.contains("from")) {
                Matcher matcher = IS_FROM_LOCATION.matcher(input);
                if(matcher.find()) {
                    String id = matcher.group(1);
                    Vector2 relativePosition = new Vector2(matcher.group(2));
                    String relativeId = matcher.group(3);
                    locationsById.put(id, new Location(id, relativePosition, relativeId));
                    //locationsById.put(relativeId, new Location(relativeId, new Vector2(-relativePosition.getX(), -relativePosition.getY()), id));
                    differentLocations.add(id);
                    differentLocations.add(relativeId);

                }
            } else {
                Matcher matcher = BETWEEN_LOCATION.matcher(input);
                if(matcher.find()) {
                    String id = matcher.group(1);
                    String relativeIdA = matcher.group(2);
                    String relativeIdB = matcher.group(3);
                    locationsById.put(id,new Location(id, relativeIdA, relativeIdB));
                    differentLocations.add(id);
                    differentLocations.add(relativeIdA);
                    differentLocations.add(relativeIdB);
                }
            }

        }

        // Find orphan locations
        Set<String> existing = locationsById.keySet();
        differentLocations.removeAll(existing);


        for(String missingLocation : differentLocations) {
            for(String input : inputs) {
                if(input.contains("from") && input.endsWith(" "+missingLocation)) {

                    Matcher matcher = IS_FROM_LOCATION.matcher(input);
                    if(matcher.find()) {
                        String id = matcher.group(1);
                        Vector2 relativePosition = new Vector2(matcher.group(2));
                        Vector2 relativePositionInverted = Vector2.multiply(relativePosition, -1);
                        locationsById.put(missingLocation, new Location(missingLocation, relativePositionInverted, id));
                    }

                }
            }
        }

        println(differentLocations.size());
    }

    public String solveA() {
        Vector2 position = findPosition("SHOVEL");
        return position.getX() + "," + position.getY();
    }

    public String solveB() {
        Vector2 position = findPositionCache("X");

        return position.getX() + "," + position.getY();
    }

    private Vector2 findPosition(String locationId) {
        Location location = locationsById.get(locationId);
        List<String> childLocations = location.getChilds();

        if(childLocations.isEmpty()) {
            // Nodo hoja
            return location.getPos();
        }

        if(childLocations.size() == 1) {
            Vector2 childPosition = findPosition(childLocations.getFirst());
            Vector2 position = Vector2.transform(childPosition, location.getRelativePos());
            location.setPos(position);
            return position;
        } else if(childLocations.size() == 2) {
            Vector2 locationAPosition = findPosition(childLocations.getFirst());
            Vector2 locationBPosition = findPosition(childLocations.getLast());
            int x = (locationAPosition.getX() + locationBPosition.getX()) / 2;
            int y = (locationAPosition.getY() + locationBPosition.getY()) / 2;
            Vector2 position = new Vector2(x,y);
            location.setPos(position);
            return position;
        } else {
            throw new UnsupportedOperationException("Cannot have more than 2 childs");
        }

    }

    private Vector2 findPositionCache(String locationId) {

        Location location = locationsById.get(locationId);
        List<String> childIds = location.getChilds();

        if(childIds.isEmpty()) {
            // Nodo hoja
            return location.getPos();
        } else if(location.isVisited()) {
            return location.getPos();
        }

        location.setVisited(true);

        // Recorrido DFS
        for(String childId : childIds) {
            if(!locationsById.get(childId).isVisited()) {
                findPositionCache(childId);
            }
        }

        // Cálculos
        if(childIds.size() == 1) {
            Location childLocation = locationsById.get(childIds.getFirst());
            Vector2 childPosition = findPositionCache(childLocation.getId());
            Vector2 position = Vector2.transform(childPosition, location.getRelativePos());
            location.setPos(position);
            return position;
        } else if(childIds.size() == 2) {
            Vector2 childPosA = locationsById.get(childIds.getFirst()).getPos();
            Vector2 childPosB = locationsById.get(childIds.getLast()).getPos();

            int x = (childPosA.getX() + childPosB.getX()) / 2;
            int y = (childPosA.getY() + childPosB.getY()) / 2;
            Vector2 position = new Vector2(x,y);
            location.setPos(position);

            return position;
        } else {
            throw new UnsupportedOperationException("Cannot have more than 2 childs");
        }


    }


}
