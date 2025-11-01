package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.payments.checkout.errors.model.PaymentsError;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IU0 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public PaymentsError A01;

    public IU0() {
        super("PaymentsErrorComponent");
    }

    public static III A05(C41681s6 c41681s6) {
        IU0 iu0 = new IU0();
        III iii = new III(iu0, c41681s6, 0, 0);
        iii.A03 = new String[]{"fbUserSession", "paymentsError"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        iii.A02 = bitSetA1D;
        iii.A01 = iu0;
        iii.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return iii;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC36441HSw.A07(c45111yW);
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A00;
        PaymentsError paymentsError = this.A01;
        C2GF c2gfA0E = null;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        EnumC46669MKv enumC46669MKv = paymentsError.A03;
        if (enumC46669MKv != null && enumC46669MKv.ordinal() == 0) {
            C2GG c2ggA05 = C2GF.A05(c41681s6);
            c2ggA05.A2S(C01892.fb_ic_caution_triangle_filled_24);
            c2ggA05.A0F();
            c2ggA05.A2Q(R.attr._name_removed__res_0x7f0404c9);
            c2gfA0E = AbstractC22352AkD.A0E(c2ggA05);
        }
        c26uA01.A2P(c2gfA0E);
        String str = paymentsError.A06;
        C38394IJr c38394IJrA05 = IVH.A05(c41681s6);
        c38394IJrA05.A2P(fbUserSession);
        c38394IJrA05.A2Q(str);
        c38394IJrA05.A2O(130);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
        c38394IJrA05.A1N(C01882._name_removed__res_0x7f19000e);
        c26uA01.A2P(C38394IJr.A06(c38394IJrA05));
        String str2 = paymentsError.A05;
        C38394IJr c38394IJrA052 = IVH.A05(c41681s6);
        c38394IJrA052.A2P(fbUserSession);
        c38394IJrA052.A2Q(str2);
        c38394IJrA052.A2O(136);
        c38394IJrA052.A1r(anonymousClass277);
        c38394IJrA052.A1r(AnonymousClass277.BOTTOM);
        c26uA01.A2P(C38394IJr.A06(c38394IJrA052));
        c26uA01.A1r(AnonymousClass277.HORIZONTAL);
        c26uA01.A1r(anonymousClass277);
        AbstractC36440HSv.A14(c26uA01, c41681s6);
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01};
    }
}
