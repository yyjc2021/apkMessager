package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$style.C01942;
import com.facebook.payments.confirmation.SubscriptionConfirmationViewParam;
import com.facebook.payments.confirmation.tetra.TetraConfirmationSubscriptionInfoRowView;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.IdW, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38974IdW extends LMA {
    @Override // p000X.LMA
    public /* bridge */ /* synthetic */ void A0A(FbUserSession fbUserSession, InterfaceC44120KrQ interfaceC44120KrQ) {
        IVH ivhA06;
        C1GB c1gbA2N;
        TetraConfirmationSubscriptionInfoRowView tetraConfirmationSubscriptionInfoRowView = (TetraConfirmationSubscriptionInfoRowView) this.A0I;
        SubscriptionConfirmationViewParam subscriptionConfirmationViewParam = ((C49705Nup) interfaceC44120KrQ).A00;
        C41681s6 c41681s6 = tetraConfirmationSubscriptionInfoRowView.A00;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C2GO c2goA00 = C2GL.A00(tetraConfirmationSubscriptionInfoRowView.A00);
        C41681s6 c41681s62 = tetraConfirmationSubscriptionInfoRowView.A00;
        C24750yX.A0G(c41681s62, 0);
        C37912I0f c37912I0f = new C37912I0f(c41681s62);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.HORIZONTAL;
        c37912I0f.A0e(anonymousClass277, 16.0f);
        c37912I0f.A0V(1.0f);
        c2goA00.A2P(c37912I0f.A0T(TetraConfirmationSubscriptionInfoRowView.A03));
        c26uA01.A2P(c2goA00.A2N());
        C41681s6 c41681s63 = tetraConfirmationSubscriptionInfoRowView.A00;
        IU6 iu6 = new IU6();
        IIV iiv = new IIV(iu6, c41681s63, 0, 0);
        iiv.A03 = new String[]{"fbUserSession", "imageUrl", "mainTitle", "subTitle"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(4);
        iiv.A02 = bitSetA1D;
        iiv.A01 = iu6;
        iiv.A00 = c41681s63;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        iu6.A00 = fbUserSession;
        bitSetA1D.set(0);
        iu6.A01 = subscriptionConfirmationViewParam.A03;
        bitSetA1D.set(1);
        iu6.A02 = subscriptionConfirmationViewParam.A06;
        bitSetA1D.set(2);
        Lf3 lf3 = subscriptionConfirmationViewParam.A01;
        iiv.A01.A03 = lf3 != null ? lf3.A0k() : subscriptionConfirmationViewParam.A05;
        iiv.A02.set(3);
        iiv.A1t(AnonymousClass277.LEFT, 4.0f);
        iiv.A1t(AnonymousClass277.RIGHT, 16.0f);
        c26uA01.A2O(iiv);
        String str = subscriptionConfirmationViewParam.A04;
        if (str != null) {
            C38394IJr c38394IJrA05 = IVH.A05(tetraConfirmationSubscriptionInfoRowView.A00);
            c38394IJrA05.A2P(fbUserSession);
            c38394IJrA05.A2Q(str);
            c38394IJrA05.A2O(124);
            c38394IJrA05.A0y(4.0f);
            c38394IJrA05.A0x(12.0f);
            c38394IJrA05.A1t(anonymousClass277, 16.0f);
            ivhA06 = C38394IJr.A06(c38394IJrA05);
        } else {
            ivhA06 = null;
        }
        c26uA01.A2P(ivhA06);
        Lf3 lf32 = subscriptionConfirmationViewParam.A00;
        C41681s6 c41681s64 = tetraConfirmationSubscriptionInfoRowView.A00;
        if (lf32 != null) {
            C38392IJp c38392IJpA06 = C38688IVd.A06(c41681s64, 0);
            C38688IVd c38688IVd = c38392IJpA06.A01;
            C41731sB c41731sB = ((AbstractC88894Cm) c38392IJpA06).A02;
            c38688IVd.A0B = c41731sB.A05(C01882._name_removed__res_0x7f1900c6);
            c38392IJpA06.A01.A09 = c41731sB.A05(C01882._name_removed__res_0x7f1900c6);
            c38392IJpA06.A2O(lf32);
            c38392IJpA06.A01.A08 = c41731sB.A08(R.attr._name_removed__res_0x7f040438, 0);
            c38392IJpA06.A01.A07 = c41731sB.A08(R.attr._name_removed__res_0x7f0404fb, 0);
            c38392IJpA06.A01.A0H = new KA8(tetraConfirmationSubscriptionInfoRowView);
            c38392IJpA06.A1t(anonymousClass277, 16.0f);
            c38392IJpA06.A0Y(1.0f);
            c1gbA2N = C38392IJp.A06(c38392IJpA06);
        } else {
            C2IM c2imA05 = C2IK.A05(c41681s64, C01942._name_removed__res_0x7f1f041c);
            c2imA05.A34(subscriptionConfirmationViewParam.A02);
            c2imA05.A2p(R.attr._name_removed__res_0x7f0404fb);
            c2imA05.A2t(C01882._name_removed__res_0x7f1900c6);
            c2imA05.A1t(anonymousClass277, 16.0f);
            c2imA05.A0Y(1.0f);
            c1gbA2N = c2imA05.A2N();
        }
        c26uA01.A2P(c1gbA2N);
        c26uA01.A0x(16.0f);
        tetraConfirmationSubscriptionInfoRowView.A01.A12(AbstractC36440HSv.A0O(c26uA01.A00, c41681s6));
    }

    @Override // p000X.LMA
    public void A0B(AbstractC48678NGv abstractC48678NGv) {
    }
}
