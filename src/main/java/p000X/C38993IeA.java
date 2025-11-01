package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.resources.p103ui.FbFrameLayout;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.IeA */
/* loaded from: classes8.dex */
public final class C38993IeA extends FbFrameLayout implements InterfaceC44560Kyg, CallerContextable {
    public static final String __redex_internal_original_name = "P2pPaymentBubbleViewV2";
    public C0M4 A00;
    public LithoView A01;

    @Override // p000X.InterfaceC44560Kyg
    public void ABc(C118265hN c118265hN, C40968JZx c40968JZx, InterfaceC44561Kyh interfaceC44561Kyh) {
        FbUserSession fbUserSessionA0I = AbstractC36439HSu.A0I(this);
        LithoView lithoView = this.A01;
        C41681s6 c41681s6 = lithoView.A0A;
        ISS iss = new ISS();
        IIM iim = new IIM(iss, c41681s6, 0, 0);
        iim.A03 = new String[]{"colorScheme", "fbUserSession", "listener", "viewModel"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(4);
        iim.A02 = bitSetA1D;
        iim.A01 = iss;
        iim.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        iss.A00 = fbUserSessionA0I;
        bitSetA1D.set(1);
        iss.A01 = c118265hN;
        iss.A03 = c40968JZx;
        bitSetA1D.set(3);
        iss.A04 = interfaceC44561Kyh;
        bitSetA1D.set(2);
        iim.A0p(230.0f);
        iim.A01.A02 = (MigColorScheme) ECG.A0t(this.A00);
        BitSet bitSet = iim.A02;
        bitSet.set(0);
        AbstractC88894Cm.A05(bitSet, iim.A03, 4);
        iim.A0D();
        AbstractC165627oS.A1J(ComponentTree.A01(iim.A01, c41681s6), lithoView, false);
    }

    @Override // p000X.InterfaceC44560Kyg
    public void ABd(C40968JZx c40968JZx, InterfaceC44561Kyh interfaceC44561Kyh) {
        ABc(null, c40968JZx, interfaceC44561Kyh);
    }

    @Override // p000X.InterfaceC44560Kyg
    public void D5X(int i) {
    }
}
