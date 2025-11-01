package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.inject.FbInjector;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.messages.Message;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.Iay, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38840Iay extends AEU implements CallerContextable {
    public static final String __redex_internal_original_name = "P2PXmaStyleRenderer";
    public Context A00 = FbInjector.A00();

    @NeverInline
    public C38840Iay() {
    }

    @Override // p000X.AEU
    public /* bridge */ /* synthetic */ JO0 A03(ViewGroup viewGroup) throws Resources.NotFoundException {
        C39235Ik5 c39235Ik5 = new C39235Ik5(this.A00);
        c39235Ik5.A04 = C271818c.A00(132092);
        c39235Ik5.A05 = C271818c.A00(49324);
        c39235Ik5.A03 = C271818c.A00(115120);
        c39235Ik5.A02 = C271818c.A00(115118);
        Context context = c39235Ik5.getContext();
        c39235Ik5.A01 = AbstractC22352AkD.A0J(context, 115121);
        C38993IeA c38993IeA = new C38993IeA(context);
        c38993IeA.A01 = (LithoView) AbstractC07540Bh.A02(View.inflate(context, C01932._name_removed__res_0x7f1e05db, c38993IeA), R.id._name_removed__res_0x7f0b105d);
        c38993IeA.A00 = AbstractC36437HSs.A0i(context);
        c39235Ik5.A06 = c38993IeA;
        c39235Ik5.setContentView(C01932._name_removed__res_0x7f1e05dd);
        c39235Ik5.A00 = (FrameLayout) AbstractC07540Bh.A02(c39235Ik5, R.id._name_removed__res_0x7f0b105c);
        C38993IeA c38993IeA2 = new C38993IeA(context);
        c38993IeA2.A01 = (LithoView) AbstractC07540Bh.A02(View.inflate(context, C01932._name_removed__res_0x7f1e05db, c38993IeA2), R.id._name_removed__res_0x7f0b105d);
        c38993IeA2.A00 = AbstractC36437HSs.A0i(context);
        c39235Ik5.A06 = c38993IeA2;
        c39235Ik5.A00.addView(c38993IeA2);
        int dimensionPixelOffset = c39235Ik5.getResources().getDimensionPixelOffset(C01882._name_removed__res_0x7f19000a);
        C64X c64x = new C64X(0);
        c64x.Cwh(context.getColor(C01872._name_removed__res_0x7f1800d2), r4.getDimensionPixelSize(C01882._name_removed__res_0x7f19002f));
        c64x.D3p(dimensionPixelOffset);
        c39235Ik5.A00.setForeground(c64x);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C38831Iap(c39235Ik5);
    }

    @Override // p000X.AEU
    public /* bridge */ /* synthetic */ void A04(FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, InterfaceC22304AjR interfaceC22304AjR, JO0 jo0, InterfaceC187018r0 interfaceC187018r0) throws Resources.NotFoundException {
        Message message;
        I8V i8vBHs;
        ImmutableList immutableList;
        C181488gO c181488gO = super.A00;
        if (c181488gO == null || (message = c181488gO.A03) == null) {
            return;
        }
        C39235Ik5 c39235Ik5 = (C39235Ik5) jo0.A00;
        C118265hN c118265hNBG0 = interfaceC22304AjR.BG0();
        if (c118265hNBG0 == null || (i8vBHs = c118265hNBG0.BHs()) == null) {
            return;
        }
        FbUserSession fbUserSessionA0I = AbstractC36439HSu.A0I(c39235Ik5);
        C40972Ja1 c40972Ja1A02 = ((C41711JmG) c39235Ik5.A02.get()).A02(null, message);
        if (!i8vBHs.getBooleanValue(-42667926) && ((immutableList = c40972Ja1A02.A0D) == null || immutableList.isEmpty())) {
            c39235Ik5.A00.setVisibility(8);
            return;
        }
        ((J7Q) ECG.A0t(c39235Ik5.A01)).A00(fbUserSessionA0I, c118265hNBG0, c40972Ja1A02, c39235Ik5.A06);
        ((C6UO) c39235Ik5.A05.get()).A05(LBI.RECEIVE, NEc.A00(((C40863JVp) c39235Ik5.A03.get()).A00(c40972Ja1A02), "init"));
        ((C48663NFh) c39235Ik5.A04.get()).A01(c40972Ja1A02.A04, MFC.A09, LBG.A0M.analyticsModule, c40972Ja1A02.A0H);
    }
}
