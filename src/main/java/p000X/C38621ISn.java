package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.payments.confirmation.tetra.TetraConfirmationPostPurchaseRowView;
import com.facebook.payments.p093ui.PaymentsComponentViewGroup;

/* renamed from: X.ISn, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38621ISn extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public JOG A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A02;

    public C38621ISn() {
        super("TetraConfirmationPostPurchaseComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC36441HSw.A07(c45111yW);
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i != -1507371315) {
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
            }
            return null;
        }
        TetraConfirmationPostPurchaseRowView tetraConfirmationPostPurchaseRowView = ((C38621ISn) c89744Gn.A00.A01).A01.A00;
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putSerializable("extra_user_action", tetraConfirmationPostPurchaseRowView.A02.Afs());
        ((PaymentsComponentViewGroup) tetraConfirmationPostPurchaseRowView).A00.A05(new C47959MrA(bundleA0G, C0RG.A0j));
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A00;
        String str = this.A02;
        I1N i1nA00 = AbstractC40391JCi.A00(c41681s6);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A2U();
        anonymousClass273A01.A11(12.0f);
        AbstractC36440HSv.A14(anonymousClass273A01, c41681s6);
        C38394IJr c38394IJrA05 = IVH.A05(c41681s6);
        c38394IJrA05.A2P(fbUserSession);
        c38394IJrA05.A2Q(str);
        c38394IJrA05.A2O(130);
        c38394IJrA05.A1t(AnonymousClass277.LEFT, 16.0f);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.RIGHT;
        c38394IJrA05.A1t(anonymousClass277, 4.0f);
        c38394IJrA05.A0K();
        anonymousClass273A01.A2P(C38394IJr.A06(c38394IJrA05));
        C2GG c2ggA05 = C2GF.A05(c41681s6);
        c2ggA05.A2S(C01892.fb_ic_chevron_right_filled_16);
        c2ggA05.A1t(anonymousClass277, 16.0f);
        c2ggA05.A2Q(R.attr._name_removed__res_0x7f0404f8);
        anonymousClass273A01.A2P(AbstractC22352AkD.A0E(c2ggA05));
        ((AbstractC37926I0w) i1nA00).A04 = anonymousClass273A01;
        i1nA00.A06 = c41681s6.A0E(C38621ISn.class, "TetraConfirmationPostPurchaseComponent", -1507371315);
        i1nA00.A08 = null;
        C37911I0e c37911I0e = new C37911I0e(EnumC39897Iwg.A06, c41681s6);
        c37911I0e.A02 = EnumC39736Iu5.A03;
        i1nA00.A0s(c37911I0e);
        return i1nA00.A0T(CallerContext.A08);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A00, this.A01};
    }
}
