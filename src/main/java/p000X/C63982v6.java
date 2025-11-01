package p000X;

import android.app.Activity;
import android.content.res.Resources;
import android.view.View;
import android.view.Window;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.threadview.overscroll.p069ui.OverScrollActionBehavior;
import com.facebook.messaging.threadview.overscroll.p069ui.OverScrollIndicator;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.threadlist.MessageRequestsHomeFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.2v6 */
/* loaded from: classes2.dex */
public final class C63982v6 implements C4KZ {

    /* renamed from: $t */
    public final int f258$t;
    public final Object A00;

    public C63982v6(Object obj, int i) {
        this.f258$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C4KZ
    public void CRb() throws Resources.NotFoundException {
        String str;
        Window window;
        C73I c73i;
        InterfaceC164817mo interfaceC164817mo;
        switch (this.f258$t) {
            case 0:
                C34251de c34251de = (C34251de) this.A00;
                C144316oc c144316oc = c34251de.threadViewCreator;
                if (c144316oc == null) {
                    str = "threadViewCreator";
                    break;
                } else {
                    if (c144316oc.A09 != null) {
                        ((C145216qE) C273418w.A0D(((C145206qC) C273418w.A0D(c144316oc.A0X)).A01)).A01();
                    }
                    C144526oy c144526oy = c144316oc.A0n;
                    if (c144526oy.A02 != null) {
                        ((C145216qE) C273418w.A0D(c144526oy.A08)).A01();
                    }
                    if (c144316oc.A08 != null) {
                        ((C144576p3) c144316oc.A11.getValue()).A00(false);
                    }
                    if (c144316oc.A06 != null && (c73i = ((C146176s7) C273418w.A0D(c144316oc.A0T)).A00) != null && (interfaceC164817mo = c73i.A01) != null) {
                        interfaceC164817mo.ATL(1);
                    }
                    View view = c144316oc.A01;
                    if (view != null) {
                        C18P.A11(view, (MigColorScheme) C273318u.A05(c144316oc.A0L, 66203));
                        C144346og c144346og = c144316oc.A0f;
                        MigColorScheme migColorScheme = (MigColorScheme) C273318u.A05(c144346og.A05, 66203);
                        E8I e8i = c144346og.A02;
                        if (e8i != null) {
                            OverScrollActionBehavior overScrollActionBehavior = (OverScrollActionBehavior) e8i;
                            overScrollActionBehavior.A0I = migColorScheme;
                            OverScrollIndicator overScrollIndicator = overScrollActionBehavior.A0H;
                            if (overScrollIndicator != null) {
                                overScrollIndicator.A01 = migColorScheme;
                            }
                        }
                    }
                    Activity activityA1Q = c34251de.A1Q();
                    if (activityA1Q == null || (window = activityA1Q.getWindow()) == null) {
                        return;
                    }
                    MigColorScheme migColorScheme2 = (MigColorScheme) AbstractC272018e.A08(activityA1Q, null, 66203);
                    C272118f.A01(68296);
                    FbUserSession fbUserSession = c34251de.fbUserSession;
                    str = "fbUserSession";
                    if (fbUserSession != null) {
                        if (!C43331vN.A00(fbUserSession)) {
                            ((C93774aF) C273418w.A0D(c34251de.migSystemBarUiHelper$delegate)).A02(window, migColorScheme2);
                            return;
                        }
                        C43341vO c43341vO = (C43341vO) C28231Dh.A01(activityA1Q, 67513);
                        FbUserSession fbUserSession2 = c34251de.fbUserSession;
                        if (fbUserSession2 != null) {
                            c43341vO.A03(window, fbUserSession2, migColorScheme2);
                            return;
                        }
                    }
                }
                break;
            case 1:
                MessageRequestsHomeFragment messageRequestsHomeFragment = (MessageRequestsHomeFragment) this.A00;
                MigColorScheme migColorScheme3 = (MigColorScheme) AbstractC272018e.A08(messageRequestsHomeFragment.requireContext(), null, 66203);
                MigColorScheme migColorScheme4 = messageRequestsHomeFragment.A0A;
                if (migColorScheme4 != null) {
                    if (migColorScheme4.equals(migColorScheme3)) {
                        return;
                    }
                    messageRequestsHomeFragment.A0A = migColorScheme3;
                    MessageRequestsHomeFragment.A06(messageRequestsHomeFragment);
                    MessageRequestsHomeFragment.A05(messageRequestsHomeFragment);
                    return;
                }
                str = "colorScheme";
                break;
            default:
                C1ZS.A04((C1ZS) this.A00);
                return;
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
