package p000X;

import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.ViewOutlineProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.msys.thread.composer.plugin.replacement.event.ComposerBlockImpressionEvent;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.composer.replacement.event.CtaClickEvent;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Q5 */
/* loaded from: classes5.dex */
public final class C9Q5 extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;
    public C89744Gn A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C5NW A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C142566lf A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C147186tn A05;

    public C9Q5() {
        super("ComposerReplacementComponent");
    }

    public static C89744Gn A05(C41681s6 c41681s6, String str) {
        return c41681s6.A0G(C9Q5.class, "ComposerReplacementComponent", new Object[]{str}, -1755229903);
    }

    public static C195339Jg A06(C41681s6 c41681s6) {
        C9Q5 c9q5 = new C9Q5();
        C195339Jg c195339Jg = new C195339Jg(c9q5, c41681s6, 0, 0);
        c195339Jg.A03 = new String[]{"clientBannerModel", "colorSchemeLayout", "composerReplacementType", "fbUserSession", "mdsBoltTheme"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(5);
        c195339Jg.A02 = bitSetA1D;
        c195339Jg.A01 = c9q5;
        c195339Jg.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c195339Jg;
    }

    public static final void A07(C41681s6 c41681s6, @Prop C142566lf c142566lf, String str) {
        C1GB c1gb;
        C89744Gn c89744Gn;
        AbstractC93754aD.A1K(c41681s6, str);
        CtaClickEvent ctaClickEventA00 = AbstractC202649jM.A00(str);
        if (ctaClickEventA00 == null || (c1gb = c41681s6.A02) == null || (c89744Gn = ((C9Q5) c1gb).A02) == null) {
            return;
        }
        C170877yM.A00(c89744Gn, ctaClickEventA00);
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        C89744Gn c89744Gn2;
        int i = c89744Gn.A01;
        if (i == -1755229903) {
            C1GF c1gf = c89744Gn.A00;
            A07(c1gf.A00, ((C9Q5) c1gf.A01).A04, (String) c89744Gn.A03[0]);
            return null;
        }
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 2032563062) {
            C1GF c1gf2 = c89744Gn.A00;
            C4AQ c4aq = c1gf2.A01;
            C41681s6 c41681s6 = c1gf2.A00;
            C9Q5 c9q5 = (C9Q5) c4aq;
            C9QD c9qd = (C9QD) c41681s6.A0J(AbstractC165617oR.A0K(c41681s6));
            int i2 = c9q5.A00;
            C142566lf c142566lf = c9q5.A04;
            boolean z = c9qd.A00;
            C24750yX.A0G(c142566lf, 2);
            if (!z) {
                HeterogeneousMap heterogeneousMapA00 = c142566lf.A00();
                InterfaceC21899AcJ interfaceC21899AcJ = (InterfaceC21899AcJ) heterogeneousMapA00.A00(C9I7.A01);
                EnumC198489Zf enumC198489Zf = interfaceC21899AcJ instanceof C9I7 ? ((C9I7) interfaceC21899AcJ).A00 : null;
                C1GB c1gb = c41681s6.A02;
                if (c1gb != null && (c89744Gn2 = ((C9Q5) c1gb).A02) != null) {
                    Long l = c142566lf.A0H;
                    String str = c142566lf.A0V;
                    ComposerBlockImpressionEvent composerBlockImpressionEvent = new ComposerBlockImpressionEvent();
                    composerBlockImpressionEvent.A05 = str;
                    composerBlockImpressionEvent.A02 = heterogeneousMapA00;
                    composerBlockImpressionEvent.A00 = i2;
                    composerBlockImpressionEvent.A01 = enumC198489Zf;
                    composerBlockImpressionEvent.A03 = l;
                    composerBlockImpressionEvent.A04 = str;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C170877yM.A00(c89744Gn2, composerBlockImpressionEvent);
                    if (c41681s6.A02 != null) {
                        AbstractC165617oR.A1M(c41681s6, AbstractC93744aC.A1a(true), Integer.MIN_VALUE);
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x00e5  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        boolean z;
        C2H9 c2h9A2N;
        C1GB c1gbA0X;
        ImmutableList.Builder builder;
        String str;
        String str2;
        int i;
        InterfaceC22344Ak5 interfaceC22344Ak5;
        C03R c03rA17;
        CharSequence text;
        CharSequence charSequence;
        FbUserSession fbUserSession = this.A01;
        int i2 = this.A00;
        C142566lf c142566lf = this.A04;
        C5NW c5nw = this.A03;
        C147186tn c147186tn = this.A05;
        String strA0O = c41681s6.A0O();
        FbUserSession fbUserSession2 = this.A01;
        C142566lf c142566lf2 = this.A04;
        C5NW c5nw2 = this.A03;
        C201469hF c201469hF = new C201469hF();
        c201469hF.A03 = strA0O;
        c201469hF.A00 = fbUserSession2;
        c201469hF.A02 = c142566lf2;
        c201469hF.A01 = c5nw2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        CharSequence charSequenceA00 = (CharSequence) c41681s6.A0N(c201469hF, strA0O, 0);
        if (charSequenceA00 == null) {
            FbUserSession fbUserSession3 = this.A01;
            C142566lf c142566lf3 = this.A04;
            C5NW c5nw3 = this.A03;
            C18Q.A0W(fbUserSession3, c142566lf3, c5nw3);
            CharSequence charSequence2 = c142566lf3.A0B;
            charSequenceA00 = null;
            if (charSequence2 != null) {
                InterfaceC1519178w interfaceC1519178w = c142566lf3.A09;
                if (!(interfaceC1519178w instanceof InterfaceC22344Ak5) || (interfaceC22344Ak5 = (InterfaceC22344Ak5) interfaceC1519178w) == null) {
                    charSequenceA00 = charSequence2;
                } else {
                    ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(c5nw3.A00.AwF());
                    C22897AtV c22897AtV = new C22897AtV(5, interfaceC22344Ak5, c142566lf3, fbUserSession3, c41681s6);
                    if (interfaceC22344Ak5 instanceof InterfaceC22343Ak4) {
                        text = AbstractC165607oQ.A09(c41681s6).getString(((InterfaceC22343Ak4) interfaceC22344Ak5).BId());
                    } else if (interfaceC22344Ak5 instanceof AnonymousClass859) {
                        text = ((AnonymousClass859) interfaceC22344Ak5).getText();
                    } else {
                        if (interfaceC22344Ak5 instanceof InterfaceC22342Ak3) {
                            c03rA17 = C18N.A17(null, charSequence2);
                        } else {
                            if (!(interfaceC22344Ak5 instanceof BWF)) {
                                throw C18N.A16();
                            }
                            c03rA17 = C18N.A17(charSequence2, null);
                        }
                        CharSequence charSequence3 = (CharSequence) c03rA17.first;
                        charSequence = (CharSequence) c03rA17.second;
                        C0DK c0dk = new C0DK(C18N.A0F(c41681s6.A0C), new SpannableStringBuilder());
                        c0dk.A03(charSequence3);
                        if (charSequence != null) {
                            c0dk.A03(c142566lf3.A01 == 21 ? "\n" : "\u00a0");
                            c0dk.A05(foregroundColorSpan, 17);
                            AbstractC165617oR.A15(c0dk, charSequence, c22897AtV, 17);
                            c0dk.A01();
                        }
                        charSequenceA00 = c0dk.A00();
                    }
                    c03rA17 = C18N.A17(charSequence2, text);
                    CharSequence charSequence32 = (CharSequence) c03rA17.first;
                    charSequence = (CharSequence) c03rA17.second;
                    C0DK c0dk2 = new C0DK(C18N.A0F(c41681s6.A0C), new SpannableStringBuilder());
                    c0dk2.A03(charSequence32);
                    if (charSequence != null) {
                    }
                    charSequenceA00 = c0dk2.A00();
                }
            }
            c41681s6.A0U(c201469hF, charSequenceA00, strA0O, 0);
        }
        AbstractC93764aE.A0k(1, fbUserSession, c142566lf, c5nw);
        C24750yX.A0G(c147186tn, 5);
        MigColorScheme migColorScheme = c5nw.A00;
        AbstractC63432tz abstractC63432tzA00 = null;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A2U();
        Integer num = c147186tn.A04;
        c26uA01.A15(num != null ? num.intValue() : migColorScheme.BHB());
        c26uA01.A0T();
        CharSequence charSequenceA01 = c142566lf.A01();
        if (charSequenceA01 != null) {
            z = AbstractC18130li.A0Q(charSequenceA01);
        }
        C2H9 c2h9A2N2 = null;
        if (z || charSequenceA01 == null) {
            c2h9A2N = null;
        } else {
            C2HE c2heA05 = C2H9.A05(c41681s6, 0);
            c2heA05.A2Q();
            c2heA05.A2v(false);
            c2heA05.A2H(true);
            c2heA05.A2D(true);
            c2heA05.A2q(charSequenceA01);
            c2heA05.A2o(i2 == 2 ? C29T.A05 : C29T.A03);
            c2heA05.A2V();
            c2heA05.A2p(migColorScheme);
            c2heA05.A10(i2 == 10 ? AbstractC165607oQ.A02(EnumC45451zD.A03) : 0.0f);
            c2h9A2N = c2heA05.A2N();
        }
        c26uA01.A2P(c2h9A2N);
        CharSequence charSequence4 = c142566lf.A0B;
        if (charSequence4 != null && !AbstractC18130li.A0Q(charSequence4)) {
            C2HE c2heA052 = C2H9.A05(c41681s6, 0);
            c2heA052.A2Q();
            c2heA052.A2v(false);
            c2heA052.A2H(true);
            c2heA052.A2q(charSequenceA00);
            c2heA052.A2o(i2 != 10 ? i2 != 23 ? C29T.A04 : C29T.A03 : C29T.A02);
            c2heA052.A2V();
            c2heA052.A2p(migColorScheme);
            c2heA052.A2Q();
            c2heA052.A10(i2 == 10 ? AbstractC165607oQ.A02(EnumC45451zD.A03) : 0.0f);
            c2heA052.A0x((c142566lf.A09 == null || c142566lf.A01 != 4) ? 0.0f : AbstractC165607oQ.A00());
            c2heA052.A2s(true);
            c2h9A2N2 = c2heA052.A2N();
        }
        c26uA01.A2P(c2h9A2N2);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.HORIZONTAL;
        EnumC45451zD enumC45451zD = EnumC45451zD.A05;
        C18O.A13(c26uA01, enumC45451zD, anonymousClass277);
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.VERTICAL;
        Long l = c142566lf.A0E;
        c26uA01.A1t(anonymousClass2772, (l == null && c142566lf.A0F == null && i2 != 10) ? EnumC45451zD.A03.A00() : enumC45451zD.A00());
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A04;
        c26uA01.A0l(AbstractC165607oQ.A02(enumC45451zD2));
        c26uA01.A1T(ViewOutlineProvider.BOUNDS);
        if (l != null && c142566lf.A0F != null && c142566lf.A0G != null) {
            builder = ImmutableList.builder();
            String str3 = c142566lf.A0J;
            C24750yX.A0C(str3);
            String str4 = c142566lf.A0I;
            C24750yX.A0C(str4);
            builder.add((Object) AbstractC27700D0k.A01(c41681s6, migColorScheme, str3, str4, c142566lf.A02));
            String str5 = c142566lf.A0L;
            C24750yX.A0C(str5);
            String str6 = c142566lf.A0K;
            C24750yX.A0C(str6);
            builder.add((Object) AbstractC27700D0k.A01(c41681s6, migColorScheme, str5, str6, c142566lf.A03));
            str = c142566lf.A0N;
            C24750yX.A0C(str);
            str2 = c142566lf.A0M;
            C24750yX.A0C(str2);
            i = c142566lf.A04;
        } else {
            if (c142566lf.A02() != C0RG.A01) {
                C26u c26uA012 = C26D.A01(c41681s6, null, 0);
                AbstractC63432tz abstractC63432tzA002 = null;
                if (l != null) {
                    String str7 = c142566lf.A0J;
                    C24750yX.A0C(str7);
                    String str8 = c142566lf.A0I;
                    C24750yX.A0C(str8);
                    abstractC63432tzA00 = AbstractC27700D0k.A00(fbUserSession, c41681s6, migColorScheme, str7, str8, c142566lf.A02);
                }
                c26uA012.A2P(abstractC63432tzA00);
                if (c142566lf.A0F != null) {
                    String str9 = c142566lf.A0L;
                    C24750yX.A0C(str9);
                    String str10 = c142566lf.A0K;
                    C24750yX.A0C(str10);
                    abstractC63432tzA002 = AbstractC27700D0k.A00(fbUserSession, c41681s6, migColorScheme, str9, str10, c142566lf.A03);
                }
                c1gbA0X = AbstractC165607oQ.A0X(c26uA012, abstractC63432tzA002);
                c26uA01.A2P(c1gbA0X);
                c26uA01.A1d(c41681s6.A0E(C9Q5.class, "ComposerReplacementComponent", 2032563062));
                return c26uA01.A00;
            }
            builder = ImmutableList.builder();
            String str11 = c142566lf.A0J;
            C24750yX.A0C(str11);
            String str12 = c142566lf.A0I;
            C24750yX.A0C(str12);
            builder.add((Object) AbstractC27700D0k.A01(c41681s6, migColorScheme, str11, str12, c142566lf.A02));
            str = c142566lf.A0L;
            C24750yX.A0C(str);
            str2 = c142566lf.A0K;
            C24750yX.A0C(str2);
            i = c142566lf.A03;
        }
        builder.add((Object) AbstractC27700D0k.A01(c41681s6, migColorScheme, str, str2, i));
        C83P c83pA05 = C83O.A05(c41681s6);
        c83pA05.A2S(builder.build());
        c83pA05.A2P(AbstractC165607oQ.A02(enumC45451zD));
        c83pA05.A2R(AbstractC165607oQ.A02(enumC45451zD));
        c83pA05.A1z(anonymousClass2772, enumC45451zD2.sizeRes);
        c83pA05.A1z(anonymousClass277, enumC45451zD.sizeRes);
        c1gbA0X = c83pA05.A2N();
        c26uA01.A2P(c1gbA0X);
        c26uA01.A1d(c41681s6.A0E(C9Q5.class, "ComposerReplacementComponent", 2032563062));
        return c26uA01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C9QD();
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A04, this.A05, Integer.valueOf(this.A00), this.A01, this.A03};
    }
}
