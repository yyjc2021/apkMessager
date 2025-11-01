package com.facebook.browser.lite.tabs.viewmodel;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import p000X.AbstractC10760Rg;
import p000X.AbstractC12100Xa;
import p000X.AbstractC16250gj;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22360AkL;
import p000X.AbstractC22363AkO;
import p000X.AbstractC47559MkP;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.BTR;
import p000X.C03R;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0RU;
import p000X.C0WC;
import p000X.C0WF;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18O;
import p000X.C1E6;
import p000X.C1O9;
import p000X.C1OB;
import p000X.C22613AoX;
import p000X.C22712AqD;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C42811uK;
import p000X.C45523LfL;
import p000X.C46099LqA;
import p000X.C46113Lqe;
import p000X.C46925MWo;
import p000X.C47666MmC;
import p000X.C58472je;
import p000X.C5L7;
import p000X.C84783ws;
import p000X.C84793wt;
import p000X.ECH;
import p000X.ECI;
import p000X.ED8;
import p000X.FKJ;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC12030Wt;
import p000X.InterfaceC17470kT;
import p000X.InterfaceC50569OZe;
import p000X.Lr7;
import p000X.Lr8;
import p000X.MFW;
import p000X.NEG;
import p000X.NGS;
import p000X.SY2;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class RecentTabsDataProvider {
    public int A00;
    public FbUserSession A01;
    public MFW A02;
    public C47666MmC A03;
    public InterfaceC50569OZe A04;
    public C46925MWo A05;
    public NGS A06;
    public String A07;
    public Map A08;
    public Map A09;
    public Map A0A;
    public C0WC A0B;
    public C0WF A0C;

    /* JADX WARN: Code restructure failed: missing block: B:54:0x01b6, code lost:
    
        if (r4 != r11) goto L12;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01d3  */
    /* JADX WARN: Type inference failed for: r11v0, types: [X.0AY, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(MFW mfw, RecentTabsDataProvider recentTabsDataProvider, InterfaceC09350Kg interfaceC09350Kg) {
        C22613AoX c22613AoX;
        List listBHk;
        ListenableFuture listenableFuture;
        int iMax;
        String str;
        int i;
        RecentTabsDataProvider recentTabsDataProvider2 = recentTabsDataProvider;
        Object obj = mfw;
        if (C22613AoX.A03(10, interfaceC09350Kg)) {
            c22613AoX = (C22613AoX) interfaceC09350Kg;
            int i2 = c22613AoX.A00;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c22613AoX.A00 = i2 - Integer.MIN_VALUE;
            } else {
                c22613AoX = new C22613AoX(recentTabsDataProvider2, interfaceC09350Kg, 10);
            }
        }
        Object objA00 = c22613AoX.A03;
        Object objA0t = C0AY.A02;
        int i3 = c22613AoX.A00;
        if (i3 == 0) {
            C0AX.A01(objA00);
            if (!C18N.A1X(AbstractC93744aC.A0L(AbstractC47559MkP.A01), 36320962172699676L)) {
                Function0 function0 = (Function0) recentTabsDataProvider2.A09.get(obj);
                if (function0 == null || (listBHk = (List) function0.invoke()) == null) {
                    listBHk = recentTabsDataProvider2.A04.BHk();
                }
                NEG neg = AbstractC47559MkP.A00;
                C273418w c273418w = AbstractC47559MkP.A01;
                int iA08 = C18N.A08(AbstractC93744aC.A0L(c273418w), 36602437149071605L);
                int i4 = -1;
                iMax = -1;
                if (obj == MFW.A03) {
                    iMax = Math.max(0, listBHk.size() - i);
                }
                objA0t = AnonymousClass001.A0t();
                int i5 = 0;
                while (r17.hasNext()) {
                }
                return objA0t;
            }
            Function0 function02 = (Function0) recentTabsDataProvider2.A08.get(obj);
            if (function02 != null && (listenableFuture = (ListenableFuture) function02.invoke()) != null) {
                C22613AoX.A01(recentTabsDataProvider2, obj, c22613AoX, 1);
                objA00 = C5L7.A00(listenableFuture, c22613AoX);
                if (objA00 == objA0t) {
                    return objA0t;
                }
            }
            ListenableFuture listenableFutureBHl = recentTabsDataProvider2.A04.BHl();
            C22613AoX.A01(recentTabsDataProvider2, obj, c22613AoX, 2);
            objA00 = C5L7.A00(listenableFutureBHl, c22613AoX);
        } else {
            if (i3 != 1) {
                if (i3 != 2) {
                    throw AnonymousClass001.A0N();
                }
                obj = c22613AoX.A02;
                recentTabsDataProvider2 = (RecentTabsDataProvider) c22613AoX.A01;
                C0AX.A01(objA00);
                listBHk = (List) objA00;
                NEG neg2 = AbstractC47559MkP.A00;
                C273418w c273418w2 = AbstractC47559MkP.A01;
                int iA082 = C18N.A08(AbstractC93744aC.A0L(c273418w2), 36602437149071605L);
                int i42 = -1;
                iMax = -1;
                if (obj == MFW.A03 && neg2.A01() && C18N.A1X(AbstractC93744aC.A0L(c273418w2), 36320962172830750L) && (i = recentTabsDataProvider2.A00) > 0) {
                    iMax = Math.max(0, listBHk.size() - i);
                }
                objA0t = AnonymousClass001.A0t();
                int i52 = 0;
                for (Object obj2 : listBHk) {
                    int i6 = i52 + 1;
                    if (i52 < 0) {
                        AbstractC16250gj.A1L();
                        throw C0RU.createAndThrow();
                    }
                    C46113Lqe c46113Lqe = (C46113Lqe) obj2;
                    if (i52 == iMax) {
                        SY2 sy2 = SY2.AAT;
                        String strA0R = AbstractC10760Rg.A0R("New tabs (", ')', recentTabsDataProvider2.A00);
                        C24750yX.A0G(strA0R, 2);
                        Lr7 lr7 = new Lr7();
                        lr7.A00 = sy2;
                        lr7.A01 = strA0R;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        objA0t.add(lr7);
                    }
                    Map map = recentTabsDataProvider2.A0A;
                    String str2 = c46113Lqe.A04;
                    BTR btr = (BTR) map.get(str2);
                    FKJ fkj = null;
                    if (btr == null || (i52 - i42 < iA082 && i42 != -1)) {
                        str = null;
                    } else {
                        i42 = i52;
                        str = btr.A01;
                        fkj = (FKJ) btr.A00;
                    }
                    String str3 = c46113Lqe.A09;
                    String str4 = c46113Lqe.A07;
                    String str5 = c46113Lqe.A08;
                    String str6 = c46113Lqe.A05;
                    String str7 = c46113Lqe.A06;
                    String str8 = c46113Lqe.A03;
                    String str9 = c46113Lqe.A02;
                    int i7 = c46113Lqe.A00;
                    boolean z = c46113Lqe.A0A;
                    C46925MWo c46925MWo = recentTabsDataProvider2.A05;
                    StringBuilder sbA13 = ECI.A13(str2);
                    sbA13.append(c46925MWo.A00());
                    sbA13.append('/');
                    AbstractC93764aE.A17(str2, "_web_view_capture.jpg", sbA13);
                    String string = sbA13.toString();
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append(c46925MWo.A00());
                    sbA0k.append('/');
                    AbstractC93764aE.A17(str2, "_favicon_capture.png", sbA0k);
                    String string2 = sbA0k.toString();
                    C24750yX.A0G(str3, 2);
                    AbstractC22363AkO.A0u(3, str4, str5, str6, str7);
                    AbstractC22360AkL.A1Q(str8, str9);
                    C24750yX.A0G(string, 11);
                    C24750yX.A0G(string2, 12);
                    Lr8 lr8 = new Lr8();
                    lr8.A05 = str2;
                    lr8.A0C = str3;
                    lr8.A0A = str4;
                    lr8.A0B = str5;
                    lr8.A07 = str6;
                    lr8.A08 = str7;
                    lr8.A03 = str8;
                    lr8.A02 = str9;
                    lr8.A00 = i7;
                    lr8.A0D = z;
                    lr8.A09 = string;
                    lr8.A04 = string2;
                    lr8.A06 = str;
                    lr8.A01 = fkj;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    objA0t.add(lr8);
                    i52 = i6;
                }
                return objA0t;
            }
            obj = c22613AoX.A02;
            recentTabsDataProvider2 = (RecentTabsDataProvider) c22613AoX.A01;
            C0AX.A01(objA00);
        }
        listBHk = (List) objA00;
        if (listBHk == null) {
            ListenableFuture listenableFutureBHl2 = recentTabsDataProvider2.A04.BHl();
            C22613AoX.A01(recentTabsDataProvider2, obj, c22613AoX, 2);
            objA00 = C5L7.A00(listenableFutureBHl2, c22613AoX);
        } else {
            NEG neg22 = AbstractC47559MkP.A00;
            C273418w c273418w22 = AbstractC47559MkP.A01;
            int iA0822 = C18N.A08(AbstractC93744aC.A0L(c273418w22), 36602437149071605L);
            int i422 = -1;
            iMax = -1;
            if (obj == MFW.A03) {
            }
            objA0t = AnonymousClass001.A0t();
            int i522 = 0;
            while (r17.hasNext()) {
            }
        }
        return objA0t;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A01(MFW mfw, InterfaceC09350Kg interfaceC09350Kg) {
        C22613AoX c22613AoX;
        InterfaceC17470kT interfaceC17470kT;
        Object obj;
        if (C22613AoX.A03(11, interfaceC09350Kg)) {
            c22613AoX = (C22613AoX) interfaceC09350Kg;
            int i = c22613AoX.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22613AoX.A00 = i - Integer.MIN_VALUE;
            } else {
                c22613AoX = new C22613AoX(this, interfaceC09350Kg, 11);
            }
        }
        Object objA00 = c22613AoX.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c22613AoX.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            this.A02 = mfw;
            interfaceC17470kT = this.A0B;
            C22613AoX.A01(interfaceC17470kT, mfw, c22613AoX, 1);
            objA00 = A00(mfw, this, c22613AoX);
            obj = mfw;
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
                return C0Es.A00;
            }
            Object obj2 = c22613AoX.A02;
            interfaceC17470kT = (InterfaceC12030Wt) c22613AoX.A01;
            C0AX.A01(objA00);
            obj = obj2;
        }
        C03R c03rA17 = C18N.A17(obj, objA00);
        c22613AoX.A01 = null;
        c22613AoX.A02 = null;
        c22613AoX.A00 = 2;
        if (interfaceC17470kT.emit(c03rA17, c22613AoX) == c0ay) {
            return c0ay;
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A02(String str, InterfaceC09350Kg interfaceC09350Kg) {
        C22613AoX c22613AoX;
        InterfaceC17470kT interfaceC17470kT;
        Object obj;
        if (C22613AoX.A03(9, interfaceC09350Kg)) {
            c22613AoX = (C22613AoX) interfaceC09350Kg;
            int i = c22613AoX.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22613AoX.A00 = i - Integer.MIN_VALUE;
            } else {
                c22613AoX = new C22613AoX(this, interfaceC09350Kg, 9);
            }
        }
        Object objA00 = c22613AoX.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c22613AoX.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            this.A04.ANg(str);
            interfaceC17470kT = this.A0B;
            MFW mfw = this.A02;
            C22613AoX.A01(interfaceC17470kT, mfw, c22613AoX, 1);
            objA00 = A00(mfw, this, c22613AoX);
            obj = mfw;
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
                return C0Es.A00;
            }
            Object obj2 = c22613AoX.A02;
            interfaceC17470kT = (InterfaceC12030Wt) c22613AoX.A01;
            C0AX.A01(objA00);
            obj = obj2;
        }
        C03R c03rA17 = C18N.A17(obj, objA00);
        c22613AoX.A01 = null;
        c22613AoX.A02 = null;
        c22613AoX.A00 = 2;
        if (interfaceC17470kT.emit(c03rA17, c22613AoX) == c0ay) {
            return c0ay;
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A03(InterfaceC09350Kg interfaceC09350Kg) {
        C22712AqD c22712AqD;
        RecentTabsDataProvider recentTabsDataProvider;
        C0WC c0wc;
        Object obj;
        RecentTabsDataProvider recentTabsDataProvider2 = this;
        if (C22712AqD.A02(3, interfaceC09350Kg)) {
            c22712AqD = (C22712AqD) interfaceC09350Kg;
            int i = c22712AqD.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22712AqD.A00 = i - Integer.MIN_VALUE;
            } else {
                c22712AqD = new C22712AqD(recentTabsDataProvider2, interfaceC09350Kg, 3);
            }
        }
        Object objA0F = c22712AqD.A04;
        C0AY c0ay = C0AY.A02;
        int i2 = c22712AqD.A00;
        try {
        } catch (Throwable th) {
            C18960nH.A0H("RecentTabsDataProvider", "Failed to fetch metadata for ad tabs", th);
        }
        if (i2 == 0) {
            C0AX.A01(objA0F);
            Map mapBi5 = recentTabsDataProvider2.A04.Bi5();
            C47666MmC c47666MmC = recentTabsDataProvider2.A03;
            FbUserSession fbUserSession = recentTabsDataProvider2.A01;
            c22712AqD.A01 = recentTabsDataProvider2;
            c22712AqD.A02 = recentTabsDataProvider2;
            c22712AqD.A00 = 1;
            C42811uK c42811uKA0w = AbstractC22360AkL.A0w(c22712AqD);
            C58472je c58472jeA0H = AbstractC22352AkD.A0H(142);
            List listA0m = AbstractC12100Xa.A0m(mapBi5.keySet());
            C24750yX.A0G(listA0m, 0);
            c58472jeA0H.A0B("ad_ids", listA0m);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A01(c58472jeA0H, "input");
            C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C45523LfL.class, null, "IABTabsMetadataQuery", null, "fbandroid", null, 620061681, 0, 95422342L, 95422342L, false, true));
            C1OB c1obA02 = C1O9.A02(fbUserSession);
            AbstractC93734aB.A1N(c84793wtA0F, 718770159051174L);
            C1E6.A0E(new ED8(c42811uKA0w, mapBi5, 0), c1obA02.A06(c84793wtA0F), ECH.A18(c47666MmC.A00));
            objA0F = c42811uKA0w.A0F();
            if (objA0F == c0ay) {
                return c0ay;
            }
            recentTabsDataProvider = recentTabsDataProvider2;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                Object obj2 = c22712AqD.A03;
                c0wc = (C0WC) c22712AqD.A02;
                recentTabsDataProvider2 = (RecentTabsDataProvider) c22712AqD.A01;
                C0AX.A01(objA0F);
                obj = obj2;
                c0wc.D60(C18N.A17(obj, objA0F));
                NGS ngs = recentTabsDataProvider2.A06;
                int iBHb = recentTabsDataProvider2.A04.BHb();
                int size = recentTabsDataProvider2.A0A.size();
                String str = recentTabsDataProvider2.A07;
                C24750yX.A0G(str, 2);
                NGS.A00(new C46099LqA(null, null, null, null, Integer.valueOf(size), "", str, null, null, iBHb), ngs, "ACTION_TABS_METADATA_FETCH_SUCCESS", "CALL_EXTENSION_BROWSER_TABS_METADATA_FETCH_SUCCESS", true);
                return C0Es.A00;
            }
            recentTabsDataProvider = (RecentTabsDataProvider) c22712AqD.A02;
            recentTabsDataProvider2 = (RecentTabsDataProvider) c22712AqD.A01;
            C0AX.A01(objA0F);
        }
        recentTabsDataProvider.A0A = (Map) objA0F;
        c0wc = recentTabsDataProvider2.A0B;
        MFW mfw = recentTabsDataProvider2.A02;
        C22712AqD.A00(recentTabsDataProvider2, c0wc, mfw, c22712AqD, 2);
        objA0F = A00(mfw, recentTabsDataProvider2, c22712AqD);
        obj = mfw;
        if (objA0F == c0ay) {
            return c0ay;
        }
        c0wc.D60(C18N.A17(obj, objA0F));
        NGS ngs2 = recentTabsDataProvider2.A06;
        int iBHb2 = recentTabsDataProvider2.A04.BHb();
        int size2 = recentTabsDataProvider2.A0A.size();
        String str2 = recentTabsDataProvider2.A07;
        C24750yX.A0G(str2, 2);
        NGS.A00(new C46099LqA(null, null, null, null, Integer.valueOf(size2), "", str2, null, null, iBHb2), ngs2, "ACTION_TABS_METADATA_FETCH_SUCCESS", "CALL_EXTENSION_BROWSER_TABS_METADATA_FETCH_SUCCESS", true);
        return C0Es.A00;
    }
}
