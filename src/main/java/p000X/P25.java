package p000X;

import com.facebook.msys.mci.TranscodeVideoCompletionCallback;

/* loaded from: classes10.dex */
public final class P25 extends AbstractRunnableC50869Og6 {
    public static final String __redex_internal_original_name = "DefaultMediaTranscoder$handleVideoResizeResult$1";
    public final /* synthetic */ double A00;
    public final /* synthetic */ double A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ int A03;
    public final /* synthetic */ int A04;
    public final /* synthetic */ int A05;
    public final /* synthetic */ int A06;
    public final /* synthetic */ int A07;
    public final /* synthetic */ TranscodeVideoCompletionCallback A08;
    public final /* synthetic */ C53774Qan A09;
    public final /* synthetic */ String A0A;
    public final /* synthetic */ boolean A0B;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P25(TranscodeVideoCompletionCallback transcodeVideoCompletionCallback, C53774Qan c53774Qan, String str, double d, double d2, int i, int i2, int i3, int i4, int i5, int i6, boolean z) {
        super("transcodeVideo");
        this.A08 = transcodeVideoCompletionCallback;
        this.A0A = str;
        this.A05 = i;
        this.A04 = i2;
        this.A0B = z;
        this.A03 = i3;
        this.A07 = i4;
        this.A02 = i5;
        this.A06 = i6;
        this.A09 = c53774Qan;
        this.A00 = d;
        this.A01 = d2;
    }

    @Override // java.lang.Runnable
    public void run() {
        TranscodeVideoCompletionCallback transcodeVideoCompletionCallback = this.A08;
        String str = this.A0A;
        double d = this.A05;
        double d2 = this.A04;
        boolean z = this.A0B;
        transcodeVideoCompletionCallback.success(str, d, d2, z ? this.A03 : this.A07, z ? this.A02 : this.A06, 0.0d, this.A09.A0I, this.A00, 100.0d * this.A01);
    }
}
