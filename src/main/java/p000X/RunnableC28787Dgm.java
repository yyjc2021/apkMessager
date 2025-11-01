package p000X;

import com.facebook.common.callercontext.CallerContext;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Dgm, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28787Dgm implements Runnable {
    public static final String __redex_internal_original_name = "UgcCreationTextInputComponent$render$1$1";
    public final /* synthetic */ C479229a A00;
    public final /* synthetic */ C57162hE A01;
    public final /* synthetic */ BsJ A02;

    @NeverInline
    public RunnableC28787Dgm(C479229a c479229a, C57162hE c57162hE, BsJ bsJ) {
        this.A00 = c479229a;
        this.A01 = c57162hE;
        this.A02 = bsJ;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C41681s6 c41681s6 = this.A00.A06;
        C57162hE c57162hE = this.A01;
        BsJ bsJ = this.A02;
        CallerContext callerContext = BsJ.A0N;
        String str = bsJ.A09;
        if (str == null) {
            str = "";
        }
        C25502Bxe.A07(c41681s6, c57162hE, str);
    }
}
