package p000X;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.widget.CustomViewPager;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Jt8 */
/* loaded from: classes8.dex */
public final class C41977Jt8 {
    public static final C865641e A0B = C865641e.A00();
    public ViewGroup A00;
    public FbUserSession A01;
    public C0M4 A02;
    public C40650JMs A03;
    public C41976Jt4 A04;
    public C41624Jkf A05;
    public C37443Hqk A06;
    public C6HZ A07;
    public C113475Ty A08;
    public CustomViewPager A09;
    public List A0A;

    public static void A00(View view, C41977Jt8 c41977Jt8, float f) {
        if (!(view instanceof ViewGroup)) {
            view.setRotation(f);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            A00(viewGroup.getChildAt(i), c41977Jt8, f);
        }
    }

    public static void A01(Fragment fragment, C41977Jt8 c41977Jt8) {
        if (fragment instanceof AbstractC37789HxV) {
            C41976Jt4 c41976Jt4 = c41977Jt8.A04;
            C24750yX.A0G(c41976Jt4, 0);
            ((AbstractC37789HxV) fragment).A02 = c41976Jt4;
        } else if (fragment instanceof C37791HxX) {
            ((C37791HxX) fragment).A05 = c41977Jt8.A04;
        } else if (fragment instanceof C37790HxW) {
            ((C37790HxW) fragment).A01 = c41977Jt8.A04;
        } else if (fragment instanceof C37788HxU) {
            C41976Jt4 c41976Jt42 = c41977Jt8.A04;
            C24750yX.A0G(c41976Jt42, 0);
            ((C37788HxU) fragment).A00 = c41976Jt42;
        }
    }

    public static void A02(C41977Jt8 c41977Jt8, int i) {
        InterfaceC872444a interfaceC872444aA00;
        C6HZ c6hz;
        C37443Hqk c37443Hqk = c41977Jt8.A06;
        C6HZ c6hz2 = c37443Hqk == null ? C6HZ.A05 : (C6HZ) c37443Hqk.A02.get(i);
        C42349K4c c42349K4c = c41977Jt8.A03.A00;
        CallerContext callerContext = C42349K4c.A1j;
        JZM jzmAl3 = c42349K4c.A1L.A0G.Al3();
        C41624Jkf c41624Jkf = c41977Jt8.A05;
        FbUserSession fbUserSession = c41977Jt8.A01;
        if (!c41624Jkf.A06) {
            ((C1SJ) c41624Jkf.A00.get()).A0A(null, null, fbUserSession, c6hz2.toString(), "montage_composer", C41624Jkf.A00(c41624Jkf));
            ((C35221fa) c41624Jkf.A01.get()).A0A(C41624Jkf.A00(c41624Jkf));
        }
        Iterator it = c41977Jt8.A0A.iterator();
        while (it.hasNext()) {
            AbstractC41979JtA abstractC41979JtAA0u = AbstractC36435HSq.A0u(it);
            C24750yX.A0I(c6hz2, jzmAl3);
            View viewA04 = abstractC41979JtAA0u.A04();
            if (viewA04 != null && (c6hz = abstractC41979JtAA0u.A06) != null && c6hz2 == c6hz) {
                viewA04.setTranslationX(0.0f);
            }
            abstractC41979JtAA0u.A0F(c6hz2, jzmAl3);
            abstractC41979JtAA0u.A0I(c6hz2, jzmAl3);
        }
        C37443Hqk c37443Hqk2 = c41977Jt8.A06;
        if (c37443Hqk2 == null || (interfaceC872444aA00 = C37443Hqk.A00(c37443Hqk2, i)) == null) {
            return;
        }
        InterfaceC44639Kzy interfaceC44639Kzy = (InterfaceC44639Kzy) interfaceC872444aA00;
        if (c6hz2.equals(interfaceC44639Kzy.Adx())) {
            interfaceC44639Kzy.BtO();
        }
    }

    public InterfaceC44639Kzy A03() {
        C37443Hqk c37443Hqk = this.A06;
        if (c37443Hqk == null) {
            return null;
        }
        return (InterfaceC44639Kzy) C37443Hqk.A00(c37443Hqk, this.A09.A0I());
    }

    public C6HZ A04() {
        InterfaceC44639Kzy interfaceC44639KzyA03 = A03();
        return interfaceC44639KzyA03 == null ? this.A07 : interfaceC44639KzyA03.Adx();
    }

    public void A05() {
        Iterator it = this.A0A.iterator();
        while (it.hasNext()) {
            KD2.A01(AbstractC36435HSq.A0u(it));
        }
    }

    public void A06(EnumC39923Ix6 enumC39923Ix6) {
        C42349K4c c42349K4c = this.A03.A00;
        CallerContext callerContext = C42349K4c.A1j;
        if (KDC.A00(c42349K4c) || !c42349K4c.A0c()) {
            return;
        }
        this.A08.A07(AbstractC36437HSs.A0K(enumC39923Ix6));
    }

    public void A07(C6HZ c6hz, JZM jzm) {
        Iterator it = this.A0A.iterator();
        while (it.hasNext()) {
            AbstractC41979JtA abstractC41979JtAA0u = AbstractC36435HSq.A0u(it);
            C24750yX.A0I(c6hz, jzm);
            abstractC41979JtAA0u.A0G(c6hz, jzm);
            abstractC41979JtAA0u.A0I(c6hz, jzm);
        }
    }

    public void A08(C6HZ c6hz, boolean z) {
        C37443Hqk c37443Hqk = this.A06;
        if (c37443Hqk != null) {
            int size = c37443Hqk.A02.size();
            for (int i = 0; i < size; i++) {
                C37443Hqk c37443Hqk2 = this.A06;
                if ((c37443Hqk2 == null ? C6HZ.A05 : c37443Hqk2.A02.get(i)).equals(c6hz)) {
                    this.A09.A0S(i, z);
                    if (c6hz == C6HZ.A04) {
                        C41883Jr4 c41883Jr4 = (C41883Jr4) this.A02.get();
                        C42349K4c c42349K4c = this.A03.A00;
                        CallerContext callerContext = C42349K4c.A1j;
                        String str = c42349K4c.A1b;
                        if (str == null || C18P.A1Z(c41883Jr4.A03)) {
                            return;
                        }
                        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c41883Jr4.A02), C18M.A00(1833));
                        if (c62112rgA0A.isSampled()) {
                            AbstractC36437HSs.A1O(c62112rgA0A, str);
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
            throw AnonymousClass002.A05(c6hz, "Unknown canvas type: ", AnonymousClass001.A0k());
        }
    }
}
