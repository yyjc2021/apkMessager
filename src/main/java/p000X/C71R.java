package p000X;

import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewOverlay;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.List;

/* renamed from: X.71R, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C71R implements InterfaceC164367m2 {
    public final View A00;
    public final int A01;
    public final ColorStateList A02;
    public final ColorStateList A03;
    public final C0X0 A04;
    public final AbstractC89334Eq A05;
    public final FbUserSession A06;
    public final C141166iz A07;
    public final InterfaceC30135E9v A08;
    public final InterfaceC44541KyN A09;
    public final EAP A0A;
    public final InterfaceC30112E8y A0B;
    public final boolean A0C;

    public C71R(ColorStateList colorStateList, ColorStateList colorStateList2, View view, C0X0 c0x0, AbstractC89334Eq abstractC89334Eq, FbUserSession fbUserSession, C141166iz c141166iz, InterfaceC30135E9v interfaceC30135E9v, EAP eap, InterfaceC30112E8y interfaceC30112E8y, int i, boolean z) {
        C24750yX.A0G(interfaceC30135E9v, 2);
        C24750yX.A0G(interfaceC30112E8y, 3);
        this.A06 = fbUserSession;
        this.A08 = interfaceC30135E9v;
        this.A0B = interfaceC30112E8y;
        this.A01 = i;
        this.A07 = c141166iz;
        this.A03 = colorStateList;
        this.A02 = colorStateList2;
        this.A0C = z;
        this.A0A = eap;
        this.A04 = c0x0;
        this.A00 = view;
        this.A05 = abstractC89334Eq;
        this.A09 = new InterfaceC44541KyN() { // from class: X.71S
            @Override // p000X.InterfaceC44541KyN
            public void AOm() {
                AbstractC1072652a.A01(this.A00.A00);
            }

            @Override // p000X.InterfaceC44541KyN
            public void BSV() {
                ViewOverlay overlay;
                View rootView = this.A00.A00.getRootView();
                if (rootView == null || (overlay = rootView.getOverlay()) == null) {
                    return;
                }
                overlay.clear();
            }

            @Override // p000X.InterfaceC44541KyN
            public void DAO(ColorDrawable colorDrawable) {
                View rootView = this.A00.A00.getRootView();
                if (rootView != null) {
                    colorDrawable.setBounds(0, 0, rootView.getWidth(), rootView.getHeight());
                    rootView.getOverlay().add(colorDrawable);
                }
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0033  */
    @Override // p000X.InterfaceC164367m2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB AJq(AbstractC89334Eq abstractC89334Eq, C41681s6 c41681s6, Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C4H5 c4h5) {
        boolean z;
        boolean zA0V = C24750yX.A0V(c41681s6, interfaceC1518978u);
        AbstractC93764aE.A0k(2, capabilities, abstractC89334Eq, c4h5);
        C70E c70e = (C70E) interfaceC1518978u.AW9(C70E.class);
        InterfaceC22548AnS interfaceC22548AnS = InterfaceC1518978u.A01(interfaceC1518978u).A03;
        C24750yX.A0C(interfaceC22548AnS);
        C141166iz c141166iz = this.A07;
        if (c141166iz != null) {
            z = (c141166iz.A00() ^ true) == zA0V;
        }
        FbUserSession fbUserSession = this.A06;
        InterfaceC30112E8y interfaceC30112E8y = this.A0B;
        InterfaceC30135E9v interfaceC30135E9v = this.A08;
        List listA1E = AbstractC93734aB.A1E(new AbstractC89334Eq[]{abstractC89334Eq, this.A05});
        boolean z2 = c70e.A01;
        int i = this.A01;
        ColorStateList colorStateList = this.A03;
        ColorStateList colorStateList2 = this.A02;
        EAP eap = this.A0A;
        C0X0 c0x0 = this.A04;
        InterfaceC44541KyN interfaceC44541KyN = this.A09;
        boolean z3 = this.A0C;
        C29Y c29y = C29X.A02;
        return new C25226Bsd(colorStateList2, colorStateList, c0x0, fbUserSession, new C29X(null, new C61692qy(C0RG.A00, new C480229l(interfaceC22548AnS.CsH(C0RG.A0u)), 2)), interfaceC22548AnS, interfaceC30135E9v, interfaceC44541KyN, eap, interfaceC30112E8y, listA1E, new C22405Al5(c4h5, 9), i, z, z2, false, z3);
    }

    @Override // p000X.InterfaceC164367m2
    public /* synthetic */ C1GB AKY(C41681s6 c41681s6, InterfaceC1518978u interfaceC1518978u, C4H5 c4h5) {
        return null;
    }

    @Override // p000X.InterfaceC164367m2
    public boolean BV2(InterfaceC1518978u interfaceC1518978u) {
        C24750yX.A0G(interfaceC1518978u, 0);
        return ((C70E) interfaceC1518978u.AW9(C70E.class)).A00;
    }
}
