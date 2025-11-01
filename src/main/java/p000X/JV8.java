package p000X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
public final class JV8 {
    public final /* synthetic */ C42019Jtv A00;

    public JV8(C42019Jtv c42019Jtv) {
        this.A00 = c42019Jtv;
    }

    public void A00() {
        ViewTreeObserver viewTreeObserver;
        View viewA0h;
        C42019Jtv c42019Jtv = this.A00;
        AbstractC93744aC.A17(c42019Jtv.A0F);
        if (c42019Jtv.A0Y) {
            if (C42019Jtv.A05()) {
                ViewGroup viewGroupA0j = AbstractC36435HSq.A0j(c42019Jtv.A0J);
                if (viewGroupA0j != null) {
                    viewGroupA0j.removeView(c42019Jtv.A0J);
                }
            } else {
                try {
                    c42019Jtv.A0H.removeViewImmediate(c42019Jtv.A0J);
                } catch (Exception unused) {
                }
            }
            c42019Jtv.A0Y = false;
            WeakReference weakReference = c42019Jtv.A0P;
            if (weakReference == null || (viewA0h = AbstractC36435HSq.A0h(weakReference)) == null) {
                viewTreeObserver = null;
            } else {
                viewA0h.removeCallbacks(c42019Jtv.A0c);
                viewTreeObserver = viewA0h.getViewTreeObserver();
                if (c42019Jtv.A0Q) {
                    AbstractC49542Gf.A03(viewA0h);
                }
            }
            C42019Jtv.A03(viewTreeObserver, c42019Jtv);
            InterfaceC44229KtB interfaceC44229KtB = c42019Jtv.A0L;
            if (interfaceC44229KtB != null) {
                interfaceC44229KtB.C15();
            }
        }
    }
}
