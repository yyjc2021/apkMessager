package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.threadview.message.growthupsell.GrowthGenericAdminMessageData;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$drawable.C01892;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Exs, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32032Exs extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public GrowthGenericAdminMessageData A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A03;
    public static final CallerContext A06 = CallerContext.A06(C34641Gcs.class);
    public static final int A04 = AbstractC22353AkE.A01() * 2;
    public static final int A05 = AbstractC22353AkE.A02();

    public C32032Exs() {
        super("GrowthUpsellGenericAdminMessageComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1351902487) {
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            C41681s6 c41681s6 = c1gf.A00;
            Object[] objArr = c89744Gn.A03;
            String str = (String) objArr[0];
            String str2 = (String) objArr[1];
            C32096Eyu c32096Eyu = (C32096Eyu) AbstractC165617oR.A0K(c41681s6);
            FbUserSession fbUserSession = ((C32032Exs) c4aq).A00;
            C0M4 c0m4 = c32096Eyu.A01;
            C0M4 c0m42 = c32096Eyu.A00;
            AbstractC93764aE.A0j(1, fbUserSession, c0m4, c0m42);
            if (str != null) {
                C34312GHq c34312GHq = (C34312GHq) AbstractC272018e.A05(82287);
                C273418w c273418wA0Z = ECF.A0Z();
                C34312GHq.A00(c34312GHq, "android_messenger_growth_generic_admin_upsell_clicked", str2);
                try {
                    Uri uriA04 = C0C4.A04(str);
                    if (uriA04 != null) {
                        String scheme = uriA04.getScheme();
                        if (!"http".equals(scheme) && !"https".equals(scheme)) {
                            C273418w.A0J(c273418wA0Z, new C28534DcO(c41681s6, 70), ((C45611zV) c0m42.get()).A0C(C41681s6.A00(c41681s6), uriA04, null, fbUserSession, C0RG.A1G));
                            return null;
                        }
                        GTB gtb = (GTB) ECG.A0s(c0m4);
                        Context contextA00 = C41681s6.A00(c41681s6);
                        if (gtb.A0F(contextA00, uriA04, fbUserSession)) {
                            gtb.A0B(contextA00, uriA04, fbUserSession);
                            return null;
                        }
                        AbstractC10200Or.A02(contextA00, AbstractC93734aB.A0D(uriA04));
                        return null;
                    }
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                throw AnonymousClass001.A0O();
            }
        } else {
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
                return null;
            }
            if (i == 1803022739) {
                C4AQ c4aq2 = c89744Gn.A00.A01;
                String str3 = (String) c89744Gn.A03[0];
                C24750yX.A0G(((C32032Exs) c4aq2).A00, 1);
                C34312GHq.A00((C34312GHq) AbstractC272018e.A05(82287), "android_messenger_growth_generic_admin_upsell_shown", str3);
                return null;
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C1GB c1gbA2N;
        AnonymousClass271 anonymousClass271;
        C53C c53c;
        C2H9 c2h9A2N;
        C2H9 c2h9A2N2;
        C53C c53c2;
        C22933Au5 c22933Au5A2N;
        FbUserSession fbUserSession = this.A00;
        String str = this.A03;
        GrowthGenericAdminMessageData growthGenericAdminMessageData = this.A01;
        MigColorScheme migColorScheme = this.A02;
        C24750yX.A0G(c41681s6, 0);
        AbstractC165637oT.A1P(fbUserSession, str, migColorScheme);
        C273418w c273418wA00 = C273518x.A00(67699);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C28u c28u = C28u.CENTER;
        c26uA01.A2R(c28u);
        EnumC45451zD enumC45451zD = EnumC45451zD.A05;
        AbstractC93744aC.A1D(c26uA01, enumC45451zD);
        if (growthGenericAdminMessageData != null) {
            String str2 = growthGenericAdminMessageData.A02;
            c26uA01.A1l(c41681s6.A0G(C32032Exs.class, "GrowthUpsellGenericAdminMessageComponent", new Object[]{str2}, 1803022739));
            C45801zo c45801zo = (C45801zo) C273418w.A0D(c273418wA00);
            if (growthGenericAdminMessageData.A09) {
                anonymousClass271 = null;
            } else {
                AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
                anonymousClass273A01.A2R(c28u);
                Drawable drawableA01 = c45801zo.A01(C01892.fb_ic_privacy_filled_24, migColorScheme.BCT());
                C53E c53eA06 = C53C.A06(c41681s6);
                C53G c53gA0E = AbstractC165607oQ.A0E();
                c53gA0E.A06(drawableA01);
                AbstractC165617oR.A18(c53eA06, c53gA0E);
                c53eA06.A2T(A06);
                float f = A05;
                c53eA06.A0p(f);
                c53eA06.A0a(f);
                AbstractC165617oR.A1J(c53eA06, EnumC45451zD.A07, AnonymousClass277.RIGHT);
                c53eA06.A0D();
                C53C c53c3 = c53eA06.A00;
                C24750yX.A0C(c53c3);
                anonymousClass273A01.A2P(c53c3);
                String strA0t = C18N.A0t(c41681s6.A0C, 2132027458);
                C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s6, false);
                c2heA0o.A2p(migColorScheme);
                AbstractC165627oS.A1O(c2heA0o, strA0t);
                c2heA0o.A2Q();
                AbstractC165617oR.A1F(c2heA0o, EnumC45451zD.A04);
                c2heA0o.A0u(0.0f);
                AbstractC22355AkG.A1O(anonymousClass273A01, c2heA0o);
                anonymousClass271 = anonymousClass273A01.A00;
            }
            c26uA01.A2P(anonymousClass271);
            c26uA01.A2P(new C22721AqR(null, migColorScheme, 0));
            String str3 = growthGenericAdminMessageData.A06;
            if (str3 == null || str3.length() == 0) {
                c53c = null;
            } else {
                C53E c53eA062 = C53C.A06(c41681s6);
                C53G c53gA0E2 = AbstractC165607oQ.A0E();
                c53gA0E2.A04(C01872._name_removed__res_0x7f18004c);
                AbstractC165617oR.A18(c53eA062, c53gA0E2);
                Uri uriA04 = null;
                try {
                    uriA04 = C0C4.A04(str3);
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                c53eA062.A2P(uriA04);
                c53eA062.A2T(A06);
                c53eA062.A0s(14.0f);
                c53eA062.A0p(24.0f);
                c53eA062.A0a(24.0f);
                c53eA062.A0D();
                c53c = c53eA062.A00;
            }
            c26uA01.A2P(c53c);
            String str4 = growthGenericAdminMessageData.A08;
            if (str4 == null || str4.length() == 0) {
                c2h9A2N = null;
            } else {
                C2HE c2heA0o2 = AbstractC165607oQ.A0o(c41681s6, false);
                c2heA0o2.A2p(migColorScheme);
                c2heA0o2.A2q(str4);
                c2heA0o2.A2o(C29T.A0E);
                c2heA0o2.A2U();
                c2heA0o2.A2Q();
                c2heA0o2.A0s(10.0f);
                c2h9A2N = c2heA0o2.A2N();
            }
            c26uA01.A2P(c2h9A2N);
            String str5 = growthGenericAdminMessageData.A05;
            if (str5 == null || str5.length() == 0) {
                c2h9A2N2 = null;
            } else {
                C2HE c2heA0o3 = AbstractC165607oQ.A0o(c41681s6, false);
                c2heA0o3.A2p(migColorScheme);
                AbstractC22358AkJ.A1P(c2heA0o3, str5);
                c2heA0o3.A2Q();
                AbstractC93744aC.A1E(c2heA0o3, EnumC45451zD.A07);
                c2h9A2N2 = c2heA0o3.A2N();
            }
            c26uA01.A2P(c2h9A2N2);
            String str6 = growthGenericAdminMessageData.A07;
            ImmutableList immutableList = growthGenericAdminMessageData.A01;
            if (str6 == null || str6.length() == 0) {
                c53c2 = null;
            } else {
                C53E c53eA063 = C53C.A06(c41681s6);
                C53G c53gA0E3 = AbstractC165607oQ.A0E();
                c53gA0E3.A04(C01872._name_removed__res_0x7f18004c);
                c53gA0E3.A01(InterfaceC84623wX.A01);
                AbstractC165617oR.A18(c53eA063, c53gA0E3);
                Uri uriA042 = null;
                try {
                    uriA042 = C0C4.A04(str6);
                } catch (SecurityException | UnsupportedOperationException unused2) {
                }
                c53eA063.A2P(uriA042);
                c53eA063.A2T(A06);
                c53eA063.A0c(180.0f);
                c53eA063.A0T();
                c53eA063.A0D();
                c53c2 = c53eA063.A00;
            }
            C26u c26uA012 = C26D.A01(c41681s6, null, 0);
            AbstractC93744aC.A1E(c26uA012, enumC45451zD);
            c26uA012.A2R(c28u);
            c26uA012.A0q(100.0f);
            c26uA012.A2P(c53c2);
            boolean zA1S = AnonymousClass001.A1S(c53c2);
            C1GB c56822gc = null;
            if (immutableList != null && !immutableList.isEmpty()) {
                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                C4GG c4ggA0e = C18N.A0e(immutableList);
                while (c4ggA0e.hasNext()) {
                    builderA0x.add((Object) C18N.A0a(AnonymousClass001.A0h(c4ggA0e)));
                }
                C56812gb c56812gb = new C56812gb(null, builderA0x.build());
                Float fValueOf = Float.valueOf(72.0f);
                Float fValueOf2 = Float.valueOf(16.0f);
                C29Y c29y = C29X.A02;
                c56822gc = new C56822gc(fbUserSession, C61692qy.A01(null, C0RG.A00, c28u, 1), migColorScheme, c56812gb, fValueOf, null, fValueOf2, null, 5, 0, true, false);
                if (zA1S) {
                    AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
                    anonymousClass273A012.A2P(c56822gc);
                    anonymousClass273A012.A0R();
                    anonymousClass273A012.A0b(100.0f);
                    c56822gc = anonymousClass273A012.A00;
                }
            }
            AbstractC22355AkG.A1C(c26uA012, c26uA01, c56822gc);
            String str7 = growthGenericAdminMessageData.A03;
            String str8 = growthGenericAdminMessageData.A04;
            if (str7 == null || str7.length() == 0 || str8 == null || str8.length() == 0) {
                c22933Au5A2N = null;
            } else {
                C22934Au6 c22934Au6A05 = C22933Au5.A05(c41681s6);
                c22934Au6A05.A2R(migColorScheme);
                c22934Au6A05.A2T(str7);
                AbstractC165617oR.A1F(c22934Au6A05, EnumC45451zD.A07);
                c22934Au6A05.A1a(c41681s6.A0F(C32032Exs.class, "GrowthUpsellGenericAdminMessageComponent", new Object[]{str8, str2}));
                c22933Au5A2N = c22934Au6A05.A2N();
            }
            c26uA01.A2P(c22933Au5A2N);
            C29Y c29y2 = C29X.A02;
            c1gbA2N = new C22721AqR(C61682qx.A00(null, C0RG.A0D, 0, C18O.A05(enumC45451zD)), migColorScheme, 0);
        } else {
            int i = A04;
            C2HE c2heA0o4 = AbstractC165607oQ.A0o(c41681s6, false);
            c2heA0o4.A2p(migColorScheme);
            AbstractC165627oS.A1O(c2heA0o4, str);
            c2heA0o4.A2Q();
            AbstractC165617oR.A1F(c2heA0o4, EnumC45451zD.A04);
            c2heA0o4.A0u(i);
            c1gbA2N = c2heA0o4.A2N();
        }
        return AbstractC165607oQ.A0X(c26uA01, c1gbA2N);
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C32096Eyu();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C32096Eyu c32096Eyu = (C32096Eyu) abstractC64162vT;
        C273418w c273418wA0T = AbstractC22354AkF.A0T();
        C273418w c273418wA00 = C273318u.A00(98361);
        c32096Eyu.A01 = c273418wA0T;
        c32096Eyu.A00 = c273418wA00;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, this.A01, this.A02, this.A00};
    }
}
