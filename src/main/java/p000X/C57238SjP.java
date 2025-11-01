package p000X;

import com.facebook.litho.LithoView;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.SjP */
/* loaded from: classes11.dex */
public final class C57238SjP {
    public TA8 A00;

    public void A00(long j) {
        TLP tlp = this.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = tlp.A06;
        c1ye.A05(AbstractC93724aA.A00(407), "show");
        try {
            try {
                try {
                    if (!TLP.A01(tlp)) {
                        if (TLP.A00(tlp)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.reactions.reactionsactionsdrawer.contextmenu.ReactionsContextMenuPresenter", "show");
                            LithoView lithoView = tlp.A08.A03;
                            if (lithoView != null) {
                                lithoView.animate().alpha(1.0f).setDuration(j);
                            }
                        }
                    }
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.reactions.reactionsactionsdrawer.themed.ThemedReactionsActionDrawerPresenter", "show");
                    LithoView lithoView2 = tlp.A09.A02;
                    if (lithoView2 != null) {
                        lithoView2.animate().translationY(0.0f).setDuration(j);
                    }
                    C18P.A18(c1ye);
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            } catch (Exception e) {
                throw e;
            }
        } finally {
            c1ye.A00();
        }
    }
}
