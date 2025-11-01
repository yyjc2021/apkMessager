package p000X;

import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import java.util.List;

/* renamed from: X.AqV, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22725AqV extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC187048r6 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C182218hm A02;

    public C22725AqV() {
        super("HintCardComponent");
    }

    public static final C1GB A05(FbUserSession fbUserSession, C41681s6 c41681s6, C23910BQn c23910BQn, MigColorScheme migColorScheme) {
        if (c23910BQn == null) {
            return AbstractC22352AkD.A0P();
        }
        if (c23910BQn.A02) {
            String str = c23910BQn.A04;
            boolean z = c23910BQn.A01;
            EnumC94054aj enumC94054aj = c23910BQn.A00;
            C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(new C22439Ald(c23910BQn, 16));
            C29Y c29y = C29X.A02;
            return new C25080Bq9(c49332FjA0b, AbstractC22363AkO.A0K(C61672qw.A00(null, C0RG.A00, 100.0f, 0), EnumC45451zD.A05, 0), EnumC112645Ps.A03, enumC94054aj, migColorScheme, str, "", z);
        }
        C24068BZp c24068BZpA06 = C24068BZp.A06(fbUserSession, c41681s6);
        c24068BZpA06.A0q(100.0f);
        c24068BZpA06.A2L("");
        c24068BZpA06.A2T(c23910BQn.A04);
        AbstractC93744aC.A1E(c24068BZpA06, EnumC45451zD.A05);
        c24068BZpA06.A01.A03 = c23910BQn.A03;
        c24068BZpA06.A2R(migColorScheme);
        c24068BZpA06.A2M(c23910BQn.A01);
        c24068BZpA06.A01.A06 = c23910BQn.A00;
        C25458Bww c25458BwwA2N = c24068BZpA06.A2N();
        C24750yX.A0F(c25458BwwA2N);
        return c25458BwwA2N;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == -396433205) {
            View.OnClickListener onClickListener = (View.OnClickListener) AbstractC22354AkF.A0v(c89744Gn);
            View view = ((C4b5) obj).A00;
            C24750yX.A0G(onClickListener, 1);
            onClickListener.onClick(view);
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0211, code lost:
    
        if (r5.A0B != null) goto L64;
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x018d  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        C1GB c1gbA0P;
        C1GB c1gbA0P2;
        AbstractC88894Cm abstractC88894Cm;
        C1GB c1gbA05;
        AbstractC88894Cm abstractC88894Cm2;
        C1GB c1gbA0P3;
        EnumC34131dQ enumC34131dQ;
        FbUserSession fbUserSession = this.A00;
        InterfaceC187048r6 interfaceC187048r6 = this.A01;
        C182218hm c182218hm = this.A02;
        C24750yX.A0G(c41681s6, 0);
        AbstractC93764aE.A0j(1, fbUserSession, interfaceC187048r6, c182218hm);
        CharSequence charSequence = c182218hm.A0C;
        if (charSequence != null) {
            charSequence.length();
        }
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        boolean z = c182218hm.A0I;
        c26uA01.A2R(z ? C28u.FLEX_START : C28u.CENTER);
        c26uA01.A0T();
        MigColorScheme migColorSchemeA0m = AbstractC93734aB.A0m(interfaceC187048r6);
        CharSequence charSequence2 = c182218hm.A0D;
        C29T c29t = c182218hm.A06;
        C29V c29v = c182218hm.A04;
        float f = c182218hm.A01;
        float f2 = c182218hm.A00;
        if (charSequence2 != null) {
            C2HE c2heA05 = C2H9.A05(c41681s6, 0);
            c2heA05.A2v(true);
            c2heA05.A2o(c29t);
            c2heA05.A2n(c29v);
            c2heA05.A2R();
            c2heA05.A2O(z ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER);
            c2heA05.A10(f2);
            c2heA05.A0x(f);
            c2heA05.A2q(charSequence2);
            c2heA05.A2p(migColorSchemeA0m);
            c2heA05.A2D(true);
            c1gbA0P = c2heA05.A2N();
        } else {
            c1gbA0P = AbstractC22352AkD.A0P();
        }
        c26uA01.A2P(c1gbA0P);
        MigColorScheme migColorSchemeA0m2 = AbstractC93734aB.A0m(interfaceC187048r6);
        C29T c29t2 = c182218hm.A05;
        C29V c29v2 = c182218hm.A03;
        if (charSequence != null) {
            C2HE c2heA052 = C2H9.A05(c41681s6, 0);
            c2heA052.A2v(true);
            c2heA052.A2o(c29t2);
            c2heA052.A2n(c29v2);
            c2heA052.A2R();
            c2heA052.A2O(z ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER);
            c2heA052.A10(f2);
            c2heA052.A0x(0.0f);
            c2heA052.A2q(charSequence);
            c2heA052.A2p(migColorSchemeA0m2);
            c2heA052.A2D(false);
            c1gbA0P2 = c2heA052.A2N();
        } else {
            c1gbA0P2 = AbstractC22352AkD.A0P();
        }
        c26uA01.A2P(c1gbA0P2);
        EnumC45451zD enumC45451zD = EnumC45451zD.A05;
        AbstractC93744aC.A1D(c26uA01, enumC45451zD);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.VERTICAL;
        C18O.A13(c26uA01, enumC45451zD, anonymousClass277);
        c26uA01.A1T(ViewOutlineProvider.BOUNDS);
        Drawable drawable = c182218hm.A09;
        AbstractC88894Cm abstractC88894Cm3 = c26uA01;
        if (drawable != null) {
            C24750yX.A0C(interfaceC187048r6.B0P());
            AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A01.A2R(C28u.FLEX_START);
            anonymousClass273A01.A0T();
            C49312Fh c49312FhA0g = AbstractC165607oQ.A0g(drawable, c41681s6, 0);
            AbstractC165617oR.A1J(c49312FhA0g, enumC45451zD, anonymousClass277);
            AbstractC165617oR.A1I(c49312FhA0g, EnumC45451zD.A04);
            AbstractC22354AkF.A1O(anonymousClass273A01, c49312FhA0g);
            anonymousClass273A01.A2O(c26uA01);
            abstractC88894Cm3 = anonymousClass273A01;
        }
        if (c182218hm.A0G) {
            View.OnClickListener onClickListener = c182218hm.A02;
            MigColorScheme migColorSchemeA0m3 = AbstractC93734aB.A0m(interfaceC187048r6);
            C4KA c4kaA01 = AbstractC474926y.A01(c41681s6, null);
            c4kaA01.A2R(C28u.FLEX_START);
            c4kaA01.A0T();
            c4kaA01.A2O(abstractC88894Cm3);
            C9YR c9yr = C9YR.A04;
            C89744Gn c89744GnA0G = c41681s6.A0G(C22725AqV.class, "HintCardComponent", new Object[]{onClickListener}, -396433205);
            C29Y c29y = C29X.A02;
            c4kaA01.A2P(new C9NO(c89744GnA0G, C61672qw.A00(AbstractC22363AkO.A0N(AbstractC22361AkM.A0K(null, 0), enumC45451zD, 0, C18O.A05(EnumC45451zD.A04)), C0RG.A0C, 0.0f, 1), c9yr, migColorSchemeA0m3, "", true));
            abstractC88894Cm = c4kaA01;
        } else {
            C23910BQn c23910BQn = c182218hm.A0A;
            if (c23910BQn == null) {
                abstractC88894Cm2 = abstractC88894Cm3;
            }
            MigColorScheme migColorSchemeA0m4 = AbstractC93734aB.A0m(interfaceC187048r6);
            C26u c26u = (C26u) abstractC88894Cm3;
            C23910BQn c23910BQn2 = c182218hm.A0B;
            abstractC88894Cm = c26u;
            if (!c182218hm.A0H || c23910BQn == null || c23910BQn2 == null) {
                c26u.A2P(A05(fbUserSession, c41681s6, c23910BQn, migColorSchemeA0m4));
                c1gbA05 = A05(fbUserSession, c41681s6, c23910BQn2, migColorSchemeA0m4);
            } else {
                C2GK c2gkA05 = C2GI.A05(c41681s6);
                AbstractC93744aC.A1E(c2gkA05, enumC45451zD);
                c2gkA05.A0T();
                c2gkA05.A2O(AbstractC165607oQ.A02(enumC45451zD));
                C22765ArH c22765ArHA05 = C22766ArI.A05(c41681s6);
                c22765ArHA05.A2T(c23910BQn2.A04);
                c22765ArHA05.A2L("");
                c22765ArHA05.A2R(migColorSchemeA0m4);
                c22765ArHA05.A0K();
                c22765ArHA05.A2Q(c23910BQn2.A03);
                c22765ArHA05.A2M(c23910BQn2.A01);
                c22765ArHA05.A01.A05 = c23910BQn2.A00;
                c2gkA05.A2P(c22765ArHA05.A2N());
                C24067BZo c24067BZoA05 = C25457Bwv.A05(c41681s6);
                c24067BZoA05.A2T(c23910BQn.A04);
                c24067BZoA05.A2L("");
                c24067BZoA05.A2R(migColorSchemeA0m4);
                c24067BZoA05.A0K();
                c24067BZoA05.A2Q(c23910BQn.A03);
                c24067BZoA05.A2M(c23910BQn.A01);
                c24067BZoA05.A01.A05 = c23910BQn.A00;
                c2gkA05.A2P(c24067BZoA05.A2N());
                c2gkA05.A0D();
                c1gbA05 = c2gkA05.A01;
                C24750yX.A0C(c1gbA05);
            }
            c26u.A2P(c1gbA05);
        }
        abstractC88894Cm2 = abstractC88894Cm;
        float fA00 = c182218hm.A08 ? AbstractC22360AkL.A00(AbstractC165607oQ.A09(c41681s6), C01882._name_removed__res_0x7f190043) : AbstractC165607oQ.A02(enumC45451zD);
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        C28u c28u = C28u.CENTER;
        c26uA012.A2R(c28u);
        c26uA012.A2P(new C22721AqR(null, AbstractC93734aB.A0m(interfaceC187048r6), 0));
        c26uA012.A15(interfaceC187048r6.AfR());
        MigColorScheme migColorSchemeA0m5 = AbstractC93734aB.A0m(interfaceC187048r6);
        List<C23910BQn> list = c182218hm.A0F;
        if (list == null || list.isEmpty()) {
            c1gbA0P3 = AbstractC22352AkD.A0P();
        } else {
            AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A012.A2R(c28u);
            AbstractC165617oR.A1J(anonymousClass273A012, enumC45451zD, anonymousClass277);
            for (C23910BQn c23910BQn3 : list) {
                String str = c23910BQn3.A04;
                String strValueOf = String.valueOf(c23910BQn3.A05);
                switch (strValueOf.hashCode()) {
                    case -1227758068:
                        if (strValueOf.equals("rising-fan")) {
                            enumC34131dQ = EnumC34131dQ.A6P;
                            break;
                        } else {
                            enumC34131dQ = EnumC34131dQ.A5n;
                            break;
                        }
                    case -383001501:
                        if (strValueOf.equals(AbstractC165597oP.A00(755))) {
                            enumC34131dQ = EnumC34131dQ.A7f;
                            break;
                        }
                        break;
                    case -52912310:
                        if (strValueOf.equals(AbstractC165597oP.A00(505))) {
                            enumC34131dQ = EnumC34131dQ.A2p;
                            break;
                        }
                        break;
                    case 3377875:
                        if (strValueOf.equals("news")) {
                            enumC34131dQ = EnumC34131dQ.A5H;
                            break;
                        }
                        break;
                    case 110546223:
                        if (strValueOf.equals("topic")) {
                            enumC34131dQ = EnumC34131dQ.A7e;
                            break;
                        }
                        break;
                    case 1394955557:
                        if (strValueOf.equals("trending")) {
                            enumC34131dQ = EnumC34131dQ.A7i;
                            break;
                        }
                        break;
                }
                C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(new C22439Ald(c23910BQn3, 17));
                C29Y c29y2 = C29X.A02;
                anonymousClass273A012.A2P(new C25097BqQ(enumC34131dQ, c49332FjA0b, AbstractC22361AkM.A0I(AbstractC22362AkN.A0O(null, AbstractC22352AkD.A00(enumC45451zD), 0)), EnumC112645Ps.A03, EnumC94054aj.A02, migColorSchemeA0m5, str, str, true));
            }
            c1gbA0P3 = anonymousClass273A012.A00;
        }
        c26uA012.A2P(c1gbA0P3);
        AbstractC165617oR.A1D(abstractC88894Cm2, enumC45451zD);
        abstractC88894Cm2.A0x(fA00);
        c26uA012.A2O(abstractC88894Cm2);
        return c26uA012.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A02, this.A01};
    }
}
