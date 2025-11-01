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
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import p000X.AbstractC1519679d;
import p000X.AbstractC165607oQ;
import p000X.AbstractC1718680i;
import p000X.AbstractC42681u7;
import p000X.AbstractC43061un;
import p000X.AbstractC63382tr;
import p000X.AbstractC91064Mx;
import p000X.AbstractC93724aA;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C03R;
import p000X.C0AK;
import p000X.C0AW;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0C4;
import p000X.C0Es;
import p000X.C141366jS;
import p000X.C143476nB;
import p000X.C1717880a;
import p000X.C1717980b;
import p000X.C1718080c;
import p000X.C1718180d;
import p000X.C1718280e;
import p000X.C1718380f;
import p000X.C1718480g;
import p000X.C1718580h;
import p000X.C17700kr;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1CO;
import p000X.C209549xp;
import p000X.C22429AlT;
import p000X.C22451Alr;
import p000X.C22557Anc;
import p000X.C273418w;
import p000X.C28998Dko;
import p000X.C4GG;
import p000X.C58472je;
import p000X.C80Z;
import p000X.C84783ws;
import p000X.C84793wt;
import p000X.EnumC143496nE;
import p000X.HT4;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC164777mk;

/* loaded from: classes5.dex */
public final class TheOneStickerFetcher implements InterfaceC164777mk {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public ConcurrentHashMap A07;
    public AtomicBoolean A08;
    public AbstractC63382tr A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;

