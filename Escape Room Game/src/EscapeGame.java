package src;

class EscapeGame {
    private PuzzleRoom room1, room2, room3, room4, room5;
    private PuzzleRoom currentRoom;
    private int score;

    public EscapeGame() {
        room1 = new PuzzleRoom("Room 1", "What has keys but can't open locks?", "Keyboard");
        room2 = new PuzzleRoom("Room 2", "What has hands but can't clap?", "Clock");
        room3 = new PuzzleRoom("Room 3", "What runs but never walks?", "Water");
        room4 = new PuzzleRoom("Room 4", "What can travel around the world while staying in a corner?", "Stamp");
        room5 = new PuzzleRoom("Room 5", "The more you take, the more you leave behind. What are they?", "Footsteps");

        currentRoom = room1;
        score = 0;
    }

    public boolean isFinished() {
        return currentRoom == null;
    }

    public Room getCurrentRoom() {
        return currentRoom;
    }

    public int getScore() {
        return score;
    }

    public boolean submitAnswer(String answer) {
        if (currentRoom == null) {
            return false;
        }

        if (currentRoom.checkAnswer(answer)) {
            score++;

            if (currentRoom == room1) {
                currentRoom = room2;
            } else if (currentRoom == room2) {
                currentRoom = room3;
            } else if (currentRoom == room3) {
                currentRoom = room4;
            } else if (currentRoom == room4) {
                currentRoom = room5;
            } else if (currentRoom == room5) {
                currentRoom = null; 
            }

            return true;
        } else {
            return false;
        }
    }
}
