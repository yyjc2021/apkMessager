package p000X;

import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.8xU */
/* loaded from: classes5.dex */
public final class C190158xU extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Uri A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public View.OnClickListener A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumC34141dR A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A06;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A07;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A08;

    public C190158xU() {
        super("ContextBannerButton");
        this.A07 = true;
        this.A08 = false;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == -40421984) {
            C4AQ c4aq = c89744Gn.A00.A01;
            View view = ((C4b5) obj).A00;
            View.OnClickListener onClickListener = ((C190158xU) c4aq).A03;
            C24750yX.A0G(onClickListener, 1);
            onClickListener.onClick(view);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C1GB c79043ls;
        FbUserSession fbUserSession = this.A04;
        EnumC34141dR enumC34141dR = this.A05;
        MigColorScheme migColorScheme = this.A06;
        int i = this.A01;
        int i2 = this.A00;
        boolean z = this.A08;
        Uri uri = this.A02;
        boolean z2 = this.A07;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, fbUserSession);
        C18O.A1L(enumC34141dR, 2, migColorScheme);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        AbstractC165617oR.A1H(c26uA01, EnumC45451zD.A05);
        c26uA01.A0h(51.0f);
        c26uA01.A1a(c41681s6.A0E(C190158xU.class, "ContextBannerButton", -40421984));
        c26uA01.A1B(2);
        if (uri != null) {
            C53E c53eA06 = C53C.A06(c41681s6);
            float fA00 = C5CC.A00(C0RG.A0C);
            c53eA06.A0p(fA00);
            c53eA06.A0a(fA00);
            c53eA06.A2L(c41681s6.A0P(i2));
            c53eA06.A0w(6.0f);
            c53eA06.A2P(uri);
            C53G c53gA0P = AbstractC165627oS.A0P();
            ((HTF) c53gA0P).A05 = C53V.A05;
            AbstractC165617oR.A18(c53eA06, c53gA0P);
            c53eA06.A0D();
            c79043ls = c53eA06.A00;
        } else if (z) {
            C22736Aqj c22736AqjA06 = C22735Aqi.A06(c41681s6);
            c22736AqjA06.A2R(fbUserSession);
            C2JK c2jk = C2JK.SIZE_36;
            String strA0P = c41681s6.A0P(i2);
            C89744Gn c89744GnA0E = c41681s6.A0E(C190158xU.class, "ContextBannerButton", -40421984);
            C29Y c29y = C29X.A02;
            c22736AqjA06.A2S(new C79043ls(enumC34141dR, c2jk, c89744GnA0E, null, C61692qy.A01(null, C0RG.A00, C28u.CENTER, zA0Q ? 1 : 0), null, null, EnumC45781zm.A0J, EnumC79033lr.A02, null, migColorScheme, strA0P, z2));
            c22736AqjA06.A2U(migColorScheme);
            c22736AqjA06.A2T(new C42271tO(zA0Q ? 1 : 0, "RED_DOT_SMALL"));
            c22736AqjA06.A2Q(C5CC.A00(C0RG.A0C));
            c22736AqjA06.A2P(1.0f);
            c22736AqjA06.A0w(6.0f);
            c22736AqjA06.A01.A00 = migColorScheme.AeB();
            c79043ls = c22736AqjA06.A2N();
        } else {
            C2JK c2jk2 = C2JK.SIZE_36;
            String strA0P2 = c41681s6.A0P(i2);
            C89744Gn c89744GnA0E2 = c41681s6.A0E(C190158xU.class, "ContextBannerButton", -40421984);
            C29Y c29y2 = C29X.A02;
            c79043ls = new C79043ls(enumC34141dR, c2jk2, c89744GnA0E2, null, C61692qy.A01(null, C0RG.A00, C28u.CENTER, zA0Q ? 1 : 0), null, null, EnumC45781zm.A0J, EnumC79033lr.A02, null, migColorScheme, strA0P2, z2);
        }
        c26uA01.A2P(c79043ls);
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        c2heA05.A0G();
        c2heA05.A2v(false);
        AbstractC93744aC.A1E(c2heA05, EnumC45451zD.A07);
        c2heA05.A2p(migColorScheme);
        AbstractC165607oQ.A1P(c41681s6, c2heA05, i);
        c2heA05.A2n(z2 ? C29V.A09 : C29V.A05);
        c2heA05.A2W();
        c2heA05.A2Q();
        c26uA01.A2O(c2heA05);
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Integer.valueOf(this.A00), this.A06, this.A04, this.A03, this.A02, Boolean.valueOf(this.A07), Integer.valueOf(this.A01), this.A05, null, null, Boolean.valueOf(this.A08)};
    }
}
