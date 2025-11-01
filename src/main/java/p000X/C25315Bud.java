package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.neue.nux.NeueNuxLearnMoreViewModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bud, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25315Bud extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public View.OnClickListener A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public NeueNuxLearnMoreViewModel A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    public C25315Bud() {
        super("NeueNuxLearnMoreComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1236685267) {
            C4AQ c4aq = c89744Gn.A00.A01;
            View view = ((C4b5) obj).A00;
            View.OnClickListener onClickListener = ((C25315Bud) c4aq).A00;
            if (onClickListener != null) {
                onClickListener.onClick(view);
                return null;
            }
        } else if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C2H9 c2h9A2N;
        MigColorScheme migColorScheme = this.A03;
        NeueNuxLearnMoreViewModel neueNuxLearnMoreViewModel = this.A02;
        C2H9 c2h9A2N2 = null;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A0W(1.0f);
        c26uA01.A0z(32.0f);
        AbstractC22353AkE.A1G(c26uA01, migColorScheme);
        String str = neueNuxLearnMoreViewModel.A03;
        C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s6, false);
        c2heA0o.A2p(migColorScheme);
        AbstractC22356AkH.A1P(c2heA0o, str);
        c2heA0o.A2D(true);
        c2heA0o.A2U();
        c2heA0o.A2Q();
        AbstractC165607oQ.A1L(c26uA01, c2heA0o);
        String str2 = neueNuxLearnMoreViewModel.A02;
        C2HE c2heA0o2 = AbstractC165607oQ.A0o(c41681s6, false);
        c2heA0o2.A2p(migColorScheme);
        c2heA0o2.A2q(str2);
        c2heA0o2.A0Y(1.0f);
        c2heA0o2.A2c();
        c2heA0o2.A2V();
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        AbstractC93744aC.A1E(c2heA0o2, enumC45451zD);
        c2heA0o2.A2Q();
        AbstractC165607oQ.A1L(c26uA01, c2heA0o2);
        boolean z = neueNuxLearnMoreViewModel.A04;
        if (z) {
            String str3 = neueNuxLearnMoreViewModel.A01;
            C2HE c2heA0o3 = AbstractC165607oQ.A0o(c41681s6, false);
            c2heA0o3.A2p(migColorScheme);
            AbstractC165627oS.A1O(c2heA0o3, str3);
            AbstractC93744aC.A1E(c2heA0o3, EnumC45451zD.A05);
            c2heA0o3.A2Q();
            c2h9A2N = c2heA0o3.A2N();
        } else {
            c2h9A2N = null;
        }
        c26uA01.A2P(c2h9A2N);
        if (z) {
            C2HE c2heA0o4 = AbstractC165607oQ.A0o(c41681s6, false);
            c2heA0o4.A2p(migColorScheme);
            c2heA0o4.A2h(2132029722);
            AbstractC93744aC.A1E(c2heA0o4, enumC45451zD);
            c2heA0o4.A2o(C29T.A0E);
            c2heA0o4.A2U();
            c2heA0o4.A1a(c41681s6.A0E(C25315Bud.class, "NeueNuxLearnMoreComponent", -1236685267));
            c2heA0o4.A2Q();
            AbstractC165607oQ.A1M(c2heA0o4);
            c2h9A2N2 = c2heA0o4.A2N();
        }
        return AbstractC165607oQ.A0X(c26uA01, c2h9A2N2);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, this.A01, this.A00, this.A02};
    }
}
