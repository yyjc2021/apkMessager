package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.Bur */
/* loaded from: classes6.dex */
public final class C25329Bur extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public View.OnClickListener A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public View.OnClickListener A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C27050Co1 A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A07;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A08;

    public C25329Bur() {
        super("QuicksilverStartScreenBottomPanel");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        InterfaceC50540OXo interfaceC50540OXo;
        switch (c89744Gn.A01) {
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case -952092468:
                boolean z = ((C40709JPc) obj).A01;
                C27050Co1 c27050Co1 = (C27050Co1) c89744Gn.A03[0];
                if (c27050Co1 != null && (interfaceC50540OXo = c27050Co1.A00.A01) != null) {
                    interfaceC50540OXo.C7H(z);
                    return null;
                }
                return null;
            case 832575947:
            case 1074823619:
                View view = ((C4b5) obj).A00;
                View.OnClickListener onClickListener = (View.OnClickListener) c89744Gn.A03[0];
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    return null;
                }
                return null;
            default:
                return null;
        }
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C2HE c2heA00;
        AnonymousClass273 anonymousClass273A01;
        AnonymousClass273 anonymousClass273A012;
        FbUserSession fbUserSession = this.A02;
        String str = this.A07;
        String str2 = this.A05;
        boolean z = this.A08;
        String str3 = this.A04;
        String str4 = this.A06;
        View.OnClickListener onClickListener = this.A01;
        C27050Co1 c27050Co1 = this.A03;
        View.OnClickListener onClickListener2 = this.A00;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, fbUserSession);
        C27801Bb c27801Bb = new C27801Bb(C41681s6.A00(c41681s6), 115095);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A2S(EnumC49622Gn.FLEX_END);
        C28u c28u = C28u.CENTER;
        c26uA01.A2R(c28u);
        C26T c26t = null;
        if (str == null) {
            c2heA00 = null;
        } else {
            c2heA00 = C27747D2i.A00(c27801Bb, c41681s6);
            AbstractC165627oS.A1O(c2heA00, str);
            c2heA00.A21(AnonymousClass277.HORIZONTAL, C01882._name_removed__res_0x7f190014);
            c2heA00.A11(10.0f);
            c27801Bb.get();
            c2heA00.A15(-1);
        }
        c26uA01.A2O(c2heA00);
        if (str2 == null || str2.length() == 0) {
            anonymousClass273A01 = null;
        } else {
            C27747D2i c27747D2i = (C27747D2i) c27801Bb.get();
            C89744Gn c89744GnA0G = c41681s6.A0G(C25329Bur.class, "QuicksilverStartScreenBottomPanel", new Object[]{onClickListener2}, 832575947);
            anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A01.A15(-1);
            anonymousClass273A01.A2S(EnumC49622Gn.SPACE_BETWEEN);
            anonymousClass273A01.A2R(c28u);
            anonymousClass273A01.A21(AnonymousClass277.HORIZONTAL, C01882._name_removed__res_0x7f190014);
            anonymousClass273A01.A0x(10.0f);
            anonymousClass273A01.A0T();
            C2HE c2heA05 = C2H9.A05(c41681s6, 0);
            MigColorScheme migColorScheme = c27747D2i.A00;
            c2heA05.A2p(migColorScheme);
            AbstractC22358AkJ.A1P(c2heA05, str2);
            c2heA05.A1a(null);
            anonymousClass273A01.A2O(c2heA05);
            anonymousClass273A01.A2P(new C79043ls(EnumC34141dR.A22, C2JK.SIZE_36, c89744GnA0G, null, null, null, null, EnumC45781zm.A0J, EnumC79033lr.A02, null, migColorScheme, str2, zA0Q));
        }
        c26uA01.A2O(anonymousClass273A01);
        if (str3 == null || str3.length() == 0) {
            anonymousClass273A012 = null;
        } else {
            anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
            c27801Bb.get();
            anonymousClass273A012.A15(-1);
            anonymousClass273A012.A2R(c28u);
            AnonymousClass277 anonymousClass277 = AnonymousClass277.HORIZONTAL;
            anonymousClass273A012.A21(anonymousClass277, C01882._name_removed__res_0x7f190014);
            anonymousClass273A012.A0x(10.0f);
            anonymousClass273A012.A0T();
            C2HE c2heA002 = C27747D2i.A00(c27801Bb, c41681s6);
            AbstractC165627oS.A1O(c2heA002, str3);
            anonymousClass273A012.A2O(c2heA002);
            AnonymousClass273 anonymousClass273A013 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A013.A21(anonymousClass277, C01882._name_removed__res_0x7f190014);
            c27801Bb.get();
            C89744Gn c89744GnA0G2 = c41681s6.A0G(C25329Bur.class, "QuicksilverStartScreenBottomPanel", new Object[]{c27050Co1}, -952092468);
            C23982BWe c23982BWeA05 = C25381Bvh.A05(c41681s6);
            C25381Bvh c25381Bvh = c23982BWeA05.A01;
            c25381Bvh.A00 = -16089857;
            c25381Bvh.A02 = z;
            c25381Bvh.A01 = c89744GnA0G2;
            c23982BWeA05.A0D();
            anonymousClass273A013.A2P(c23982BWeA05.A01);
            anonymousClass273A012.A2O(anonymousClass273A013);
        }
        c26uA01.A2O(anonymousClass273A012);
        if (str4 != null && onClickListener != null) {
            C27747D2i c27747D2i2 = (C27747D2i) c27801Bb.get();
            C89744Gn c89744GnA0G3 = c41681s6.A0G(C25329Bur.class, "QuicksilverStartScreenBottomPanel", new Object[]{onClickListener}, 1074823619);
            C26u c26uA012 = C26D.A01(c41681s6, null, 0);
            c26uA012.A15(-1);
            c26uA012.A0q(100.0f);
            MigColorScheme migColorScheme2 = c27747D2i2.A00;
            C29Y c29y = C29X.A02;
            c26uA012.A2P(new C25080Bq9(c89744GnA0G3, C61672qw.A00(null, C0RG.A00, 100.0f, 0), EnumC112645Ps.A03, EnumC94054aj.A02, migColorScheme2, str4, "", zA0Q));
            AbstractC93744aC.A1D(c26uA012, EnumC45451zD.A06);
            AbstractC165617oR.A1B(c26uA012, EnumC45451zD.A04);
            c26t = c26uA012.A00;
        }
        return AbstractC165607oQ.A0X(c26uA01, c26t);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A04, this.A03, this.A00, this.A05, this.A02, Boolean.valueOf(this.A08), this.A01, this.A06, this.A07};
    }
}
