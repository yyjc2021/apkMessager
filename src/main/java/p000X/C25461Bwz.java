package p000X;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.quicksilver.QuicksilverActivity;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bwz, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25461Bwz extends AbstractC63432tz {
    public static final CallerContext A05 = CallerContext.A0B("GamesDiscoveryAppGridItemComponentSpec");

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public BOJ A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A03;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A04;

    public C25461Bwz() {
        super("GamesDiscoveryAppGridItemComponent");
    }

    public static BXP A05(C41681s6 c41681s6) {
        C25461Bwz c25461Bwz = new C25461Bwz();
        BXP bxp = new BXP(c25461Bwz, c41681s6, 0, 0);
        bxp.A03 = new String[]{"app", "fbUserSession", "index", "isGroupThread", "threadId"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(5);
        bxp.A02 = bitSetA1D;
        bxp.A01 = c25461Bwz;
        bxp.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bxp;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        BCN bcnA0w;
        BCN bcnA0w2;
        BCN bcnA0w3;
        int i = c89744Gn.A01;
        if (i == -1755229903) {
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            C41681s6 c41681s6 = c1gf.A00;
            C25461Bwz c25461Bwz = (C25461Bwz) c4aq;
            FbUserSession fbUserSession = c25461Bwz.A01;
            BOJ boj = c25461Bwz.A02;
            int i2 = c25461Bwz.A00;
            String str = c25461Bwz.A03;
            boolean zA0V = C24750yX.A0V(c41681s6, fbUserSession);
            C24750yX.A0G(str, 4);
            if (boj != null) {
                BOI boiA0w = boj.A0w();
                if (boiA0w != null && (bcnA0w3 = boiA0w.A0w()) != null && bcnA0w3.getBooleanValue(270940796) == zA0V) {
                    return null;
                }
                AbstractC272018e.A05(82857);
                Integer num = C0RG.A00;
                C27776D3o.A00(num, num, Integer.valueOf(i2), boj.A0m());
                Context context = c41681s6.A0C;
                Intent intentA0E = C18N.A0E(context, QuicksilverActivity.class);
                intentA0E.putExtra(AbstractC44809L6o.A00(403), "MESSENGER_DISCOVERY");
                intentA0E.putExtra("app_id", boj.A0m());
                intentA0E.putExtra(AbstractC76793hO.A00(221), str);
                intentA0E.putExtra(AbstractC76793hO.A00(661), MJ1.THREAD);
                intentA0E.putExtra(Property.SYMBOL_Z_ORDER_SOURCE, "messenger~chat_thread~composer");
                BOI boiA0w2 = boj.A0w();
                Enum enumA0h = null;
                if (boiA0w2 != null && (bcnA0w = boiA0w2.A0w()) != null) {
                    EnumC46632MIo enumC46632MIo = EnumC46632MIo.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                    if (bcnA0w.A0h(enumC46632MIo, -1877500571) != null) {
                        BOI boiA0w3 = boj.A0w();
                        if (boiA0w3 != null && (bcnA0w2 = boiA0w3.A0w()) != null) {
                            enumA0h = bcnA0w2.A0h(enumC46632MIo, -1877500571);
                        }
                        intentA0E.putExtra("play_style", String.valueOf(enumA0h));
                    }
                }
                AbstractC22359AkK.A16(context, intentA0E);
                return null;
            }
        } else {
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
                return null;
            }
            if (i == 812306625) {
                C4AQ c4aq2 = c89744Gn.A00.A01;
                int iA01 = AnonymousClass001.A01(c89744Gn.A03[1]);
                C25461Bwz c25461Bwz2 = (C25461Bwz) c4aq2;
                FbUserSession fbUserSession2 = c25461Bwz2.A01;
                BOJ boj2 = c25461Bwz2.A02;
                C24750yX.A0G(fbUserSession2, 1);
                AbstractC272018e.A05(82857);
                C27776D3o.A00(C0RG.A00, C0RG.A01, Integer.valueOf(iA01), boj2 != null ? boj2.A0m() : null);
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        String strA0l;
        C53C c53cA0F;
        int iIntValue;
        StringBuilder sbA0k;
        String string;
        BCN bcnA0w;
        int intValue;
        Integer numValueOf;
        BCN bcnA0w2;
        String strA0t;
        HT4 ht4A0J;
        String strA0n;
        BCN bcnA0w3;
        FbUserSession fbUserSession = this.A01;
        BOJ boj = this.A02;
        int i = this.A00;
        boolean z = this.A04;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, fbUserSession);
        Boolean boolA0n = null;
        if (boj == null || boj.A0m() == null || (strA0l = boj.A0l()) == null || strA0l.length() == 0) {
            return null;
        }
        BOI boiA0w = boj.A0w();
        if (boiA0w != null && (bcnA0w3 = boiA0w.A0w()) != null) {
            boolA0n = AbstractC22355AkG.A0n(bcnA0w3, 270940796);
        }
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A1c(c41681s6.A0G(C25461Bwz.class, "GamesDiscoveryAppGridItemComponent", AnonymousClass001.A1a(boj.A0m(), i), 812306625));
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        AbstractC22354AkF.A1H(c26uA012, c41681s6, C25461Bwz.class, "GamesDiscoveryAppGridItemComponent", -1755229903);
        C28u c28u = C28u.CENTER;
        c26uA012.A2R(c28u);
        BOI boiA0w2 = boj.A0w();
        if (boiA0w2 == null || (strA0t = boiA0w2.A0t(-737588058)) == null) {
            c53cA0F = null;
        } else {
            Context contextA00 = C41681s6.A00(c41681s6);
            float fA00 = C0CS.A00(contextA00, 12.0f);
            C53G c53gA0P = AbstractC165627oS.A0P();
            AbstractC165607oQ.A1J(c53gA0P, fA00);
            if (C18N.A1X(C1CO.A08(), 36321868407720348L)) {
                c53gA0P.A07(new C64X(fA00, AbstractC93754aD.A0Y(contextA00).AbE()));
            }
            C53E c53eA06 = C53C.A06(c41681s6);
            AbstractC165617oR.A18(c53eA06, c53gA0P);
            c53eA06.A2L(contextA00.getResources().getString(2132021751));
            BOI boiA0w3 = boj.A0w();
            if (boiA0w3 != null && (ht4A0J = C18N.A0J(boiA0w3, BCO.class, 961256200, -1175225773)) != null && (strA0n = ht4A0J.A0n()) != null) {
                strA0t = strA0n;
            }
            Uri uriA04 = null;
            try {
                uriA04 = C0C4.A04(strA0t);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            c53eA06.A2P(uriA04);
            c53eA06.A2T(A05);
            c53eA06.A2O(0.66871166f);
            c53cA0F = AbstractC22352AkD.A0F(c53eA06);
        }
        c26uA012.A2P(c53cA0F);
        MigColorScheme migColorSchemeA0d = AbstractC22360AkL.A0d(c41681s6, 66203);
        BOI boiA0w4 = boj.A0w();
        AnonymousClass271 anonymousClass271 = null;
        Integer numValueOf2 = (boiA0w4 == null || (bcnA0w2 = boiA0w4.A0w()) == null) ? null : Integer.valueOf(bcnA0w2.getIntValue(-1140089659));
        if (z && numValueOf2 != null && (iIntValue = numValueOf2.intValue()) >= 2) {
            BOI boiA0w5 = boj.A0w();
            if (boiA0w5 == null || (bcnA0w = boiA0w5.A0w()) == null || (numValueOf = Integer.valueOf((intValue = bcnA0w.getIntValue(-462657065)))) == null || intValue < iIntValue || intValue >= 999) {
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append(numValueOf2);
                sbA0k.append('+');
            } else if (numValueOf == numValueOf2) {
                string = String.valueOf(numValueOf2);
                C62O c62oA0T = AbstractC22353AkE.A0T();
                c62oA0T.setShape(0);
                c62oA0T.setCornerRadius(c41681s6.A0E.A01(18.0f));
                c62oA0T.setColor(-16777216);
                Drawable drawableA09 = AbstractC93754aD.A0O().A09(EnumC34131dQ.A47);
                AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
                AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
                anonymousClass273A012.A0T();
                AnonymousClass273 anonymousClass273A013 = AbstractC474926y.A01(c41681s6, null);
                anonymousClass273A013.A1Q(c62oA0T);
                anonymousClass273A013.A1s(AnonymousClass277.ALL, 5.0f);
                AnonymousClass273 anonymousClass273A014 = AbstractC474926y.A01(c41681s6, null);
                anonymousClass273A014.A1Q(drawableA09);
                anonymousClass273A014.A0p(14.0f);
                anonymousClass273A014.A0a(14.0f);
                anonymousClass273A014.A1s(AnonymousClass277.LEFT, 5.0f);
                AnonymousClass277 anonymousClass277 = AnonymousClass277.RIGHT;
                anonymousClass273A014.A1s(anonymousClass277, 3.0f);
                anonymousClass273A014.A0v(3.0f);
                AbstractC22352AkD.A1K(anonymousClass273A014, anonymousClass273A013);
                AnonymousClass273 anonymousClass273A015 = AbstractC474926y.A01(c41681s6, null);
                C2HE c2heA0f = AbstractC22353AkE.A0f(c41681s6, string, 0);
                AbstractC22352AkD.A1O(c2heA0f);
                c2heA0f.A2T();
                c2heA0f.A2t(false);
                c2heA0f.A2p(migColorSchemeA0d);
                AbstractC22355AkG.A1O(anonymousClass273A015, c2heA0f);
                anonymousClass273A015.A1t(anonymousClass277, 5.0f);
                anonymousClass273A015.A13(-1.0f);
                AbstractC22352AkD.A1K(anonymousClass273A015, anonymousClass273A013);
                anonymousClass273A013.A2R(c28u);
                AbstractC22352AkD.A1K(anonymousClass273A013, anonymousClass273A012);
                anonymousClass273A012.A2S(EnumC49622Gn.FLEX_END);
                AbstractC22352AkD.A1K(anonymousClass273A012, anonymousClass273A01);
                anonymousClass273A01.A0R();
                anonymousClass271 = anonymousClass273A01.A00;
            } else {
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append(numValueOf2);
                sbA0k.append('-');
                sbA0k.append(numValueOf);
            }
            string = sbA0k.toString();
            C62O c62oA0T2 = AbstractC22353AkE.A0T();
            c62oA0T2.setShape(0);
            c62oA0T2.setCornerRadius(c41681s6.A0E.A01(18.0f));
            c62oA0T2.setColor(-16777216);
            Drawable drawableA092 = AbstractC93754aD.A0O().A09(EnumC34131dQ.A47);
            AnonymousClass273 anonymousClass273A016 = AbstractC474926y.A01(c41681s6, null);
            AnonymousClass273 anonymousClass273A0122 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A0122.A0T();
            AnonymousClass273 anonymousClass273A0132 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A0132.A1Q(c62oA0T2);
            anonymousClass273A0132.A1s(AnonymousClass277.ALL, 5.0f);
            AnonymousClass273 anonymousClass273A0142 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A0142.A1Q(drawableA092);
            anonymousClass273A0142.A0p(14.0f);
            anonymousClass273A0142.A0a(14.0f);
            anonymousClass273A0142.A1s(AnonymousClass277.LEFT, 5.0f);
            AnonymousClass277 anonymousClass2772 = AnonymousClass277.RIGHT;
            anonymousClass273A0142.A1s(anonymousClass2772, 3.0f);
            anonymousClass273A0142.A0v(3.0f);
            AbstractC22352AkD.A1K(anonymousClass273A0142, anonymousClass273A0132);
            AnonymousClass273 anonymousClass273A0152 = AbstractC474926y.A01(c41681s6, null);
            C2HE c2heA0f2 = AbstractC22353AkE.A0f(c41681s6, string, 0);
            AbstractC22352AkD.A1O(c2heA0f2);
            c2heA0f2.A2T();
            c2heA0f2.A2t(false);
            c2heA0f2.A2p(migColorSchemeA0d);
            AbstractC22355AkG.A1O(anonymousClass273A0152, c2heA0f2);
            anonymousClass273A0152.A1t(anonymousClass2772, 5.0f);
            anonymousClass273A0152.A13(-1.0f);
            AbstractC22352AkD.A1K(anonymousClass273A0152, anonymousClass273A0132);
            anonymousClass273A0132.A2R(c28u);
            AbstractC22352AkD.A1K(anonymousClass273A0132, anonymousClass273A0122);
            anonymousClass273A0122.A2S(EnumC49622Gn.FLEX_END);
            AbstractC22352AkD.A1K(anonymousClass273A0122, anonymousClass273A016);
            anonymousClass273A016.A0R();
            anonymousClass271 = anonymousClass273A016.A00;
        }
        c26uA012.A2P(anonymousClass271);
        C1287564u c1287564u = new C1287564u(c41681s6);
        c1287564u.A02(12.0f);
        c1287564u.A07(AnonymousClass277.ALL, 0.0f);
        c26uA012.A1U(c1287564u.A01());
        c26uA012.A0U(C18O.A1Y(boolA0n, zA0Q) ? 0.5f : 1.0f);
        AbstractC22352AkD.A1G(c26uA012, c26uA01);
        c26uA01.A10(4.0f);
        c26uA01.A0x(8.0f);
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A01, Integer.valueOf(this.A00), Boolean.valueOf(this.A04), this.A03};
    }
}
