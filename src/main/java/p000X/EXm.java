package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.highlightstab.listener.impl.FriendsTabThreadKeyRepository;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.model.art.ArtPickerCategory;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.user.model.User;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes7.dex */
public final class EXm extends C36821iQ {

    /* renamed from: $t */
    public final int f1714$t;
    public final Object A00;
    public final Object A01;

    public EXm(Object obj, Object obj2, int i) {
        this.f1714$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // p000X.C36821iQ, p000X.C4G2
    public /* bridge */ /* synthetic */ void CCM(Object obj, Object obj2) {
        switch (this.f1714$t) {
            case 0:
                C24750yX.A0G(obj2, 1);
                FriendsTabThreadKeyRepository friendsTabThreadKeyRepository = (FriendsTabThreadKeyRepository) this.A01;
                ((C34665GdJ) C273418w.A0D(friendsTabThreadKeyRepository.A03)).A02 = null;
                ((C34665GdJ) C273418w.A0D(friendsTabThreadKeyRepository.A03)).A01();
                ((InterfaceC89104Dm) this.A00).CsY(null, HLU.A00);
                break;
            case 2:
                Throwable th = (Throwable) obj2;
                C34686Gde c34686Gde = (C34686Gde) this.A00;
                CallerContext callerContext = C34686Gde.A0B;
                C18N.A0I(c34686Gde.A07).softReport(AbstractC10760Rg.A0Z(C34686Gde.__redex_internal_original_name, " failure"), "", th);
                Preconditions.checkNotNull(c34686Gde.A03);
                c34686Gde.A03.CCM(this.A01, th);
                break;
            case 4:
                C78343kV.A03.A06(AbstractC22351AkC.A00(37), AnonymousClass001.A0Z(obj2, "Failed to load contacts ", AnonymousClass001.A0k()), C18N.A1Z());
                ((InterfaceC89104Dm) this.A00).CsZ(HLG.A00, C17700kr.A00);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // p000X.C36821iQ, p000X.C4G2
    public /* bridge */ /* synthetic */ void CCl(Object obj, Object obj2) {
        Integer num;
        Object objA1R;
        switch (this.f1714$t) {
            case 1:
                C21065A0w c21065A0w = (C21065A0w) obj2;
                C24750yX.A0G(c21065A0w, 1);
                LinkedHashMap linkedHashMap = c21065A0w.A03;
                if (linkedHashMap.isEmpty()) {
                    return;
                }
                if (linkedHashMap.size() != 1) {
                    throw C18N.A0k();
                }
                Set setKeySet = linkedHashMap.keySet();
                C24750yX.A0C(setKeySet);
                Object objA0R = AbstractC12100Xa.A0R(setKeySet, 0);
                C24750yX.A0C(objA0R);
                ArtPickerCategory artPickerCategory = (ArtPickerCategory) objA0R;
                Collection collectionValues = linkedHashMap.values();
                C24750yX.A0C(collectionValues);
                Object objA0R2 = AbstractC12100Xa.A0R(collectionValues, 0);
                C24750yX.A0C(objA0R2);
                ImmutableList immutableList = (ImmutableList) objA0R2;
                C28051Cd c28051Cd = K57.A0E;
                C4GG c4ggA0e = C18N.A0e(immutableList);
                double dHashCode = 0.0d;
                while (c4ggA0e.hasNext()) {
                    if (((BaseItem) c4ggA0e.next()).A09 != null) {
                        dHashCode += r0.hashCode();
                    }
                }
                int iHashCode = String.valueOf(dHashCode).hashCode();
                K57 k57 = (K57) this.A01;
                if (k57.A00 == null) {
                    k57.A00 = artPickerCategory.A03;
                    C0M4 c0m4 = k57.A0A.A00;
                    ((C868642i) c0m4.get()).A03(iHashCode);
                    C868642i c868642i = (C868642i) c0m4.get();
                    String str = k57.A00;
                    C24750yX.A0K(str, "null cannot be cast to non-null type kotlin.String");
                    c868642i.A04(str);
                } else {
                    C868642i c868642i2 = (C868642i) C273418w.A0D(k57.A0A);
                    if (iHashCode != C868642i.A00(c868642i2).Atr(C868642i.A01(c868642i2).A05(C57782iL.A0Y, AbstractC76793hO.A00(578), true), 0)) {
                        k57.A00 = null;
                        K57.A01((FbUserSession) this.A00, k57);
                        return;
                    }
                }
                ImmutableList.Builder builder = ImmutableList.builder();
                C4GG c4ggA0e2 = C18N.A0e(immutableList);
                while (c4ggA0e2.hasNext()) {
                    BaseItem baseItem = (BaseItem) c4ggA0e2.next();
                    Uri uri = baseItem.A01;
                    if (uri != null || (uri = baseItem.A02) != null) {
                        builder.add((Object) uri);
                    }
                }
                C4GG c4ggA0m = ECI.A0m(builder.build());
                while (c4ggA0m.hasNext()) {
                    C2CD c2cdA00 = C2CD.A00((Uri) c4ggA0m.next());
                    if (c2cdA00 != null) {
                        C2DT.A03(EnumC49262Fc.A03, (C2DT) C273418w.A0D(k57.A08), null, c2cdA00, k57.A02);
                    }
                }
                CountDownLatch countDownLatch = new CountDownLatch(1);
                FbUserSession fbUserSession = (FbUserSession) this.A00;
                ((AbstractC36549HYc) AbstractC29061Hl.A06(fbUserSession, 114903)).A03(new C42557KCd(countDownLatch, 1));
                try {
                    if (!countDownLatch.await(20L, TimeUnit.SECONDS)) {
                        C18960nH.A0G(K57.__redex_internal_original_name, "Initialization took took long, aborting");
                        return;
                    }
                    C24750yX.A0G(fbUserSession, 0);
                    C0M4 c0m42 = k57.A07.A00;
                    FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m42);
                    C28051Cd c28051Cd2 = K57.A0E;
                    if (fbSharedPreferencesA0R.AxM(c28051Cd2, 0L) > 0) {
                        long jAxM = C18N.A0R(c0m42).AxM(c28051Cd2, 0L);
                        if (jAxM <= 0) {
                            return;
                        }
                        long jA00 = C273418w.A00(k57.A05) - jAxM;
                        if (jA00 <= 0 || jA00 > 2592000000L) {
                            return;
                        }
                    }
                    ImmutableList.Builder builder2 = ImmutableList.builder();
                    ImmutableList.Builder builder3 = ImmutableList.builder();
                    int size = immutableList.size();
                    for (int i = 0; i < size; i++) {
                        if (immutableList.get(i) instanceof EffectItem) {
                            Object obj3 = immutableList.get(i);
                            C24750yX.A0K(obj3, "null cannot be cast to non-null type com.facebook.messaging.montage.model.art.EffectItem");
                            builder3.add(obj3);
                        }
                    }
                    ImmutableList immutableListA01 = C1C4.A01(builder3);
                    int i2 = 0;
                    while (i2 < immutableListA01.size()) {
                        if (!((AbstractC36549HYc) AbstractC93754aD.A0m(k57.A03, fbUserSession, 114903)).A06((EffectItem) immutableListA01.get(i2))) {
                            ECF.A1V(builder2, immutableListA01, i2);
                        }
                        i2++;
                        if (i2 >= 3) {
                            k57.A01 = new ConcurrentLinkedQueue(builder2.build());
                            K57.A00(fbUserSession, k57);
                            return;
                        }
                    }
                    k57.A01 = new ConcurrentLinkedQueue(builder2.build());
                    K57.A00(fbUserSession, k57);
                    return;
                } catch (InterruptedException e) {
                    C18960nH.A0J(K57.__redex_internal_original_name, "Initialization interrupted, aborting", e);
                    return;
                }
            case 2:
                C34686Gde c34686Gde = (C34686Gde) this.A00;
                ImmutableList immutableList2 = ((C36061h6) obj2).A03;
                CallerContext callerContext = C34686Gde.A0B;
                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                if (immutableList2 != null) {
                    C4GG it = immutableList2.iterator();
                    while (it.hasNext()) {
                        User userA0Z = C18N.A0Z(it);
                        Integer num2 = userA0Z.A10;
                        Integer num3 = C0RG.A01;
                        if (num2 == num3 || (num = userA0Z.A12) == num3 || num == C0RG.A0N) {
                            if (userA0Z.A0X != C1CR.A09 && userA0Z.A1h) {
                                builderA0x.add((Object) userA0Z);
                            }
                        }
                    }
                }
                ImmutableList immutableListBuild = builderA0x.build();
                C32797Fc5 c32797Fc5 = (C32797Fc5) this.A01;
                ListenableFuture listenableFutureSubmit = ((AnonymousClass469) c34686Gde.A06.get()).submit(new HGO(c32797Fc5.A01, c34686Gde.A01, c32797Fc5.A02, c34686Gde, immutableListBuild, c32797Fc5.A03, c32797Fc5.A06));
                C30616EWi c30616EWi = new C30616EWi(c32797Fc5, c34686Gde, 14);
                C1E6.A0C(c34686Gde.A09, c30616EWi, listenableFutureSubmit);
                c34686Gde.A02 = new C475727j(c30616EWi, listenableFutureSubmit);
                return;
            case 3:
            default:
                return;
            case 4:
                C36061h6 c36061h6 = (C36061h6) obj2;
                InterfaceC89104Dm interfaceC89104Dm = (InterfaceC89104Dm) this.A00;
                if (c36061h6 == null) {
                    throw AnonymousClass001.A0O();
                }
                long j = C40818JTt.A06;
                ImmutableList immutableList3 = c36061h6.A03;
                if (immutableList3 != null) {
                    objA1R = AnonymousClass177.A1R(immutableList3);
                    Iterator<E> it2 = immutableList3.iterator();
                    while (it2.hasNext()) {
                        User userA0Z2 = C18N.A0Z(it2);
                        String strA02 = userA0Z2.A0a.A02();
                        C24750yX.A0C(strA02);
                        objA1R.add(new BTE((ThreadSummary) null, strA02, C24750yX.A07(userA0Z2.A17), 12));
                    }
                } else {
                    objA1R = C17700kr.A00;
                }
                interfaceC89104Dm.CsZ(HLH.A00, objA1R);
                return;
        }
    }

    @Override // p000X.C36821iQ, p000X.C4G2
    public /* bridge */ /* synthetic */ void CD3(ListenableFuture listenableFuture, Object obj) {
        if (2 - this.f1714$t == 0) {
            C34686Gde c34686Gde = (C34686Gde) this.A00;
            CallerContext callerContext = C34686Gde.A0B;
            Preconditions.checkNotNull(c34686Gde.A03);
            c34686Gde.A03.CD3(listenableFuture, this.A01);
        }
    }

    @Override // p000X.C36821iQ, p000X.C4G2
    public /* bridge */ /* synthetic */ void CHR(Object obj, Object obj2) {
        switch (this.f1714$t) {
            case 0:
                C32842Fd9 c32842Fd9 = (C32842Fd9) obj2;
                C24750yX.A0G(c32842Fd9, 1);
                c32842Fd9.A00.size();
                FriendsTabThreadKeyRepository friendsTabThreadKeyRepository = (FriendsTabThreadKeyRepository) this.A01;
                ((C34665GdJ) C273418w.A0D(friendsTabThreadKeyRepository.A03)).A02 = null;
                ((C34665GdJ) C273418w.A0D(friendsTabThreadKeyRepository.A03)).A01();
                ((InterfaceC89104Dm) this.A00).CsY(c32842Fd9.A00(), HLV.A00);
                break;
            case 3:
                ImmutableCollection immutableCollection = (ImmutableCollection) obj2;
                if (immutableCollection != null && !immutableCollection.isEmpty()) {
                    AbstractC93754aD.A17(((C37772HxC) this.A01).A02);
                    ImmutableList.Builder builder = ImmutableList.builder();
                    C4GG c4ggA0e = C18N.A0e(immutableCollection);
                    while (c4ggA0e.hasNext()) {
                        builder.add((Object) AbstractC93734aB.A0q(c4ggA0e).A0G.toString());
                    }
                    C37504Hrz c37504Hrz = (C37504Hrz) this.A00;
                    c37504Hrz.A04 = C1C4.A01(builder);
                    c37504Hrz.A07();
                    break;
                }
                break;
        }
    }
}
