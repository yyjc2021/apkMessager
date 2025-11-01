package p000X;

import android.view.ViewGroup;

/* renamed from: X.6c2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C137286c2 {
    public static final C865641e A04 = C865641e.A02(16.0d, 2.0d);
    public final C113475Ty A00;
    public final C43961wV A01;
    public final C131686Hv A02;
    public final C113465Tw A03;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.6Hv, X.7mF] */
    public C137286c2(C43961wV c43961wV) {
        this.A01 = c43961wV;
        C113465Tw c113465Tw = (C113465Tw) AbstractC272018e.A05(49282);
        this.A03 = c113465Tw;
        ?? r2 = new HU3() { // from class: X.6Hv
            @Override // p000X.HU3, p000X.InterfaceC164477mF
            public void CVU(C113475Ty c113475Ty) {
                C24750yX.A0G(c113475Ty, 0);
                if (c113475Ty.A01 != 0.0d) {
                    this.A00.A01.A04();
                }
            }

            @Override // p000X.HU3, p000X.InterfaceC164477mF
            public void CVW(C113475Ty c113475Ty) {
                C24750yX.A0G(c113475Ty, 0);
                double d = c113475Ty.A01;
                C137286c2 c137286c2 = this.A00;
                if (d == 0.0d) {
                    c137286c2.A01.A03();
                    return;
                }
                C43961wV c43961wV2 = c137286c2.A01;
                ViewGroup.LayoutParams layoutParams = AbstractC93744aC.A09(c43961wV2).getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = (int) c113475Ty.A01;
                    AbstractC93744aC.A09(c43961wV2).requestLayout();
                }
            }

            @Override // p000X.HU3, p000X.InterfaceC164477mF
            public void CVa(C113475Ty c113475Ty) {
                C24750yX.A0G(c113475Ty, 0);
                int iRound = Math.round((float) c113475Ty.A09.A00);
                if (iRound == 0) {
                    C43961wV c43961wV2 = this.A00.A01;
                    if (c43961wV2.A06()) {
                        c43961wV2.A03();
                        return;
                    }
                } else if (iRound > 0) {
                    C43961wV c43961wV3 = this.A00.A01;
                    if (!c43961wV3.A06()) {
                        c43961wV3.A04();
                    }
                }
                C43961wV c43961wV4 = this.A00.A01;
                ViewGroup.LayoutParams layoutParams = AbstractC93744aC.A09(c43961wV4).getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = iRound;
                    AbstractC93744aC.A09(c43961wV4).requestLayout();
                }
            }
        };
        this.A02 = r2;
        C113475Ty c113475Ty = new C113475Ty(c113465Tw);
        c113475Ty.A09(A04);
        c113475Ty.A05 = true;
        c113475Ty.A02();
        c113475Ty.A0A(r2);
        this.A00 = c113475Ty;
    }
}
