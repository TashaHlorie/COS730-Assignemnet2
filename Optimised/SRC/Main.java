public class Main {

    public static void main(String[] args) {

        SubmissionValidator validator = new SubmissionValidator();
        Repository repository = new Repository();
        ReviewerManager reviewerManager = new ReviewerManager();
        ReviewService reviewService = new ReviewService(reviewerManager);
        DecisionTable decisionTable = new DecisionTable();
        NotificationService notificationService = new NotificationService();

        SubmissionService submissionService =
                new SubmissionService(
                        validator,
                        repository,
                        reviewService,
                        decisionTable,
                        notificationService
                );

        SubmissionController controller =
                new SubmissionController(submissionService);

        UI ui = new UI(controller);

        Researcher researcher = new Researcher(ui);

        researcher.submitArtefact();
    }
}