package p000X;

import com.facebook.common.callercontext.CallerContext;

/* renamed from: X.RQh, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final /* synthetic */ class RunnableC54856RQh implements Runnable {
    public static final String __redex_internal_original_name = "MontageComposerController$MontagePostCaptureEffectDelegate$$ExternalSyntheticLambda0";
    public final /* synthetic */ C53382QEt A00;
    public final /* synthetic */ boolean A01;

    public /* synthetic */ RunnableC54856RQh(C53382QEt c53382QEt, boolean z) {
        this.A00 = c53382QEt;
        this.A01 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C53382QEt c53382QEt = this.A00;
        boolean z = this.A01;
        C42349K4c c42349K4c = c53382QEt.A00;
        CallerContext callerContext = C42349K4c.A1j;
        C43961wV c43961wV = c42349K4c.A1Z;
        if (z) {
            c43961wV.A04();
        } else {
            c43961wV.A03();
        }
    }
}
