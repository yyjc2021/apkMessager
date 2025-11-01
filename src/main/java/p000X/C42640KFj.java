package p000X;

import android.content.Context;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.KFj, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42640KFj implements OX1 {
    @Override // p000X.OX1
    public void BU7(Context context, FrameLayout frameLayout, LithoView lithoView, LithoView lithoView2, InterfaceC50540OXo interfaceC50540OXo, C48412N3v c48412N3v) {
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
            if (!c48412N3v.A0H || c48412N3v.A00() == null) {
                return;
            }
            FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(context);
            if (lithoView != null) {
                lithoView.setVisibility(0);
                C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(context);
                ISC isc = new ISC();
                C38351IIa c38351IIa = new C38351IIa(isc, c41681s6A0L, 0, 0);
                String[] strArr = {"fbUserSession"};
                c38351IIa.A03 = strArr;
                BitSet bitSetA1D = AbstractC93734aB.A1D(1);
                c38351IIa.A02 = bitSetA1D;
                c38351IIa.A01 = isc;
                c38351IIa.A00 = c41681s6A0L;
                bitSetA1D.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                isc.A00 = fbUserSessionA0N;
                bitSetA1D.set(0);
                AbstractC88894Cm.A01(bitSetA1D, strArr);
                c38351IIa.A0D();
                lithoView.A10(c38351IIa.A01);
                return;
            }
            if (lithoView2 != null) {
                lithoView2.setVisibility(0);
                C41681s6 c41681s6A0L2 = AbstractC22352AkD.A0L(context);
                ISB isb = new ISB();
                IIZ iiz = new IIZ(isb, c41681s6A0L2, 0, 0);
                String[] strArr2 = {"fbUserSession"};
                iiz.A03 = strArr2;
                BitSet bitSetA1D2 = AbstractC93734aB.A1D(1);
                iiz.A02 = bitSetA1D2;
                iiz.A01 = isb;
                iiz.A00 = c41681s6A0L2;
                bitSetA1D2.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                isb.A00 = fbUserSessionA0N;
                AbstractC93744aC.A1G(iiz, bitSetA1D2, strArr2, 0, 1);
                lithoView2.A10(iiz.A01);
            }
        }
    }

    @Override // p000X.OX1
    public void onDetachedFromWindow() {
    }
}
