package p000X;

import android.content.Context;
import android.text.Layout;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

@Deprecated
/* renamed from: X.Au8 */
/* loaded from: classes6.dex */
public final class C22936Au8 extends AbstractC63432tz {
    public static final C29V A09 = C29V.A0B;
    public static final EnumC94054aj A0A = EnumC94054aj.A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C29V A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public S2B A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC94054aj A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public CharSequence A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public CharSequence A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public CharSequence A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A07;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A08;

    public C22936Au8() {
        super("MigBottomButton");
        this.A00 = A09;
        this.A08 = true;
        this.A02 = A0A;
    }

    public static C22935Au7 A05(C41681s6 c41681s6) {
        return new C22935Au7(c41681s6, new C22936Au8());
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1351902487) {
            C4AQ c4aq = c89744Gn.A00.A01;
            View view = ((C4b5) obj).A00;
            S2B s2b = ((C22936Au8) c4aq).A01;
            C24750yX.A0G(view, 2);
            if (s2b != null) {
                s2b.onClick(view);
                return null;
            }
        } else if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x005c  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        C2H9 c2h9A2N;
        boolean z;
        CharSequence charSequence = this.A07;
        MigColorScheme migColorScheme = this.A03;
        CharSequence charSequence2 = this.A06;
        CharSequence charSequence3 = this.A04;
        C29V c29v = this.A00;
        boolean z2 = this.A08;
        CharSequence charSequence4 = this.A05;
        EnumC94054aj enumC94054aj = this.A02;
        C24750yX.A0G(c41681s6, 0);
        C18P.A1I(charSequence, migColorScheme);
        AbstractC165617oR.A1U(c29v, 5, enumC94054aj);
        Context context = c41681s6.A0C;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(context);
        if (charSequence3 == null || charSequence3.length() == 0) {
            c2h9A2N = null;
        } else {
            C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s6, false);
            c2heA0o.A2W();
            c2heA0o.A2n(c29v);
            c2heA0o.A2Q();
            c2heA0o.A2p(migColorScheme);
            c2heA0o.A2q(charSequence3);
            c2h9A2N = c2heA0o.A2N();
        }
        C26u c26uA0Q = AbstractC22353AkE.A0Q(c41681s6, 0);
        c26uA0Q.A0T();
        c26uA0Q.A2P(c2h9A2N);
        boolean zA1S = AnonymousClass001.A1S(c2h9A2N);
        int iA00 = C0CS.A00(context, 12.0f);
        if (z2) {
            z = enumC94054aj != EnumC94054aj.A03;
        }
        C94074al c94074alA05 = C94064ak.A05(c41681s6);
        c94074alA05.A2Y(fbUserSessionA0G);
        if (charSequence4 == null || charSequence4.length() == 0) {
            charSequence4 = charSequence;
        }
        c94074alA05.A2L(charSequence4);
        C94064ak c94064ak = c94074alA05.A01;
        c94064ak.A00 = iA00;
        c94074alA05.A0T();
        c94074alA05.A2R(40.0f);
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        AbstractC22355AkG.A1R(c94074alA05, enumC45451zD);
        c94074alA05.A2b(charSequence);
        c94064ak.A0D = Layout.Alignment.ALIGN_CENTER;
        AbstractC22356AkH.A1G(c94074alA05, C2IH.A06);
        c94064ak.A0M = charSequence2;
        c94064ak.A0I = C2IH.A04;
        c94064ak.A0K = C2I4.A04;
        c94064ak.A0H = enumC94054aj;
        c94074alA05.A2d(false);
        c94074alA05.A2M(z);
        AbstractC165607oQ.A1N(c94074alA05, c41681s6, C22936Au8.class, "MigBottomButton");
        float f = iA00;
        c94074alA05.A2X(z ? AbstractC50172Iv.A01(EnumC44601xd.A06, migColorScheme, f) : AbstractC50172Iv.A05(f, migColorScheme.Ak6()));
        c94074alA05.A2W(z ? migColorScheme.BOd() : migColorScheme.Ak8());
        c94074alA05.A0s(zA1S ? 6 : 0);
        c26uA0Q.A2P(c94074alA05.A2N());
        AbstractC93744aC.A1D(c26uA0Q, enumC45451zD);
        AbstractC165617oR.A1C(c26uA0Q, EnumC45451zD.A05);
        return c26uA0Q.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A04, this.A00, this.A01, this.A03, this.A05, Boolean.valueOf(this.A08), this.A02, this.A06, this.A07};
    }
}
