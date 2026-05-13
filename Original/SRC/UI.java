public class UI {

    private SubmissionController controller;

    public UI(SubmissionController controller) {
        this.controller = controller;
    }

    public void submit(Submission submission) {
        System.out.println("UI received submission");
        controller.processSubmission(submission);
    }
}
