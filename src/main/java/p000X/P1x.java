package p000X;

import com.facebook.msys.mci.NoOpMediaTranscoder;
import com.facebook.msys.mci.TranscodeImageCompletionCallback;

/* loaded from: classes10.dex */
public final class P1x extends AbstractRunnableC50869Og6 {
    public static final String __redex_internal_original_name = "NoOpMediaTranscoder$1";
    public final /* synthetic */ NoOpMediaTranscoder A00;
    public final /* synthetic */ TranscodeImageCompletionCallback A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P1x(NoOpMediaTranscoder noOpMediaTranscoder, TranscodeImageCompletionCallback transcodeImageCompletionCallback) {
        super("transcodeImageAsync");
        this.A00 = noOpMediaTranscoder;
        this.A01 = transcodeImageCompletionCallback;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A01.success(null, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, false, 0, false, 0.0d, 0.0d, 0.0d);
    }
}
