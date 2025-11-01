package p000X;

import android.content.Context;
import android.graphics.ColorFilter;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;

/* renamed from: X.Bvl, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25385Bvl extends AbstractC63432tz {
    public static final CallerContext A03 = CallerContext.A0B("LandingPageHeaderComponentSpec");

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C28065DKk A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    public C25385Bvl() {
        super("LandingPageHeaderComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C49312Fh c49312FhA05;
        AnonymousClass271 anonymousClass271;
        AnonymousClass271 anonymousClass2712;
        AnonymousClass271 anonymousClass2713;
        AnonymousClass271 anonymousClass2714;
        AnonymousClass271 anonymousClass271A0S;
        FbUserSession fbUserSession = this.A00;
        C28065DKk c28065DKk = this.A01;
        MigColorScheme migColorScheme = this.A02;
        C24750yX.A0G(c41681s6, 0);
        C18Q.A0W(fbUserSession, c28065DKk, migColorScheme);
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        AbstractC272018e.A05(82451);
        AbstractC272018e.A05(67698);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A0T();
        AbstractC22355AkG.A1F(anonymousClass273A01, EnumC45451zD.A06);
        C53612aB c53612aB = C53612aB.A0C;
        C53622aC c53622aC = new C53622aC();
        c53622aC.A01(C79793nF.A03);
        EnumC51172Oe enumC51172Oe = EnumC51172Oe.A0T;
        if (c28065DKk.A09) {
            enumC51172Oe = EnumC51172Oe.A01;
            C8VF.A00(fbUserSession, C0RG.A0N, c28065DKk.A02);
        }
        AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A012.A0Z(0.0f);
        anonymousClass273A012.A0t(16.0f);
        anonymousClass273A012.A2V();
        C28u c28u = C28u.FLEX_START;
        anonymousClass273A012.A2Q(c28u);
        C53482Zy c53482ZyA05 = C53462Zw.A05(c41681s6, 0);
        c53482ZyA05.A1o(c28u);
        try {
            Uri uriA04 = C0C4.A04(c28065DKk.A04);
            if (uriA04 != null) {
                c53482ZyA05.A2P(new C53512a1(uriA04, null, null, EnumC53502a0.USER_URI, null, enumC51172Oe, null, 0));
                C53462Zw c53462Zw = c53482ZyA05.A01;
                c53462Zw.A0F = true;
                c53462Zw.A0C = c53622aC;
                c53462Zw.A02 = migColorScheme.BHB();
                Context context = c41681s6.A0C;
                c53462Zw.A05 = C0CS.A00(AbstractC22353AkE.A08(context), 80.0f);
                anonymousClass273A012.A2O(c53482ZyA05);
                AbstractC22352AkD.A1K(anonymousClass273A012, anonymousClass273A01);
                AnonymousClass273 anonymousClass273A013 = AbstractC474926y.A01(c41681s6, null);
                anonymousClass273A013.A0Y(1.0f);
                C26u c26uA01 = C26D.A01(c41681s6, null, 0);
                AnonymousClass273 anonymousClass273A014 = AbstractC474926y.A01(c41681s6, null);
                EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_START;
                anonymousClass273A014.A2S(enumC49622Gn);
                C28u c28u2 = C28u.CENTER;
                anonymousClass273A014.A2Q(c28u2);
                C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s6, false);
                c2heA0o.A2q(c28065DKk.A01);
                c2heA0o.A2a();
                c2heA0o.A2U();
                c2heA0o.A2p(migColorScheme);
                anonymousClass273A014.A2O(c2heA0o);
                if (c28065DKk.A0A) {
                    c49312FhA05 = C49302Fg.A05(c41681s6, 0);
                    AbstractC22353AkE.A1D(EnumC34131dQ.A0x, c45761zkA0O, c49312FhA05, migColorScheme.BMz());
                    c49312FhA05.A0a(28.0f);
                    c49312FhA05.A0p(28.0f);
                    c49312FhA05.A0w(2.0f);
                    c49312FhA05.A0s(2.0f);
                    c49312FhA05.A0Z(0.0f);
                } else {
                    c49312FhA05 = null;
                }
                anonymousClass273A014.A2O(c49312FhA05);
                AbstractC165607oQ.A1K(c26uA01, anonymousClass273A014);
                if (c28065DKk.A08) {
                    AnonymousClass273 anonymousClass273A015 = AbstractC474926y.A01(c41681s6, null);
                    anonymousClass273A015.A0Y(1.0f);
                    anonymousClass273A015.A2S(enumC49622Gn);
                    anonymousClass273A015.A2Q(c28u2);
                    C2HE c2heA0o2 = AbstractC165607oQ.A0o(c41681s6, false);
                    c2heA0o2.A2q(context.getString(2132018298));
                    c2heA0o2.A2b();
                    c2heA0o2.A2U();
                    c2heA0o2.A2p(migColorScheme);
                    anonymousClass273A015.A2O(c2heA0o2);
                    anonymousClass271 = anonymousClass273A015.A00;
                } else {
                    String str = c28065DKk.A06;
                    if (str == null || str.length() == 0) {
                        anonymousClass271 = null;
                    } else {
                        AnonymousClass273 anonymousClass273A016 = AbstractC474926y.A01(c41681s6, null);
                        anonymousClass273A016.A0Y(1.0f);
                        anonymousClass273A016.A0s(4.0f);
                        anonymousClass273A016.A2S(enumC49622Gn);
                        anonymousClass273A016.A2Q(c28u2);
                        String str2 = c28065DKk.A05;
                        if (str2 == null || str2.length() == 0) {
                            anonymousClass2712 = null;
                        } else {
                            C45811zp c45811zp = C45801zo.A03;
                            ColorFilter colorFilterA00 = C45811zp.A00(migColorScheme.AbH());
                            C53G c53gA0Q = AbstractC165627oS.A0Q();
                            c53gA0Q.A05 = colorFilterA00;
                            C53F c53fA0G = AbstractC22352AkD.A0G(c53gA0Q);
                            C53E c53eA06 = C53C.A06(c41681s6);
                            Uri uriA042 = null;
                            try {
                                uriA042 = C0C4.A04(str2);
                            } catch (SecurityException | UnsupportedOperationException unused) {
                            }
                            c53eA06.A2P(uriA042);
                            c53eA06.A2T(A03);
                            c53eA06.A2R(c53fA0G);
                            c53eA06.A0p(16.0f);
                            c53eA06.A0a(16.0f);
                            AnonymousClass273 anonymousClass273A017 = AbstractC474926y.A01(c41681s6, null);
                            anonymousClass273A017.A0Y(0.0f);
                            anonymousClass273A017.A0t(4.0f);
                            anonymousClass273A017.A2V();
                            anonymousClass273A017.A2Q(c28u2);
                            anonymousClass273A017.A2O(c53eA06);
                            anonymousClass2712 = anonymousClass273A017.A00;
                        }
                        anonymousClass273A016.A2P(anonymousClass2712);
                        AnonymousClass273 anonymousClass273A018 = AbstractC474926y.A01(c41681s6, null);
                        anonymousClass273A018.A0Y(1.0f);
                        anonymousClass273A018.A2S(enumC49622Gn);
                        anonymousClass273A018.A2Q(c28u2);
                        C2HE c2heA0o3 = AbstractC165607oQ.A0o(c41681s6, false);
                        String str3 = c28065DKk.A06;
                        if (str3 == null) {
                            str3 = "";
                        }
                        c2heA0o3.A2q(str3);
                        c2heA0o3.A2b();
                        c2heA0o3.A2U();
                        c2heA0o3.A2p(migColorScheme);
                        anonymousClass273A018.A2O(c2heA0o3);
                        AbstractC22352AkD.A1K(anonymousClass273A018, anonymousClass273A016);
                        anonymousClass271 = anonymousClass273A016.A00;
                    }
                }
                c26uA01.A2P(anonymousClass271);
                String str4 = c28065DKk.A00;
                if (str4 == null || str4.length() == 0) {
                    anonymousClass2713 = null;
                } else {
                    AnonymousClass273 anonymousClass273A019 = AbstractC474926y.A01(c41681s6, null);
                    anonymousClass273A019.A2S(enumC49622Gn);
                    anonymousClass273A019.A2Q(c28u2);
                    anonymousClass273A019.A0s(4.0f);
                    C2HE c2heA0i = AbstractC22359AkK.A0i(c41681s6, str4, false);
                    c2heA0i.A2b();
                    c2heA0i.A2U();
                    c2heA0i.A2p(migColorScheme);
                    anonymousClass273A019.A2O(c2heA0i);
                    anonymousClass2713 = anonymousClass273A019.A00;
                }
                c26uA01.A2P(anonymousClass2713);
                String str5 = c28065DKk.A03;
                if (str5 == null || str5.length() == 0) {
                    anonymousClass2714 = null;
                } else {
                    AnonymousClass273 anonymousClass273A0110 = AbstractC474926y.A01(c41681s6, null);
                    anonymousClass273A0110.A2S(enumC49622Gn);
                    anonymousClass273A0110.A2Q(c28u2);
                    anonymousClass273A0110.A0s(8.0f);
                    C2HE c2heA0i2 = AbstractC22359AkK.A0i(c41681s6, str5, false);
                    c2heA0i2.A2b();
                    c2heA0i2.A2V();
                    c2heA0i2.A2p(migColorScheme);
                    c2heA0i2.A2g(2);
                    anonymousClass273A0110.A2O(c2heA0i2);
                    anonymousClass2714 = anonymousClass273A0110.A00;
                }
                c26uA01.A2P(anonymousClass2714);
                List list = c28065DKk.A07;
                if (list == null || !AbstractC165607oQ.A1b(list)) {
                    anonymousClass271A0S = null;
                } else {
                    AnonymousClass273 anonymousClass273A0111 = AbstractC474926y.A01(c41681s6, null);
                    C114035Wo c114035WoA06 = C114025Wn.A06(c41681s6);
                    c114035WoA06.A2Q(fbUserSession);
                    c114035WoA06.A2T(context.getString(2132021241, AnonymousClass001.A1Z(list.size())));
                    c114035WoA06.A2L("");
                    AbstractC93744aC.A1E(c114035WoA06, EnumC45451zD.A04);
                    c114035WoA06.A2R(migColorScheme);
                    c114035WoA06.A01.A01 = DFG.A00(list, 41);
                    anonymousClass271A0S = AbstractC22352AkD.A0S(c114035WoA06.A2N(), anonymousClass273A0111);
                }
                c26uA01.A2P(anonymousClass271A0S);
                anonymousClass273A013.A2O(c26uA01);
                AbstractC22352AkD.A1K(anonymousClass273A013, anonymousClass273A01);
                C1287564u c1287564u = new C1287564u(c41681s6);
                AnonymousClass277 anonymousClass277 = AnonymousClass277.BOTTOM;
                c1287564u.A07(anonymousClass277, 1.0f);
                c1287564u.A08(anonymousClass277, migColorScheme.Aw9());
                anonymousClass273A01.A1U(c1287564u.A01());
                return anonymousClass273A01.A00;
            }
        } catch (SecurityException | UnsupportedOperationException unused2) {
        }
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A00, this.A01};
    }
}
