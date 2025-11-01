package p000X;

import android.content.res.Resources;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.ViewOutlineProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.integrity.frx.model.FeedbackPage;
import com.facebook.messaging.integrity.frx.model.FeedbackTag;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* renamed from: X.Ey9 */
/* loaded from: classes7.dex */
public final class C32049Ey9 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A01;

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public GSA A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FeedbackPage A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A05;

    public C32049Ey9() {
        super("FeedbackComponent");
    }

    public static final C25449Bwn A05(FbUserSession fbUserSession, C41681s6 c41681s6, C89744Gn c89744Gn, MigColorScheme migColorScheme, String str, boolean z) {
        BXU bxuA05 = C25449Bwn.A05(c41681s6);
        bxuA05.A01.A00 = fbUserSession;
        bxuA05.A02.set(0);
        AbstractC165617oR.A1J(bxuA05, EnumC45451zD.A05, AnonymousClass277.RIGHT);
        AbstractC165617oR.A1G(bxuA05, EnumC45451zD.A04);
        C25449Bwn c25449Bwn = bxuA05.A01;
        c25449Bwn.A02 = str;
        bxuA05.A02.set(1);
        c25449Bwn.A04 = z;
        c25449Bwn.A03 = true;
        bxuA05.A1a(c89744Gn);
        bxuA05.A01.A01 = migColorScheme;
        AbstractC88894Cm.A00(bxuA05.A02, bxuA05.A03);
        bxuA05.A0D();
        C25449Bwn c25449Bwn2 = bxuA05.A01;
        C24750yX.A0C(c25449Bwn2);
        return c25449Bwn2;
    }

    public static void A06(FbUserSession fbUserSession, C4KA c4ka, C41681s6 c41681s6, MigColorScheme migColorScheme, Iterator it) {
        FeedbackTag feedbackTag = (FeedbackTag) it.next();
        String str = feedbackTag.A03;
        C24750yX.A0C(str);
        c4ka.A2P(A05(fbUserSession, c41681s6, c41681s6.A0G(C32049Ey9.class, "FeedbackComponent", new Object[]{feedbackTag}, 1032199377), migColorScheme, str, feedbackTag.A05));
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 1032199377) {
            C4AQ c4aq = c89744Gn.A00.A01;
            FeedbackTag feedbackTag = (FeedbackTag) c89744Gn.A03[0];
            C32049Ey9 c32049Ey9 = (C32049Ey9) c4aq;
            FeedbackPage feedbackPage = c32049Ey9.A04;
            GSA gsa = c32049Ey9.A03;
            C18P.A1J(feedbackPage, feedbackTag);
            if (gsa != null) {
                ImmutableList immutableList = feedbackPage.A00;
                C24750yX.A0C(immutableList);
                gsa.A06(feedbackTag, immutableList);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:183:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x03f1  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        boolean z;
        boolean z2;
        C1GB c1gbA2N;
        C26T c26t;
        Object next;
        boolean z3;
        boolean z4;
        C25098BqR c25098BqR;
        C26u c26uA01;
        List listA0t;
        ImmutableList immutableList;
        FeedbackTag feedbackTag;
        CharSequence charSequenceA0M;
        int i;
        CharSequence spannableString;
        C0DK c0dkA0H;
        FeedbackTag feedbackTag2;
        String strA0k;
        int iB7S;
        C32064EyO c32064EyO = (C32064EyO) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A00;
        C1GB c1gb = this.A01;
        C1GB c1gb2 = this.A02;
        FeedbackPage feedbackPage = this.A04;
        MigColorScheme migColorScheme = this.A05;
        GSA gsa = this.A03;
        boolean z5 = c32064EyO.A00;
        C18P.A1I(fbUserSession, c1gb);
        AbstractC22361AkM.A0y(3, c1gb2, feedbackPage, migColorScheme);
        C272118f.A01(67132);
        C271918d c271918dA00 = C271918d.A00(100058);
        if (C18N.A1X(C1CO.A08(), 36316224820358082L)) {
            z = true;
            if ((gsa != null ? gsa.A02 : null) != EnumC113335Tj.A04) {
            }
        } else {
            z = false;
        }
        if (C18N.A1X(C1CO.A08(), 36316697266761061L)) {
            if ((gsa != null ? gsa.A02 : null) == EnumC113335Tj.A12) {
            }
        } else {
            z2 = z;
        }
        String strA0k2 = C18O.A0k(C1CO.A08(), 36879174773900219L);
        String strA0k3 = C18O.A0k(C1CO.A08(), 36879647220237275L);
        ImmutableList immutableList2 = feedbackPage.A00;
        C24750yX.A0C(immutableList2);
        GDJ gdj = new GDJ(immutableList2);
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        if (z5) {
            c1gb2 = c1gb;
        }
        c26uA012.A2P(c1gb2);
        if (feedbackPage.A09) {
            c26uA01 = C26D.A01(c41681s6, null, 0);
            ECL.A0K(c26uA01, c41681s6);
        } else {
            C22826AsK c22826AsKA05 = C22827AsL.A05(c41681s6);
            c22826AsKA05.A0K();
            AbstractC22353AkE.A1G(c22826AsKA05, migColorScheme);
            c22826AsKA05.A01.A01 = new C34545GbI(c41681s6, 0);
            C26u c26uA013 = C26D.A01(c41681s6, null, 0);
            String str = feedbackPage.A07;
            String str2 = feedbackPage.A06;
            C24750yX.A0G(c271918dA00.get(), 7);
            if (str == null || str.length() == 0) {
                c1gbA2N = null;
            } else {
                BZN bznA05 = C25422BwM.A05(c41681s6);
                bznA05.A2P(fbUserSession);
                bznA05.A2Q(migColorScheme);
                AbstractC93744aC.A1E(bznA05, EnumC45451zD.A07);
                AbstractC165617oR.A1G(bznA05, EnumC45451zD.A04);
                bznA05.A2R(str);
                bznA05.A01.A01 = 2;
                if (str2 != null && str2.length() != 0) {
                    String str3 = feedbackPage.A04;
                    if (str3 != null && str3.length() != 0) {
                        Resources resourcesA0E = AbstractC22358AkJ.A0E(c41681s6);
                        EOI eoi = new EOI(str3, gsa, 2);
                        if (str3.length() == 0) {
                            spannableString = str2;
                        } else {
                            if (z2) {
                                strA0k = AbstractC10760Rg.A0M(resourcesA0E.getString(2132022966), '\n');
                                iB7S = migColorScheme.AwF();
                            } else {
                                strA0k = AbstractC93744aC.A0k(resourcesA0E, 2132022967);
                                iB7S = migColorScheme.B7S();
                            }
                            spannableString = C34357GJs.A00(resourcesA0E, eoi, str2, strA0k, iB7S);
                        }
                    } else if (z2) {
                        if (feedbackPage.A0A || !gdj.A02() || (feedbackTag2 = gdj.A00) == null || !C24750yX.areEqual(feedbackTag2.A02, "suicide")) {
                            c0dkA0H = AbstractC165637oT.A0H(c41681s6.A0C);
                            c0dkA0H.A03(c41681s6.A0P((gsa != null ? gsa.A02 : null) == EnumC113335Tj.A12 ? 2132022973 : 2132022974));
                            c0dkA0H.A03("\n");
                            c0dkA0H.A03(str2);
                        } else {
                            c0dkA0H = AbstractC165637oT.A0H(c41681s6.A0C);
                            c0dkA0H.A03(c41681s6.A0P(2132022974));
                            c0dkA0H.A03("\n");
                            AbstractC165617oR.A15(c0dkA0H, str2, new ForegroundColorSpan(migColorScheme.Amk()), 18);
                        }
                        spannableString = c0dkA0H.A00();
                    } else {
                        spannableString = new SpannableString(str2);
                    }
                    C25422BwM c25422BwM = bznA05.A01;
                    c25422BwM.A06 = spannableString;
                    c25422BwM.A00 = 6;
                }
                c1gbA2N = bznA05.A2N();
            }
            c26uA013.A2P(c1gbA2N);
            C26u c26uA014 = C26D.A01(c41681s6, null, 0);
            c26uA014.A0K();
            AbstractC22353AkE.A1G(c26uA014, migColorScheme);
            AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
            EnumC25949CKv enumC25949CKv = EnumC25949CKv.WRAP;
            anonymousClass273A00.A00.A03 = enumC25949CKv;
            AnonymousClass277 anonymousClass277 = AnonymousClass277.START;
            EnumC45451zD enumC45451zD = EnumC45451zD.A03;
            C18O.A13(anonymousClass273A00, enumC45451zD, anonymousClass277);
            AnonymousClass277 anonymousClass2772 = AnonymousClass277.END;
            EnumC45451zD enumC45451zD2 = EnumC45451zD.A05;
            C18O.A13(anonymousClass273A00, enumC45451zD2, anonymousClass2772);
            C4GG c4ggA0e = C18N.A0e(immutableList2);
            while (c4ggA0e.hasNext()) {
                A06(fbUserSession, anonymousClass273A00, c41681s6, migColorScheme, c4ggA0e);
            }
            C1GB c1gbA2N2 = anonymousClass273A00.A2N();
            C24750yX.A0C(c1gbA2N2);
            c26uA014.A2P(c1gbA2N2);
            c26uA013.A2O(c26uA014);
            C26u c26uA015 = C26D.A01(c41681s6, null, 0);
            c26uA015.A0K();
            Iterator<E> it = immutableList2.iterator();
            while (true) {
                c26t = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((FeedbackTag) next).A05) {
                    break;
                }
            }
            FeedbackTag feedbackTag3 = (FeedbackTag) next;
            if (feedbackTag3 != null) {
                ImmutableList immutableList3 = feedbackTag3.A00;
                if (!immutableList3.isEmpty()) {
                    String str4 = feedbackTag3.A01;
                    C26u c26uA016 = C26D.A01(c41681s6, null, 0);
                    EnumC45451zD enumC45451zD3 = EnumC45451zD.A04;
                    AbstractC165617oR.A1G(c26uA016, enumC45451zD3);
                    if (str4 != null) {
                        BZN bznA052 = C25422BwM.A05(c41681s6);
                        bznA052.A2P(fbUserSession);
                        bznA052.A2Q(migColorScheme);
                        AbstractC165617oR.A1G(bznA052, enumC45451zD3);
                        bznA052.A2R(str4);
                        bznA052.A01.A01 = 2;
                        c26uA016.A2P(bznA052.A2N());
                    }
                    AnonymousClass273 anonymousClass273A002 = AbstractC474926y.A00(c41681s6);
                    anonymousClass273A002.A00.A03 = enumC25949CKv;
                    C18O.A13(anonymousClass273A002, enumC45451zD, anonymousClass277);
                    C18O.A13(anonymousClass273A002, enumC45451zD2, anonymousClass2772);
                    Iterator<E> it2 = immutableList3.iterator();
                    while (it2.hasNext()) {
                        A06(fbUserSession, anonymousClass273A002, c41681s6, migColorScheme, it2);
                    }
                    c26uA016.A2O(anonymousClass273A002);
                    c26t = c26uA016.A00;
                }
            }
            c26uA015.A2P(c26t);
            c26uA013.A2O(c26uA015);
            c22826AsKA05.A2R(c26uA013.A00);
            c26uA012.A2P(c22826AsKA05.A2N());
            C34357GJs c34357GJs = (C34357GJs) c271918dA00.get();
            if ((gsa != null ? gsa.A02 : null) == EnumC113335Tj.A12) {
                strA0k2 = strA0k3;
            }
            boolean z6 = feedbackPage.A0A;
            if (z6 || !gdj.A02()) {
                z3 = false;
            } else {
                z3 = true;
                FeedbackTag feedbackTag4 = gdj.A00;
                if (feedbackTag4 != null) {
                    z4 = true;
                    if (!C24750yX.areEqual(feedbackTag4.A02, "suicide")) {
                    }
                    String strA0P = feedbackPage.A05;
                    if (z6) {
                        i = (strA0P == null || strA0P.length() == 0) ? 2132026242 : 2132026217;
                        C24750yX.A0F(strA0P);
                        Gw5 gw5 = new Gw5(fbUserSession, gsa, feedbackPage, z6);
                        String str5 = feedbackPage.A02;
                        if (z2) {
                            boolean zContains = false;
                            List listA0x = AbstractC93744aC.A0x(strA0k2, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
                            if (listA0x.isEmpty()) {
                                listA0t = C17700kr.A00;
                                String[] strArrA1b = C18N.A1b(listA0t, 0);
                                List listA1H = AbstractC16250gj.A1H(Arrays.copyOf(strArrA1b, strArrA1b.length));
                                immutableList = gdj.A01;
                                if (immutableList != null) {
                                    feedbackTag = gdj.A00;
                                    if (feedbackTag != null) {
                                    }
                                    boolean zA02 = gdj.A02();
                                    if (gsa != null) {
                                    }
                                    if (zContains) {
                                    }
                                }
                            } else {
                                ListIterator listIteratorA0z = AbstractC93744aC.A0z(listA0x);
                                while (listIteratorA0z.hasPrevious()) {
                                    if (C18P.A09(listIteratorA0z) != 0) {
                                        listA0t = C18P.A0t(listA0x, listIteratorA0z);
                                        break;
                                    }
                                }
                                listA0t = C17700kr.A00;
                                String[] strArrA1b2 = C18N.A1b(listA0t, 0);
                                List listA1H2 = AbstractC16250gj.A1H(Arrays.copyOf(strArrA1b2, strArrA1b2.length));
                                immutableList = gdj.A01;
                                if (immutableList != null || immutableList.isEmpty()) {
                                    feedbackTag = gdj.A00;
                                    if (feedbackTag != null) {
                                        zContains = listA1H2.contains(feedbackTag.A02);
                                    }
                                } else {
                                    C4GG c4ggA0e2 = C18N.A0e(immutableList);
                                    while (true) {
                                        if (!c4ggA0e2.hasNext()) {
                                            break;
                                        }
                                        if (listA1H2.contains(((FeedbackTag) c4ggA0e2.next()).A02)) {
                                            zContains = true;
                                            break;
                                        }
                                    }
                                }
                                boolean zA022 = gdj.A02();
                                String strA01 = gsa != null ? "" : c34357GJs.A01(gsa.A02);
                                if (zContains) {
                                    if (zA022) {
                                        charSequenceA0M = AbstractC10760Rg.A0M(c41681s6.A0P(2132018114), '\n');
                                    }
                                    c25098BqR = new C25098BqR(null, C29V.A0B, gw5, EnumC94054aj.A02, migColorScheme, strA0P, null, null, charSequenceA0M, z3);
                                } else {
                                    if (zA022) {
                                        Resources resourcesA0E2 = AbstractC22358AkJ.A0E(c41681s6);
                                        EOI eoi2 = new EOI(strA01, gsa, 1);
                                        charSequenceA0M = str5;
                                        if (str5 != null) {
                                            int length = str5.length();
                                            charSequenceA0M = str5;
                                            if (length != 0) {
                                                charSequenceA0M = str5;
                                                if (strA01.length() != 0) {
                                                    charSequenceA0M = C34357GJs.A00(resourcesA0E2, eoi2, str5, AbstractC10760Rg.A0M(resourcesA0E2.getString(2132022966), '\n'), migColorScheme.AwF());
                                                }
                                            }
                                        }
                                    } else {
                                        charSequenceA0M = null;
                                    }
                                    c25098BqR = new C25098BqR(null, C29V.A0B, gw5, EnumC94054aj.A02, migColorScheme, strA0P, null, null, charSequenceA0M, z3);
                                }
                            }
                        } else {
                            c25098BqR = new C25098BqR(null, z4 ? C29V.A06 : C29V.A0B, gw5, EnumC94054aj.A02, migColorScheme, strA0P, null, null, str5, z3);
                        }
                        c26uA01 = C26D.A01(c41681s6, null, 0);
                        c26uA01.A0L();
                        c26uA01.A2P(c25098BqR);
                        AbstractC22353AkE.A1G(c26uA01, migColorScheme);
                        c26uA01.A0l(AbstractC22353AkE.A02());
                        c26uA01.A1T(ViewOutlineProvider.BOUNDS);
                    }
                    strA0P = c41681s6.A0P(i);
                    C24750yX.A0F(strA0P);
                    Gw5 gw52 = new Gw5(fbUserSession, gsa, feedbackPage, z6);
                    String str52 = feedbackPage.A02;
                    if (z2) {
                    }
                    c26uA01 = C26D.A01(c41681s6, null, 0);
                    c26uA01.A0L();
                    c26uA01.A2P(c25098BqR);
                    AbstractC22353AkE.A1G(c26uA01, migColorScheme);
                    c26uA01.A0l(AbstractC22353AkE.A02());
                    c26uA01.A1T(ViewOutlineProvider.BOUNDS);
                }
            }
            z4 = false;
            String strA0P2 = feedbackPage.A05;
            if (z6) {
            }
            strA0P2 = c41681s6.A0P(i);
            C24750yX.A0F(strA0P2);
            Gw5 gw522 = new Gw5(fbUserSession, gsa, feedbackPage, z6);
            String str522 = feedbackPage.A02;
            if (z2) {
            }
            c26uA01 = C26D.A01(c41681s6, null, 0);
            c26uA01.A0L();
            c26uA01.A2P(c25098BqR);
            AbstractC22353AkE.A1G(c26uA01, migColorScheme);
            c26uA01.A0l(AbstractC22353AkE.A02());
            c26uA01.A1T(ViewOutlineProvider.BOUNDS);
        }
        c26uA012.A2P(c26uA01.A00);
        C26T c26t2 = c26uA012.A00;
        C24750yX.A0F(c26t2);
        return c26t2;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C32064EyO();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        ((C32064EyO) abstractC64162vT).A00 = true;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A05, this.A03, this.A00, this.A04, this.A01, this.A02};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C32049Ey9 c32049Ey9 = (C32049Ey9) super.makeShallowCopy();
        C1GB c1gb = c32049Ey9.A01;
        c32049Ey9.A01 = c1gb != null ? c1gb.makeShallowCopy() : null;
        C1GB c1gb2 = c32049Ey9.A02;
        c32049Ey9.A02 = c1gb2 != null ? c1gb2.makeShallowCopy() : null;
        return c32049Ey9;
    }
}