    /* JADX WARN: Removed duplicated region for block: B:239:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0224 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:257:0x02e9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0154 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0154 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(TheOneStickerFetcher theOneStickerFetcher, String str, InterfaceC09350Kg interfaceC09350Kg, boolean z) throws Throwable {
        C28998Dko c28998Dko;
        Object objA01;
        AbstractC1519679d abstractC1519679d;
        HT4 ht4;
        HT4 ht4A0J;
        String strA0m;
        EnumC143496nE enumC143496nE;
        String strA0m2;
        StickerCapabilities stickerCapabilities;
        String strA0m3;
        C03R c03rA17;
        Object obj;
        TreeJNI treeJNIA0L;
        String strA0n;
        String strA0n2;
        TheOneStickerFetcher theOneStickerFetcher2 = theOneStickerFetcher;
        String str2 = str;
        boolean z2 = z;
        if (C28998Dko.A00(1, interfaceC09350Kg)) {
            c28998Dko = (C28998Dko) interfaceC09350Kg;
            int i = c28998Dko.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28998Dko.A00 = i - Integer.MIN_VALUE;
            } else {
                c28998Dko = new C28998Dko(theOneStickerFetcher2, interfaceC09350Kg, 1);
            }
        }
        Object obj2 = c28998Dko.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c28998Dko.A00;
        if (i2 == 0) {
            C0AX.A01(obj2);
            if (!theOneStickerFetcher2.A08.getAndSet(true)) {
                C273418w.A0C(theOneStickerFetcher2.A04).markerStart(192490478);
                AvatarConfigRepository avatarConfigRepository = (AvatarConfigRepository) C273418w.A0D(theOneStickerFetcher2.A02);
                c28998Dko.A01 = theOneStickerFetcher2;
                c28998Dko.A02 = str2;
                c28998Dko.A04 = z2;
                c28998Dko.A00 = 1;
                objA01 = avatarConfigRepository.A01(c28998Dko);
                if (objA01 == c0ay) {
                    return c0ay;
                }
            }
            return C0Es.A00;
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        z2 = c28998Dko.A04;
        str2 = (String) c28998Dko.A02;
        theOneStickerFetcher2 = (TheOneStickerFetcher) c28998Dko.A01;
        C0AX.A01(obj2);
        objA01 = ((C0AW) obj2).value;
        if (objA01 instanceof C0AK) {
            objA01 = null;
        }
        if (objA01 == null) {
            C273418w.A0C(theOneStickerFetcher2.A04).markerAnnotate(192490478, "fail_reason", "fetch_avatar_status");
            C273418w.A0C(theOneStickerFetcher2.A04).markerEnd(192490478, (short) 3);
        } else {
            C141366jS c141366jS = ((AvatarConfigRepository) C273418w.A0D(theOneStickerFetcher2.A02)).A00;
            String str3 = c141366jS != null ? c141366jS.A04 : null;
            if (str3 == null) {
                str3 = "";
            }
            C273418w.A0G(theOneStickerFetcher2.A06);
            String strValueOf = String.valueOf(C18N.A08(AbstractC93734aB.A0o(theOneStickerFetcher2.A01, 0), 72624997872436978L));
            C58472je c58472je = new C58472je(119);
            c58472je.A0A("mode", str2);
            c58472je.A07(C18M.A00(462), Boolean.valueOf(z2));
            c58472je.A0A(AbstractC93724aA.A00(387), strValueOf);
            C273418w.A0G(theOneStickerFetcher2.A06);
            c58472je.A07("include_animated", C18P.A0b(C1CO.A0B(theOneStickerFetcher2.A01, 0), 36320339400343798L));
            c58472je.A07("is_messaging_context", true);
            c58472je.A0B("intents", C17700kr.A00);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A01(c58472je, "input_data");
            graphQlQueryParamSetA0U.A06("avatar_config_hash", str3);
            C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C80Z.class, null, "ContextualSuggestionsQuery", null, "fbandroid", null, 822539769, 0, 3199940727L, 3199940727L, false, true));
            c84793wtA0F.A04 = 172800000L;
            ((AbstractC91064Mx) c84793wtA0F).A03 = 172800000L;
            C22557Anc c22557Anc = new C22557Anc(theOneStickerFetcher2, 26);
            try {
                abstractC1519679d = (AbstractC1519679d) AbstractC93744aC.A0T(theOneStickerFetcher2.A01, c84793wtA0F).get(10000L, TimeUnit.MILLISECONDS);
                C273418w.A0C(theOneStickerFetcher2.A04).markerEnd(192490478, (short) 2);
            } catch (InterruptedException | ExecutionException | TimeoutException e) {
                c22557Anc.invoke(e);
            }
            if (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null || (ht4A0J = C18N.A0J(ht4, C1717880a.class, 518715293, -1702797534)) == null) {
                return C0Es.A00;
            }
            C4GG c4ggA0e = C18N.A0e(AbstractC165607oQ.A0x(ht4A0J, C1717980b.class, 1531715286, -2020658190));
            while (c4ggA0e.hasNext()) {
                HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0e);
                C143476nB c143476nB = new C143476nB();
                String strA0m4 = ht4A0V.A0m();
                HT4 ht42 = (HT4) ht4A0V.A0R(C1718080c.class, -202079650);
                Uri uriA04 = (ht42 == null || (strA0n2 = ht42.A0n()) == null) ? null : C0C4.A04(strA0n2);
                if (strA0m4 != null && uriA04 != null) {
                    c143476nB.A0D = strA0m4;
                    EnumC143496nE enumC143496nE2 = EnumC143496nE.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                    c143476nB.A0A = (EnumC143496nE) ht4A0V.A0h(enumC143496nE2, -2030994180);
                    HT4 ht4A0J2 = C18N.A0J(ht4A0V, C1718180d.class, -1599248542, -838215455);
                    String strA0l = ht4A0J2 != null ? ht4A0J2.A0l() : null;
                    HT4 ht4A0J3 = C18N.A0J(ht4A0V, C1718180d.class, -1599248542, -838215455);
                    c143476nB.A0B = new AvatarStickerMetadata(strA0l, 1, ht4A0J3 != null ? ht4A0J3.A0m() : null, null, false);
                    c143476nB.A0E = ht4A0V.A0s();
                    c143476nB.A08 = uriA04;
                    HT4 ht4A0J4 = C18N.A0J(ht4A0V, C1718280e.class, -1421463617, 665975538);
                    c143476nB.A01 = (ht4A0J4 == null || (strA0n = ht4A0J4.A0n()) == null) ? null : C0C4.A04(strA0n);
                    EnumC143496nE enumC143496nE3 = (EnumC143496nE) ht4A0V.A0h(enumC143496nE2, -2030994180);
                    int iOrdinal = enumC143496nE3 == null ? -1 : enumC143496nE3.ordinal();
                    if (iOrdinal == 1 || iOrdinal == 2) {
                        strA0m = "2191329907595522";
                        c143476nB.A0F = strA0m;
                        enumC143496nE = (EnumC143496nE) ht4A0V.A0h(enumC143496nE2, -2030994180);
                        if (enumC143496nE != null) {
                            int iOrdinal2 = enumC143496nE.ordinal();
                            if (iOrdinal2 == 1) {
                                HT4 ht4A0J5 = C18N.A0J(ht4A0V, C1718380f.class, -2120647680, 550594861);
                                if (ht4A0J5 == null || (strA0m3 = ht4A0J5.A0m()) == null) {
                                    HT4 ht4A0J6 = C18N.A0J(ht4A0V, C1718180d.class, -1599248542, -838215455);
                                    strA0m2 = ht4A0J6 != null ? ht4A0J6.A0m() : null;
                                    TriState triStateValueOf = TriState.valueOf(true);
                                    stickerCapabilities = new StickerCapabilities(triStateValueOf, triStateValueOf, triStateValueOf, triStateValueOf, triStateValueOf, triStateValueOf, triStateValueOf);
                                } else {
                                    c143476nB.A0A = EnumC143496nE.AVATAR_AI_GENERATED;
                                    TriState triStateValueOf2 = TriState.valueOf(true);
                                    c03rA17 = C18N.A17(strA0m3, new StickerCapabilities(triStateValueOf2, triStateValueOf2, triStateValueOf2, triStateValueOf2, triStateValueOf2, triStateValueOf2, triStateValueOf2));
                                    obj = c03rA17.first;
                                    StickerCapabilities stickerCapabilities2 = (StickerCapabilities) c03rA17.second;
                                    if (obj == null) {
                                        c143476nB.A03(stickerCapabilities2);
                                        ConcurrentHashMap concurrentHashMap = theOneStickerFetcher2.A07;
                                        Sticker stickerA00 = c143476nB.A00();
                                        concurrentHashMap.put(obj, C18N.A17(stickerA00, Long.valueOf(((C1718480g) C273418w.A0D(theOneStickerFetcher2.A05)).A00(stickerA00))));
                                    }
                                }
                            } else if (iOrdinal2 == 6) {
                                strA0m2 = ht4A0V.A0m();
                                TriState triState = TriState.NO;
                                stickerCapabilities = new StickerCapabilities(triState, triState, TriState.YES, triState, triState, triState, triState);
                            } else if (iOrdinal2 == 7 && (treeJNIA0L = ht4A0V.A0L(3432985, C1718580h.class, -469884989)) != null) {
                                strA0m2 = ht4A0V.A0m();
                                stickerCapabilities = AbstractC1718680i.A01(AbstractC93744aC.A0D(treeJNIA0L, 2131704662), AbstractC93744aC.A0D(treeJNIA0L, -1687276926), AbstractC93744aC.A0D(treeJNIA0L, -418104533), AbstractC93744aC.A0D(treeJNIA0L, 647178427), AbstractC93744aC.A0D(treeJNIA0L, -1672298513), AbstractC93744aC.A0D(treeJNIA0L, 1061423467), AbstractC93744aC.A0D(treeJNIA0L, -772418639));
                            }
                            c03rA17 = C18N.A17(strA0m2, stickerCapabilities);
                            obj = c03rA17.first;
                            StickerCapabilities stickerCapabilities22 = (StickerCapabilities) c03rA17.second;
                            if (obj == null) {
                            }
                        }
                    } else {
                        if (iOrdinal != 6) {
                            HT4 ht4A0J7 = C18N.A0J(ht4A0V, C1718580h.class, 3432985, -469884989);
                            if (ht4A0J7 != null && (strA0m = ht4A0J7.A0m()) != null) {
                            }
                        } else {
                            strA0m = "generated_sticker_pack";
                        }
                        c143476nB.A0F = strA0m;
                        enumC143496nE = (EnumC143496nE) ht4A0V.A0h(enumC143496nE2, -2030994180);
                        if (enumC143496nE != null) {
                        }
                    }
                }
            }
            theOneStickerFetcher2.A08.set(false);
        }
        return C0Es.A00;
    }

    @Override // p000X.InterfaceC164777mk
    public boolean A8B(List list) {
        return this.A0A && this.A0C;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x005a  */
    @Override // p000X.InterfaceC164777mk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object ATc(InterfaceC09350Kg interfaceC09350Kg, boolean z) {
        C22451Alr c22451Alr;
        TheOneStickerFetcher theOneStickerFetcher;
        if (C22451Alr.A01(5, interfaceC09350Kg)) {
            c22451Alr = (C22451Alr) interfaceC09350Kg;
            int i = c22451Alr.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22451Alr.A00 = i - Integer.MIN_VALUE;
            } else {
                c22451Alr = new C22451Alr(this, interfaceC09350Kg, 5);
            }
        }
        Object obj = c22451Alr.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22451Alr.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            this.A0A = true;
            c22451Alr.A01 = this;
            c22451Alr.A00 = 1;
            if (A00(this, "ONLY_HINTS", c22451Alr, z) == c0ay) {
                return c0ay;
            }
            theOneStickerFetcher = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            theOneStickerFetcher = (TheOneStickerFetcher) c22451Alr.A01;
            C0AX.A01(obj);
        }
        C273418w.A0G(theOneStickerFetcher.A06);
        return C18N.A17(new Integer(C18N.A08(C1CO.A05(theOneStickerFetcher.A01), 72624997872436978L)), "messenger_smart_avatars");
    }

    @Override // p000X.InterfaceC164777mk
    public Object ATo(List list, InterfaceC09350Kg interfaceC09350Kg, boolean z) throws Throwable {
        if (!this.A0C) {
            this.A0C = true;
            Object objA00 = A00(this, "EXCLUDE_HINTS", interfaceC09350Kg, z);
            if (objA00 == C0AY.A02) {
                return objA00;
            }
        }
        return C0Es.A00;
    }

    @Override // p000X.InterfaceC164777mk
    public List BFr(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C03R c03r = (C03R) this.A07.get(((C209549xp) it.next()).A01);
            if (c03r != null) {
                arrayList.add(C18N.A17(c03r.first, Boolean.valueOf(AnonymousClass001.A07(c03r.second) <= C273418w.A00(this.A03))));
            }
        }
        return arrayList;
    }

    @Override // p000X.InterfaceC164777mk
    public boolean BXY() {
        return this.A08.get();
    }

    @Override // p000X.InterfaceC164777mk
    public Object Cly(InterfaceC09350Kg interfaceC09350Kg, boolean z) {
        this.A07.clear();
        this.A0A = false;
        this.A0C = false;
        Object objATc = ATc(interfaceC09350Kg, z);
        return objATc != C0AY.A02 ? C0Es.A00 : objATc;
    }

    @Override // p000X.InterfaceC164777mk
    public void DCU() {
        if (this.A0B) {
            return;
        }
        this.A0B = true;
        AbstractC42681u7.A02(null, null, new C22429AlT(this, null, 41), AbstractC43061un.A01(this.A09), 3);
    }
}
