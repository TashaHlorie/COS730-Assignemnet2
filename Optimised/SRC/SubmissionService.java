public class SubmissionService {

    private SubmissionValidator validator;
    private Repository repository;
    private ReviewService reviewService;
    private DecisionTable decisionTable;
    private NotificationService notificationService;

    public SubmissionService(
            SubmissionValidator validator,
            Repository repository,
            ReviewService reviewService,
            DecisionTable decisionTable,
            NotificationService notificationService) {

        this.validator = validator;
        this.repository = repository;
        this.reviewService = reviewService;
        this.decisionTable = decisionTable;
        this.notificationService = notificationService;
    }

    public void handleSubmission(
            Submission submission) {

        boolean valid =
                validator.validateSubmission(
                        submission
                );

        if(valid) {

            repository.saveSubmission(
                    submission
            );

            boolean reviewResult =
                    reviewService.processReview(
                            submission
                    );

            String decision =
                    decisionTable.evaluateDecision(
                            valid,
                            reviewResult
                    );

            notificationService
                    .sendNotification(
                            decision
                    );

        } else {

            String decision =
                    decisionTable.evaluateDecision(
                            false,
                            false
                    );

            notificationService
                    .sendNotification(
                            decision
                    );
        }
    }
}
