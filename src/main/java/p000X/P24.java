package p000X;

import com.facebook.msys.mci.TranscodeVideoCompletionCallback;

/* loaded from: classes10.dex */
public final class P24 extends AbstractRunnableC50869Og6 {
    public static final String __redex_internal_original_name = "DefaultMediaTranscoder$transcodeVideo$1";
    public final /* synthetic */ double A00;
    public final /* synthetic */ double A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ int A03;
    public final /* synthetic */ TranscodeVideoCompletionCallback A04;
    public final /* synthetic */ C53733QZw A05;
    public final /* synthetic */ String A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P24(TranscodeVideoCompletionCallback transcodeVideoCompletionCallback, C53733QZw c53733QZw, String str, double d, double d2, int i, int i2) {
        super("transcodeVideo");
        this.A04 = transcodeVideoCompletionCallback;
        this.A06 = str;
        this.A03 = i;
        this.A02 = i2;
        this.A05 = c53733QZw;
        this.A00 = d;
        this.A01 = d2;
    }

    @Override // java.lang.Runnable
    public void run() {
        TranscodeVideoCompletionCallback transcodeVideoCompletionCallback = this.A04;
        String str = this.A06;
        double d = this.A03;
        double d2 = this.A02;
        transcodeVideoCompletionCallback.success(str, d, d2, d, d2, 0.0d, this.A05.A06, this.A00, 100.0d * this.A01);
    }
}
