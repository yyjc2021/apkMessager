package p000X;

import android.app.Dialog;
import android.view.Window;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.business.inboxads.common.InboxAdsData;
import com.facebook.messaging.business.inboxads.renderstate.InboxAdsPostclickRenderState;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class JUX {
    public C0M4 A00;
    public C0M4 A01;
    public InterfaceC76673fl A02;
    public LithoView A03;
    public InboxAdsData A04;
    public C40985JaF A05;
    public JVD A06;
    public InboxAdsPostclickRenderState A07;
    public C4KZ A08;
    public AbstractC48312Ay A09;
    public MigColorScheme A0A;

    public static void A00(FbUserSession fbUserSession, JUX jux) {
        Window window;
        if (jux.A09 == null || jux.A03 == null) {
            return;
        }
        MigColorScheme migColorScheme = (MigColorScheme) AbstractC272018e.A09(jux.A02, 66203);
        MigColorScheme migColorScheme2 = jux.A0A;
        if (migColorScheme2 == null || !Objects.equal(migColorScheme2, migColorScheme)) {
            jux.A0A = migColorScheme;
            Dialog dialog = jux.A09.mDialog;
            if (dialog != null && (window = dialog.getWindow()) != null) {
                ((C93774aF) jux.A00.get()).A02(window, jux.A0A);
            }
            Preconditions.checkNotNull(jux.A05);
            Preconditions.checkNotNull(jux.A06);
            LithoView lithoView = jux.A03;
            C31789EtQ c31789EtQA05 = C32036Exw.A05(lithoView.A0A);
            C41681s6 c41681s6 = jux.A03.A0A;
            C38626ISs c38626ISs = new C38626ISs();
            IHG ihg = new IHG(c38626ISs, c41681s6, 0, 0);
            String[] strArr = {"clickListener", "colorScheme", "data", "fbUserSession", "renderState", "surfaceVisibilityListener"};
            ihg.A03 = strArr;
            BitSet bitSetA1D = AbstractC93734aB.A1D(6);
            ihg.A02 = bitSetA1D;
            ihg.A01 = c38626ISs;
            ihg.A00 = c41681s6;
            bitSetA1D.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c38626ISs.A00 = fbUserSession;
            bitSetA1D.set(3);
            c38626ISs.A01 = jux.A04;
            bitSetA1D.set(2);
            c38626ISs.A04 = jux.A07;
            bitSetA1D.set(4);
            c38626ISs.A05 = jux.A0A;
            bitSetA1D.set(1);
            c38626ISs.A02 = jux.A05;
            bitSetA1D.set(0);
            c38626ISs.A03 = jux.A06;
            AbstractC93744aC.A1G(ihg, bitSetA1D, strArr, 5, 6);
            c31789EtQA05.A00.A01 = AbstractC165627oS.A0U(ihg.A01);
            c31789EtQA05.A02.set(0);
            c31789EtQA05.A00.A02 = ((C41644Jl0) jux.A01.get()).A01(jux.A04);
            BitSet bitSet = c31789EtQA05.A02;
            bitSet.set(1);
            AbstractC88894Cm.A00(bitSet, c31789EtQA05.A03);
            c31789EtQA05.A0D();
            lithoView.A10(c31789EtQA05.A00);
        }
    }
}
