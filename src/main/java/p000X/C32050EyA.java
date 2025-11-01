package p000X;

import android.graphics.drawable.Drawable;
import android.view.ViewOutlineProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.integrity.frx.model.FeedbackTag;
import com.facebook.messaging.integrity.frx.model.MarketplaceFeedbackPage;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.HashBiMap;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.EyA */
/* loaded from: classes7.dex */
public final class C32050EyA extends AbstractC63432tz {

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
    public MarketplaceFeedbackPage A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A05;

    public C32050EyA() {
        super("MarketplaceFeedbackComponent");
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

    public static final C25422BwM A06(FbUserSession fbUserSession, C41681s6 c41681s6, MigColorScheme migColorScheme, String str, String str2, boolean z) {
        if (str == null || str.length() == 0 || !z) {
            return null;
        }
        BZN bznA05 = C25422BwM.A05(c41681s6);
        bznA05.A2P(fbUserSession);
        bznA05.A2Q(migColorScheme);
        AbstractC93744aC.A1E(bznA05, EnumC45451zD.A07);
        AbstractC165617oR.A1G(bznA05, EnumC45451zD.A04);
        bznA05.A2R(str);
        C25422BwM c25422BwM = bznA05.A01;
        c25422BwM.A01 = 2;
        if (str2 != null && str2.length() != 0) {
            c25422BwM.A06 = str2;
            c25422BwM.A00 = 4;
        }
        return bznA05.A2N();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        Object next;
        switch (c89744Gn.A01) {
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case 1032199377:
                C4AQ c4aq = c89744Gn.A00.A01;
                FeedbackTag feedbackTag = (FeedbackTag) c89744Gn.A03[0];
                C32050EyA c32050EyA = (C32050EyA) c4aq;
                MarketplaceFeedbackPage marketplaceFeedbackPage = c32050EyA.A04;
                GSA gsa = c32050EyA.A03;
                C18P.A1J(marketplaceFeedbackPage, feedbackTag);
                if (gsa != null) {
                    ImmutableList immutableList = marketplaceFeedbackPage.A00;
                    C24750yX.A0C(immutableList);
                    gsa.A06(feedbackTag, immutableList);
                    return null;
                }
                return null;
            case 1079693837:
                C4AQ c4aq2 = c89744Gn.A00.A01;
                int i = ((C33697Fu0) obj).A00;
                C32050EyA c32050EyA2 = (C32050EyA) c4aq2;
                MarketplaceFeedbackPage marketplaceFeedbackPage2 = c32050EyA2.A04;
                GSA gsa2 = c32050EyA2.A03;
                C24750yX.A0G(marketplaceFeedbackPage2, 1);
                ImmutableList immutableList2 = marketplaceFeedbackPage2.A00;
                C24750yX.A0C(immutableList2);
                Object objA0h = AbstractC93744aC.A0h(AbstractC33507Fqm.A00.BUa(), i);
                if (objA0h == null) {
                    objA0h = "";
                }
                Iterator<E> it = immutableList2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((FeedbackTag) next).A02.equals(objA0h)) {
                        }
                    } else {
                        next = null;
                    }
                }
                FeedbackTag feedbackTag2 = (FeedbackTag) next;
                if (feedbackTag2 != null && gsa2 != null) {
                    gsa2.A06(feedbackTag2, immutableList2);
                    return null;
                }
                return null;
            case 1152186702:
                C41681s6 c41681s6 = c89744Gn.A00.A00;
                Object obj2 = c89744Gn.A03[0];
                boolean zA0Q = C24750yX.A0Q(0, c41681s6, obj2);
                if (c41681s6.A02 != null) {
                    c41681s6.A0T(AbstractC165627oS.A0W(obj2, zA0Q ? 1 : 0), "updateState:MarketplaceFeedbackComponent.setTxnReportStatus");
                    return null;
                }
                return null;
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:144:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0335 A[PHI: r18
      0x0335: PHI (r18v3 boolean) = (r18v1 boolean), (r18v4 boolean) binds: [B:145:0x0333, B:143:0x032c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0126  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        float f;
        String str;
        C1GB c1gbA2N;
        C26T c26t;
        C26u c26uA01;
        C32086Eyk c32086Eyk = (C32086Eyk) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A00;
        C1GB c1gb = this.A01;
        C1GB c1gb2 = this.A02;
        MarketplaceFeedbackPage marketplaceFeedbackPage = this.A04;
        MigColorScheme migColorScheme = this.A05;
        GSA gsa = this.A03;
        boolean z = c32086Eyk.A01;
        EnumC32438FKf enumC32438FKf = c32086Eyk.A00;
        C24750yX.A0G(fbUserSession, 1);
        AbstractC22361AkM.A0y(3, c1gb2, marketplaceFeedbackPage, migColorScheme);
        C24750yX.A0G(enumC32438FKf, 8);
        C271918d c271918dA00 = C271918d.A00(67131);
        C26u c26uA00 = C26D.A00(c41681s6);
        if (z) {
            c1gb2 = c1gb;
        }
        c26uA00.A2P(c1gb2);
        if (marketplaceFeedbackPage.A09) {
            c26uA01 = C26D.A00(c41681s6);
            ECL.A0K(c26uA01, c41681s6);
        } else {
            boolean z2 = marketplaceFeedbackPage.A0B;
            C26u c26uA002 = C26D.A00(c41681s6);
            String strA0u = marketplaceFeedbackPage.A07;
            if (z2) {
                Object obj = marketplaceFeedbackPage.A05;
                if (obj == null) {
                    obj = 2132025169;
                }
                String strA0u2 = AbstractC165617oR.A0u(c41681s6, obj, 2132025166);
                String strA0u3 = AbstractC165617oR.A0u(c41681s6, c41681s6.A0P(2132022450), 2132025165);
                c271918dA00.get();
                c26uA002.A2P(A06(fbUserSession, c41681s6, migColorScheme, strA0u2, strA0u3, true));
                C26u c26uA003 = C26D.A00(c41681s6);
                c26uA003.A0K();
                C26u c26uA004 = C26D.A00(c41681s6);
                AbstractC165617oR.A1G(c26uA004, EnumC45451zD.A04);
                AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
                anonymousClass273A00.A00.A03 = EnumC25949CKv.WRAP;
                C18O.A13(anonymousClass273A00, EnumC45451zD.A03, AnonymousClass277.START);
                C18O.A13(anonymousClass273A00, EnumC45451zD.A05, AnonymousClass277.END);
                String strA0P = c41681s6.A0P(2132025168);
                EnumC32438FKf enumC32438FKf2 = EnumC32438FKf.A04;
                anonymousClass273A00.A2P(A05(fbUserSession, c41681s6, c41681s6.A0G(C32050EyA.class, "MarketplaceFeedbackComponent", new Object[]{enumC32438FKf2}, 1152186702), migColorScheme, strA0P, C18O.A1W(enumC32438FKf, enumC32438FKf2)));
                String strA0P2 = c41681s6.A0P(2132025167);
                EnumC32438FKf enumC32438FKf3 = EnumC32438FKf.A03;
                anonymousClass273A00.A2P(A05(fbUserSession, c41681s6, c41681s6.A0G(C32050EyA.class, "MarketplaceFeedbackComponent", new Object[]{enumC32438FKf3}, 1152186702), migColorScheme, strA0P2, C18O.A1W(enumC32438FKf, enumC32438FKf3)));
                c26uA004.A2O(anonymousClass273A00);
                c26uA003.A2P(c26uA004.A00);
                c26uA002.A2O(c26uA003);
                strA0u = AbstractC165617oR.A0u(c41681s6, obj, 2132025164);
            }
            String str2 = marketplaceFeedbackPage.A06;
            c271918dA00.get();
            if (z2) {
                boolean z3 = enumC32438FKf != EnumC32438FKf.A02;
                c26uA002.A2P(A06(fbUserSession, c41681s6, migColorScheme, strA0u, str2, z3));
                C26u c26uA005 = C26D.A00(c41681s6);
                c26uA005.A0K();
                AbstractC22353AkE.A1G(c26uA005, migColorScheme);
                C45761zk c45761zk = (C45761zk) C272118f.A01(16710);
                c271918dA00.get();
                boolean z4 = (z2 && enumC32438FKf == EnumC32438FKf.A02) ? false : true;
                C24750yX.A0G(c45761zk, 4);
                if (z4) {
                    ImmutableList immutableList = marketplaceFeedbackPage.A00;
                    C24750yX.A0C(immutableList);
                    C26u c26uA012 = C26D.A01(c41681s6, null, 0);
                    AbstractC165617oR.A1H(c26uA012, EnumC45451zD.A06);
                    AbstractC165617oR.A1G(c26uA012, EnumC45451zD.A03);
                    HashBiMap hashBiMap = AbstractC33507Fqm.A00;
                    FeedbackTag feedbackTag = new GDJ(immutableList).A00;
                    if (feedbackTag == null) {
                        f = 0.0f;
                    } else {
                        String str3 = feedbackTag.A02;
                        C24750yX.A0C(str3);
                        f = ((Number) AbstractC33507Fqm.A00.get(str3)) != null ? r6.intValue() : 0.0f;
                    }
                    EnumC34131dQ enumC34131dQ = EnumC34131dQ.A73;
                    Drawable drawableA0A = c45761zk.A0A(enumC34131dQ, migColorScheme.BM0());
                    Drawable drawableA0A2 = c45761zk.A0A(enumC34131dQ, migColorScheme.AWt());
                    ExE exE = new ExE();
                    C31790EtR c31790EtR = new C31790EtR(exE, c41681s6, 0, 0);
                    c31790EtR.A03 = new String[]{"emptyStarDrawable", "fullStarDrawable", "rating"};
                    BitSet bitSetA1D = AbstractC93734aB.A1D(3);
                    c31790EtR.A02 = bitSetA1D;
                    c31790EtR.A00 = exE;
                    c31790EtR.A01 = c41681s6;
                    bitSetA1D.clear();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    exE.A01 = drawableA0A;
                    bitSetA1D.set(0);
                    exE.A02 = drawableA0A2;
                    bitSetA1D.set(1);
                    exE.A00 = f;
                    bitSetA1D.set(2);
                    c31790EtR.A00.A03 = c41681s6.A0E(C32050EyA.class, "MarketplaceFeedbackComponent", 1079693837);
                    AbstractC88894Cm.A05(c31790EtR.A02, c31790EtR.A03, 3);
                    c31790EtR.A0D();
                    c26uA012.A2P(c31790EtR.A00);
                    FeedbackTag feedbackTag2 = new GDJ(immutableList).A00;
                    if (feedbackTag2 == null || (str = feedbackTag2.A03) == null) {
                        str = "";
                    }
                    C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s6, false);
                    c2heA0o.A2p(migColorScheme);
                    c2heA0o.A2W();
                    c2heA0o.A2V();
                    c2heA0o.A2q(str);
                    c26uA012.A2P(c2heA0o.A2N());
                    c1gbA2N = c26uA012.A2N();
                    C24750yX.A0C(c1gbA2N);
                } else {
                    c1gbA2N = null;
                }
                c26uA005.A2P(c1gbA2N);
                c26uA002.A2O(c26uA005);
                C26u c26uA013 = C26D.A01(c41681s6, null, 0);
                c26uA013.A0K();
                ImmutableList immutableList2 = marketplaceFeedbackPage.A00;
                C24750yX.A0C(immutableList2);
                c271918dA00.get();
                C4GG c4ggA0e = C18N.A0e(immutableList2);
                while (true) {
                    if (!c4ggA0e.hasNext()) {
                        break;
                    }
                    FeedbackTag feedbackTag3 = (FeedbackTag) c4ggA0e.next();
                    if (feedbackTag3.A05) {
                        ImmutableList immutableList3 = feedbackTag3.A00;
                        if (!immutableList3.isEmpty()) {
                            String str4 = feedbackTag3.A01;
                            C26u c26uA014 = C26D.A01(c41681s6, null, 0);
                            EnumC45451zD enumC45451zD = EnumC45451zD.A04;
                            AbstractC165617oR.A1G(c26uA014, enumC45451zD);
                            if (str4 != null) {
                                BZN bznA05 = C25422BwM.A05(c41681s6);
                                bznA05.A2P(fbUserSession);
                                bznA05.A2Q(migColorScheme);
                                AbstractC165617oR.A1G(bznA05, enumC45451zD);
                                bznA05.A2R(str4);
                                bznA05.A01.A01 = 2;
                                c26uA014.A2P(bznA05.A2N());
                            }
                            AnonymousClass273 anonymousClass273A002 = AbstractC474926y.A00(c41681s6);
                            anonymousClass273A002.A00.A03 = EnumC25949CKv.WRAP;
                            C18O.A13(anonymousClass273A002, EnumC45451zD.A03, AnonymousClass277.START);
                            C18O.A13(anonymousClass273A002, EnumC45451zD.A05, AnonymousClass277.END);
                            Iterator<E> it = immutableList3.iterator();
                            while (it.hasNext()) {
                                FeedbackTag feedbackTag4 = (FeedbackTag) it.next();
                                String str5 = feedbackTag4.A03;
                                C24750yX.A0C(str5);
                                anonymousClass273A002.A2P(A05(fbUserSession, c41681s6, c41681s6.A0G(C32049Ey9.class, "FeedbackComponent", new Object[]{feedbackTag4}, 1032199377), migColorScheme, str5, feedbackTag4.A05));
                            }
                            c26uA014.A2O(anonymousClass273A002);
                            c26t = c26uA014.A00;
                        }
                    } else {
                        C24750yX.areEqual(feedbackTag3.A02, "marketplace_5_of_5_rating");
                    }
                }
                c26t = null;
                c26uA013.A2P(c26t);
                c26uA002.A2O(c26uA013);
                C22826AsK c22826AsKA05 = C22827AsL.A05(c41681s6);
                c22826AsKA05.A0K();
                AbstractC22353AkE.A1G(c22826AsKA05, migColorScheme);
                c22826AsKA05.A01.A01 = new C34545GbI(c41681s6, 1);
                c22826AsKA05.A2R(c26uA002.A00);
                c26uA00.A2P(c22826AsKA05.A2N());
                boolean z5 = marketplaceFeedbackPage.A0A;
                ImmutableList immutableList4 = marketplaceFeedbackPage.A00;
                C24750yX.A0C(immutableList4);
                GDJ gdj = new GDJ(immutableList4);
                if (!z5) {
                    boolean z6 = true;
                    if (!gdj.A02()) {
                        z6 = false;
                        int i = z5 ? 2132026217 : 2132026242;
                        GwB gwB = new GwB(fbUserSession, c41681s6, gsa, marketplaceFeedbackPage, enumC32438FKf, z5);
                        c26uA01 = C26D.A01(c41681s6, null, 0);
                        c26uA01.A0L();
                        String strA0C = c41681s6.A0E.A0C(i);
                        if (strA0C == null) {
                            strA0C = "";
                        }
                        c26uA01.A2P(new C25098BqR(null, C29V.A0B, gwB, EnumC94054aj.A02, migColorScheme, strA0C, null, null, null, z6));
                        AbstractC22353AkE.A1G(c26uA01, migColorScheme);
                        c26uA01.A0l(AbstractC22353AkE.A02());
                        c26uA01.A1T(ViewOutlineProvider.BOUNDS);
                    }
                }
            }
        }
        c26uA00.A2P(c26uA01.A00);
        C26T c26t2 = c26uA00.A00;
        C24750yX.A0C(c26t2);
        return c26t2;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C32086Eyk();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C32086Eyk c32086Eyk = (C32086Eyk) abstractC64162vT;
        EnumC32438FKf enumC32438FKf = EnumC32438FKf.A02;
        c32086Eyk.A01 = true;
        c32086Eyk.A00 = enumC32438FKf;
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
        C32050EyA c32050EyA = (C32050EyA) super.makeShallowCopy();
        C1GB c1gb = c32050EyA.A01;
        c32050EyA.A01 = c1gb != null ? c1gb.makeShallowCopy() : null;
        C1GB c1gb2 = c32050EyA.A02;
        c32050EyA.A02 = c1gb2 != null ? c1gb2.makeShallowCopy() : null;
        return c32050EyA;
    }
}
