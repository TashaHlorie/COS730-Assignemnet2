public class SubmissionController {

    private SubmissionService submissionService;

    public SubmissionController(SubmissionService submissionService) {
        this.submissionService = submissionService;
    }

    public void processSubmission(Submission submission) {
        System.out.println("Controller forwarding submission to service");
        submissionService.handleSubmission(submission);
    }
}