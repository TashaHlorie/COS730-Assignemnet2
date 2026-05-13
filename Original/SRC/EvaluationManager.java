public class EvaluationManager {

    public String evaluate(boolean reviewResult) {

        System.out.println("Evaluating result...");

        if(reviewResult) {
            return "Submission Approved";
        }

        return "Submission Rejected";
    }
}
