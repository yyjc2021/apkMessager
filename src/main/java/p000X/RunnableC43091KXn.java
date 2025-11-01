package p000X;

import com.facebook.common.callercontext.CallerContext;

/* renamed from: X.KXn */
/* loaded from: classes8.dex */
public final class RunnableC43091KXn implements Runnable {
    public static final String __redex_internal_original_name = "FDSTooltip$Builder$build$1";
    public final /* synthetic */ CallerContext A00;
    public final /* synthetic */ C41915Jre A01;
    public final /* synthetic */ J6U A02;
    public final /* synthetic */ C37940I1k A03;

    public RunnableC43091KXn(CallerContext callerContext, C41915Jre c41915Jre, J6U j6u, C37940I1k c37940I1k) {
        this.A01 = c41915Jre;
        this.A03 = c37940I1k;
        this.A02 = j6u;
        this.A00 = callerContext;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C41915Jre c41915Jre = this.A01;
        C37940I1k c37940I1k = this.A03;
        C41915Jre.A01(this.A00, c41915Jre, this.A02, c37940I1k);
    }
}
