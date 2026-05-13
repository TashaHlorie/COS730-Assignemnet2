public class Researcher {

    private UI ui;

    public Researcher(UI ui) {
        this.ui = ui;
    }

    public void submitArtefact() {
        Submission submission =
                new Submission(
                        "AI Research",
                        "Multilingual misinformation detection"
                );

        ui.submit(submission);
    }
}
