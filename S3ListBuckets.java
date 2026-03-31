import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.ListBucketsResponse;

public class S3ListBuckets {
    public static void main(String[] args) {
        S3Client s3 = S3Client.create();

        ListBucketsResponse response = s3.listBuckets();

        System.out.println("Your S3 buckets:");
        response.buckets().forEach(bucket -> {
            System.out.println(bucket.name());
        });
    }
}
