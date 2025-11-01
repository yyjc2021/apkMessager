package p000X;

import android.widget.FrameLayout;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.LDk */
/* loaded from: classes9.dex */
public final class RunnableC44940LDk implements Runnable {
    public static final String __redex_internal_original_name = "MSGBloksScreenFragment$onRenderSurface$2";
    public final /* synthetic */ LDW A00;

    public RunnableC44940LDk(LDW ldw) {
        this.A00 = ldw;
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x006f  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        HTZ htz;
        C93914aV c93914aVA00;
        FrameLayout frameLayout;
        LDW ldw = this.A00;
        if (ldw.getContext() != null) {
            if (ldw.A0C || ((htz = ldw.A08) != null && AbstractC22882AtE.A01(htz))) {
                FrameLayout frameLayout2 = ldw.A02;
                if (frameLayout2 != null) {
                    frameLayout2.removeAllViews();
                    if (ldw.A06 != null || ldw.A01 == null) {
                        return;
                    }
                    LDW.A01(ldw);
                    return;
                }
                C24750yX.A0O("navBarFrameLayout");
            } else {
                LithoView lithoViewA0J = ECI.A0J(ldw);
                C41681s6 c41681s6 = lithoViewA0J.A0A;
                LFS lfs = new LFS(ldw, 1);
                HTZ htz2 = ldw.A08;
                String str = "migColorScheme";
                if (htz2 == null) {
                    if (c41681s6 != null) {
                        MigColorScheme migColorScheme = ldw.A05;
                        if (migColorScheme != null) {
                            boolean z = ldw.A0B;
                            AbstractC165637oT.A12(c41681s6.A0C);
                            C93934aX c93934aXA05 = C93914aV.A05(c41681s6);
                            c93934aXA05.A2T(migColorScheme);
                            boolean z2 = !z;
                            c93934aXA05.A2Z(z2);
                            c93934aXA05.A2a(z2);
                            c93934aXA05.A2U(z ? EnumC34121dP.A03 : EnumC34121dP.A02);
                            c93934aXA05.A2V(lfs);
                            c93914aVA00 = c93934aXA05.A2N();
                            lithoViewA0J.A10(c93914aVA00);
                            frameLayout = ldw.A02;
                            if (frameLayout != null) {
                                frameLayout.addView(lithoViewA0J);
                                if (ldw.A06 != null) {
                                    return;
                                } else {
                                    return;
                                }
                            }
                            C24750yX.A0O("navBarFrameLayout");
                        }
                        C24750yX.A0O(str);
                    }
                    C24750yX.A08();
                } else {
                    LD4 ld4 = ldw.A03;
                    if (ld4 == null) {
                        str = "bloksSurfaceController";
                    } else {
                        LE1 le1 = new LE1(ld4, ldw.A07);
                        if (c41681s6 != null) {
                            MigColorScheme migColorScheme2 = ldw.A05;
                            if (migColorScheme2 != null) {
                                c93914aVA00 = AbstractC22883AtF.A00(le1, (C45761zk) C273418w.A0D(ldw.A0I), c41681s6, migColorScheme2, lfs, htz2, ldw.A0B);
                                lithoViewA0J.A10(c93914aVA00);
                                frameLayout = ldw.A02;
                                if (frameLayout != null) {
                                }
                                C24750yX.A0O("navBarFrameLayout");
                            }
                        }
                        C24750yX.A08();
                    }
                    C24750yX.A0O(str);
                }
            }
            throw C0RU.createAndThrow();
        }
    }
}
