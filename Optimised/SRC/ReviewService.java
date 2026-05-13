public class ReviewService {

    private ReviewerManager reviewerManager;

    public ReviewService(
            ReviewerManager reviewerManager) {

        this.reviewerManager =
                reviewerManager;
    }

    public boolean processReview(
            Submission submission) {

        Reviewer reviewer =
                reviewerManager
                        .assignReviewer();

        return reviewer
                .reviewSubmission(
                        submission
                );
    }
}