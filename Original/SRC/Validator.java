public class Validator {

    public boolean validate(Submission submission) {
        System.out.println("Validating submission...");

        return submission.getContent() != null
                && !submission.getContent().isEmpty();
    }
}