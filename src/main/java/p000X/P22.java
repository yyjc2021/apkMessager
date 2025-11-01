package p000X;

import android.content.Context;
import com.facebook.msys.mci.VideoSizeEstimatorCompletionCallback;
import com.facebook.msys.mci.transcoder.DefaultMediaTranscoder;
import java.io.IOException;

/* loaded from: classes10.dex */
public final class P22 extends AbstractRunnableC50869Og6 {
    public static final String __redex_internal_original_name = "DefaultMediaTranscoder$estimateVideoSize$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ VideoSizeEstimatorCompletionCallback A01;
    public final /* synthetic */ DefaultMediaTranscoder A02;
    public final /* synthetic */ Double A03;
    public final /* synthetic */ Double A04;
    public final /* synthetic */ String A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P22(VideoSizeEstimatorCompletionCallback videoSizeEstimatorCompletionCallback, DefaultMediaTranscoder defaultMediaTranscoder, Double d, Double d2, String str, long j) {
        super("estimateVideoSize");
        this.A00 = j;
        this.A05 = str;
        this.A02 = defaultMediaTranscoder;
        this.A04 = d;
        this.A03 = d2;
        this.A01 = videoSizeEstimatorCompletionCallback;
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        try {
            String str = this.A05;
            DefaultMediaTranscoder defaultMediaTranscoder = this.A02;
            C52533Pp0 c52533Pp0 = defaultMediaTranscoder.A0A;
            QJ4 qj4 = c52533Pp0 == null ? null : new QJ4(c52533Pp0.A02, c52533Pp0.A00, c52533Pp0.A01);
            Context context = defaultMediaTranscoder.A00;
            Double d = this.A04;
            Double d2 = this.A03;
            String strA00 = ECE.A00(404);
            C24750yX.A0G(context, 2);
            try {
                C53733QZw c53733QZwA03 = AbstractC54083QoE.A03(context, AbstractC53950Qjh.A02(str), false);
                if (c53733QZwA03 != null) {
                    this.A01.success(AbstractC53950Qjh.A00(c53733QZwA03, qj4, d, d2, false));
                } else {
                    IOException iOExceptionA0H = AnonymousClass001.A0H(ECE.A00(308));
                    C18960nH.A0H(strA00, ECE.A00(498), iOExceptionA0H);
                    throw iOExceptionA0H;
                }
            } catch (IOException | IllegalArgumentException | SecurityException e) {
                C18960nH.A0H(strA00, "transcodeVideo: Error with source Uri", e);
            }
        } catch (IOException | IllegalArgumentException | SecurityException e2) {
            this.A01.failure(this.A00, e2);
        }
    }
}
