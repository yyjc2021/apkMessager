package p000X;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.8th */
/* loaded from: classes5.dex */
public abstract class AbstractC188098th implements C2YB {
    /* JADX WARN: Removed duplicated region for block: B:187:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x02c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private C1GB A00(C41681s6 c41681s6, InterfaceC164647mX interfaceC164647mX, Object obj) {
        C84Z c84zA07;
        MigColorScheme migColorScheme;
        float fFloatValue;
        int i;
        Uri uri;
        Uri uriA04;
        C26T c26t;
        C1GB c1gb;
        Drawable drawable;
        int i2;
        boolean z;
        int i3;
        C186248pg c186248pg;
        float fFloatValue2;
        int i4;
        int i5;
        if (this instanceof C84V) {
            C84V c84v = (C84V) this;
            C139886ge c139886ge = (C139886ge) obj;
            C24750yX.A0H(interfaceC164647mX, 1, c139886ge);
            c1gb = null;
            if (interfaceC164647mX.B09(C6RB.A00) != null) {
                Photo photo = c139886ge.A00;
                int i6 = photo.A02;
                float f = (i6 == 0 || (i5 = photo.A01) == 0) ? 1.0f : i6 / i5;
                FbUserSession fbUserSessionA09 = AbstractC93764aE.A09(c41681s6);
                C26u c26uA01 = C26D.A01(c41681s6, null, 0);
                c26uA01.A2U();
                c26uA01.A2V();
                C29Y c29y = C29X.A02;
                Integer num = C0RG.A01;
                AbstractC49322Fi.A00(c26uA01, C61672qw.A00(null, num, 1.0f, 1));
                c26uA01.A0q(100.0f);
                c26uA01.A0V(f);
                AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
                AbstractC49322Fi.A00(anonymousClass273A01, C61672qw.A00(C61672qw.A00(C61692qy.A01(null, C0RG.A0Y, C2GD.ABSOLUTE, 1), num, 100.0f, 0), C0RG.A00, 100.0f, 0));
                C53E c53eA06 = C53C.A06(c41681s6);
                String str = photo.A0G;
                c53eA06.A2S(C5LL.A02(str, c84v.A02.AyZ(fbUserSessionA09, interfaceC164647mX, photo)));
                C53G c53gA0E = AbstractC165607oQ.A0E();
                ((HTF) c53gA0E).A0A = ((C85Z) C273418w.A0D(c84v.A00)).A00();
                c53gA0E.A01(InterfaceC84623wX.A01);
                AbstractC165617oR.A18(c53eA06, c53gA0E);
                c53eA06.A0q(100.0f);
                c53eA06.A0b(100.0f);
                c53eA06.A2O(f);
                c53eA06.A00.A07 = Boolean.valueOf(c84v.A03);
                c53eA06.A0D();
                anonymousClass273A01.A2P(c53eA06.A00);
                c26uA01.A2O(anonymousClass273A01);
                C57392hg c57392hgA05 = C56852gf.A05(c41681s6);
                c57392hgA05.A2R(c84v.A01);
                c57392hgA05.A2Q(AbstractC53282Ze.A00);
                Uri uriA042 = null;
                try {
                    uriA042 = C0C4.A04(str);
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                c57392hgA05.A2P(uriA042);
                return AbstractC165607oQ.A0X(c26uA01, c57392hgA05.A2N());
            }
        } else {
            if (this instanceof C84W) {
                C84W c84w = (C84W) this;
                C139886ge c139886ge2 = (C139886ge) obj;
                AbstractC93764aE.A13(c41681s6, interfaceC164647mX, c139886ge2);
                C84Z c84zA072 = C84Z.A07(c41681s6);
                FbUserSession fbUserSession = c84w.A00;
                c84zA072.A2P(fbUserSession);
                c84zA072.A2Q(c84w.A01);
                InterfaceC147926v3 interfaceC147926v3 = c84w.A02;
                Photo photo2 = c139886ge2.A00;
                Map mapAyZ = interfaceC147926v3.AyZ(fbUserSession, interfaceC164647mX, photo2);
                C84Y c84y = c84zA072.A01;
                c84y.A0A = mapAyZ;
                c84y.A0D = c84w.A04;
                Uri uriA043 = null;
                try {
                    uriA043 = C0C4.A04(photo2.A0G);
                } catch (SecurityException | UnsupportedOperationException unused2) {
                }
                c84y.A01 = uriA043;
                Float f2 = photo2.A09;
                if (f2 != null) {
                    fFloatValue2 = f2.floatValue();
                } else {
                    int i7 = photo2.A02;
                    fFloatValue2 = (i7 == 0 || (i4 = photo2.A01) == 0) ? 1.0f : i7 / i4;
                }
                c84y.A00 = fFloatValue2;
                c84y.A0B = c84w.A03;
                c84y.A08 = ((AbstractC187088rA) interfaceC164647mX).A0A;
                c84y.A0C = C138786ek.A00(fbUserSession, interfaceC164647mX);
                return c84zA072.A2N();
            }
            if (this instanceof C84X) {
                C84X c84x = (C84X) this;
                C139886ge c139886ge3 = (C139886ge) obj;
                boolean zA0Q = C24750yX.A0Q(0, c41681s6, interfaceC164647mX);
                C24750yX.A0G(c139886ge3, 2);
                boolean z2 = true;
                boolean zA1S = AnonymousClass001.A1S(interfaceC164647mX.B09(C6AF.A00));
                if (interfaceC164647mX.B09(C142596li.A00) == null || (c186248pg = (C186248pg) interfaceC164647mX.B09(C6E3.A00)) == null) {
                    z = false;
                    if (!zA1S && !z) {
                        z2 = false;
                    }
                    c1gb = null;
                    if (z2) {
                        C85Z c85z = (C85Z) AbstractC272018e.A05(67609);
                        Photo photo3 = c139886ge3.A00;
                        AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
                        C29Y c29y2 = C29X.A02;
                        int i8 = c84x.A00;
                        Integer num2 = C0RG.A00;
                        C29X c29xA0Q = AbstractC165637oT.A0Q(null, num2, i8, 2);
                        Integer num3 = C0RG.A01;
                        AbstractC49322Fi.A00(anonymousClass273A012, C61672qw.A00(c29xA0Q, num3, 1.0f, zA0Q ? 1 : 0));
                        C53E c53eA062 = C53C.A06(c41681s6);
                        c53eA062.A2S(C5LL.A02(photo3.A0G, c84x.A02.AyZ(c84x.A01, interfaceC164647mX, photo3)));
                        C53G c53gA0E2 = AbstractC165607oQ.A0E();
                        ((HTF) c53gA0E2).A0A = c85z.A00();
                        c53gA0E2.A01(InterfaceC84623wX.A01);
                        AbstractC165617oR.A18(c53eA062, c53gA0E2);
                        c53eA062.A0q(100.0f);
                        int i9 = photo3.A02;
                        c53eA062.A2O((i9 == 0 || (i3 = photo3.A01) == 0) ? 1.0f : i9 / i3);
                        c53eA062.A0D();
                        anonymousClass273A012.A2P(c53eA062.A00);
                        AnonymousClass273 anonymousClass273A013 = AbstractC474926y.A01(c41681s6, null);
                        AbstractC49322Fi.A00(anonymousClass273A013, AbstractC165647oU.A0Q(C61692qy.A01(null, C0RG.A0Y, C2GD.ABSOLUTE, zA0Q ? 1 : 0), num3, num2, 100.0f, 0));
                        anonymousClass273A012.A2O(anonymousClass273A013);
                        return anonymousClass273A012.A00;
                    }
                } else {
                    boolean z3 = c186248pg.A00;
                    z = true;
                    if (z3) {
                    }
                    if (!zA1S) {
                        z2 = false;
                    }
                    c1gb = null;
                    if (z2) {
                    }
                }
            } else {
                if (!(this instanceof C84U)) {
                    if (this instanceof C9X2) {
                        C9X2 c9x2 = (C9X2) this;
                        C139006fA c139006fA = (C139006fA) obj;
                        boolean zA0U = C24750yX.A0U(c41681s6, interfaceC164647mX);
                        C24750yX.A0G(c139006fA, 2);
                        FbUserSession fbUserSessionA092 = AbstractC93764aE.A09(c41681s6);
                        C26u c26uA012 = C26D.A01(c41681s6, null, zA0U ? 1 : 0);
                        c26uA012.A25(C2GD.RELATIVE);
                        AbstractC165607oQ.A1M(c26uA012);
                        Photo photo4 = c139006fA.A01;
                        Float f3 = photo4.A09;
                        if (f3 != null) {
                            fFloatValue = f3.floatValue();
                        } else {
                            int i10 = photo4.A02;
                            fFloatValue = (i10 == 0 || (i = photo4.A01) == 0) ? 1.0f : i10 / i;
                        }
                        Uri uri2 = c139006fA.A00;
                        if (uri2 != null) {
                            uri = uri2;
                            if (!C18N.A1X(C1CO.A03(), 72342938780247322L)) {
                                uri = null;
                            }
                        }
                        C84Z c84zA073 = C84Z.A07(c41681s6);
                        c84zA073.A2P(fbUserSessionA092);
                        MigColorScheme migColorScheme2 = c9x2.A00;
                        c84zA073.A2Q(migColorScheme2);
                        C84Y c84y2 = c84zA073.A01;
                        c84y2.A02 = uri;
                        EnumC34131dQ enumC34131dQ = null;
                        try {
                            uriA04 = C0C4.A04(photo4.A0G);
                        } catch (SecurityException | UnsupportedOperationException unused3) {
                            uriA04 = null;
                        }
                        c84y2.A01 = uriA04;
                        c84y2.A00 = fFloatValue;
                        Integer num4 = c139006fA.A02;
                        int iIntValue = num4.intValue();
                        if (iIntValue == 4 || iIntValue == zA0U) {
                            enumC34131dQ = EnumC34131dQ.A7p;
                        } else if (iIntValue == 2) {
                            enumC34131dQ = EnumC34131dQ.A0P;
                        }
                        c84y2.A04 = enumC34131dQ;
                        c84y2.A0D = c9x2.A02;
                        c84y2.A0A = c9x2.A01.AyZ(fbUserSessionA092, interfaceC164647mX, photo4);
                        c84y2.A0C = C138786ek.A00(fbUserSessionA092, interfaceC164647mX);
                        c26uA012.A2P(c84zA073.A2N());
                        if (num4 == C0RG.A0j || num4 == C0RG.A0N || c139006fA.A03 || (uri2 != null && C18N.A1X(C1CO.A03(), 72342938780247322L))) {
                            c26t = null;
                        } else {
                            RippleDrawable rippleDrawableA03 = AbstractC50172Iv.A03(180.0f, Color.argb(128, Color.red(migColorScheme2.Abf()), Color.green(migColorScheme2.Abf()), Color.blue(migColorScheme2.Abf())), migColorScheme2.Abe());
                            C26u c26uA013 = C26D.A01(c41681s6, null, zA0U ? 1 : 0);
                            c26uA013.A2U();
                            c26uA013.A2V();
                            AbstractC165617oR.A1A(c26uA013);
                            c26uA013.A0R();
                            c26uA013.A13(0.0f);
                            c26uA013.A1v(AnonymousClass277.START, 0.0f);
                            c26uA013.A0C();
                            C26u c26uA014 = C26D.A01(c41681s6, null, zA0U ? 1 : 0);
                            c26uA014.A0W(0.0f);
                            c26uA014.A0Z(0.0f);
                            c26uA014.A1t(AnonymousClass277.ALL, 8.0f);
                            c26uA014.A1Q(rippleDrawableA03);
                            c26uA014.A0C();
                            c26uA014.A2P(new C78673l8(null, EnumC78663l7.A10, C0RG.A0C, C0RG.A0T));
                            c26uA013.A2O(c26uA014);
                            c26t = c26uA013.A00;
                        }
                        return AbstractC165607oQ.A0X(c26uA012, c26t);
                    }
                    if (!(this instanceof C9X1)) {
                        C9X0 c9x0 = (C9X0) this;
                        boolean zA0U2 = C24750yX.A0U(c41681s6, interfaceC164647mX);
                        C186248pg c186248pg2 = (C186248pg) interfaceC164647mX.B09(C142596li.A00);
                        if (c186248pg2 == null) {
                            return null;
                        }
                        C26u c26uA015 = C26D.A01(c41681s6, null, zA0U2 ? 1 : 0);
                        c26uA015.A2V();
                        c26uA015.A2U();
                        c26uA015.A0y(C8t6.A00(C0RG.A01));
                        c26uA015.A0r(-18.0f);
                        MigColorScheme migColorScheme3 = c9x0.A00;
                        c26uA015.A15(migColorScheme3.Az7());
                        c26uA015.A0T();
                        boolean z4 = c186248pg2.A00;
                        C196279Mw c196279Mw = new C196279Mw();
                        c196279Mw.A01 = migColorScheme3;
                        c196279Mw.A02 = z4;
                        c196279Mw.A00 = null;
                        return AbstractC165617oR.A0G(c26uA015, c196279Mw);
                    }
                    C9X1 c9x1 = (C9X1) this;
                    C140746iC c140746iC = (C140746iC) obj;
                    AbstractC93764aE.A13(c41681s6, interfaceC164647mX, c140746iC);
                    List list = c140746iC.A01;
                    int size = list.size();
                    if (size == 0) {
                        return null;
                    }
                    Integer num5 = c140746iC.A00;
                    int i11 = 0;
                    int iIntValue2 = num5 != null ? num5.intValue() : 0;
                    FbUserSession fbUserSession2 = c9x1.A00;
                    boolean zA00 = C138786ek.A00(fbUserSession2, interfaceC164647mX);
                    int iMin = Math.min(3, size) - 1;
                    AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
                    while (true) {
                        c84zA07 = C84Z.A07(c41681s6);
                        c84zA07.A2P(fbUserSession2);
                        migColorScheme = c9x1.A01;
                        if (i11 >= iMin) {
                            break;
                        }
                        c84zA07.A2Q(migColorScheme);
                        String str2 = ((Photo) list.get(i11)).A0G;
                        C84Y c84y3 = c84zA07.A01;
                        c84y3.A09 = str2;
                        c84y3.A00 = 1.0f;
                        c84zA07.A1t(AnonymousClass277.RIGHT, 2.0f);
                        c84y3.A0C = zA00;
                        anonymousClass273A00.A2P(c84zA07.A2N());
                        i11++;
                    }
                    c84zA07.A2Q(migColorScheme);
                    String str3 = ((Photo) list.get(iMin)).A0G;
                    C84Y c84y4 = c84zA07.A01;
                    c84y4.A09 = str3;
                    c84y4.A00 = 1.0f;
                    c84y4.A0C = zA00;
                    C1GB c1gbA2N = c84zA07.A2N();
                    if (size != 3 || iIntValue2 <= 3) {
                        anonymousClass273A00.A2P(c1gbA2N);
                    } else {
                        AnonymousClass273 anonymousClass273A002 = AbstractC474926y.A00(c41681s6);
                        anonymousClass273A002.A2P(c1gbA2N);
                        int i12 = C196229Mr.A02;
                        C24750yX.A0G(migColorScheme, 1);
                        C196229Mr c196229Mr = new C196229Mr();
                        c196229Mr.A01 = migColorScheme;
                        c196229Mr.A00 = iIntValue2 - 3;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        anonymousClass273A002.A2P(c196229Mr);
                        anonymousClass273A00.A2O(anonymousClass273A002);
                    }
                    return anonymousClass273A00.A00;
                }
                C84U c84u = (C84U) this;
                C139886ge c139886ge4 = (C139886ge) obj;
                boolean zA0Q2 = C24750yX.A0Q(0, c41681s6, interfaceC164647mX);
                C24750yX.A0G(c139886ge4, 2);
                C186288pk c186288pkA0U = AbstractC165607oQ.A0U(interfaceC164647mX, C130156Ao.A00);
                c1gb = null;
                if (c186288pkA0U != null) {
                    if (AnonymousClass001.A01(c186288pkA0U.A00) != 0) {
                        throw C18N.A16();
                    }
                    C1282862g c1282862gB3z = c84u.A00.B3z(C41681s6.A00(c41681s6), C0RG.A0Y);
                    if (c1282862gB3z != null && (drawable = c1282862gB3z.A00) != null) {
                        C29Y c29y3 = C29X.A02;
                        C29X c29xA00 = C61672qw.A00(null, C0RG.A01, 1.0f, zA0Q2 ? 1 : 0);
                        Integer num6 = C0RG.A00;
                        C29X c29xA002 = C61672qw.A00(C61692qy.A01(c29xA00, num6, null, 2), num6, 100.0f, 0);
                        AnonymousClass273 anonymousClass273A003 = AbstractC474926y.A00(c41681s6);
                        anonymousClass273A003.A0Y(1.0f);
                        C49312Fh c49312FhA0g = AbstractC165607oQ.A0g(drawable, c41681s6, 0);
                        c49312FhA0g.A2T(ImageView.ScaleType.CENTER_CROP);
                        Photo photo5 = c139886ge4.A00;
                        int i13 = photo5.A02;
                        c49312FhA0g.A0V((i13 == 0 || (i2 = photo5.A01) == 0) ? 1.0f : i13 / i2);
                        c49312FhA0g.A0q(100.0f);
                        AbstractC49322Fi.A00(c49312FhA0g, c29xA002);
                        anonymousClass273A003.A2P(c49312FhA0g.A2N());
                        anonymousClass273A003.A2S(EnumC49622Gn.FLEX_END);
                        return anonymousClass273A003.A00;
                    }
                }
            }
        }
        return c1gb;
    }

    @Override // p000X.C2YB
    public final C1GB Cpm(C41681s6 c41681s6, Object obj, Object obj2) {
        C24750yX.A0G(c41681s6, 0);
        if (obj2 instanceof InterfaceC164647mX) {
            return A00(c41681s6, (InterfaceC164647mX) obj2, obj);
        }
        throw AnonymousClass002.A05(obj2, "Expected Message auxiliary data, got: ", AnonymousClass001.A0k());
    }
}
