public class SubmissionValidator {

    public boolean validateSubmission(Submission submission) {
        System.out.println("Validating submission...");

        return submission.getContent() != null
                && !submission.getContent().isEmpty();
    }
}