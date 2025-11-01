package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.LDq, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC44946LDq implements Runnable {
    public static final String __redex_internal_original_name = "CDSBloksBottomSheetDelegate$setBottomSheetLayoutVisibility$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ LDX A01;

    @NeverInline
    public RunnableC44946LDq(LDX ldx, int i) {
        this.A01 = ldx;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LDV ldv;
        LDX ldx = this.A01;
        LDV ldv2 = ldx.A02;
        if ((ldv2 == null || ldv2.getVisibility() != this.A00) && (ldv = ldx.A02) != null) {
            ldv.setVisibility(this.A00);
        }
    }
}
