public class Main {

    public static void main(String[] args) {

        Validator validator = new Validator();
        Database database = new Database();
        ReviewerManager reviewerManager = new ReviewerManager();
        EvaluationManager evaluationManager = new EvaluationManager();
        NotificationService notificationService = new NotificationService();

        SubmissionController controller =
                new SubmissionController(
                        validator,
                        database,
                        reviewerManager,
                        evaluationManager,
                        notificationService
                );

        UI ui = new UI(controller);

        Researcher researcher = new Researcher(ui);

        researcher.submitArtefact();
    }
}