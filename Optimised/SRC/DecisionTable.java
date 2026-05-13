public class DecisionTable {

    public String evaluateDecision(
            boolean validSubmission,
            boolean reviewApproved) {

        if(!validSubmission) {
            return "Submission Rejected";
        }

        if(reviewApproved) {
            return "Submission Approved";
        }

        return "Submission Rejected";
    }
}