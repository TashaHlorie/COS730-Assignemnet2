public class SubmissionController {

    private Validator validator;
    private Database database;
    private ReviewerManager reviewerManager;
    private EvaluationManager evaluationManager;
    private NotificationService notificationService;

    public SubmissionController(
            Validator validator,
            Database database,
            ReviewerManager reviewerManager,
            EvaluationManager evaluationManager,
            NotificationService notificationService) {

        this.validator = validator;
        this.database = database;
        this.reviewerManager = reviewerManager;
        this.evaluationManager = evaluationManager;
        this.notificationService = notificationService;
    }

    public void processSubmission(
            Submission submission) {

        System.out.println(
                "Processing submission..."
        );

        boolean valid =
                validator.validate(submission);

        if(valid) {

            database.saveSubmission(
                    submission
            );

            Reviewer reviewer =
                    reviewerManager
                            .assignReviewer();

            boolean result =
                    reviewer.reviewSubmission(
                            submission
                    );

            String outcome =
                    evaluationManager
                            .evaluate(result);

            notificationService
                    .sendNotification(outcome);

        } else {

            notificationService
                    .sendNotification(
                            "Submission Rejected"
                    );
        }
    }
}