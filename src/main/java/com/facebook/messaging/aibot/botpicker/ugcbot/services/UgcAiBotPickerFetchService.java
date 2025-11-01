package com.facebook.messaging.aibot.botpicker.ugcbot.services;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.tigon.TigonError;
import com.facebook.tigon.TigonErrorException;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import p000X.AbstractC10760Rg;
import p000X.AbstractC12100Xa;
import p000X.AbstractC1519679d;
import p000X.AbstractC16250gj;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC165647oU;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22360AkL;
import p000X.AbstractC22361AkM;
import p000X.AbstractC22363AkO;
import p000X.AbstractC28041Cc;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.BDU;
import p000X.BDV;
import p000X.BDW;
import p000X.BDX;
import p000X.BDY;
import p000X.BDZ;
import p000X.BF0;
import p000X.BF1;
import p000X.BF2;
import p000X.BF4;
import p000X.BF6;
import p000X.BOR;
import p000X.BOS;
import p000X.BRS;
import p000X.BSV;
import p000X.BT5;
import p000X.C0AK;
import p000X.C0AW;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0C4;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1CO;
import p000X.C22613AoX;
import p000X.C23561BDa;
import p000X.C23562BDb;
import p000X.C23563BDc;
import p000X.C23564BDd;
import p000X.C23565BDe;
import p000X.C23566BDf;
import p000X.C23598BEl;
import p000X.C23599BEm;
import p000X.C23600BEn;
import p000X.C23601BEo;
import p000X.C23606BEt;
import p000X.C23607BEu;
import p000X.C23608BEv;
import p000X.C23609BEw;
import p000X.C23610BEx;
import p000X.C23611BEy;
import p000X.C23612BEz;
import p000X.C23865BOs;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27830D8m;
import p000X.C48c;
import p000X.C5L7;
import p000X.C84783ws;
import p000X.C84793wt;
import p000X.DAQ;
import p000X.EnumC25988CMi;
import p000X.EnumC25989CMj;
import p000X.EnumC56809SWr;
import p000X.HT4;
import p000X.InterfaceC09350Kg;
import p000X.SXS;

/* loaded from: classes6.dex */
public final class UgcAiBotPickerFetchService {
    public BT5 A00;
    public BDW A01;
    public C23563BDc A02;
    public final C273418w A05 = AbstractC22354AkF.A0G();
    public final C273418w A04 = C18N.A0L();
    public final C273418w A06 = AbstractC165607oQ.A0P();
    public final C273418w A03 = C273518x.A00(66034);

