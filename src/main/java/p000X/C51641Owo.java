package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.onecamera.outputcontrollers.touchgesture.basic.BasicTouchGestureOutputController;
import com.google.common.collect.RegularImmutableMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.Owo, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51641Owo extends C62082rd {
    public static final String __redex_internal_original_name = "SimpleCameraFragment";
    public C52836PuF A00;
    public C39193IiO A01;
    public C26985Cmn A02;
    public boolean A03;
    public boolean A04 = true;
    public final C273418w A05 = C18N.A0L();

    /* JADX WARN: Removed duplicated region for block: B:10:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A1X() {
        boolean z;
        C52836PuF c52836PuF = this.A00;
        if (c52836PuF != null) {
            DHQ dhq = new DHQ(this);
            if (c52836PuF.A00() == 1) {
                Boolean bool = true;
                z = bool.equals(null);
            }
            C51795P3a c51795P3a = new C51795P3a(new R21(dhq, c52836PuF, z), 10);
            InterfaceC56159Rwy interfaceC56159RwyA00 = c52836PuF.A04.A00(InterfaceC56127RwS.A00);
            C24750yX.A0C(interfaceC56159RwyA00);
            ((InterfaceC56127RwS) interfaceC56159RwyA00).B72(c51795P3a);
        }
    }

    public final void A1Y() {
        if (this.A03) {
            C52836PuF c52836PuF = this.A00;
            if (c52836PuF != null) {
                C52886Pv8 c52886Pv8 = c52836PuF.A04;
                if (c52886Pv8.A04()) {
                    c52886Pv8.A02();
                }
            }
            this.A03 = false;
        }
    }

    public final void A1Z() {
        if (this.A03) {
            return;
        }
        C52836PuF c52836PuF = this.A00;
        if (c52836PuF != null) {
            C52886Pv8 c52886Pv8 = c52836PuF.A04;
            if (((R7K) c52886Pv8.A00).A07 == 4) {
                c52886Pv8.A03();
            } else {
                QQJ p3r = c52836PuF.A06;
                if (p3r == null) {
                    p3r = new P3R(1);
                }
                c52836PuF.A06 = p3r;
                HashMap mapA0w = AnonymousClass001.A0w();
                AnonymousClass001.A1E(AbstractC53361QDt.A00, mapA0w, c52836PuF.A00);
                mapA0w.put(AbstractC53361QDt.A02, c52836PuF.A09);
                mapA0w.put(AbstractC53361QDt.A01, c52836PuF.A08);
                mapA0w.put(InterfaceC56162Rx1.A00, c52836PuF.A0B);
                C53855QhP c53855QhP = new C53855QhP(mapA0w);
                C52886Pv8 c52886Pv82 = c52836PuF.A04;
                if (!c52886Pv82.A04()) {
                    c52886Pv82.A00.AHj(c53855QhP);
                } else {
                    if (!c52886Pv82.A04()) {
                        throw AnonymousClass001.A0P("Cannot reconfigure in a disconnected state");
                    }
                    R7K r7k = (R7K) c52886Pv82.A00;
                    synchronized (r7k) {
                        C52870Puq c52870Puq = r7k.A03;
                        Q6E q6e = InterfaceC56158Rwx.A00;
                        ((InterfaceC56158Rwx) c52870Puq.A00(q6e)).C3h(28);
                        ((InterfaceC56158Rwx) c52870Puq.A00(q6e)).BpH(28, "action", "reconfigure");
                        if (r7k.A07 == 3 || r7k.A07 == 4) {
                            r7k.A00 = c53855QhP;
                            Q64 q64 = C53855QhP.A03;
                            Map map = c53855QhP.A00;
                            c52870Puq.A02((String) map.remove(q64), (String) map.remove(C53855QhP.A04), (String) map.remove(C53855QhP.A01));
                            r7k.A01.ClL();
                        }
                        ((InterfaceC56158Rwx) c52870Puq.A00(q6e)).C3d(28);
                    }
                }
                InterfaceC56169Rx8 interfaceC56169Rx8A01 = c52836PuF.A04.A01(InterfaceC56166Rx5.A00);
                C24750yX.A0C(interfaceC56169Rx8A01);
                ViewOnTouchListenerC54170Qxc viewOnTouchListenerC54170Qxc = c52836PuF.A03;
                ViewOnTouchListenerC54171Qxd viewOnTouchListenerC54171Qxd = ((BasicTouchGestureOutputController) ((InterfaceC56166Rx5) interfaceC56169Rx8A01)).A01;
                if (viewOnTouchListenerC54171Qxd != null) {
                    List listA0t = viewOnTouchListenerC54171Qxd.A05;
                    if (listA0t == null) {
                        listA0t = AnonymousClass001.A0t();
                        viewOnTouchListenerC54171Qxd.A05 = listA0t;
                    }
                    listA0t.add(viewOnTouchListenerC54170Qxc);
                }
            }
        }
        C39193IiO c39193IiO = this.A01;
        if (c39193IiO != null) {
            c39193IiO.A0V(0);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(207561360);
        this.A01 = new C39193IiO(requireContext(), RegularImmutableMap.A03, null, false);
        Context contextRequireContext = requireContext();
        C52836PuF c52836PuF = new C52836PuF();
        c52836PuF.A01 = contextRequireContext;
        c52836PuF.A0C = "quick_snap";
        c52836PuF.A0D = true;
        c52836PuF.A07 = AbstractC50863Ofy.A0U();
        c52836PuF.A0B = new R7E(c52836PuF, 0);
        c52836PuF.A05 = new C51795P3a(c52836PuF, 9);
        C53387QEy c53387QEy = new C53387QEy(c52836PuF);
        Handler handlerA09 = AnonymousClass001.A09();
        ViewOnTouchListenerC54170Qxc viewOnTouchListenerC54170Qxc = new ViewOnTouchListenerC54170Qxc();
        viewOnTouchListenerC54170Qxc.A01 = new GestureDetector(contextRequireContext, new C1932499t(c53387QEy, viewOnTouchListenerC54170Qxc, 1), handlerA09);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c52836PuF.A03 = viewOnTouchListenerC54170Qxc;
        c52836PuF.A02 = new TextureView(contextRequireContext);
        C54490R7x c54490R7x = new C54490R7x();
        c52836PuF.A09 = c54490R7x;
        Map map = C54488R7v.A01;
        PfD pfD = PfD.MEDIUM;
        c52836PuF.A08 = new C54488R7v(pfD, pfD, new C54486R7t(), c54490R7x, false, false, false);
        QMV qmv = new QMV(c52836PuF.A0C);
        QSt qSt = QDK.A03;
        TextureView textureView = c52836PuF.A02;
        if (textureView == null) {
            C24750yX.A0O("cameraTextureView");
            throw C0RU.createAndThrow();
        }
        qmv.A00(qSt, textureView);
        QWL qwl = new QWL(qmv);
        ArrayList arrayListA15 = ECG.A15(new R7J(1));
        C53699QXz c53699QXz = C53699QXz.A00;
        Context contextA08 = AbstractC22353AkE.A08(contextRequireContext);
        ArrayList arrayListA0u = AnonymousClass001.A0u(2);
        arrayListA0u.add(new R7I());
        C0MG.A00(arrayListA15.toArray(new InterfaceC55936Rsn[0]), arrayListA0u);
        c52836PuF.A04 = c53699QXz.A00(contextA08, qwl, (InterfaceC55936Rsn[]) arrayListA0u.toArray(new InterfaceC55936Rsn[arrayListA0u.size()]));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c52836PuF;
        boolean zAc7 = C273418w.A0B(this.A05).Ac7(AbstractC40562JJd.A00, true);
        this.A04 = zAc7;
        C52836PuF c52836PuF2 = this.A00;
        if (c52836PuF2 != null) {
            c52836PuF2.A00 = zAc7 ? 1 : 0;
            c52836PuF2.A07.A01(new R2J(this));
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        C39193IiO c39193IiO = this.A01;
        if (c39193IiO != null) {
            c39193IiO.setLayoutParams(layoutParams);
        }
        C39193IiO c39193IiO2 = this.A01;
        C0DX.A08(-261590947, iA02);
        return c39193IiO2;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        List list;
        int iA02 = C0DX.A02(661734493);
        super.onDestroy();
        C52836PuF c52836PuF = this.A00;
        if (c52836PuF != null) {
            InterfaceC56169Rx8 interfaceC56169Rx8A01 = c52836PuF.A04.A01(InterfaceC56166Rx5.A00);
            C24750yX.A0C(interfaceC56169Rx8A01);
            ViewOnTouchListenerC54171Qxd viewOnTouchListenerC54171Qxd = ((BasicTouchGestureOutputController) ((InterfaceC56166Rx5) interfaceC56169Rx8A01)).A01;
            if (viewOnTouchListenerC54171Qxd != null && (list = viewOnTouchListenerC54171Qxd.A05) != null) {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (Object obj : list) {
                    if (!obj.getClass().equals(ViewOnTouchListenerC54170Qxc.class)) {
                        arrayListA0t.add(obj);
                    }
                }
                viewOnTouchListenerC54171Qxd.A05 = arrayListA0t;
            }
            c52836PuF.A04.A00.disconnect();
        }
        this.A00 = null;
        this.A01 = null;
        C0DX.A08(-816226875, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(2599399);
        super.onPause();
        A1Y();
        C0DX.A08(-594884127, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-584003976);
        super.onResume();
        A1Z();
        C0DX.A08(1396289986, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C52836PuF c52836PuF = this.A00;
        if (c52836PuF != null) {
            requireContext();
            TextureView textureView = c52836PuF.A02;
            if (textureView == null) {
                C24750yX.A0O("cameraTextureView");
                throw C0RU.createAndThrow();
            }
            C39193IiO c39193IiO = this.A01;
            if (c39193IiO != null && textureView.getParent() == null) {
                c39193IiO.A01 = textureView;
                ((ViewGroup) c39193IiO.A08.A01).addView(textureView);
            }
        }
        A1Z();
    }
}
