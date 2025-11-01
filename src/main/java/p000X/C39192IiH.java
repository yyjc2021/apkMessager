package p000X;

import android.content.Context;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.photos.editing.DoodleControlsLayout;
import com.facebook.widget.CustomFrameLayout;
import com.google.common.base.Preconditions;
import java.util.List;

/* renamed from: X.IiH */
/* loaded from: classes8.dex */
public final class C39192IiH extends CustomFrameLayout {
    public JVL A00;
    public C37229Hkt A01;
    public DoodleControlsLayout A02;

    public static void A00(FbUserSession fbUserSession, InterfaceC44524Ky6 interfaceC44524Ky6, C39192IiH c39192IiH) {
        A01(fbUserSession, c39192IiH);
        C37229Hkt c37229Hkt = c39192IiH.A01;
        Preconditions.checkNotNull(c37229Hkt);
        ViewOnTouchListenerC37125Hiw viewOnTouchListenerC37125Hiw = c37229Hkt.A00;
        if (viewOnTouchListenerC37125Hiw == null) {
            C24750yX.A0O("doodleDrawable");
            throw C0RU.createAndThrow();
        }
        viewOnTouchListenerC37125Hiw.A02 = interfaceC44524Ky6;
    }

    public static void A01(FbUserSession fbUserSession, C39192IiH c39192IiH) {
        Preconditions.checkNotNull(c39192IiH.A02);
        if (c39192IiH.A01 == null) {
            ViewGroup viewGroupA0j = AbstractC36435HSq.A0j(c39192IiH);
            Preconditions.checkNotNull(viewGroupA0j);
            Context context = viewGroupA0j.getContext();
            C24750yX.A0G(context, 1);
            C37229Hkt c37229Hkt = new C37229Hkt(context);
            c37229Hkt.A00 = (ViewOnTouchListenerC37125Hiw) C273418w.A0D(C273318u.A00(114811));
            c37229Hkt.setLayerType(1, null);
            ViewOnTouchListenerC37125Hiw viewOnTouchListenerC37125Hiw = c37229Hkt.A00;
            if (viewOnTouchListenerC37125Hiw != null) {
                viewOnTouchListenerC37125Hiw.setCallback(c37229Hkt);
                c39192IiH.A01 = c37229Hkt;
                JQH jqh = new JQH(fbUserSession, c39192IiH);
                ViewOnTouchListenerC37125Hiw viewOnTouchListenerC37125Hiw2 = c37229Hkt.A00;
                if (viewOnTouchListenerC37125Hiw2 != null) {
                    viewOnTouchListenerC37125Hiw2.A03 = jqh;
                    viewOnTouchListenerC37125Hiw2.A04 = new JNX(c39192IiH);
                    c37229Hkt.setEnabled(false);
                    viewGroupA0j.addView(c39192IiH.A01, viewGroupA0j.indexOfChild(c39192IiH));
                    return;
                }
            }
            C24750yX.A0O("doodleDrawable");
            throw C0RU.createAndThrow();
        }
    }

    public void A0U() {
        C37229Hkt c37229Hkt = this.A01;
        if (c37229Hkt != null) {
            ViewOnTouchListenerC37125Hiw viewOnTouchListenerC37125Hiw = c37229Hkt.A00;
            if (viewOnTouchListenerC37125Hiw == null) {
                C24750yX.A0O("doodleDrawable");
                throw C0RU.createAndThrow();
            }
            List list = viewOnTouchListenerC37125Hiw.A09;
            if (!list.isEmpty()) {
                viewOnTouchListenerC37125Hiw.A00 = 0;
                list.clear();
                viewOnTouchListenerC37125Hiw.A08.clear();
                viewOnTouchListenerC37125Hiw.A05.set(viewOnTouchListenerC37125Hiw.getBounds());
                JNX jnx = viewOnTouchListenerC37125Hiw.A04;
                if (jnx != null) {
                    C39192IiH c39192IiH = jnx.A00;
                    JVL jvl = c39192IiH.A00;
                    if (jvl != null) {
                        jvl.A00();
                    }
                    DoodleControlsLayout doodleControlsLayout = c39192IiH.A02;
                    if (doodleControlsLayout != null) {
                        doodleControlsLayout.A07.A00();
                    }
                }
                viewOnTouchListenerC37125Hiw.invalidateSelf();
            }
        }
        A0V();
    }

    public void A0V() {
        C37229Hkt c37229Hkt = this.A01;
        if (c37229Hkt != null) {
            c37229Hkt.setEnabled(false);
        }
        if (this.A02 != null) {
            AbstractC36439HSu.A1A(this);
            this.A02.A0U();
            this.A02.A07.A00();
        }
        JVL jvl = this.A00;
        if (jvl != null) {
            jvl.A00();
        }
    }

    public boolean A0W() {
        C37229Hkt c37229Hkt = this.A01;
        if (c37229Hkt == null) {
            return false;
        }
        ViewOnTouchListenerC37125Hiw viewOnTouchListenerC37125Hiw = c37229Hkt.A00;
        if (viewOnTouchListenerC37125Hiw != null) {
            return !viewOnTouchListenerC37125Hiw.A09.isEmpty();
        }
        C24750yX.A0O("doodleDrawable");
        throw C0RU.createAndThrow();
    }

    @Override // android.view.View
    public boolean isEnabled() {
        C37229Hkt c37229Hkt = this.A01;
        return c37229Hkt != null && c37229Hkt.isEnabled();
    }
}
