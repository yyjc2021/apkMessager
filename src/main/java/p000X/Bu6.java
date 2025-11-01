package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class Bu6 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C23614BFb A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C6C A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    public Bu6() {
        super("MSGRSupportInboxListItemComponent");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00b7  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        HT4 ht4A0O;
        MigColorScheme migColorScheme = this.A03;
        C23614BFb c23614BFb = this.A01;
        C6C c6c = this.A02;
        if (c23614BFb.A0t(228497566) != null) {
            ImmutableList.Builder builder = ImmutableList.builder();
            if (c23614BFb.getBooleanValue(-376233884)) {
                C24750yX.A0G(migColorScheme, 1);
                builder.add((Object) AbstractC157487a7.A01(migColorScheme, "", 1));
            }
            C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
            c1083656wA0c.A00 = Long.parseLong(c23614BFb.A0t(228497566));
            c1083656wA0c.A07(c23614BFb.A0t(971463112) != null ? c23614BFb.A0t(971463112) : "");
            c1083656wA0c.A06(builder.build());
            DRR.A00(c1083656wA0c, c6c, c23614BFb, 19);
            c1083656wA0c.A05(migColorScheme);
            C5DG c5dgA01 = AbstractC113435Tt.A01((c23614BFb.A0L(-1951390164, C23613BFa.class, 1149457149) == null || C18N.A0J(c23614BFb, C23613BFa.class, -1951390164, 1149457149).A0k() == null) ? "" : C18N.A0J(c23614BFb, C23613BFa.class, -1951390164, 1149457149).A0k(), 3);
            if (c5dgA01 != null) {
                c1083656wA0c.A03(c5dgA01);
            } else {
                c1083656wA0c.A08("");
            }
            HT4 ht4A0J = C18N.A0J(c23614BFb, BFZ.class, -1691139428, 1793092929);
            if (ht4A0J != null) {
                if (ht4A0J.A0W(BFY.class, 1776362574, 333429141, 1261363501) != null) {
                    int i = 745574271;
                    if (AbstractC22353AkE.A0O(ht4A0J, BFY.class, 1776362574, 333429141, 1261363501).A0t(745574271) != null) {
                        ht4A0O = AbstractC22353AkE.A0O(ht4A0J, BFY.class, 1776362574, 333429141, 1261363501);
                    } else if (ht4A0J.A0W(BFX.class, -494295410, 290442343, 98804572) != null) {
                        i = -737588055;
                        if (AbstractC22353AkE.A0O(ht4A0J, BFX.class, -494295410, 290442343, 98804572).A0t(-737588055) != null) {
                            ht4A0O = AbstractC22353AkE.A0O(ht4A0J, BFX.class, -494295410, 290442343, 98804572);
                        }
                    }
                    try {
                        Uri uriA04 = C0C4.A04(ht4A0O.A0t(i));
                        if (uriA04 != null) {
                            C53292Zf c53292Zf = AbstractC53282Ze.A06;
                            C0CO.A02(migColorScheme);
                            C0CO.A02(c53292Zf);
                            C109685Cl c109685Cl = new C109685Cl();
                            c109685Cl.A00 = uriA04;
                            c109685Cl.A02 = migColorScheme;
                            c109685Cl.A01 = c53292Zf;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c1083656wA0c.A03 = c109685Cl;
                        }
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                }
            }
            InterfaceC163557ke interfaceC163557keA00 = c1083656wA0c.A00();
            if (interfaceC163557keA00 != null) {
                return AbstractC22359AkK.A0R(c41681s6, interfaceC163557keA00);
            }
        }
        return AbstractC22352AkD.A0P();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A03, this.A00, this.A01};
    }
}
