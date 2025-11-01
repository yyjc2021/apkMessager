package com.facebook.messaging.avatar.stickersuggestions.datasource;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.fbavatar.config.AvatarConfigRepository;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.stickers.model.AvatarStickerMetadata;
import com.facebook.stickers.model.Sticker;
import com.facebook.stickers.model.StickerCapabilities;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p000X.AbstractC1519679d;
import p000X.AbstractC165597oP;
import p000X.AbstractC165607oQ;
import p000X.AbstractC1718680i;
import p000X.AbstractC18180ln;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.AbstractC91064Mx;
import p000X.AbstractC93724aA;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.B7M;
import p000X.B7N;
import p000X.B7O;
import p000X.B7P;
import p000X.B7Q;
import p000X.B7R;
import p000X.B7S;
import p000X.B7T;
import p000X.B7U;
import p000X.B7V;
import p000X.B7W;
import p000X.B7X;
import p000X.B7Y;
import p000X.BO4;
import p000X.C03R;
import p000X.C05A;
import p000X.C0AK;
import p000X.C0AW;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0C4;
import p000X.C0Es;
import p000X.C0RG;
import p000X.C141366jS;
import p000X.C143476nB;
import p000X.C1718480g;
import p000X.C17700kr;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1CO;
import p000X.C209549xp;
import p000X.C22451Alr;
import p000X.C22557Anc;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C27488Cvx;
import p000X.C28985Dkb;
import p000X.C36995Hgk;
import p000X.C58472je;
import p000X.C84783ws;
import p000X.C84793wt;
import p000X.EnumC143496nE;
import p000X.HT4;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC164777mk;

/* loaded from: classes6.dex */
public final class IntentStickerFetcher implements InterfaceC164777mk {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C27488Cvx A07;
    public C27488Cvx A08;
    public String A09;
    public ConcurrentHashMap A0A;
    public ConcurrentHashMap A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;

