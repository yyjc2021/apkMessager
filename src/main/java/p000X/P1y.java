package p000X;

import com.facebook.msys.mci.NoOpMediaTranscoder;
import com.facebook.msys.mci.TranscodeVideoCompletionCallback;

/* loaded from: classes10.dex */
public final class P1y extends AbstractRunnableC50869Og6 {
    public static final String __redex_internal_original_name = "NoOpMediaTranscoder$2";
    public final /* synthetic */ NoOpMediaTranscoder A00;
    public final /* synthetic */ TranscodeVideoCompletionCallback A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P1y(NoOpMediaTranscoder noOpMediaTranscoder, TranscodeVideoCompletionCallback transcodeVideoCompletionCallback) {
        super("transcodeVideo");
        this.A00 = noOpMediaTranscoder;
        this.A01 = transcodeVideoCompletionCallback;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A01.success(null, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, -1.0d);
    }
}
