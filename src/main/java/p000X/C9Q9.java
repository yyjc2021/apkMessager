package p000X;

import android.content.res.Resources;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.xapp.messaging.composer.replacement.event.CtaClickEvent;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Q9, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9Q9 extends AbstractC63432tz {
    public static final C273418w A07 = C273518x.A00(68360);

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;
    public C89744Gn A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ThreadKey A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C142566lf A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Integer A05;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A06;

    public C9Q9() {
        super("AboveComposerBannerComponent");
    }

    public static C9JW A05(C41681s6 c41681s6) {
        C9Q9 c9q9 = new C9Q9();
        C9JW c9jw = new C9JW(c9q9, c41681s6, 0, 0);
        c9jw.A03 = new String[]{"clientBannerModel", "colorScheme", "fbUserSession", "isSpaceAvailableForButtons"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(4);
        c9jw.A02 = bitSetA1D;
        c9jw.A01 = c9q9;
        c9jw.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9jw;
    }

    public static final C196989Pr A06(FbUserSession fbUserSession, C41681s6 c41681s6, ThreadKey threadKey, MigColorScheme migColorScheme, C142566lf c142566lf) {
        if (!c142566lf.A0Y || c142566lf.A07 == null) {
            return null;
        }
        C142886mD c142886mD = (C142886mD) AbstractC165607oQ.A13(c41681s6.A0C, 66215);
        C9I9 c9i9 = (C9I9) c142566lf.A00().A00(C9I9.A02);
        long j = c9i9 != null ? c9i9.A00 : -1L;
        C195349Jh c195349JhA05 = C196989Pr.A05(c41681s6);
        AbstractC165607oQ.A1M(c195349JhA05);
        c195349JhA05.A2L("");
        c195349JhA05.A0L();
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        AbstractC165617oR.A1F(c195349JhA05, enumC45451zD);
        AbstractC165617oR.A1H(c195349JhA05, enumC45451zD);
        c195349JhA05.A2P(migColorScheme);
        AbstractC165617oR.A1L(c195349JhA05, new C21745AZg(fbUserSession, threadKey, c142886mD, c142566lf, j));
        c195349JhA05.A01.A00 = C9YR.A04;
        return c195349JhA05.A2N();
    }

    public static void A07(AbstractC88894Cm abstractC88894Cm, C41681s6 c41681s6, String str) {
        abstractC88894Cm.A1a(c41681s6.A0G(C9Q9.class, "AboveComposerBannerComponent", new Object[]{str}, -1755229903));
        abstractC88894Cm.A0K();
        abstractC88894Cm.A0X(0.0f);
        abstractC88894Cm.A0q(50.0f);
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        C1GB c1gb;
        C89744Gn c89744Gn2;
        int i = c89744Gn.A01;
        if (i == -1755229903) {
            C41681s6 c41681s6 = c89744Gn.A00.A00;
            String str = (String) c89744Gn.A03[0];
            C24750yX.A0I(c41681s6, str);
            CtaClickEvent ctaClickEventA00 = AbstractC202649jM.A00(str);
            if (ctaClickEventA00 != null && (c1gb = c41681s6.A02) != null && (c89744Gn2 = ((C9Q9) c1gb).A01) != null) {
                C170877yM.A00(c89744Gn2, ctaClickEventA00);
                return null;
            }
        } else if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x040a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01b2  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        C26u c26uA01;
        C49302Fg c49302FgA2N;
        C2H9 c2h9A2N;
        boolean z;
        EnumC49622Gn enumC49622Gn;
        Long l;
        CharSequence charSequenceA01;
        C1GB c1gbA2N;
        Long l2;
        C2H9 c2h9A2N2;
        InterfaceC22344Ak5 interfaceC22344Ak5;
        C0DK c0dk;
        FbUserSession fbUserSession = this.A00;
        boolean z2 = this.A06;
        C142566lf c142566lf = this.A04;
        MigColorScheme migColorScheme = this.A03;
        Integer num = this.A05;
        ThreadKey threadKey = this.A02;
        String strA0O = c41681s6.A0O();
        C142566lf c142566lf2 = this.A04;
        MigColorScheme migColorScheme2 = this.A03;
        C9h6 c9h6 = new C9h6();
        c9h6.A02 = strA0O;
        c9h6.A01 = c142566lf2;
        c9h6.A00 = migColorScheme2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        CharSequence charSequenceA00 = (CharSequence) c41681s6.A0N(c9h6, strA0O, 0);
        if (charSequenceA00 == null) {
            C142566lf c142566lf3 = this.A04;
            MigColorScheme migColorScheme3 = this.A03;
            C18P.A1I(c142566lf3, migColorScheme3);
            CharSequence charSequence = c142566lf3.A0B;
            charSequenceA00 = null;
            if (charSequence != null) {
                InterfaceC1519178w interfaceC1519178w = c142566lf3.A09;
                if (!(interfaceC1519178w instanceof InterfaceC22344Ak5) || (interfaceC22344Ak5 = (InterfaceC22344Ak5) interfaceC1519178w) == null) {
                    charSequenceA00 = charSequence;
                } else {
                    C1931799k c1931799k = new C1931799k(0, migColorScheme3, interfaceC22344Ak5, c41681s6);
                    if (interfaceC22344Ak5 instanceof InterfaceC22343Ak4) {
                        Resources resourcesA09 = AbstractC165607oQ.A09(c41681s6);
                        int iBId = ((InterfaceC22343Ak4) interfaceC22344Ak5).BId();
                        String strA0k = AbstractC93744aC.A0k(resourcesA09, iBId);
                        if (iBId == 2132023200) {
                            c0dk = new C0DK(resourcesA09, new SpannableStringBuilder());
                            c0dk.A03(charSequence);
                            c0dk.A06(c1931799k, "[[learn-more]]", strA0k, 33);
                            charSequenceA00 = c0dk.A00();
                        }
                        charSequenceA00 = charSequence;
                    } else if (interfaceC22344Ak5 instanceof AnonymousClass859) {
                        c0dk = new C0DK(C18N.A0F(c41681s6.A0C), new SpannableStringBuilder());
                        CharSequence text = ((AnonymousClass859) interfaceC22344Ak5).getText();
                        if (text == null) {
                            charSequence = null;
                        }
                        c0dk.A03(charSequence);
                        c0dk.A03("\u00a0");
                        AbstractC165617oR.A15(c0dk, text, c1931799k, 17);
                        charSequenceA00 = c0dk.A00();
                    } else if (interfaceC22344Ak5 instanceof BWF) {
                        charSequenceA00 = ((BWF) interfaceC22344Ak5).A02;
                    }
                }
            }
            c41681s6.A0U(c9h6, charSequenceA00, strA0O, 0);
        }
        AbstractC93764aE.A0k(1, fbUserSession, c142566lf, migColorScheme);
        int iIntValue = num != null ? num.intValue() : migColorScheme.BHB();
        int i = c142566lf.A01;
        if (i == 9 && c142566lf.A00 == 3) {
            C0M4 c0m4 = A07.A00;
            InterfaceC90164Io interfaceC90164IoA09 = C1CO.A09(c0m4);
            C1DO c1do = C1DO.A0A;
            if (C18N.A1V(c1do, interfaceC90164IoA09, 36324642956269344L) || C18N.A1V(c1do, C1CO.A09(c0m4), 36324642956465955L) || C18N.A1X(C1CO.A04(c0m4), 72343368276912015L)) {
                if (C24750yX.areEqual(AbstractC47202MeB.A00(C0RG.A0j), c142566lf.A0U) && C18N.A1X(C1CO.A04(c0m4), 72343368276912015L) && threadKey != null) {
                    ((C34417GQj) C1C7.A05(fbUserSession, 99643)).A02(FOB.SCAM_DETECTED_BANNER, C2KN.A0W, threadKey);
                }
                c26uA01 = C26D.A01(c41681s6, null, 0);
                c26uA01.A15(iIntValue);
                c26uA01.A2P(new C22721AqR(null, migColorScheme, 0));
                AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
                C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
                c49312FhA05.A2T(ImageView.ScaleType.CENTER_INSIDE);
                c49312FhA05.A0a(44.0f);
                c49312FhA05.A0p(44.0f);
                EnumC45451zD enumC45451zD = EnumC45451zD.A04;
                AbstractC93744aC.A1E(c49312FhA05, enumC45451zD);
                AbstractC165617oR.A1I(c49312FhA05, enumC45451zD);
                c49312FhA05.A2R(C01903.pb_j_qps_msgr_ac_caution_message_qp);
                anonymousClass273A01.A2P(c49312FhA05.A2N());
                C26u c26uA012 = C26D.A01(c41681s6, null, 0);
                AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
                CharSequence charSequenceA012 = c142566lf.A01();
                if (charSequenceA012 == null || charSequenceA012.length() == 0) {
                    c2h9A2N2 = null;
                } else {
                    C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s6, false);
                    c2heA0o.A2O(Layout.Alignment.ALIGN_NORMAL);
                    AbstractC165617oR.A1H(c2heA0o, EnumC45451zD.A03);
                    AbstractC93744aC.A1E(c2heA0o, enumC45451zD);
                    c2heA0o.A2q(charSequenceA012);
                    c2heA0o.A2o(C29T.A0E);
                    c2heA0o.A2U();
                    c2heA0o.A2p(migColorScheme);
                    c2heA0o.A2H(true);
                    c2h9A2N2 = c2heA0o.A2N();
                }
                anonymousClass273A012.A2P(c2h9A2N2);
                EnumC49622Gn enumC49622Gn2 = EnumC49622Gn.FLEX_START;
                anonymousClass273A012.A2S(enumC49622Gn2);
                AbstractC165607oQ.A1K(c26uA012, anonymousClass273A012);
                C2HE c2heA0o2 = AbstractC165607oQ.A0o(c41681s6, false);
                c2heA0o2.A2O(Layout.Alignment.ALIGN_NORMAL);
                AbstractC165617oR.A1H(c2heA0o2, EnumC45451zD.A03);
                AbstractC165627oS.A1O(c2heA0o2, charSequenceA00);
                c2heA0o2.A2p(migColorScheme);
                c2heA0o2.A2H(true);
                AbstractC165607oQ.A1L(c26uA012, c2heA0o2);
                c26uA012.A2S(enumC49622Gn2);
                anonymousClass273A01.A2P(c26uA012.A00);
                anonymousClass273A01.A2P(A06(fbUserSession, c41681s6, threadKey, migColorScheme, c142566lf));
                anonymousClass273A01.A2S(enumC49622Gn2);
                c1gbA2N = anonymousClass273A01.A00;
            }
            c26uA01.A2P(c1gbA2N);
        } else {
            int i2 = c142566lf.A05;
            if (i2 == 0 && ((charSequenceA01 = c142566lf.A01()) == null || charSequenceA01.length() == 0)) {
                C22766ArI c22766ArIA2N = null;
                c26uA01 = C26D.A01(c41681s6, null, 0);
                c26uA01.A15(iIntValue);
                c26uA01.A2P(new C22721AqR(null, migColorScheme, 0));
                C2HE c2heA0o3 = AbstractC165607oQ.A0o(c41681s6, false);
                c2heA0o3.A2Q();
                EnumC45451zD enumC45451zD2 = EnumC45451zD.A03;
                c2heA0o3.A1L(enumC45451zD2.sizeRes);
                AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
                EnumC45451zD enumC45451zD3 = EnumC45451zD.A04;
                c2heA0o3.A1z(anonymousClass277, enumC45451zD3.sizeRes);
                c2heA0o3.A2q(charSequenceA00);
                c2heA0o3.A2o(i != 10012 ? i != 10022 ? C29T.A03 : C29T.A02 : C29T.A04);
                c2heA0o3.A2V();
                c2heA0o3.A2p(migColorScheme);
                c2heA0o3.A2H(true);
                AbstractC165607oQ.A1L(c26uA01, c2heA0o3);
                c1gbA2N = null;
                if (z2 && ((l2 = c142566lf.A0E) != null || c142566lf.A0F != null)) {
                    AnonymousClass273 anonymousClass273A013 = AbstractC474926y.A01(c41681s6, null);
                    anonymousClass273A013.A2U();
                    if (l2 != null) {
                        C22765ArH c22765ArHA05 = C22766ArI.A05(c41681s6);
                        c22765ArHA05.A2T(c142566lf.A0I);
                        c22765ArHA05.A2L("");
                        A07(c22765ArHA05, c41681s6, c142566lf.A0J);
                        c22765ArHA05.A2R(migColorScheme);
                        c22766ArIA2N = c22765ArHA05.A2N();
                    }
                    anonymousClass273A013.A2P(c22766ArIA2N);
                    if (c142566lf.A0F != null) {
                        C22765ArH c22765ArHA052 = C22766ArI.A05(c41681s6);
                        c22765ArHA052.A2T(c142566lf.A0K);
                        c22765ArHA052.A2L("");
                        A07(c22765ArHA052, c41681s6, c142566lf.A0L);
                        c22765ArHA052.A2R(migColorScheme);
                        c22765ArHA052.A1s(AnonymousClass277.LEFT, 10.0f);
                        c1gbA2N = c22765ArHA052.A2N();
                    }
                    anonymousClass273A013.A2P(c1gbA2N);
                    anonymousClass273A013.A1z(AnonymousClass277.VERTICAL, enumC45451zD3.sizeRes);
                    anonymousClass273A013.A1L(enumC45451zD2.sizeRes);
                    c1gbA2N = anonymousClass273A013.A00;
                }
                c26uA01.A2P(c1gbA2N);
            } else {
                C1GB c1gbA2N2 = null;
                c26uA01 = C26D.A01(c41681s6, null, 0);
                c26uA01.A15(iIntValue);
                c26uA01.A2P(new C22721AqR(null, migColorScheme, 0));
                AnonymousClass273 anonymousClass273A014 = AbstractC474926y.A01(c41681s6, null);
                if (i2 == 0) {
                    c49302FgA2N = null;
                } else {
                    C49312Fh c49312FhA052 = C49302Fg.A05(c41681s6, 0);
                    c49312FhA052.A2T(ImageView.ScaleType.CENTER_INSIDE);
                    c49312FhA052.A0a(44.0f);
                    c49312FhA052.A0p(44.0f);
                    EnumC45451zD enumC45451zD4 = EnumC45451zD.A04;
                    AbstractC93744aC.A1E(c49312FhA052, enumC45451zD4);
                    AbstractC165617oR.A1I(c49312FhA052, enumC45451zD4);
                    c49312FhA052.A2R(i2);
                    c49302FgA2N = c49312FhA052.A2N();
                }
                anonymousClass273A014.A2P(c49302FgA2N);
                C26u c26uA013 = C26D.A01(c41681s6, null, 0);
                AnonymousClass273 anonymousClass273A015 = AbstractC474926y.A01(c41681s6, null);
                CharSequence charSequenceA013 = c142566lf.A01();
                if (charSequenceA013 == null || charSequenceA013.length() == 0) {
                    c2h9A2N = null;
                } else {
                    C2HE c2heA0o4 = AbstractC165607oQ.A0o(c41681s6, false);
                    c2heA0o4.A2O(i2 == 0 ? Layout.Alignment.ALIGN_CENTER : Layout.Alignment.ALIGN_NORMAL);
                    AbstractC165617oR.A1H(c2heA0o4, EnumC45451zD.A03);
                    AbstractC93744aC.A1E(c2heA0o4, EnumC45451zD.A04);
                    c2heA0o4.A2q(charSequenceA013);
                    c2heA0o4.A2X();
                    c2heA0o4.A2U();
                    c2heA0o4.A2p(migColorScheme);
                    c2heA0o4.A2H(true);
                    c2h9A2N = c2heA0o4.A2N();
                }
                anonymousClass273A015.A2P(c2h9A2N);
                anonymousClass273A015.A2P(A06(fbUserSession, c41681s6, threadKey, migColorScheme, c142566lf));
                if (i2 == 0) {
                    z = true;
                    enumC49622Gn = EnumC49622Gn.CENTER;
                } else {
                    z = false;
                    enumC49622Gn = EnumC49622Gn.FLEX_START;
                }
                anonymousClass273A015.A2S(enumC49622Gn);
                AbstractC165607oQ.A1K(c26uA013, anonymousClass273A015);
                C2HE c2heA0o5 = AbstractC165607oQ.A0o(c41681s6, false);
                c2heA0o5.A2O(i2 == 0 ? Layout.Alignment.ALIGN_CENTER : Layout.Alignment.ALIGN_NORMAL);
                EnumC45451zD enumC45451zD5 = EnumC45451zD.A03;
                AbstractC165617oR.A1H(c2heA0o5, enumC45451zD5);
                AbstractC93744aC.A1E(c2heA0o5, (charSequenceA013 == null || charSequenceA013.length() == 0) ? EnumC45451zD.A04 : EnumC45451zD.A05);
                c2heA0o5.A2q(charSequenceA00);
                c2heA0o5.A2b();
                c2heA0o5.A2V();
                c2heA0o5.A2p(migColorScheme);
                c2heA0o5.A2H(true);
                AbstractC165607oQ.A1L(c26uA013, c2heA0o5);
                c26uA013.A2S(z ? EnumC49622Gn.CENTER : EnumC49622Gn.FLEX_START);
                anonymousClass273A014.A2P(c26uA013.A00);
                anonymousClass273A014.A2S(z ? EnumC49622Gn.CENTER : EnumC49622Gn.FLEX_START);
                AbstractC165607oQ.A1K(c26uA01, anonymousClass273A014);
                C22766ArI c22766ArIA2N2 = null;
                if (z2 && ((l = c142566lf.A0E) != null || c142566lf.A0F != null)) {
                    AnonymousClass273 anonymousClass273A016 = AbstractC474926y.A01(c41681s6, null);
                    anonymousClass273A016.A2U();
                    if (l != null) {
                        C22765ArH c22765ArHA053 = C22766ArI.A05(c41681s6);
                        c22765ArHA053.A2T(c142566lf.A0I);
                        c22765ArHA053.A2L("");
                        A07(c22765ArHA053, c41681s6, c142566lf.A0J);
                        c22765ArHA053.A2R(migColorScheme);
                        c1gbA2N2 = c22765ArHA053.A2N();
                    }
                    anonymousClass273A016.A2P(c1gbA2N2);
                    if (c142566lf.A0F != null) {
                        C22765ArH c22765ArHA054 = C22766ArI.A05(c41681s6);
                        c22765ArHA054.A2T(c142566lf.A0K);
                        c22765ArHA054.A2L("");
                        A07(c22765ArHA054, c41681s6, c142566lf.A0L);
                        c22765ArHA054.A2R(migColorScheme);
                        c22765ArHA054.A0w(10.0f);
                        c22766ArIA2N2 = c22765ArHA054.A2N();
                    }
                    anonymousClass273A016.A2P(c22766ArIA2N2);
                    AbstractC93744aC.A1E(anonymousClass273A016, EnumC45451zD.A04);
                    AbstractC165617oR.A1H(anonymousClass273A016, enumC45451zD5);
                    c1gbA2N2 = anonymousClass273A016.A00;
                }
                c26uA01.A2P(c1gbA2N2);
                AbstractC165617oR.A1G(c26uA01, EnumC45451zD.A04);
            }
        }
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A05, this.A04, this.A03, this.A00, Boolean.valueOf(this.A06), this.A02};
    }
}