    /* JADX WARN: Removed duplicated region for block: B:403:0x04e0  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x02f0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:434:0x020f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(IntentStickerFetcher intentStickerFetcher, List list, InterfaceC09350Kg interfaceC09350Kg, boolean z, boolean z2) throws Throwable {
        C28985Dkb c28985Dkb;
        Object objA01;
        BO4 bo4;
        B7S b7sA0w;
        BO4 bo42;
        B7S b7sA0w2;
        String strA0t;
        Integer numA0e;
        String strA0m;
        C03R c03r;
        String strA00;
        EnumC143496nE enumC143496nE;
        StickerCapabilities stickerCapabilities;
        TreeJNI treeJNIA0L;
        String strA0n;
        String strA0n2;
        BO4 bo43;
        B7S b7sA0w3;
        HT4 ht4A0J;
        BO4 bo44;
        B7S b7sA0w4;
        HT4 ht4A0J2;
        IntentStickerFetcher intentStickerFetcher2 = intentStickerFetcher;
        boolean z3 = z;
        List list2 = list;
        boolean z4 = z2;
        if (interfaceC09350Kg instanceof C28985Dkb) {
            c28985Dkb = (C28985Dkb) interfaceC09350Kg;
            int i = c28985Dkb.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28985Dkb.label = i - Integer.MIN_VALUE;
            } else {
                c28985Dkb = new C28985Dkb(intentStickerFetcher2, interfaceC09350Kg);
            }
        }
        Object obj = c28985Dkb.result;
        C0AY c0ay = C0AY.A02;
        int i2 = c28985Dkb.label;
        if (i2 == 0) {
            C0AX.A01(obj);
            C273418w.A0C(intentStickerFetcher2.A04).markerStart(192481029);
            AvatarConfigRepository avatarConfigRepository = (AvatarConfigRepository) C273418w.A0D(intentStickerFetcher2.A02);
            c28985Dkb.L$0 = intentStickerFetcher2;
            c28985Dkb.L$1 = list2;
            c28985Dkb.Z$0 = z3;
            c28985Dkb.Z$1 = z4;
            c28985Dkb.label = 1;
            objA01 = avatarConfigRepository.A01(c28985Dkb);
            if (objA01 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            z4 = c28985Dkb.Z$1;
            z3 = c28985Dkb.Z$0;
            list2 = (List) c28985Dkb.L$1;
            intentStickerFetcher2 = (IntentStickerFetcher) c28985Dkb.L$0;
            C0AX.A01(obj);
            objA01 = ((C0AW) obj).value;
        }
        C273418w.A0C(intentStickerFetcher2.A04).markerAnnotate(192481029, "is_prefetch", z4);
        String strA0t2 = null;
        if (objA01 instanceof C0AK) {
            objA01 = null;
        }
        if (objA01 == null) {
            C273418w.A0C(intentStickerFetcher2.A04).markerAnnotate(192481029, "fail_reason", AbstractC165597oP.A00(536));
            C273418w.A0C(intentStickerFetcher2.A04).markerEnd(192481029, (short) 3);
        } else {
            C141366jS c141366jS = ((AvatarConfigRepository) C273418w.A0D(intentStickerFetcher2.A02)).A00;
            String str = c141366jS != null ? c141366jS.A04 : null;
            if (str == null) {
                str = "";
            }
            intentStickerFetcher2.A09 = str;
            String str2 = z4 ? "ONLY_HINTS" : "ALL";
            C58472je c58472jeA0H = AbstractC22352AkD.A0H(119);
            c58472jeA0H.A0A("mode", str2);
            c58472jeA0H.A07(C18M.A00(462), Boolean.valueOf(z3));
            C273418w.A0G(intentStickerFetcher2.A06);
            c58472jeA0H.A0A(AbstractC93724aA.A00(387), String.valueOf(C18N.A08(C1CO.A0B(intentStickerFetcher2.A01, 0), 36601814378289104L)));
            C273418w.A0G(intentStickerFetcher2.A06);
            c58472jeA0H.A07(AbstractC165597oP.A00(562), C18P.A0b(C1CO.A0B(intentStickerFetcher2.A01, 0), 36320339400343798L));
            c58472jeA0H.A07(AbstractC165597oP.A00(577), true);
            c58472jeA0H.A0B("intents", list2);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A01(c58472jeA0H, "input_data");
            graphQlQueryParamSetA0U.A06(AbstractC165597oP.A00(426), str);
            C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(BO4.class, null, "MsgrContextualSuggestionsRankedQuery", null, "fbandroid", null, 459287716, 0, 1025548953L, 1025548953L, false, true));
            long jA08 = C18N.A08(C273418w.A09(intentStickerFetcher2.A06), 36601814378354641L) * 3600000;
            c84793wtA0F.A04 = jA08;
            ((AbstractC91064Mx) c84793wtA0F).A03 = jA08;
            C22557Anc c22557AncA01 = C22557Anc.A01(intentStickerFetcher2, 25);
            try {
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) AbstractC93744aC.A0T(intentStickerFetcher2.A01, c84793wtA0F).get(10000L, TimeUnit.MILLISECONDS);
                C273418w.A0C(intentStickerFetcher2.A04).markerEnd(192481029, (short) 2);
                ImmutableList immutableListA0x = (abstractC1519679d == null || (bo44 = (BO4) abstractC1519679d.A03) == null || (b7sA0w4 = bo44.A0w()) == null || (ht4A0J2 = C18N.A0J(b7sA0w4, B7R.class, 207576013, 2088468121)) == null) ? null : AbstractC165607oQ.A0x(ht4A0J2, B7N.class, 1214991763, -628443130);
                ImmutableList immutableListA0x2 = (abstractC1519679d == null || (bo43 = (BO4) abstractC1519679d.A03) == null || (b7sA0w3 = bo43.A0w()) == null || (ht4A0J = C18N.A0J(b7sA0w3, B7R.class, 207576013, 2088468121)) == null) ? null : AbstractC165607oQ.A0x(ht4A0J, B7Q.class, -1864349520, 979037518);
                if (immutableListA0x != null) {
                    Iterator<E> it = immutableListA0x.iterator();
                    while (it.hasNext()) {
                        HT4 ht4A0V = AbstractC93734aB.A0V(it);
                        ImmutableList immutableListA0x3 = AbstractC165607oQ.A0x(ht4A0V, B7M.class, 1531715286, 1629143148);
                        ArrayList arrayListA1S = AnonymousClass177.A1S(immutableListA0x3);
                        Iterator<E> it2 = immutableListA0x3.iterator();
                        while (it2.hasNext()) {
                            arrayListA1S.add(AbstractC165607oQ.A0H(AbstractC93734aB.A0V(it2), B7Y.class, 1791084754, 1501725084));
                        }
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        Iterator it3 = arrayListA1S.iterator();
                        while (it3.hasNext()) {
                            HT4 ht4A0V2 = AbstractC93734aB.A0V(it3);
                            HT4 ht4A0J3 = C18N.A0J(ht4A0V2, B7X.class, -1890252483, 31605821);
                            if (ht4A0J3 != null) {
                                C143476nB c143476nB = new C143476nB();
                                String strA0m2 = ht4A0J3.A0m();
                                HT4 ht4 = (HT4) ht4A0J3.A0R(B7V.class, -1227556855);
                                Uri uriA04 = (ht4 == null || (strA0n2 = ht4.A0n()) == null) ? null : C0C4.A04(strA0n2);
                                if (strA0m2 != null && uriA04 != null) {
                                    c143476nB.A0D = strA0m2;
                                    EnumC143496nE enumC143496nE2 = EnumC143496nE.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                                    c143476nB.A0A = (EnumC143496nE) ht4A0J3.A0h(enumC143496nE2, -2030994180);
                                    HT4 ht4A0J4 = C18N.A0J(ht4A0J3, B7U.class, -1599248542, -1261138398);
                                    String strA0l = ht4A0J4 != null ? ht4A0J4.A0l() : null;
                                    HT4 ht4A0J5 = C18N.A0J(ht4A0J3, B7U.class, -1599248542, -1261138398);
                                    c143476nB.A0B = new AvatarStickerMetadata(strA0l, 1, ht4A0J5 != null ? ht4A0J5.A0m() : null, null, false);
                                    c143476nB.A0E = ht4A0J3.A0s();
                                    c143476nB.A08 = uriA04;
                                    HT4 ht4A0J6 = C18N.A0J(ht4A0J3, B7T.class, -1421463617, -2107720317);
                                    c143476nB.A01 = (ht4A0J6 == null || (strA0n = ht4A0J6.A0n()) == null) ? null : C0C4.A04(strA0n);
                                    EnumC143496nE enumC143496nE3 = (EnumC143496nE) ht4A0J3.A0h(enumC143496nE2, -2030994180);
                                    int iOrdinal = enumC143496nE3 == null ? -1 : enumC143496nE3.ordinal();
                                    if (iOrdinal == 1 || iOrdinal == 2) {
                                        strA00 = "2191329907595522";
                                        c143476nB.A0F = strA00;
                                        enumC143496nE = (EnumC143496nE) ht4A0J3.A0h(enumC143496nE2, -2030994180);
                                        if (enumC143496nE != null) {
                                            int iOrdinal2 = enumC143496nE.ordinal();
                                            if (iOrdinal2 == 1) {
                                                TriState triStateValueOf = TriState.valueOf(true);
                                                stickerCapabilities = new StickerCapabilities(triStateValueOf, triStateValueOf, triStateValueOf, triStateValueOf, triStateValueOf, triStateValueOf, triStateValueOf);
                                            } else if (iOrdinal2 == 6) {
                                                TriState triState = TriState.NO;
                                                stickerCapabilities = new StickerCapabilities(triState, triState, TriState.YES, triState, triState, triState, triState);
                                            } else if (iOrdinal2 == 7 && (treeJNIA0L = ht4A0J3.A0L(3432985, B7W.class, 840665314)) != null) {
                                                stickerCapabilities = AbstractC1718680i.A01(AbstractC93744aC.A0D(treeJNIA0L, 2131704662), AbstractC93744aC.A0D(treeJNIA0L, -1687276926), AbstractC93744aC.A0D(treeJNIA0L, -418104533), AbstractC93744aC.A0D(treeJNIA0L, 647178427), AbstractC93744aC.A0D(treeJNIA0L, -1672298513), AbstractC93744aC.A0D(treeJNIA0L, 1061423467), AbstractC93744aC.A0D(treeJNIA0L, -772418639));
                                            }
                                            c143476nB.A03(stickerCapabilities);
                                            arrayListA0t.add(new C36995Hgk(c143476nB.A00(), (float) ht4A0V2.getDoubleValue(-791592328)));
                                        }
                                    } else {
                                        if (iOrdinal != 6) {
                                            HT4 ht4A0J7 = C18N.A0J(ht4A0J3, B7W.class, 3432985, 840665314);
                                            if (ht4A0J7 != null && (strA00 = ht4A0J7.A0m()) != null) {
                                            }
                                        } else {
                                            strA00 = AbstractC165597oP.A00(185);
                                        }
                                        c143476nB.A0F = strA00;
                                        enumC143496nE = (EnumC143496nE) ht4A0J3.A0h(enumC143496nE2, -2030994180);
                                        if (enumC143496nE != null) {
                                        }
                                    }
                                }
                            }
                        }
                        String strA0t3 = ht4A0V.A0t(-1183762788);
                        if (strA0t3 != null) {
                            boolean booleanValue = ht4A0V.getBooleanValue(-1334475602);
                            C27488Cvx c27488Cvx = booleanValue ? intentStickerFetcher2.A07 : intentStickerFetcher2.A08;
                            if (booleanValue) {
                                intentStickerFetcher2.A0B.put(strA0t3, true);
                            }
                            c27488Cvx.A00.putAll(C18O.A0x(strA0t3, arrayListA0t));
                            ConcurrentHashMap concurrentHashMap = intentStickerFetcher2.A0A;
                            ArrayList arrayListA1S2 = AnonymousClass177.A1S(arrayListA0t);
                            Iterator it4 = arrayListA0t.iterator();
                            while (it4.hasNext()) {
                                Sticker sticker = (Sticker) ((C36995Hgk) it4.next()).A01;
                                AbstractC22356AkH.A1V(sticker.A0D, C18N.A17(sticker, Long.valueOf(((C1718480g) C273418w.A0D(intentStickerFetcher2.A05)).A00(sticker))), arrayListA1S2);
                            }
                            C05A.A0F(arrayListA1S2, concurrentHashMap);
                        }
                    }
                }
                if (immutableListA0x2 != null) {
                    Iterator<E> it5 = immutableListA0x2.iterator();
                    while (it5.hasNext()) {
                        HT4 ht4A0V3 = AbstractC93734aB.A0V(it5);
                        ImmutableList immutableListA0c = ht4A0V3.A0c(1531715286, B7P.class, -1950904091);
                        ArrayList arrayListA0y = AbstractC22356AkH.A0y(immutableListA0c);
                        Iterator<E> it6 = immutableListA0c.iterator();
                        while (it6.hasNext()) {
                            HT4 ht4A0V4 = AbstractC93734aB.A0V(it6);
                            HT4 ht4A0J8 = C18N.A0J(ht4A0V4, B7O.class, -1890252483, -1274384593);
                            C36995Hgk c36995Hgk = (ht4A0J8 == null || (strA0m = ht4A0J8.A0m()) == null || (c03r = (C03R) intentStickerFetcher2.A0A.get(strA0m)) == null) ? null : new C36995Hgk((Sticker) c03r.first, (float) ht4A0V4.getDoubleValue(-791592328));
                            if (c36995Hgk != null) {
                                arrayListA0y.add(c36995Hgk);
                            }
                        }
                        String strA0t4 = ht4A0V3.A0t(-988963143);
                        if (strA0t4 != null) {
                            (ht4A0V3.getBooleanValue(-1334475602) ? intentStickerFetcher2.A07 : intentStickerFetcher2.A08).A01.putAll(C18O.A0x(strA0t4, arrayListA0y));
                        }
                    }
                }
                Integer numA0k = AbstractC22352AkD.A0k((abstractC1519679d == null || (bo42 = (BO4) abstractC1519679d.A03) == null || (b7sA0w2 = bo42.A0w()) == null || (strA0t = b7sA0w2.A0t(-779165007)) == null || (numA0e = AbstractC18180ln.A0e(strA0t)) == null) ? -1 : numA0e.intValue());
                if (abstractC1519679d != null && (bo4 = (BO4) abstractC1519679d.A03) != null && (b7sA0w = bo4.A0w()) != null) {
                    strA0t2 = b7sA0w.A0t(2104871393);
                }
                if (strA0t2 == null) {
                    strA0t2 = "";
                }
                return C18N.A17(numA0k, strA0t2);
            } catch (InterruptedException | ExecutionException | TimeoutException e) {
                c22557AncA01.invoke(e);
            }
        }
        return C18N.A17(AbstractC22352AkD.A0k(-1), "");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final C03R A01(Sticker sticker) {
        String str;
        boolean z;
        C03R c03r = (C03R) this.A0A.get(sticker.A0D);
        if (c03r == null) {
            return null;
        }
        long jA00 = C273418w.A00(this.A03);
        String str2 = this.A09;
        C141366jS c141366jS = ((AvatarConfigRepository) C273418w.A0D(this.A02)).A00;
        if (c141366jS == null || (str = c141366jS.A04) == null) {
            str = "";
        }
        if (C24750yX.areEqual(str2, str)) {
            z = AnonymousClass001.A07(c03r.second) <= jA00;
        }
        return AbstractC22357AkI.A13(c03r.first, z);
    }

    public static final C03R A02(List list) {
        Object next;
        String str;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : list) {
            if (((C209549xp) obj).A00 == C0RG.A15) {
                arrayListA0t.add(obj);
            }
        }
        ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0t);
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(((C209549xp) it.next()).A01);
        }
        Iterator it2 = list.iterator();
        do {
            next = null;
            if (!it2.hasNext()) {
                break;
            }
            next = it2.next();
        } while (((C209549xp) next).A00 != C0RG.A1G);
        C209549xp c209549xp = (C209549xp) next;
        if (c209549xp == null || (str = c209549xp.A01) == null) {
            str = "";
        }
        return C18N.A17(str, arrayListA1R);
    }

    @Override // p000X.InterfaceC164777mk
    public boolean A8B(List list) {
        C24750yX.A0G(list, 0);
        if (list.isEmpty()) {
            return this.A0C;
        }
        List list2 = (List) A02(list).second;
        if (!this.A0D) {
            return false;
        }
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                if (!this.A0B.containsKey(it.next())) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0047  */
    @Override // p000X.InterfaceC164777mk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object ATc(InterfaceC09350Kg interfaceC09350Kg, boolean z) throws Throwable {
        C22451Alr c22451AlrA00;
        IntentStickerFetcher intentStickerFetcher;
        if (C22451Alr.A01(3, interfaceC09350Kg)) {
            c22451AlrA00 = (C22451Alr) interfaceC09350Kg;
            int i = c22451AlrA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22451AlrA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22451AlrA00 = C22451Alr.A00(this, interfaceC09350Kg, 3);
            }
        }
        Object objA00 = c22451AlrA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22451AlrA00.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            this.A0D = true;
            if (z) {
                this.A0C = true;
            }
            this.A0E = true;
            c22451AlrA00.A01 = this;
            c22451AlrA00.A00 = 1;
            objA00 = A00(this, C17700kr.A00, c22451AlrA00, z, !z);
            if (objA00 == c0ay) {
                return c0ay;
            }
            intentStickerFetcher = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            intentStickerFetcher = (IntentStickerFetcher) c22451AlrA00.A01;
            C0AX.A01(objA00);
        }
        intentStickerFetcher.A0E = false;
        return objA00;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0052  */
    @Override // p000X.InterfaceC164777mk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object ATo(List list, InterfaceC09350Kg interfaceC09350Kg, boolean z) {
        C22451Alr c22451AlrA00;
        IntentStickerFetcher intentStickerFetcher;
        if (C22451Alr.A01(4, interfaceC09350Kg)) {
            c22451AlrA00 = (C22451Alr) interfaceC09350Kg;
            int i = c22451AlrA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22451AlrA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22451AlrA00 = C22451Alr.A00(this, interfaceC09350Kg, 4);
            }
        }
        Object obj = c22451AlrA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22451AlrA00.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            if (!this.A0C) {
                if (list.isEmpty()) {
                    this.A0C = true;
                }
                List list2 = (List) A02(list).second;
                this.A0E = true;
                c22451AlrA00.A01 = this;
                c22451AlrA00.A00 = 1;
                if (A00(this, list2, c22451AlrA00, z, false) == c0ay) {
                    return c0ay;
                }
                intentStickerFetcher = this;
            }
            return C0Es.A00;
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        intentStickerFetcher = (IntentStickerFetcher) c22451AlrA00.A01;
        C0AX.A01(obj);
        intentStickerFetcher.A0E = false;
        return C0Es.A00;
    }

    @Override // p000X.InterfaceC164777mk
    public List BFr(List list) {
        ArrayList arrayListA0t;
        C03R c03rA02 = A02(list);
        String str = (String) c03rA02.first;
        List list2 = (List) c03rA02.second;
        List listA00 = this.A07.A00(list2, str);
        if (listA00.isEmpty()) {
            List listA002 = this.A08.A00(list2, str);
            arrayListA0t = AnonymousClass001.A0t();
            Iterator it = listA002.iterator();
            while (it.hasNext()) {
                C03R c03rA01 = A01((Sticker) it.next());
                if (c03rA01 != null) {
                    arrayListA0t.add(c03rA01);
                }
            }
        } else {
            arrayListA0t = AnonymousClass001.A0t();
            Iterator it2 = listA00.iterator();
            while (it2.hasNext()) {
                C03R c03rA012 = A01((Sticker) it2.next());
                if (c03rA012 != null) {
                    arrayListA0t.add(c03rA012);
                }
            }
        }
        return arrayListA0t;
    }

    @Override // p000X.InterfaceC164777mk
    public boolean BXY() {
        return this.A0E;
    }

    @Override // p000X.InterfaceC164777mk
    public Object Cly(InterfaceC09350Kg interfaceC09350Kg, boolean z) throws Throwable {
        this.A0A.clear();
        this.A0D = false;
        this.A0C = false;
        this.A0B.clear();
        C27488Cvx c27488Cvx = this.A08;
        c27488Cvx.A00.clear();
        c27488Cvx.A01.clear();
        C27488Cvx c27488Cvx2 = this.A07;
        c27488Cvx2.A00.clear();
        c27488Cvx2.A01.clear();
        Object objATc = ATc(interfaceC09350Kg, z);
        return objATc != C0AY.A02 ? C0Es.A00 : objATc;
    }

    @Override // p000X.InterfaceC164777mk
    public void DCU() {
    }
}
