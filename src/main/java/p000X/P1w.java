package p000X;

import com.facebook.msys.mci.TranscodeGifCompletionCallback;

/* loaded from: classes10.dex */
public final class P1w extends AbstractRunnableC50869Og6 {
    public static final String __redex_internal_original_name = "DefaultMediaTranscoder$transcodeGif$1";
    public final /* synthetic */ TranscodeGifCompletionCallback A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P1w(TranscodeGifCompletionCallback transcodeGifCompletionCallback) {
        super("transcodeGif");
        this.A00 = transcodeGifCompletionCallback;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A00.success(null);
    }
}
