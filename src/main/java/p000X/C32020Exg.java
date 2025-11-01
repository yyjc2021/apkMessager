package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.marketplace.banner.messagingcommerce.ShippingCarrier;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.payments.p2m.logging.McomThreadIds;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Exg, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32020Exg extends AbstractC63432tz {
    public static final MigColorScheme A07 = LightColorScheme.A00();

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;
    public C89744Gn A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public McomThreadIds A03;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Boolean A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Integer A06;

    public C32020Exg() {
        super("MarkAsShippedShippingCarrierLabelComponent");
        this.A02 = A07;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        int i;
        int iIntValue;
        String strA0P;
        FbUserSession fbUserSession = this.A00;
        Integer num = this.A06;
        ImmutableList immutableList = this.A04;
        Boolean bool = this.A05;
        McomThreadIds mcomThreadIds = this.A03;
        MigColorScheme migColorScheme = this.A02;
        NLB nlb = (NLB) C272118f.A01(115349);
        C93784aG c93784aGA0l = AbstractC22358AkJ.A0l();
        DAl dAl = new DAl();
        dAl.A08(c41681s6.A0P(2132025142));
        if (bool.booleanValue()) {
            i = 2132025144;
        } else {
            if (num != null && (iIntValue = num.intValue()) >= 0 && iIntValue < immutableList.size() && immutableList.get(iIntValue) != 0 && ((ShippingCarrier) immutableList.get(iIntValue)).A00 != null) {
                strA0P = ((ShippingCarrier) immutableList.get(iIntValue)).A00;
                dAl.A05 = new C5BU(C29V.A0B, C29T.A09, migColorScheme, strA0P, C01882._name_removed__res_0x7f19002d);
                dAl.A07 = migColorScheme;
                InterfaceC163557ke interfaceC163557keA05 = dAl.A05();
                C57A c57a = new C57A(null, new C35595Guw(fbUserSession, c41681s6, c93784aGA0l, nlb, mcomThreadIds, immutableList, bool, num), null, null, null, "android.widget.Button", 0, false, false);
                C58H c58hA05 = C58G.A05(c41681s6);
                c58hA05.A2P(new AnonymousClass575(interfaceC163557keA05, c57a));
                AbstractC22353AkE.A1G(c58hA05, migColorScheme);
                return c58hA05.A2N();
            }
            i = 2132025143;
        }
        strA0P = c41681s6.A0P(i);
        dAl.A05 = new C5BU(C29V.A0B, C29T.A09, migColorScheme, strA0P, C01882._name_removed__res_0x7f19002d);
        dAl.A07 = migColorScheme;
        InterfaceC163557ke interfaceC163557keA052 = dAl.A05();
        C57A c57a2 = new C57A(null, new C35595Guw(fbUserSession, c41681s6, c93784aGA0l, nlb, mcomThreadIds, immutableList, bool, num), null, null, null, "android.widget.Button", 0, false, false);
        C58H c58hA052 = C58G.A05(c41681s6);
        c58hA052.A2P(new AnonymousClass575(interfaceC163557keA052, c57a2));
        AbstractC22353AkE.A1G(c58hA052, migColorScheme);
        return c58hA052.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A04, this.A02, this.A00, this.A05, this.A06, this.A03};
    }
}
