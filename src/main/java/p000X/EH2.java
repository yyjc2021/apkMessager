package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.montage.model.MontageBucket;
import com.facebook.messaging.montage.model.MontageBucketInfo;
import com.facebook.messaging.montage.model.MontageBucketKey;
import com.facebook.messaging.montage.model.MontageCard;
import com.google.common.base.Predicates;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;

/* loaded from: classes7.dex */
public final class EH2 implements CallerContextable {
    public static final String __redex_internal_original_name = "MontageViewerLoaderController";
    public int A00;
    public EH5 A01;
    public EJZ A02;
    public C4GJ A03;
    public H8J A04;
    public final Context A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final EnumC143056mU A0E;
    public final EH3 A0F;
    public final C30291EGv A0G;
    public final Set A0H;
    public final Set A0I;
    public final Set A0J;
    public final boolean A0K;
    public final FbUserSession A0L;

    public EH2(Context context, FbUserSession fbUserSession, EnumC143056mU enumC143056mU, C30291EGv c30291EGv, boolean z) {
        AbstractC165637oT.A1P(fbUserSession, c30291EGv, context);
        C24750yX.A0G(enumC143056mU, 5);
        this.A0L = fbUserSession;
        this.A0G = c30291EGv;
        this.A0K = z;
        this.A05 = context;
        this.A0E = enumC143056mU;
        this.A0D = AbstractC165607oQ.A0J();
        this.A0C = AbstractC22354AkF.A0A();
        this.A08 = C273318u.A01(context, 99702);
        this.A09 = C27791Ba.A00(context, 68048);
        this.A0A = C273518x.A00(99625);
        this.A06 = ECF.A0Y();
        this.A07 = C273318u.A01(context, 82158);
        this.A0B = C273318u.A00(101021);
        Set setA16 = ECH.A16();
        C24750yX.A0C(setA16);
        this.A0H = setA16;
        Set setA162 = ECH.A16();
        C24750yX.A0C(setA162);
        this.A0J = setA162;
        Set setA163 = ECH.A16();
        C24750yX.A0C(setA163);
        this.A0I = setA163;
        AbstractC272018e.A05(101020);
        this.A0F = new EH3(context, c30291EGv);
    }

