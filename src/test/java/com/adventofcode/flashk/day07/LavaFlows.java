package com.adventofcode.flashk.day07;

import static java.lang.IO.println;

import module java.base;
import com.adventofcode.flashk.common.Vector2;

public class LavaFlows {

    private static final Pattern AT_LOCATION = Pattern.compile("(\\w*) is at ([-]?\\d+,[-]?\\d+)");
    private static final Pattern IS_FROM_LOCATION = Pattern.compile("(\\w*) is ([+-]?\\d+,[+-]?\\d+) from (\\w*)");
    private static final Pattern BETWEEN_LOCATION = Pattern.compile("(\\w*) is between (\\w*) and (\\w*)");
    private final Map<String, Location> locationsById = new HashMap<>();

    public LavaFlows(List<String> inputs) {
        for(String input : inputs) {

            if(input.contains("at")) {
                Matcher matcher = AT_LOCATION.matcher(input);
                if(matcher.find()) {
                    String id = matcher.group(1);
                    Vector2 position = new Vector2(matcher.group(2));
                    locationsById.put(id, new Location(id, position));
                }
            } else if(input.contains("from")) {
                Matcher matcher = IS_FROM_LOCATION.matcher(input);
                if(matcher.find()) {
                    String id = matcher.group(1);
                    Vector2 relativePosition = new Vector2(matcher.group(2));
                    String relativeId = matcher.group(3);
                    locationsById.put(id, new Location(id, relativePosition, relativeId));
                }
            } else {
                Matcher matcher = BETWEEN_LOCATION.matcher(input);
                if(matcher.find()) {
                    String id = matcher.group(1);
                    String relativeIdA = matcher.group(2);
                    String relativeIdB = matcher.group(3);
                    locationsById.put(id,new Location(id, relativeIdA, relativeIdB));
                }
            }

        }
    }

    public String solveA() {
        Vector2 position = findPosition("SHOVEL");
        return position.getX() + "," + position.getY();
    }

    public String solveB() {
        Vector2 position = findPosition("DWPWBJ");
        //Vector2 position = locationsById.get("DWPWBJ").getPos();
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
    public String solveABFS() {

        Queue<String> locationIds = new ArrayDeque<>();
        locationIds.add("SHOVEL");

        while(!locationIds.isEmpty()) {
            String id = locationIds.poll();
            Location location = locationsById.get(id);
            List<String> childLocations = location.getChilds();

        }
        return "";
    }


}
