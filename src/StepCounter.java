public class StepCounter {
    static int totalStepsAllUsers;
    private int individualSteps;

    public void walk(int steps){
        totalStepsAllUsers+=steps;
        individualSteps+=steps;
    }

    public int resetGlobalSteps(){
        return totalStepsAllUsers=0;
    }

    public static int getTotalStepsAllUsers() {
        return totalStepsAllUsers;
    }

    public int getIndividualSteps() {
        return individualSteps;
    }
}
