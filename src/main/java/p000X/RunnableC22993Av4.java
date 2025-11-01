package p000X;

import android.content.Context;
import android.widget.FrameLayout;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Av4 */
/* loaded from: classes6.dex */
public final class RunnableC22993Av4 implements Runnable {
    public static final String __redex_internal_original_name = "MSGBloksScreenFragment$onRenderSurface$3";
    public final /* synthetic */ LDW A00;

    public RunnableC22993Av4(LDW ldw) {
        this.A00 = ldw;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LDW ldw = this.A00;
        ViewOnClickListenerC48818NbV viewOnClickListenerC48818NbV = new ViewOnClickListenerC48818NbV(ldw, 2);
        Context context = ldw.getContext();
        if (context != null) {
            C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(context);
            FrameLayout frameLayout = ldw.A01;
            if (frameLayout == null) {
                throw AnonymousClass001.A0O();
            }
            frameLayout.removeAllViews();
            C26u c26uA00 = C26D.A00(c41681s6A0L);
            C28u c28u = C28u.CENTER;
            c26uA00.A2R(c28u);
            c26uA00.A2V();
            c26uA00.A0b(ldw.A00);
            c26uA00.A0T();
            C2HE c2heA05 = C2H9.A05(c41681s6A0L, 0);
            MigColorScheme migColorScheme = ldw.A05;
            if (migColorScheme != null) {
                c2heA05.A2p(migColorScheme);
                c2heA05.A2v(false);
                AbstractC22356AkH.A1O(c2heA05, 2132023194);
                c2heA05.A0r(4.0f);
                c2heA05.A1o(c28u);
                AbstractC165607oQ.A1L(c26uA00, c2heA05);
                C24067BZo c24067BZoA05 = C25457Bwv.A05(c41681s6A0L);
                c24067BZoA05.A2T(c41681s6A0L.A0P(2132023206));
                c24067BZoA05.A2L("");
                MigColorScheme migColorScheme2 = ldw.A05;
                if (migColorScheme2 != null) {
                    c24067BZoA05.A2R(migColorScheme2);
                    frameLayout.addView(LithoView.A03(AbstractC165607oQ.A0X(c26uA00, C24067BZo.A06(viewOnClickListenerC48818NbV, c24067BZoA05)), c41681s6A0L));
                    return;
                }
            }
            C24750yX.A0O("migColorScheme");
            throw C0RU.createAndThrow();
        }
    }
}
