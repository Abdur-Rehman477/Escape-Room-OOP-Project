package src;
class Room {
    protected String question;
    protected String answer;

    public Room(String question, String answer) {
        this.question = question;
        this.answer = answer;
    }

    public String getQuestion() {
        return question;
    }

    public boolean checkAnswer(String userAnswer) {
        if (userAnswer == null) {
            return false;
        } else {
            userAnswer = userAnswer.trim();
            return answer.equalsIgnoreCase(userAnswer);
        }
    }
}

class PuzzleRoom extends Room {
    private String roomNum;

    public PuzzleRoom(String roomNum, String question, String answer) {
        super(question, answer);
        this.roomNum = roomNum;
    }

    public String getRoomNum() {
        return roomNum;
    }
}
