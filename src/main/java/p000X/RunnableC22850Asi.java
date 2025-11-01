package p000X;

import android.content.Context;
import android.widget.FrameLayout;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Asi */
/* loaded from: classes6.dex */
public final class RunnableC22850Asi implements Runnable {
    public static final String __redex_internal_original_name = "MSGBloksScreenFragment$onRenderSurface$1";
    public final /* synthetic */ LDW A00;

    public RunnableC22850Asi(LDW ldw) {
        this.A00 = ldw;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LDW ldw = this.A00;
        FrameLayout frameLayout = ldw.A01;
        if (frameLayout == null) {
            throw AnonymousClass001.A0O();
        }
        Context context = ldw.getContext();
        if (context != null) {
            C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(context);
            C26u c26uA00 = C26D.A00(c41681s6A0L);
            c26uA00.A2U();
            c26uA00.A2V();
            c26uA00.A0b(ldw.A00);
            c26uA00.A0T();
            C22876At8 c22876At8A05 = C22877At9.A05(c41681s6A0L);
            MigColorScheme migColorScheme = ldw.A05;
            if (migColorScheme == null) {
                C24750yX.A0O("migColorScheme");
                throw C0RU.createAndThrow();
            }
            c22876At8A05.A2Q(migColorScheme);
            frameLayout.addView(LithoView.A03(AbstractC165607oQ.A0X(c26uA00, c22876At8A05.A2N()), c41681s6A0L));
        }
    }
}