    /* JADX WARN: Removed duplicated region for block: B:138:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final BSV A00(FbUserSession fbUserSession, BF2 bf2, Map map) {
        ArrayList arrayListA0y;
        String strName;
        ArrayList arrayListA0y2;
        String strA0l;
        C23611BEy c23611BEyA0w;
        String strA0t;
        String strA0t2;
        String strA0l2 = bf2.A0l();
        String strA0t3 = bf2.A0t(434195637);
        EnumC25988CMi enumC25988CMi = EnumC25988CMi.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
        EnumC25988CMi enumC25988CMi2 = (EnumC25988CMi) bf2.A0h(enumC25988CMi, 1615288471);
        if (enumC25988CMi2 == null) {
            enumC25988CMi2 = EnumC25988CMi.LISTVIEW;
        }
        EnumC56809SWr enumC56809SWr = (EnumC56809SWr) bf2.A0h(EnumC56809SWr.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 650530900);
        boolean booleanValue = bf2.getBooleanValue(-1769888329);
        ImmutableList immutableListA0R = AbstractC93764aE.A0R(bf2, -283837643);
        BSV bsv = null;
        if (C18N.A1X(AbstractC165617oR.A0Q(this.A05), 72340211477844460L)) {
            ImmutableList immutableListA0c = bf2.A0c(100526016, C23607BEu.class, 373874545);
            if (immutableListA0c != null) {
                arrayListA0y = AnonymousClass001.A0t();
                Iterator<E> it = immutableListA0c.iterator();
                while (it.hasNext()) {
                    HT4 ht4A0J = C18N.A0J(AbstractC93734aB.A0V(it), C23606BEt.class, -678441044, -626962046);
                    if (ht4A0J != null) {
                        arrayListA0y.add(AbstractC165607oQ.A0H(ht4A0J, BOS.class, -344296002, -916414434));
                    }
                }
            } else {
                arrayListA0y = null;
            }
        } else {
            HT4 ht4A0J2 = C18N.A0J(bf2, C23610BEx.class, 107944136, -624885910);
            if (ht4A0J2 != null) {
                ImmutableList immutableListA0b = ht4A0J2.A0b(503915629, C23609BEw.class);
                arrayListA0y = AbstractC22356AkH.A0y(immutableListA0b);
                Iterator<E> it2 = immutableListA0b.iterator();
                while (it2.hasNext()) {
                    HT4 ht4A0N = AbstractC22353AkE.A0N(AbstractC93734aB.A0V(it2), C23608BEv.class, 474247913);
                    if (ht4A0N != null) {
                        arrayListA0y.add(AbstractC165607oQ.A0H(ht4A0N, BOS.class, -344296002, -916414434));
                    }
                }
            }
        }
        SXS sxs = (SXS) bf2.A0h(SXS.A01, -1308851074);
        if (sxs == null || (strName = sxs.name()) == null) {
            strName = "";
        }
        if (strA0t3 != null && strA0l2 != null && enumC56809SWr != null) {
            bsv = new BSV(enumC56809SWr, enumC25988CMi2, strA0t3, strA0l2, strName, immutableListA0R, booleanValue);
            if (arrayListA0y == null || !(!arrayListA0y.isEmpty())) {
                HT4 ht4A0J3 = C18N.A0J(bf2, BF1.class, -617687096, -1931364215);
                if (ht4A0J3 != null) {
                    ImmutableList immutableListA0b2 = ht4A0J3.A0b(-377675342, BF0.class);
                    arrayListA0y2 = AbstractC22356AkH.A0y(immutableListA0b2);
                    Iterator<E> it3 = immutableListA0b2.iterator();
                    while (it3.hasNext()) {
                        C23865BOs c23865BOs = (C23865BOs) AbstractC93734aB.A0V(it3).A0T(C23865BOs.class, -454993296);
                        if (c23865BOs != null) {
                            C23611BEy c23611BEyA0w2 = c23865BOs.A0w();
                            if (c23611BEyA0w2 != null && (strA0l = c23611BEyA0w2.A0l()) != null && (c23611BEyA0w = c23865BOs.A0w()) != null && (strA0t = c23611BEyA0w.A0t(-174080651)) != null) {
                                BF6 bf6A0w = c23865BOs.A0x().A0w();
                                String strA0l3 = bf6A0w != null ? AbstractC22363AkO.A0l(bf6A0w) : null;
                                HT4 ht4A0J4 = C18N.A0J(c23865BOs.A0x(), BF4.class, -28707597, 382627659);
                                if (ht4A0J4 != null && (strA0t2 = ht4A0J4.A0t(-1383249261)) != null) {
                                    String strA0m = c23865BOs.A0x().A0m();
                                    HT4 ht4A0J5 = C18N.A0J(c23865BOs, C23612BEz.class, 1192033423, -100126650);
                                    String strA0t4 = ht4A0J5 != null ? ht4A0J5.A0t(780383407) : null;
                                    C23611BEy c23611BEyA0w3 = c23865BOs.A0w();
                                    String strA0t5 = c23611BEyA0w3 != null ? c23611BEyA0w3.A0t(-1807731308) : null;
                                    boolean booleanValue2 = c23865BOs.A0x().getBooleanValue(1565553213);
                                    C23611BEy c23611BEyA0w4 = c23865BOs.A0w();
                                    arrayListA0y2.add(new BRS(C0C4.A04(strA0t), c23611BEyA0w4 != null ? (EnumC25989CMj) AbstractC22363AkO.A0g(c23611BEyA0w4) : null, 0, strA0m, strA0l, null, strA0l3, strA0t5, null, null, strA0t4, null, 0, Long.parseLong(strA0t2), booleanValue2));
                                }
                            }
                        }
                    }
                }
            } else {
                arrayListA0y2 = AnonymousClass001.A0t();
                Iterator it4 = arrayListA0y.iterator();
                int i = 0;
                while (it4.hasNext()) {
                    Object next = it4.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        AbstractC16250gj.A1L();
                        throw C0RU.createAndThrow();
                    }
                    BRS brsA01 = C27830D8m.A01.A01((EnumC25988CMi) bf2.A0h(enumC25988CMi, 1615288471), fbUserSession, (BOS) next, (String) AbstractC12100Xa.A0a(immutableListA0R, i));
                    if (brsA01 != null) {
                        arrayListA0y2.add(brsA01);
                    }
                    i = i2;
                }
            }
            map.put(bsv.A03, arrayListA0y2);
        }
        return bsv;
    }

    /* JADX WARN: Removed duplicated region for block: B:259:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x03db  */
    /* JADX WARN: Removed duplicated region for block: B:431:0x040d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(FbUserSession fbUserSession, UgcAiBotPickerFetchService ugcAiBotPickerFetchService, InterfaceC09350Kg interfaceC09350Kg) {
        C22613AoX c22613AoXA00;
        Object objA0u;
        Throwable thA00;
        BT5 bt5;
        Integer num;
        Integer num2;
        HT4 ht4;
        LinkedHashMap linkedHashMapA10;
        ArrayList arrayListA0t;
        TreeJNI treeJNI;
        HT4 ht4A0N;
        BF2 bf2;
        BSV bsvA00;
        HT4 ht4A0J;
        HT4 ht4A0O;
        HT4 ht4A0K;
        String strName;
        HT4 ht4A0N2;
        HT4 ht4A0O2;
        BF2 bf22;
        HT4 ht4A0J2;
        HT4 ht42;
        HT4 ht4A0J3;
        HT4 ht4A0J4;
        HT4 ht43;
        HT4 ht4A0J5;
        HT4 ht4A0J6;
        UgcAiBotPickerFetchService ugcAiBotPickerFetchService2 = ugcAiBotPickerFetchService;
        FbUserSession fbUserSession2 = fbUserSession;
        if (C22613AoX.A03(27, interfaceC09350Kg)) {
            c22613AoXA00 = (C22613AoX) interfaceC09350Kg;
            int i = c22613AoXA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22613AoXA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22613AoXA00 = C22613AoX.A00(ugcAiBotPickerFetchService2, interfaceC09350Kg, 27);
            }
        }
        Object objA00 = c22613AoXA00.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c22613AoXA00.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            BDW bdw = ugcAiBotPickerFetchService2.A01;
            C0M4 c0m4 = ugcAiBotPickerFetchService2.A05.A00;
            int iA08 = C18N.A08(AbstractC22359AkK.A0k(AbstractC22355AkG.A0R(c0m4), fbUserSession2), bdw == null ? 72621686453044007L : 72621686454289196L);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A05("first_page_size", Integer.valueOf(iA08));
            HT4 ht44 = C18N.A1X(C1CO.A04(c0m4), 72340211478303217L) ? ugcAiBotPickerFetchService2.A02 : ugcAiBotPickerFetchService2.A01;
            graphQlQueryParamSetA0U.A06("after", ht44 != null ? ht44.A0t(-77796550) : null);
            graphQlQueryParamSetA0U.A04("use_items_on_section", C18P.A0b(C1CO.A04(c0m4), 72340211477844460L));
            graphQlQueryParamSetA0U.A04("use_union_section", C18P.A0b(C1CO.A04(c0m4), 72340211478303217L));
            C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C23566BDf.class, null, "MSGAIHomePageQuery", null, "fbandroid", null, -1550539143, 0, 3712675614L, 3712675614L, false, true));
            c84793wtA0F.A0C(C18N.A0B(AbstractC22361AkM.A0Z(c0m4), 72621686453109544L));
            c84793wtA0F.A0B(C18N.A0B(AbstractC22361AkM.A0Z(c0m4), 72621686453109544L));
            try {
                SettableFuture settableFutureA0T = AbstractC93744aC.A0T(fbUserSession2, c84793wtA0F);
                C22613AoX.A01(ugcAiBotPickerFetchService2, fbUserSession2, c22613AoXA00, 1);
                objA00 = C5L7.A00(settableFutureA0T, c22613AoXA00);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            } catch (Throwable th) {
                th = th;
                objA0u = AbstractC22352AkD.A0u(th);
                DAQ daq = DAQ.A05;
                DAQ.A01("network_load_complete", 283782488);
                thA00 = C0AW.A00(objA0u);
                if (thA00 != null) {
                }
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            fbUserSession2 = (FbUserSession) c22613AoXA00.A02;
            ugcAiBotPickerFetchService2 = (UgcAiBotPickerFetchService) c22613AoXA00.A01;
            try {
                C0AX.A01(objA00);
            } catch (Throwable th2) {
                th = th2;
                objA0u = AbstractC22352AkD.A0u(th);
                DAQ daq2 = DAQ.A05;
                DAQ.A01("network_load_complete", 283782488);
                thA00 = C0AW.A00(objA0u);
                if (thA00 != null) {
                }
            }
        }
        objA0u = (GraphQLResult) objA00;
        DAQ daq22 = DAQ.A05;
        DAQ.A01("network_load_complete", 283782488);
        thA00 = C0AW.A00(objA0u);
        if (thA00 != null) {
            if (thA00 instanceof CancellationException) {
                daq22.A04(C0RG.A0C, null);
            } else if (thA00 instanceof TigonErrorException) {
                TigonError tigonError = ((TigonErrorException) thA00).tigonError;
                daq22.A04(C0RG.A01, AbstractC10760Rg.A0P(tigonError.errorDomain, ' ', tigonError.domainErrorCode));
            }
            return new BT5(3, false);
        }
        boolean z = objA0u instanceof C0AK;
        Object obj = objA0u;
        if (z) {
            obj = null;
        }
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
        ugcAiBotPickerFetchService2.A01 = (abstractC1519679d == null || (ht43 = (HT4) abstractC1519679d.A03) == null || (ht4A0J5 = C18N.A0J(ht43, C23565BDe.class, 1844657781, 828327256)) == null || (ht4A0J6 = C18N.A0J(ht4A0J5, BDX.class, -1943273609, 829881834)) == null) ? null : (BDW) ht4A0J6.A0S(BDW.class, 1704402372);
        Object obj2 = objA0u;
        if (z) {
            obj2 = null;
        }
        AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj2;
        ugcAiBotPickerFetchService2.A02 = (abstractC1519679d2 == null || (ht42 = (HT4) abstractC1519679d2.A03) == null || (ht4A0J3 = C18N.A0J(ht42, C23565BDe.class, 1844657781, 828327256)) == null || (ht4A0J4 = C18N.A0J(ht4A0J3, C23564BDd.class, -1494237465, -1067015168)) == null) ? null : (C23563BDc) ht4A0J4.A0S(C23563BDc.class, -1984154955);
        AbstractC1519679d abstractC1519679d3 = (AbstractC1519679d) (z ? null : objA0u);
        if (abstractC1519679d3 == null || (ht4 = (HT4) abstractC1519679d3.A03) == null) {
            bt5 = new BT5(3, false);
        } else {
            C273418w.A0G(ugcAiBotPickerFetchService2.A05);
            boolean zA1X = C18N.A1X(AbstractC93734aB.A0o(fbUserSession2, 0), 72340211478303217L);
            HT4 ht4A0J7 = C18N.A0J(ht4, C23565BDe.class, 1844657781, 828327256);
            bt5 = null;
            if (zA1X) {
                ImmutableList immutableListA0q = (ht4A0J7 == null || (ht4A0J2 = C18N.A0J(ht4A0J7, C23564BDd.class, -1494237465, -1067015168)) == null) ? null : AbstractC22354AkF.A0q(ht4A0J2, C23562BDb.class, 1409871224);
                linkedHashMapA10 = C18N.A10();
                if (immutableListA0q != null) {
                    arrayListA0t = AnonymousClass001.A0t();
                    Iterator<E> it = immutableListA0q.iterator();
                    while (it.hasNext()) {
                        HT4 ht4A0V = AbstractC93734aB.A0V(it);
                        if (ht4A0V == null || (ht4A0N2 = AbstractC22353AkE.A0N(ht4A0V, C23561BDa.class, 1569512096)) == null || ht4A0N2.A0W(BDZ.class, -1783494282, -1148830851, 155576647) == null) {
                            HT4 ht4A0N3 = AbstractC22353AkE.A0N(ht4A0V, C23561BDa.class, 1569512096);
                            if (ht4A0N3 != null && (ht4A0O = AbstractC22353AkE.A0O(ht4A0N3, BDY.class, -1754427770, 1950049549, -1830950700)) != null && (ht4A0K = AbstractC165647oU.A0K(ht4A0O, C23601BEo.class, 1633674472, -1352286609)) != null) {
                                String strA0l = ht4A0K.A0l();
                                String strA0t = ht4A0K.A0t(434195637);
                                EnumC25988CMi enumC25988CMi = EnumC25988CMi.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                                EnumC25988CMi enumC25988CMi2 = (EnumC25988CMi) ht4A0K.A0h(enumC25988CMi, 1615288471);
                                if (enumC25988CMi2 == null) {
                                    enumC25988CMi2 = EnumC25988CMi.HSCROLL_CONTINUE_CHATTING;
                                }
                                EnumC56809SWr enumC56809SWr = (EnumC56809SWr) ht4A0K.A0h(EnumC56809SWr.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 650530900);
                                boolean zHasFieldValue = ht4A0K.hasFieldValue(795468483);
                                List listA07 = C24750yX.A07("");
                                ImmutableList immutableListA0c = ht4A0K.A0c(100526016, C23600BEn.class, 774759561);
                                ArrayList arrayListA0y = AbstractC22356AkH.A0y(immutableListA0c);
                                Iterator<E> it2 = immutableListA0c.iterator();
                                while (it2.hasNext()) {
                                    HT4 ht4A0J8 = C18N.A0J(AbstractC93734aB.A0V(it2), C23599BEm.class, -678441044, 514955991);
                                    if (ht4A0J8 != null) {
                                        arrayListA0y.add(AbstractC165607oQ.A0H(ht4A0J8, BOR.class, -240415760, -1137025122));
                                    }
                                }
                                SXS sxs = (SXS) ht4A0K.A0h(SXS.A01, -1308851074);
                                if (sxs == null || (strName = sxs.name()) == null) {
                                    strName = "";
                                }
                                if (strA0t != null && strA0l != null && enumC56809SWr != null) {
                                    BSV bsv = new BSV(enumC56809SWr, enumC25988CMi2, strA0t, strA0l, strName, listA07, zHasFieldValue);
                                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                    Iterator it3 = arrayListA0y.iterator();
                                    int i3 = 0;
                                    while (it3.hasNext()) {
                                        Object next = it3.next();
                                        int i4 = i3 + 1;
                                        if (i3 < 0) {
                                            AbstractC16250gj.A1L();
                                            throw C0RU.createAndThrow();
                                        }
                                        BOR bor = (BOR) next;
                                        C23598BEl c23598BElA0w = bor.A0w();
                                        String strA0l2 = c23598BElA0w != null ? c23598BElA0w.A0l() : null;
                                        ht4A0K.A0h(enumC25988CMi, 1615288471);
                                        BRS brsA00 = C27830D8m.A00(bor, strA0l2);
                                        if (brsA00 != null) {
                                            arrayListA0t2.add(brsA00);
                                        }
                                        i3 = i4;
                                    }
                                    linkedHashMapA10.put(bsv.A03, arrayListA0t2);
                                    arrayListA0t.add(bsv);
                                }
                            }
                        } else {
                            HT4 ht4A0N4 = AbstractC22353AkE.A0N(ht4A0V, C23561BDa.class, 1569512096);
                            if (ht4A0N4 != null && (ht4A0O2 = AbstractC22353AkE.A0O(ht4A0N4, BDZ.class, -1783494282, -1148830851, 155576647)) != null && (bf22 = (BF2) AbstractC165607oQ.A0H(ht4A0O2, BF2.class, -1566209463, -1737715942)) != null && (bsv = ugcAiBotPickerFetchService2.A00(fbUserSession2, bf22, linkedHashMapA10)) != null) {
                                arrayListA0t.add(bsv);
                            }
                        }
                    }
                    treeJNI = ugcAiBotPickerFetchService2.A02;
                    if (treeJNI == null) {
                        boolean z2 = AbstractC22353AkE.A1Y(treeJNI);
                        bt5 = new BT5((List) arrayListA0t, (Map) linkedHashMapA10, false, z2);
                    }
                }
                if (bt5 == null) {
                }
            } else {
                ImmutableList immutableListA0q2 = (ht4A0J7 == null || (ht4A0J = C18N.A0J(ht4A0J7, BDX.class, -1943273609, 829881834)) == null) ? null : AbstractC22354AkF.A0q(ht4A0J, BDV.class, -1772496733);
                linkedHashMapA10 = C18N.A10();
                if (immutableListA0q2 != null) {
                    arrayListA0t = AnonymousClass001.A0t();
                    Iterator<E> it4 = immutableListA0q2.iterator();
                    while (it4.hasNext()) {
                        HT4 ht4A0V2 = AbstractC93734aB.A0V(it4);
                        if (ht4A0V2 != null && (ht4A0N = AbstractC22353AkE.A0N(ht4A0V2, BDU.class, -836946663)) != null && (bf2 = (BF2) AbstractC165607oQ.A0H(ht4A0N, BF2.class, -1566209463, -1737715942)) != null && (bsvA00 = ugcAiBotPickerFetchService2.A00(fbUserSession2, bf2, linkedHashMapA10)) != null) {
                            arrayListA0t.add(bsvA00);
                        }
                    }
                    treeJNI = ugcAiBotPickerFetchService2.A01;
                    if (treeJNI == null) {
                    }
                }
                if (bt5 == null) {
                }
            }
        }
        List list = (List) bt5.A03;
        if (list == null || list.isEmpty()) {
            num = C0RG.A01;
            num2 = C0RG.A00;
        } else {
            Map map = (Map) bt5.A02;
            if (!map.isEmpty()) {
                Iterator itA12 = AnonymousClass001.A12(map);
                while (itA12.hasNext()) {
                    if (!AbstractC22353AkE.A1a(C18P.A0g(itA12))) {
                        return bt5;
                    }
                }
            }
            num = C0RG.A01;
            num2 = num;
        }
        daq22.A04(num, num2.intValue() != 0 ? "BOT_PARSING_ERROR" : "SECTION_PARSING_ERROR");
        return bt5;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A02(FbUserSession fbUserSession, InterfaceC09350Kg interfaceC09350Kg) {
        C22613AoX c22613AoXA00;
        UgcAiBotPickerFetchService ugcAiBotPickerFetchService;
        UgcAiBotPickerFetchService ugcAiBotPickerFetchService2;
        if (C22613AoX.A03(28, interfaceC09350Kg)) {
            c22613AoXA00 = (C22613AoX) interfaceC09350Kg;
            int i = c22613AoXA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22613AoXA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22613AoXA00 = C22613AoX.A00(this, interfaceC09350Kg, 28);
            }
        }
        Object objA01 = c22613AoXA00.A03;
        Object obj = C0AY.A02;
        int i2 = c22613AoXA00.A00;
        if (i2 == 0) {
            C0AX.A01(objA01);
            if (this.A00 != null) {
                long jA01 = C273418w.A01(this.A06) - C18O.A06(C273418w.A0B(this.A04), AbstractC28041Cc.A0B.A06("ai_home_last_fetch_timestamp"));
                AbstractC22360AkL.A1B(this.A03, fbUserSession);
                if (jA01 > C18N.A0B(C1CO.A03(), 72621686455468849L) * 1000) {
                    A03();
                }
            }
            BT5 bt5 = this.A00;
            if (bt5 != null) {
                return bt5;
            }
            c22613AoXA00.A01 = this;
            c22613AoXA00.A02 = this;
            c22613AoXA00.A00 = 1;
            objA01 = A01(fbUserSession, this, c22613AoXA00);
            if (objA01 != obj) {
                ugcAiBotPickerFetchService = this;
                ugcAiBotPickerFetchService2 = this;
            }
            return obj;
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        ugcAiBotPickerFetchService = (UgcAiBotPickerFetchService) c22613AoXA00.A02;
        ugcAiBotPickerFetchService2 = (UgcAiBotPickerFetchService) c22613AoXA00.A01;
        C0AX.A01(objA01);
        ugcAiBotPickerFetchService.A00 = (BT5) objA01;
        C48c c48cA0A = C273418w.A0A(ugcAiBotPickerFetchService2.A04);
        c48cA0A.CkB(AbstractC28041Cc.A0B.A06("ai_home_last_fetch_timestamp"), C273418w.A01(ugcAiBotPickerFetchService2.A06));
        c48cA0A.commit();
        obj = ugcAiBotPickerFetchService2.A00;
        if (obj == null) {
            throw AnonymousClass001.A0O();
        }
        return obj;
    }

    public final void A03() {
        this.A01 = null;
        this.A02 = null;
        this.A00 = null;
        C48c c48cA0A = C273418w.A0A(this.A04);
        c48cA0A.CkB(AbstractC28041Cc.A0B.A06("ai_home_last_fetch_timestamp"), 0L);
        c48cA0A.commit();
    }
}