    public static final ImmutableList A00(FbUserSession fbUserSession, EH2 eh2, ImmutableList immutableList) {
        ImmutableList immutableListA00 = ((C64E) C273418w.A0D(eh2.A07)).A00(fbUserSession);
        if (immutableListA00 == null || immutableListA00.isEmpty()) {
            return immutableList;
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        builder.addAll(immutableList);
        return ECI.A0k(builder, immutableListA00);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(FbUserSession fbUserSession, MontageBucket montageBucket, EH2 eh2) {
        boolean z;
        boolean z2;
        MontageBucket montageBucket2;
        long j = montageBucket.A01.A00;
        C30291EGv c30291EGv = eh2.A0G;
        int iA05 = c30291EGv.A05(j);
        int i = iA05 >= 0 ? iA05 - eh2.A00 : -1;
        EIW eiw = (EIW) AbstractC29061Hl.A06(fbUserSession, 100779);
        EHC ehc = (EHC) C273418w.A0D(eh2.A0B);
        EHD ehd = new EHD(i, eiw.A00, eiw.A01);
        C49082Ek c49082Ek = (C49082Ek) C273418w.A0D(ehc.A00);
        C49202Ew c49202EwA00 = C49082Ek.A00(c49082Ek.A00.A00(36873694396285106L), new EHE(ehd), c49082Ek);
        c49202EwA00.A02("num_of_next_buckets_to_prefetch", 3L);
        c49202EwA00.A02("num_of_prev_buckets_to_prefetch", 3L);
        int iA02 = (int) c49202EwA00.A02("num_of_next_cards_to_prefetch", 3L);
        if (montageBucket.A00() > 0) {
            z = AbstractC30354EJm.A03(ECF.A0r(montageBucket));
        }
        if (montageBucket.A00() != 0) {
            if ((z || !montageBucket.A04()) && iA02 != 0) {
                C30294EGz c30294EGzA07 = c30291EGv.A07(eh2.A00);
                if (c30294EGzA07 == null || (montageBucket2 = c30294EGzA07.A03) == null) {
                    z2 = false;
                } else {
                    z2 = true;
                    if (montageBucket2.A01.A00 != j) {
                    }
                }
                if (C18N.A1X(C1CO.A03(), 72340842838038494L)) {
                    C273418w.A0E(eh2.A06).execute(new RunnableC30332EIo(fbUserSession, montageBucket, eh2, iA02, z2, z));
                } else {
                    A02(fbUserSession, montageBucket, eh2, iA02, z2, z);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(FbUserSession fbUserSession, MontageBucket montageBucket, EH2 eh2, int i, boolean z, boolean z2) {
        boolean z3;
        int i2 = montageBucket.A00;
        int i3 = i2 + (!z2 ? 1 : 0);
        int iMin = (int) Math.min(i2 + i, montageBucket.A00() - 1);
        if (i3 > iMin) {
            return;
        }
        while (true) {
            MontageCard montageCardA02 = montageBucket.A02(i3);
            if (montageCardA02 == null) {
                throw AnonymousClass001.A0O();
            }
            if (z) {
                z3 = i3 == i2 + 1;
            }
            Set set = eh2.A0J;
            if (!set.contains(montageCardA02.A0G) || z3) {
                C123085qr c123085qr = (C123085qr) eh2.A08.A00.get();
                CallerContext callerContextA06 = CallerContext.A06(EH2.class);
                Integer num = C0RG.A00;
                C2N6.A07(callerContextA06, "callerContext");
                C2N6.A07(num, Property.SYMBOL_Z_ORDER_SOURCE);
                C123085qr.A05(fbUserSession, callerContextA06, c123085qr, montageCardA02, num, z3);
                String str = montageCardA02.A0G;
                C24750yX.A0C(str);
                set.add(str);
            }
            if (i3 == iMin) {
                return;
            } else {
                i3++;
            }
        }
    }

    public static final void A03(FbUserSession fbUserSession, EnumC30319EIa enumC30319EIa, EH2 eh2, ImmutableList immutableList, String str, boolean z) {
        int size = immutableList.size();
        int i = 0;
        if (!immutableList.isEmpty()) {
            C4GG c4ggA0e = C18N.A0e(immutableList);
            while (c4ggA0e.hasNext()) {
                MontageBucketInfo montageBucketInfo = (MontageBucketInfo) c4ggA0e.next();
                C6GH c6gh = (C6GH) eh2.A09.A00.get();
                ImmutableList immutableList2 = montageBucketInfo.A02;
                C24750yX.A0C(immutableList2);
                ImmutableList immutableListA0F = c6gh.A0F(immutableList2);
                EnumC30319EIa enumC30319EIa2 = EnumC30319EIa.A05;
                if (enumC30319EIa != enumC30319EIa2) {
                    enumC30319EIa2 = C24750yX.areEqual(String.valueOf(montageBucketInfo.A01), str) ? EnumC30319EIa.A03 : EnumC30319EIa.A02;
                }
                eh2.A0G.A0C(enumC30319EIa2, immutableListA0F, montageBucketInfo.A01, z);
                if (immutableListA0F.isEmpty()) {
                    i++;
                }
            }
        }
        ((C30280EGi) AbstractC29061Hl.A06(fbUserSession, 100818)).A06(str, size, i);
    }

    public static final void A04(FbUserSession fbUserSession, EH2 eh2, ListenableFuture listenableFuture, String str) {
        H8J h8j = eh2.A04;
        if (h8j == null) {
            h8j = new H8J(fbUserSession, (C30280EGi) C1C7.A05(fbUserSession, 100818), eh2);
            eh2.A04 = h8j;
        }
        h8j.A00 = str;
        C273418w.A0J(eh2.A0D, h8j, listenableFuture);
        eh2.A0I.add(listenableFuture);
        listenableFuture.addListener(new HCS(eh2, listenableFuture), C273418w.A0E(eh2.A0C));
    }

    public final void A05(FbUserSession fbUserSession, EnumC30319EIa enumC30319EIa, int i) {
        MontageBucket montageBucket;
        MontageBucketKey montageBucketKey;
        MontageBucket montageBucket2;
        MontageBucketKey montageBucketKey2;
        MontageBucket montageBucket3;
        C24750yX.A0G(fbUserSession, 0);
        C30291EGv c30291EGv = this.A0G;
        C30294EGz c30294EGzA07 = c30291EGv.A07(i);
        this.A00 = i;
        String strA0r = null;
        if (c30294EGzA07 != null && (montageBucket3 = c30294EGzA07.A03) != null) {
            A01(fbUserSession, montageBucket3, this);
        }
        EHC ehc = (EHC) C273418w.A0D(this.A0B);
        EHD ehd = new EHD(0, 0, 0);
        C49082Ek c49082Ek = (C49082Ek) C273418w.A0D(ehc.A00);
        C49202Ew c49202EwA00 = C49082Ek.A00(c49082Ek.A00.A00(36873694396285106L), new EHE(ehd), c49082Ek);
        int iA02 = (int) c49202EwA00.A02("num_of_next_buckets_to_prefetch", 3L);
        int iA022 = (int) c49202EwA00.A02("num_of_prev_buckets_to_prefetch", 3L);
        c49202EwA00.A02("num_of_next_cards_to_prefetch", 3L);
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        synchronized (this) {
            int i2 = i + iA02 + 1;
            int i3 = 0;
            for (int i4 = i - iA022; i4 < i2; i4++) {
                C30294EGz c30294EGzA072 = c30291EGv.A07(i4);
                if (c30294EGzA072 != null && (montageBucket2 = c30294EGzA072.A03) != null && (montageBucketKey2 = montageBucket2.A01) != null) {
                    long j = montageBucketKey2.A00;
                    if (j > 0) {
                        if (this.A0H.add(Long.valueOf(j))) {
                            builderA0x.add((Object) String.valueOf(j));
                        } else {
                            i3++;
                        }
                    }
                }
            }
            ImmutableList immutableListA01 = C1C4.A01(builderA0x);
            if (c30294EGzA07 != null && (montageBucket = c30294EGzA07.A03) != null && (montageBucketKey = montageBucket.A01) != null) {
                strA0r = AbstractC165617oR.A0r(montageBucketKey.A00);
            }
            C30280EGi c30280EGi = (C30280EGi) C1C7.A02(null, fbUserSession, 100818);
            int size = immutableListA01.size();
            synchronized (c30280EGi) {
                try {
                    if (C30280EGi.A02(c30280EGi, strA0r)) {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("markerPoint is called with invalid data ");
                        AbstractC30340EIw.A00(c30280EGi, sbA0k, c30280EGi.A00 == null);
                        C18960nH.A0F("MontageViewerLoadTTRCTracker", AnonymousClass001.A0e("step=story_load_enter", sbA0k));
                    } else {
                        c30280EGi.A0C(strA0r, "story_load_enter", AbstractC93744aC.A0v("numBucketsToLoad=%d, numPreviouslyLoadedBuckets=%d", Arrays.copyOf(new Object[]{Integer.valueOf(size), Integer.valueOf(i3)}, 2)));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            C0M4 c0m4 = this.A0A.A00;
            ((C868442g) c0m4.get()).A00(fbUserSession);
            String strA0g = C18O.A0g(((C868442g) c0m4.get()).A00(fbUserSession));
            if (strA0g != null && immutableListA01.contains(strA0g)) {
                A06(fbUserSession, true);
                immutableListA01 = ImmutableList.copyOf((Collection) AbstractC1072852c.A00(new Predicates.NotPredicate(new Predicates.IsEqualToPredicate(strA0g)), immutableListA01));
            }
            immutableListA01.size();
            if (!immutableListA01.isEmpty()) {
                if (this.A0K) {
                    C35191Gmc c35191Gmc = (C35191Gmc) ((HRO) AbstractC29061Hl.A04(this.A05, fbUserSession, 98557));
                    ((C30280EGi) c35191Gmc.A02.get()).A05(strA0r);
                    SettableFuture settableFutureA0f = C18N.A0f();
                    ((C56392fW) c35191Gmc.A03.get()).A04(new GmQ(c35191Gmc, settableFutureA0f, 1), EIO.A00(immutableListA01), C273418w.A0E(c35191Gmc.A04));
                    A04(fbUserSession, this, settableFutureA0f, String.valueOf(strA0r));
                } else {
                    ((C30280EGi) C1C7.A02(null, fbUserSession, 100818)).A05(strA0r);
                    try {
                        if (immutableListA01.isEmpty()) {
                            ((C30280EGi) C1C7.A02(null, fbUserSession, 100818)).A06(strA0r, 0, 0);
                        } else if (AbstractC30283EGm.A00(fbUserSession, (C57802iN) C272118f.A01(68015), this.A0E)) {
                            C32744Fah c32744Fah = (C32744Fah) AbstractC29061Hl.A04(this.A05, fbUserSession, 99614);
                            C30382EKp c30382EKp = new C30382EKp(this, fbUserSession, enumC30319EIa, strA0r, 2, true);
                            Executor executorA0E = C273418w.A0E(this.A0C);
                            C24750yX.A0G(executorA0E, 2);
                            C273418w.A0G(c32744Fah.A04);
                            FbUserSession fbUserSession2 = c32744Fah.A01;
                            if (C18N.A1X(AbstractC93734aB.A0o(fbUserSession2, 0), 72341693241105922L)) {
                                GJB gjb = (GJB) AbstractC29061Hl.A06(fbUserSession2, 99133);
                                ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListA01);
                                Iterator<E> it = immutableListA01.iterator();
                                while (it.hasNext()) {
                                    String strA0h = AnonymousClass001.A0h(it);
                                    C24750yX.A0F(strA0h);
                                    C18N.A1R(arrayListA1R, Long.parseLong(strA0h));
                                }
                                ECH.A18(gjb.A02).execute(new RunnableC36079HDv(gjb, arrayListA1R, new C29959E3a(c30382EKp, 0)));
                            } else {
                                C64N c64n = (C64N) AbstractC29061Hl.A06(fbUserSession2, 100792);
                                if (C18N.A1X(C1CO.A03(), 72341693240450554L)) {
                                    ImmutableList.Builder builder = ImmutableList.builder();
                                    Iterator<E> it2 = immutableListA01.iterator();
                                    while (it2.hasNext()) {
                                        Object obj = c64n.A05.get(C18O.A0c(AnonymousClass001.A0h(it2)));
                                        if (obj != null) {
                                            builder.add(obj);
                                        }
                                    }
                                    ImmutableList immutableListA012 = C1C4.A01(builder);
                                    GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                                    graphQlQueryParamSetA0U.A07("ids", immutableListA012);
                                    graphQlQueryParamSetA0U.A03("fetch_all_cards");
                                    C1OB c1obA0M = AbstractC22353AkE.A0M(fbUserSession2);
                                    C84783ws c84783ws = new C84783ws(C31131EhZ.class, null, "FetchMultipleStoryBucketsQuery", null, "fbandroid", null, -227927176, 0, 4010254996L, 4010254996L, false, true);
                                    AbstractC22362AkN.A1K(graphQlQueryParamSetA0U, c84783ws);
                                    C1E6.A0E(new EGA(c32744Fah, executorA0E, c30382EKp, 12), c1obA0M.A06(AbstractC22354AkF.A07(c84783ws)), ECH.A18(c32744Fah.A02));
                                } else {
                                    executorA0E.execute(new HCE(c64n.A06(immutableListA01), c30382EKp));
                                }
                            }
                        } else {
                            ((C56392fW) AbstractC29061Hl.A04(this.A05, fbUserSession, 65658)).A04(new EIP(fbUserSession, enumC30319EIa, this, strA0r), EIO.A00(immutableListA01), C273418w.A0E(this.A0C));
                        }
                    } catch (Throwable th2) {
                    }
                }
            }
        }
    }

    public final void A06(FbUserSession fbUserSession, boolean z) {
        if (AbstractC30283EGm.A00(fbUserSession, (C57802iN) C272118f.A01(68015), this.A0E)) {
            C32744Fah c32744Fah = (C32744Fah) AbstractC29061Hl.A04(this.A05, fbUserSession, 99614);
            C22400Al0 c22400Al0 = new C22400Al0(13, this, fbUserSession, z);
            Executor executorA0E = C273418w.A0E(this.A0D);
            C24750yX.A0G(executorA0E, 1);
            String str = ((FbUserSessionImpl) c32744Fah.A01).A02;
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A06("id", str);
            C1OB c1obA0M = AbstractC22353AkE.A0M(c32744Fah.A01);
            C84783ws c84783ws = new C84783ws(C31139Ehh.class, null, "FetchSingleStoryBucketsQuery", null, "fbandroid", null, 490172272, 0, 2057168441L, 2057168441L, false, true);
            AbstractC22362AkN.A1K(graphQlQueryParamSetA0U, c84783ws);
            SettableFuture settableFutureA06 = c1obA0M.A06(AbstractC22354AkF.A07(c84783ws));
            C273418w.A0J(c32744Fah.A02, new EGA(c32744Fah, executorA0E, c22400Al0, 13), settableFutureA06);
        } else {
            C56392fW c56392fW = (C56392fW) AbstractC29061Hl.A04(this.A05, fbUserSession, 65658);
            EJY ejy = new EJY(fbUserSession, this, z);
            Object objA0D = C273418w.A0D(this.A0D);
            C24750yX.A0G(objA0D, 1);
            C56392fW.A01(c56392fW, AbstractC93734aB.A0y(C18O.A0c(((FbUserSessionImpl) c56392fW.A00).A02))).addResultCallback(C273418w.A0E(c56392fW.A01), new EDN(23, objA0D, ejy, c56392fW));
        }
        C4GJ c4gjA0l = this.A03;
        if (c4gjA0l == null) {
            c4gjA0l = AbstractC22359AkK.A0l(fbUserSession);
            this.A03 = c4gjA0l;
        }
        EJZ ejz = this.A02;
        if (ejz == null) {
            ejz = new EJZ(fbUserSession, this, z);
            this.A02 = ejz;
        }
        if (c4gjA0l != null) {
            AbstractC45281yp.A00(ejz, c4gjA0l);
        }
    }
}
