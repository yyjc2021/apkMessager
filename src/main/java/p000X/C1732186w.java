package p000X;

import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.86w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1732186w extends AbstractC63432tz {
    public static final EnumC188648up A09 = EnumC188648up.A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC142696ls A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC188648up A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CharSequence A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A06;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A07;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A08;

    public C1732186w() {
        super("MigXmaProfileHeader");
        this.A03 = A09;
    }

    public static C1732286x A05(C41681s6 c41681s6) {
        return new C1732286x(c41681s6, new C1732186w());
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C2H9 c2h9A2N;
        FbUserSession fbUserSession = this.A01;
        MigColorScheme migColorScheme = this.A02;
        String str = this.A05;
        CharSequence charSequence = this.A04;
        EnumC142696ls enumC142696ls = this.A00;
        String str2 = this.A06;
        EnumC188648up enumC188648up = this.A03;
        boolean z = this.A08;
        boolean z2 = this.A07;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(migColorScheme, 2);
        C24750yX.A0G(charSequence, 4);
        C24750yX.A0G(enumC188648up, 7);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        if (str != null && str.length() != 0) {
            C57392hg c57392hgA05 = C56852gf.A05(c41681s6);
            c57392hgA05.A2Q(z ? AbstractC53282Ze.A02 : AbstractC53282Ze.A04);
            c57392hgA05.A2R(migColorScheme);
            c57392hgA05.A1s(AnonymousClass277.END, z ? 6.0f : 8.0f);
            c57392hgA05.A1o(C28u.CENTER);
            c57392hgA05.A2P(C0C4.A04(str));
            c57392hgA05.A01.A01 = CallerContext.A0B("MigXmaProfileHeaderSpec");
            anonymousClass273A01.A2O(c57392hgA05);
        }
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        c2heA05.A2v(false);
        c2heA05.A2p(migColorScheme);
        c2heA05.A2o(C29T.A05);
        C29V c29v = C29V.A09;
        c2heA05.A2n(c29v);
        c2heA05.A2i(TextUtils.TruncateAt.END);
        c2heA05.A2g(1);
        c2heA05.A2q(charSequence);
        if (z2) {
            c2heA05.A0p(90.0f);
        }
        if (z) {
            int iCsG = migColorScheme.CsG(EnumC84673wg.A03);
            C2H9 c2h9 = c2heA05.A01;
            c2h9.A0B = iCsG;
            c2heA05.A2f(4.0f);
            C41731sB c41731sB = ((AbstractC88894Cm) c2heA05).A02;
            c2h9.A03 = c41731sB.A01(0.0f);
            c2h9.A04 = c41731sB.A01(0.5f);
        }
        if (str2 == null || str2.length() == 0) {
            c2heA05.A1o(C28u.CENTER);
        }
        if (enumC142696ls == EnumC142696ls.DEFAULT) {
            c2heA05.A2g(1);
            anonymousClass273A01.A2P(c2heA05.A2N());
            C45761zk c45761zk = (C45761zk) C272118f.A01(16710);
            int iCsG2 = migColorScheme.CsG(z ? EnumC45781zm.A0J : EnumC45781zm.A02);
            C2GG c2ggA05 = C2GF.A05(c41681s6);
            c2ggA05.A2P(iCsG2);
            c2ggA05.A2T(c45761zk.A0A(EnumC34131dQ.A0x, iCsG2));
            AbstractC165617oR.A1I(c2ggA05, EnumC45451zD.A07);
            c2ggA05.A0p(16.0f);
            c2ggA05.A0a(16.0f);
            c2ggA05.A0h(16.0f);
            c2ggA05.A0g(16.0f);
            c2ggA05.A0G();
            anonymousClass273A01.A2P(AbstractC165617oR.A0C(c2ggA05));
        } else {
            C26u c26uA01 = C26D.A01(c41681s6, null, 0);
            c26uA01.A2P(c2heA05.A2N());
            C29V c29v2 = C29V.A0B;
            int i = Integer.MAX_VALUE;
            if (enumC188648up == EnumC188648up.A03) {
                c29v2 = c29v;
                i = 7;
            }
            if (str2 == null || str2.length() == 0) {
                c2h9A2N = null;
            } else {
                C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s6, migColorScheme, 0);
                c2heA0n.A2g(i);
                c2heA0n.A2W();
                c2heA0n.A2n(c29v2);
                c2heA0n.A2q(str2);
                c2h9A2N = c2heA0n.A2N();
            }
            c26uA01.A2P(c2h9A2N);
            c26uA01.A2S(EnumC49622Gn.CENTER);
            anonymousClass273A01.A2O(c26uA01);
        }
        String str3 = z ? "show_profile_header_as_media_overlay" : "show_profile_header";
        AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A012.A0Y(1.0f);
        anonymousClass273A012.A27(str3);
        anonymousClass273A012.A2P(anonymousClass273A01.A00);
        return anonymousClass273A012.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A01, this.A04, this.A05, Boolean.valueOf(this.A07), Boolean.valueOf(this.A08), this.A06, this.A03, this.A00};
    }
}
