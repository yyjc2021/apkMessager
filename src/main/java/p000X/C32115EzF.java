package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphservice.interfaces.PaginableList;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.analytics.ttrc.surface.search.event.messagesearch.SearchInConversationQuerySearchEnd;
import com.facebook.messaging.analytics.ttrc.surface.search.event.messagesearch.SearchInConversationQuerySearchServerRequest;
import com.facebook.messaging.analytics.ttrc.surface.search.event.messagesearch.SearchInConversationQuerySearchServerResponse;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.lists.model.MessageSearchMessageModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Collection;

/* renamed from: X.EzF, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32115EzF extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C44811xz A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ThreadSummary A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public GE7 A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC36305HNg A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1F6 A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Integer A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A09;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0A;

    public C32115EzF() {
        super("MessageSearchMessageListSection");
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00de  */
    @Override // p000X.AbstractC90174Ip
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0Q(C89744Gn c89744Gn, Object obj) throws Resources.NotFoundException {
        InterfaceC875945w interfaceC875945wA00;
        InterfaceC872644c searchInConversationQuerySearchServerRequest;
        C31338Ekx c31338EkxA0w;
        C31338Ekx c31338EkxA0w2;
        C31662EqP c31662EqPA0w;
        C31686Eqn c31686EqnA17;
        String strA0y;
        ImmutableList immutableListCopyOf;
        String strA0t;
        C5E8 c5e8A00;
        C31370ElV c31370ElVA0w;
        String strA0z = null;
        switch (c89744Gn.A01) {
            case -939748803:
                C1289465r c1289465r = (C1289465r) obj;
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C44101wk c44101wk = (C44101wk) c1gf.A00;
                boolean z = c1289465r.A02;
                Integer num = c1289465r.A00;
                Throwable th = c1289465r.A01;
                C32094Eys c32094Eys = (C32094Eys) super.A03;
                boolean z2 = ((C32115EzF) c4aq).A0A;
                boolean z3 = c32094Eys.A01;
                int i = c32094Eys.A00;
                C18O.A1P(c44101wk, 0, num);
                int iIntValue = num.intValue();
                if (iIntValue != 1) {
                    if (iIntValue == 0) {
                        interfaceC875945wA00 = C1ON.A00();
                        searchInConversationQuerySearchServerRequest = new SearchInConversationQuerySearchServerRequest();
                    } else if (iIntValue == 2) {
                        interfaceC875945wA00 = C1ON.A00();
                        searchInConversationQuerySearchServerRequest = new SearchInConversationQuerySearchServerResponse();
                    } else if (iIntValue == 3) {
                        interfaceC875945wA00 = C1ON.A00();
                        searchInConversationQuerySearchServerRequest = new SearchInConversationQuerySearchEnd(z2 ? C0RG.A0N : C0RG.A0C, i);
                    }
                    interfaceC875945wA00.Cjl(searchInConversationQuerySearchServerRequest);
                } else if (z3 && c44101wk.A0V() != null) {
                    c44101wk.A0T(AbstractC165627oS.A0W(false, 0), "updateState:MessageSearchMessageListSection.updateIsInitialRequest");
                }
                AbstractC90174Ip.A0L(c44101wk, num, th, z);
                return null;
            case 239392008:
                C1GF c1gf2 = c89744Gn.A00;
                C4AQ c4aq2 = c1gf2.A01;
                C41681s6 c41681s6 = c1gf2.A00;
                C31663EqQ c31663EqQ = (C31663EqQ) ((C2QO) obj).A01;
                C32115EzF c32115EzF = (C32115EzF) c4aq2;
                String str = c32115EzF.A08;
                ThreadSummary threadSummary = c32115EzF.A02;
                String str2 = c32115EzF.A09;
                GE7 ge7 = c32115EzF.A03;
                C44811xz c44811xz = c32115EzF.A01;
                C1F6 c1f6 = c32115EzF.A06;
                FbUserSession fbUserSession = c32115EzF.A00;
                Integer num2 = c32115EzF.A07;
                C24750yX.A0I(c41681s6, str);
                AbstractC22363AkO.A1V(threadSummary, str2, ge7, c44811xz, c1f6);
                AbstractC22362AkN.A1U(fbUserSession, num2, c31663EqQ);
                G4l g4lA0w = AbstractC22355AkG.A0H(683).A0w(c41681s6.A0C, fbUserSession);
                C31662EqP c31662EqPA0w2 = c31663EqQ.A0w();
                Preconditions.checkNotNull(c31662EqPA0w2);
                C58462jc c58462jcA0w = c31662EqPA0w2.A0w();
                HT4 ht4A0J = C18N.A0J(c31663EqQ, C31336Ekv.class, -1205067842, -766243550);
                String strA0l = null;
                if (c58462jcA0w == null) {
                    c31686EqnA17 = null;
                    strA0y = null;
                } else {
                    c31686EqnA17 = c58462jcA0w.A17();
                    strA0y = ECG.A0y(c58462jcA0w);
                }
                Boolean bool = Boolean.FALSE;
                String str3 = strA0y;
                C2N6.A07(strA0y, "message");
                String strA0z2 = c58462jcA0w == null ? null : ECG.A0z(c58462jcA0w);
                C2N6.A07(strA0z2, "messageId");
                if (ht4A0J == null) {
                    immutableListCopyOf = null;
                } else {
                    ImmutableList immutableListA0x = AbstractC165607oQ.A0x(ht4A0J, C31335Eku.class, 1443265168, 808469144);
                    if (strA0y == null) {
                        strA0y = "";
                    }
                    immutableListCopyOf = ImmutableList.copyOf((Collection) AbstractC29301Ir.A04(new H78(strA0y, g4lA0w, 3), immutableListA0x));
                }
                C51b c51b = C51b.A0U;
                String strA0m = c31686EqnA17 != null ? c31686EqnA17.A0m() : null;
                long jLongValue = (c58462jcA0w == null ? null : Long.valueOf(c58462jcA0w.getTimeValue(55126294))).longValue();
                if (c31686EqnA17 == null || (c31370ElVA0w = c31686EqnA17.A0w()) == null) {
                    strA0t = null;
                    if (c31686EqnA17 != null) {
                    }
                    MessageSearchMessageModel messageSearchMessageModel = new MessageSearchMessageModel(null, c51b, immutableListCopyOf, bool, null, null, null, str3, strA0z2, null, null, strA0m, strA0l, strA0t, str2, jLongValue, G4l.A00(c31686EqnA17, g4lA0w));
                    InterfaceC163557ke interfaceC163557keA02 = ge7.A02(c41681s6, threadSummary, messageSearchMessageModel, num2, str);
                    C24750yX.A0C(interfaceC163557keA02);
                    C5EG c5eg = new C5EG(interfaceC163557keA02, H7O.A00, messageSearchMessageModel);
                    AnonymousClass575 anonymousClass575 = new AnonymousClass575(interfaceC163557keA02, c5eg);
                    c5e8A00 = C5E8.A01.A00(fbUserSession, c44811xz, c5eg);
                    if (c5e8A00 != null) {
                        anonymousClass575 = new AnonymousClass575(anonymousClass575, c5e8A00);
                    }
                    c1f6.A08(anonymousClass575);
                    return AbstractC22354AkF.A0d(AbstractC22359AkK.A0R(c41681s6, anonymousClass575), new C2Q5());
                }
                strA0t = c31370ElVA0w.A0t(1565793390);
                strA0l = c31686EqnA17.A0l();
                MessageSearchMessageModel messageSearchMessageModel2 = new MessageSearchMessageModel(null, c51b, immutableListCopyOf, bool, null, null, null, str3, strA0z2, null, null, strA0m, strA0l, strA0t, str2, jLongValue, G4l.A00(c31686EqnA17, g4lA0w));
                InterfaceC163557ke interfaceC163557keA022 = ge7.A02(c41681s6, threadSummary, messageSearchMessageModel2, num2, str);
                C24750yX.A0C(interfaceC163557keA022);
                C5EG c5eg2 = new C5EG(interfaceC163557keA022, H7O.A00, messageSearchMessageModel2);
                AnonymousClass575 anonymousClass5752 = new AnonymousClass575(interfaceC163557keA022, c5eg2);
                c5e8A00 = C5E8.A01.A00(fbUserSession, c44811xz, c5eg2);
                if (c5e8A00 != null) {
                }
                c1f6.A08(anonymousClass5752);
                return AbstractC22354AkF.A0d(AbstractC22359AkK.A0R(c41681s6, anonymousClass5752), new C2Q5());
            case 947264300:
                C2QD c2qd = (C2QD) obj;
                C31663EqQ c31663EqQ2 = (C31663EqQ) c2qd.A01;
                C31663EqQ c31663EqQ3 = (C31663EqQ) c2qd.A00;
                C18P.A1I(c31663EqQ2, c31663EqQ3);
                String strA0z3 = null;
                if (c31663EqQ2.A0w() != null) {
                    C31662EqP c31662EqPA0w3 = c31663EqQ2.A0w();
                    C24750yX.A0F(c31662EqPA0w3);
                    C58462jc c58462jcA0w2 = c31662EqPA0w3.A0w();
                    if (c58462jcA0w2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    strA0z = ECG.A0z(c58462jcA0w2);
                }
                if (c31663EqQ3.A0w() != null) {
                    C31662EqP c31662EqPA0w4 = c31663EqQ3.A0w();
                    C24750yX.A0F(c31662EqPA0w4);
                    C58462jc c58462jcA0w3 = c31662EqPA0w4.A0w();
                    if (c58462jcA0w3 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    strA0z3 = ECG.A0z(c58462jcA0w3);
                }
                return Boolean.valueOf(C24750yX.areEqual(strA0z, strA0z3));
            case 1935729872:
                JTJ jtj = (JTJ) obj;
                C1GF c1gf3 = c89744Gn.A00;
                C4AQ c4aq3 = c1gf3.A01;
                C44101wk c44101wk2 = (C44101wk) c1gf3.A00;
                C31664EqR c31664EqR = (C31664EqR) jtj.A03;
                EnumC46569MFw enumC46569MFw = jtj.A01;
                EnumC36982HgW enumC36982HgW = jtj.A00;
                C32115EzF c32115EzF2 = (C32115EzF) c4aq3;
                C32094Eys c32094Eys2 = (C32094Eys) super.A03;
                FbUserSession fbUserSession2 = c32115EzF2.A00;
                String str4 = c32115EzF2.A08;
                GE7 ge72 = c32115EzF2.A03;
                MigColorScheme migColorScheme = c32115EzF2.A05;
                boolean z4 = c32115EzF2.A0A;
                int i2 = c32094Eys2.A00;
                boolean zA0Q = C24750yX.A0Q(0, c44101wk2, fbUserSession2);
                AbstractC93764aE.A0k(2, str4, ge72, migColorScheme);
                C24750yX.A0G(enumC46569MFw, 9);
                C24750yX.A0G(enumC36982HgW, 10);
                C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
                int iOrdinal = enumC46569MFw.ordinal();
                if (iOrdinal == zA0Q || iOrdinal == 2) {
                    AbstractC874845h abstractC874845hA01 = null;
                    if (c31664EqR != null && (c31338EkxA0w2 = c31664EqR.A0w()) != null && c31338EkxA0w2.A0E("messenger_search_results_paginating", C31663EqQ.class, -344341639) != null) {
                        C31338Ekx c31338EkxA0w3 = c31664EqR.A0w();
                        C24750yX.A0F(c31338EkxA0w3);
                        PaginableList paginableListA0E = c31338EkxA0w3.A0E("messenger_search_results_paginating", C31663EqQ.class, -344341639);
                        C24750yX.A0F(paginableListA0E);
                        if (!paginableListA0E.list.isEmpty()) {
                            C31338Ekx c31338EkxA0w4 = c31664EqR.A0w();
                            C24750yX.A0F(c31338EkxA0w4);
                            PaginableList paginableListA0E2 = c31338EkxA0w4.A0E("messenger_search_results_paginating", C31663EqQ.class, -344341639);
                            if (paginableListA0E2 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            ImmutableList.Builder builder = ImmutableList.builder();
                            C4GG c4ggA0e = C18N.A0e(paginableListA0E2.list);
                            while (c4ggA0e.hasNext()) {
                                C31663EqQ c31663EqQ4 = (C31663EqQ) c4ggA0e.next();
                                if (c31663EqQ4 != null && (c31662EqPA0w = c31663EqQ4.A0w()) != null && c31662EqPA0w.A0w() != null) {
                                    C31662EqP c31662EqPA0w5 = c31663EqQ4.A0w();
                                    C24750yX.A0F(c31662EqPA0w5);
                                    C58462jc c58462jcA0w4 = c31662EqPA0w5.A0w();
                                    C24750yX.A0F(c58462jcA0w4);
                                    String strA0z4 = ECG.A0z(c58462jcA0w4);
                                    if (strA0z4 != null && strA0z4.length() != 0) {
                                        C31662EqP c31662EqPA0w6 = c31663EqQ4.A0w();
                                        C24750yX.A0F(c31662EqPA0w6);
                                        C58462jc c58462jcA0w5 = c31662EqPA0w6.A0w();
                                        C24750yX.A0F(c58462jcA0w5);
                                        if (c58462jcA0w5.A17() != null) {
                                            C31662EqP c31662EqPA0w7 = c31663EqQ4.A0w();
                                            C24750yX.A0F(c31662EqPA0w7);
                                            C58462jc c58462jcA0w6 = c31662EqPA0w7.A0w();
                                            C24750yX.A0F(c58462jcA0w6);
                                            String strA0y2 = ECG.A0y(c58462jcA0w6);
                                            if (strA0y2 != null && !AbstractC18130li.A0Q(strA0y2)) {
                                                builder.add((Object) c31663EqQ4);
                                            }
                                        }
                                    }
                                }
                            }
                            PaginableList paginableListWithMetadata = PaginableList.withMetadata(builder.build(), paginableListA0E2);
                            int size = paginableListWithMetadata.list.size();
                            if (i2 != size && c44101wk2.A0V() != null) {
                                c44101wk2.A0S(AbstractC165627oS.A0W(Integer.valueOf(size), zA0Q ? 1 : 0), "updateState:MessageSearchMessageListSection.updateSearchResultCount");
                            }
                            C51502Pv c51502PvA00 = C2Pu.A00(c44101wk2);
                            C31338Ekx c31338EkxA0w5 = c31664EqR.A0w();
                            C24750yX.A0F(c31338EkxA0w5);
                            TreeJNI treeJNIA0L = c31338EkxA0w5.A0L(1835204386, C31337Ekw.class, 2128317454);
                            if (treeJNIA0L == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            int iA01 = AbstractC22354AkF.A01(treeJNIA0L);
                            C2HE c2heA0o = AbstractC165607oQ.A0o(c44101wk2, false);
                            c2heA0o.A2q(AbstractC22360AkL.A0r(AbstractC165607oQ.A09(c44101wk2), iA01, R.plurals._name_removed__res_0x7f12007f));
                            c2heA0o.A2o(ge72.A09);
                            c2heA0o.A2V();
                            c2heA0o.A2p(ECH.A0V(ge72.A00));
                            AbstractC93744aC.A1D(c2heA0o, EnumC45451zD.A06);
                            AbstractC165617oR.A1C(c2heA0o, EnumC45451zD.A05);
                            c51502PvA00.A05(c2heA0o.A2N());
                            ((C4DK) c51502PvA00).A00.A07 = "MessageListSectionHeader";
                            c45131yYA0W.A00(c51502PvA00);
                            C38746IXj c38746IXj = new C38746IXj();
                            c38746IXj.A05 = paginableListWithMetadata;
                            c38746IXj.A0B = AbstractC90174Ip.A0E(c44101wk2, C32115EzF.class, "MessageSearchMessageListSection", 239392008);
                            c38746IXj.A08 = AbstractC90174Ip.A0A(c44101wk2, C32115EzF.class, "MessageSearchMessageListSection");
                            c38746IXj.A0F = enumC36982HgW;
                            c38746IXj.A00 = 10;
                            c38746IXj.A02 = 7;
                            c38746IXj.A0H = zA0Q;
                            ((AbstractC874845h) c38746IXj).A07 = "MessageListContentKey";
                            C52052Sj c52052SjA0H = c38746IXj.A0E;
                            if (c52052SjA0H == null) {
                                c52052SjA0H = AbstractC90174Ip.A0H(c38746IXj, c44101wk2, 388289342);
                            }
                            c38746IXj.A0E = c52052SjA0H;
                            C52052Sj c52052SjA0H2 = c38746IXj.A0C;
                            if (c52052SjA0H2 == null) {
                                c52052SjA0H2 = AbstractC90174Ip.A0H(c38746IXj, c44101wk2, -684146657);
                            }
                            c38746IXj.A0C = c52052SjA0H2;
                            C52052Sj c52052SjA0H3 = c38746IXj.A0D;
                            if (c52052SjA0H3 == null) {
                                c52052SjA0H3 = AbstractC90174Ip.A0H(c38746IXj, c44101wk2, -323305309);
                            }
                            c38746IXj.A0D = c52052SjA0H3;
                            c45131yYA0W.A01(c38746IXj);
                            if (enumC46569MFw == EnumC46569MFw.DOWNLOADING_STATE) {
                                C51502Pv c51502PvA002 = C2Pu.A00(c44101wk2);
                                ((C4DK) c51502PvA002).A00.A07 = "MessageListPaginationSpinnerKey";
                                c51502PvA002.A05(ECJ.A0R(fbUserSession2, c44101wk2, migColorScheme));
                                abstractC874845hA01 = c51502PvA002.A01();
                            }
                            c45131yYA0W.A01(abstractC874845hA01);
                        }
                    } else if (enumC46569MFw == EnumC46569MFw.IDLE_STATE && z4 && c31664EqR != null && (c31338EkxA0w = c31664EqR.A0w()) != null && c31338EkxA0w.A0E("messenger_search_results_paginating", C31663EqQ.class, -344341639) != null) {
                        C31338Ekx c31338EkxA0w6 = c31664EqR.A0w();
                        C24750yX.A0F(c31338EkxA0w6);
                        PaginableList paginableListA0E3 = c31338EkxA0w6.A0E("messenger_search_results_paginating", C31663EqQ.class, -344341639);
                        C24750yX.A0F(paginableListA0E3);
                        if (paginableListA0E3.list.isEmpty()) {
                            C51502Pv c51502PvA003 = C2Pu.A00(c44101wk2);
                            Ev1 ev1A07 = C32060EyK.A07(c44101wk2);
                            ev1A07.A2P(fbUserSession2);
                            ev1A07.A2Q(migColorScheme);
                            ev1A07.A2R(false);
                            ev1A07.A2O(2132032709);
                            ev1A07.A01.A0A = str4;
                            c51502PvA003.A05(Ev1.A06(ev1A07));
                            c45131yYA0W.A00(c51502PvA003);
                        }
                    }
                }
                C45141yZ c45141yZ = c45131yYA0W.A00;
                C24750yX.A0C(c45141yZ);
                return c45141yZ;
            default:
                return null;
        }
    }

    @Override // p000X.AbstractC90174Ip
    public void A0U(AbstractC64162vT abstractC64162vT, AbstractC64162vT abstractC64162vT2) {
        C32094Eys c32094Eys = (C32094Eys) abstractC64162vT;
        C32094Eys c32094Eys2 = (C32094Eys) abstractC64162vT2;
        c32094Eys2.A01 = c32094Eys.A01;
        c32094Eys2.A00 = c32094Eys.A00;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0X(C45201yg c45201yg, C44101wk c44101wk, int i, int i2, int i3, long j, boolean z, boolean z2) {
        int i4 = ((C32094Eys) super.A03).A00;
        if (!z || i4 <= 0) {
            return;
        }
        C1ON.A00().Cjl(new SearchInConversationQuerySearchEnd(C0RG.A00, i4));
    }

    @Override // p000X.AbstractC90174Ip
    public void A0a(C44101wk c44101wk) {
        C32094Eys c32094Eys = (C32094Eys) super.A03;
        c32094Eys.A01 = true;
        c32094Eys.A00 = 0;
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        FbUserSession fbUserSession = this.A00;
        String str = this.A08;
        String str2 = this.A09;
        C24750yX.A0G(c44101wk, 0);
        C18Q.A0W(fbUserSession, str, str2);
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        C38742IXf c38742IXf = new C38742IXf();
        c38742IXf.A03 = fbUserSession;
        c38742IXf.A05 = new C34956Gi9(str2, str);
        c38742IXf.A01 = 0L;
        c38742IXf.A04 = AbstractC90174Ip.A06(c44101wk, C32115EzF.class, "MessageSearchMessageListSection");
        ((AbstractC874845h) c38742IXf).A01 = AbstractC90174Ip.A0E(c44101wk, C32115EzF.class, "MessageSearchMessageListSection", -939748803);
        return AbstractC22356AkH.A0O(c45131yYA0W, c38742IXf);
    }

    @Override // p000X.AbstractC874845h
    public /* bridge */ /* synthetic */ AbstractC64162vT A0j() {
        return new C32094Eys();
    }

    @Override // p000X.AbstractC874845h
    public /* bridge */ /* synthetic */ AbstractC874845h A0k(boolean z) {
        AbstractC874845h abstractC874845hA0k = super.A0k(z);
        if (!z) {
            abstractC874845hA0k.A03 = new C32094Eys();
        }
        return abstractC874845hA0k;
    }

    @Override // p000X.AbstractC874845h
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C32115EzF c32115EzF = (C32115EzF) abstractC874845h;
                MigColorScheme migColorScheme = this.A05;
                MigColorScheme migColorScheme2 = c32115EzF.A05;
                if (migColorScheme != null) {
                    if (migColorScheme.equals(migColorScheme2)) {
                    }
                } else if (migColorScheme2 != null) {
                    return false;
                }
                GE7 ge7 = this.A03;
                GE7 ge72 = c32115EzF.A03;
                if (ge7 != null) {
                    if (!ge7.equals(ge72)) {
                        return false;
                    }
                } else if (ge72 != null) {
                    return false;
                }
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c32115EzF.A00;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                C44811xz c44811xz = this.A01;
                C44811xz c44811xz2 = c32115EzF.A01;
                if (c44811xz != null) {
                    if (!c44811xz.equals(c44811xz2)) {
                        return false;
                    }
                } else if (c44811xz2 != null) {
                    return false;
                }
                if (this.A0A == c32115EzF.A0A) {
                    C1F6 c1f6 = this.A06;
                    C1F6 c1f62 = c32115EzF.A06;
                    if (c1f6 != null) {
                        if (!c1f6.equals(c1f62)) {
                            return false;
                        }
                    } else if (c1f62 != null) {
                        return false;
                    }
                    String str = this.A08;
                    String str2 = c32115EzF.A08;
                    if (str != null) {
                        if (!str.equals(str2)) {
                            return false;
                        }
                    } else if (str2 != null) {
                        return false;
                    }
                    Integer num = this.A07;
                    Integer num2 = c32115EzF.A07;
                    if (num != null) {
                        if (!num.equals(num2)) {
                            return false;
                        }
                    } else if (num2 != null) {
                        return false;
                    }
                    String str3 = this.A09;
                    String str4 = c32115EzF.A09;
                    if (str3 != null) {
                        if (!str3.equals(str4)) {
                            return false;
                        }
                    } else if (str4 != null) {
                        return false;
                    }
                    ThreadSummary threadSummary = this.A02;
                    ThreadSummary threadSummary2 = c32115EzF.A02;
                    if (threadSummary != null) {
                        if (!threadSummary.equals(threadSummary2)) {
                            return false;
                        }
                    } else if (threadSummary2 != null) {
                        return false;
                    }
                    InterfaceC36305HNg interfaceC36305HNg = this.A04;
                    InterfaceC36305HNg interfaceC36305HNg2 = c32115EzF.A04;
                    if (interfaceC36305HNg != null) {
                        if (!interfaceC36305HNg.equals(interfaceC36305HNg2)) {
                            return false;
                        }
                    } else if (interfaceC36305HNg2 != null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }
}
