package com.facebook.messaging.quicksnap.repository;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapMedia;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p000X.AbstractC12100Xa;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC29061Hl;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.BJ6;
import p000X.BJ7;
import p000X.BJ8;
import p000X.BJ9;
import p000X.BJA;
import p000X.BJB;
import p000X.BJC;
import p000X.BJD;
import p000X.BJE;
import p000X.BJF;
import p000X.BJG;
import p000X.BJH;
import p000X.BJI;
import p000X.BSi;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0BU;
import p000X.C18N;
import p000X.C23852BOf;
import p000X.C23853BOg;
import p000X.C23854BOh;
import p000X.C23855BOi;
import p000X.C23934BRl;
import p000X.C28993Dkj;
import p000X.CJ1;
import p000X.CJ2;
import p000X.HT4;
import p000X.InterfaceC09350Kg;

/* loaded from: classes6.dex */
public final class MsgrQuicksnapBucketMapper {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x02b9  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:211:0x0078 -> B:207:0x0061). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:213:0x0086 -> B:207:0x0061). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:215:0x0093 -> B:207:0x0061). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:217:0x0099 -> B:207:0x0061). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:219:0x009f -> B:207:0x0061). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:221:0x00a5 -> B:207:0x0061). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:223:0x00ad -> B:207:0x0061). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:225:0x00b3 -> B:207:0x0061). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:227:0x00b9 -> B:207:0x0061). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:229:0x00bf -> B:207:0x0061). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:231:0x00c7 -> B:207:0x0061). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:233:0x00d0 -> B:207:0x0061). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:235:0x00da -> B:207:0x0061). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:237:0x00e8 -> B:207:0x0061). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:306:0x0224 -> B:207:0x0061). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:311:0x0250 -> B:206:0x004d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(FbUserSession fbUserSession, BJI bji, InterfaceC09350Kg interfaceC09350Kg) {
        C28993Dkj c28993Dkj;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        HT4 ht4A0J3;
        List listA0t;
        MsgrQuicksnapThreadkeyRepositoryImpl msgrQuicksnapThreadkeyRepositoryImpl;
        Iterator it;
        int i;
        HT4 ht4A0J4;
        HT4 ht4;
        HT4 ht4A0N;
        HT4 ht4A0J5;
        HT4 ht42;
        HT4 ht4A0N2;
        HT4 ht4A0J6;
        HT4 ht43;
        HT4 ht4A0J7;
        String strA0m;
        C23854BOh c23854BOhA0w;
        String strA0k;
        C23854BOh c23854BOhA0w2;
        C23853BOg c23853BOg;
        C23852BOf c23852BOfA0w;
        BJ9 bj9A0w;
        String strA0m2;
        C23854BOh c23854BOhA0w3;
        C23853BOg c23853BOg2;
        C23852BOf c23852BOfA0w2;
        BJ9 bj9A0w2;
        HT4 ht44;
        String strA0n;
        C23854BOh c23854BOhA0w4;
        C23853BOg c23853BOg3;
        C23852BOf c23852BOfA0w3;
        BJ9 bj9A0w3;
        TreeJNI treeJNIA0R;
        C23853BOg c23853BOg4;
        C23852BOf c23852BOfA0w4;
        BJ9 bj9A0w4;
        TreeJNI treeJNIA0R2;
        HT4 ht4A0J8;
        if (interfaceC09350Kg instanceof C28993Dkj) {
            c28993Dkj = (C28993Dkj) interfaceC09350Kg;
            int i2 = c28993Dkj.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c28993Dkj.label = i2 - Integer.MIN_VALUE;
            } else {
                c28993Dkj = new C28993Dkj(this, interfaceC09350Kg);
            }
        }
        Object objA00 = c28993Dkj.result;
        C0AY c0ay = C0AY.A02;
        int i3 = c28993Dkj.label;
        if (i3 == 0) {
            C0AX.A01(objA00);
            HT4 ht4A0F = AbstractC165607oQ.A0F(bji, BJH.class, 1051785421);
            if (ht4A0F == null || (ht4A0J = C18N.A0J(ht4A0F, BJG.class, 1091464861, 1760890051)) == null || (ht4A0J2 = C18N.A0J(ht4A0J, BJF.class, 1862143381, -762011822)) == null || (ht4A0J3 = C18N.A0J(ht4A0J2, BJE.class, -1401658911, 970057250)) == null) {
                return null;
            }
            listA0t = AnonymousClass001.A0t();
            msgrQuicksnapThreadkeyRepositoryImpl = (MsgrQuicksnapThreadkeyRepositoryImpl) AbstractC29061Hl.A06(fbUserSession, 82724);
            it = AbstractC22354AkF.A0q(ht4A0J3, BJD.class, -2067730419).iterator();
            i = 0;
            if (it.hasNext()) {
            }
        } else {
            if (i3 != 1) {
                throw AnonymousClass001.A0N();
            }
            int i4 = c28993Dkj.I$0;
            CJ2 cj2 = (CJ2) c28993Dkj.L$8;
            CJ1 cj1 = (CJ1) c28993Dkj.L$7;
            List listA0m = (List) c28993Dkj.L$6;
            String strA0t = (String) c28993Dkj.L$5;
            String strA0l = (String) c28993Dkj.L$4;
            String strA0m3 = (String) c28993Dkj.L$3;
            it = (Iterator) c28993Dkj.L$2;
            msgrQuicksnapThreadkeyRepositoryImpl = (MsgrQuicksnapThreadkeyRepositoryImpl) c28993Dkj.L$1;
            listA0t = (List) c28993Dkj.L$0;
            C0AX.A01(objA00);
            listA0t.add(new C23934BRl((ThreadKey) objA00, cj1, cj2, strA0m3, strA0l, strA0t, listA0m));
            i = i4;
            if (it.hasNext()) {
                i4 = i + 1;
                HT4 ht4A0V = AbstractC93734aB.A0V(it);
                HT4 ht4A0N3 = AbstractC22353AkE.A0N(ht4A0V, BJC.class, 1928566749);
                if (ht4A0N3 != null && (ht4A0J4 = C18N.A0J(ht4A0N3, BJ7.class, 106164915, -1973000061)) != null && (ht4 = (HT4) ht4A0J4.A0N(BJ6.class, 1662246696)) != null && (strA0m3 = ht4.A0m()) != null && (ht4A0N = AbstractC22353AkE.A0N(ht4A0V, BJC.class, 1928566749)) != null && (ht4A0J5 = C18N.A0J(ht4A0N, BJ7.class, 106164915, -1973000061)) != null && (ht42 = (HT4) ht4A0J5.A0N(BJ6.class, 1662246696)) != null && (strA0l = ht42.A0l()) != null && (ht4A0N2 = AbstractC22353AkE.A0N(ht4A0V, BJC.class, 1928566749)) != null && (ht4A0J6 = C18N.A0J(ht4A0N2, BJ7.class, 106164915, -1973000061)) != null && (ht43 = (HT4) ht4A0J6.A0N(BJ6.class, 1662246696)) != null && (strA0t = ht43.A0t(1565793390)) != null) {
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    HT4 ht4A0N4 = AbstractC22353AkE.A0N(ht4A0V, BJC.class, 1928566749);
                    if (ht4A0N4 != null && (ht4A0J7 = C18N.A0J(ht4A0N4, BJB.class, 1697943580, -1233316098)) != null) {
                        Iterator it2 = AbstractC12100Xa.A11(AbstractC22354AkF.A0q(ht4A0J7, C23855BOi.class, 596691384)).iterator();
                        while (it2.hasNext()) {
                            C0BU c0bu = (C0BU) it2.next();
                            int i5 = c0bu.A00;
                            C23855BOi c23855BOi = (C23855BOi) c0bu.A01;
                            C23854BOh c23854BOhA0w5 = c23855BOi.A0w();
                            if (c23854BOhA0w5 != null && (strA0m = c23854BOhA0w5.A0m()) != null && (c23854BOhA0w = c23855BOi.A0w()) != null) {
                                long timeValue = c23854BOhA0w.getTimeValue(1932333101);
                                C23854BOh c23854BOhA0w6 = c23855BOi.A0w();
                                if (c23854BOhA0w6 == null || (ht4A0J8 = C18N.A0J(c23854BOhA0w6, BJA.class, 954925063, -1086115675)) == null || (strA0k = ht4A0J8.A0k()) == null) {
                                    strA0k = "";
                                }
                                C23854BOh c23854BOhA0w7 = c23855BOi.A0w();
                                if (c23854BOhA0w7 != null && !c23854BOhA0w7.A0w().isEmpty() && (c23854BOhA0w2 = c23855BOi.A0w()) != null && (c23853BOg = (C23853BOg) c23854BOhA0w2.A0w().get(0)) != null && (c23852BOfA0w = c23853BOg.A0w()) != null && (bj9A0w = c23852BOfA0w.A0w()) != null && (strA0m2 = bj9A0w.A0m()) != null && (c23854BOhA0w3 = c23855BOi.A0w()) != null && (c23853BOg2 = (C23853BOg) c23854BOhA0w3.A0w().get(0)) != null && (c23852BOfA0w2 = c23853BOg2.A0w()) != null && (bj9A0w2 = c23852BOfA0w2.A0w()) != null && (ht44 = (HT4) bj9A0w2.A0R(BJ8.class, 1277227889)) != null && (strA0n = ht44.A0n()) != null && (c23854BOhA0w4 = c23855BOi.A0w()) != null && (c23853BOg3 = (C23853BOg) c23854BOhA0w4.A0w().get(0)) != null && (c23852BOfA0w3 = c23853BOg3.A0w()) != null && (bj9A0w3 = c23852BOfA0w3.A0w()) != null && (treeJNIA0R = bj9A0w3.A0R(BJ8.class, 1277227889)) != null) {
                                    int iA05 = AbstractC165607oQ.A05(treeJNIA0R);
                                    C23854BOh c23854BOhA0w8 = c23855BOi.A0w();
                                    if (c23854BOhA0w8 != null && (c23853BOg4 = (C23853BOg) c23854BOhA0w8.A0w().get(0)) != null && (c23852BOfA0w4 = c23853BOg4.A0w()) != null && (bj9A0w4 = c23852BOfA0w4.A0w()) != null && (treeJNIA0R2 = bj9A0w4.A0R(BJ8.class, 1277227889)) != null) {
                                        arrayListA0t.add(new BSi(new MsgrQuicksnapMedia(strA0m2, strA0n, iA05, AbstractC165607oQ.A04(treeJNIA0R2)), i5 % 2 == 0 ? CJ2.A02 : CJ2.A03, strA0m, strA0k, TimeUnit.SECONDS.toMillis(timeValue)));
                                    }
                                }
                            }
                        }
                        if (!arrayListA0t.isEmpty()) {
                            listA0m = AbstractC12100Xa.A0m(arrayListA0t);
                            cj1 = CJ1.A02;
                            cj2 = i % 2 == 0 ? CJ2.A02 : CJ2.A03;
                            c28993Dkj.L$0 = listA0t;
                            c28993Dkj.L$1 = msgrQuicksnapThreadkeyRepositoryImpl;
                            c28993Dkj.L$2 = it;
                            c28993Dkj.L$3 = strA0m3;
                            c28993Dkj.L$4 = strA0l;
                            c28993Dkj.L$5 = strA0t;
                            c28993Dkj.L$6 = listA0m;
                            c28993Dkj.L$7 = cj1;
                            c28993Dkj.L$8 = cj2;
                            c28993Dkj.I$0 = i4;
                            c28993Dkj.label = 1;
                            objA00 = msgrQuicksnapThreadkeyRepositoryImpl.A00(strA0m3, c28993Dkj);
                            if (objA00 == c0ay) {
                                return c0ay;
                            }
                            listA0t.add(new C23934BRl((ThreadKey) objA00, cj1, cj2, strA0m3, strA0l, strA0t, listA0m));
                        }
                    }
                }
                i = i4;
                if (it.hasNext()) {
                    return AbstractC12100Xa.A0m(listA0t);
                }
            }
        }
    }
}
