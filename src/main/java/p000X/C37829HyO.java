package p000X;

import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.google.common.collect.ImmutableCollection;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collection;
import java.util.LinkedHashMap;

/* renamed from: X.HyO, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37829HyO extends C36821iQ {
    public final /* synthetic */ C42579KCz A00;

    public C37829HyO(C42579KCz c42579KCz) {
        this.A00 = c42579KCz;
    }

    @Override // p000X.C36821iQ, p000X.C4G2
    public /* bridge */ /* synthetic */ void CCM(Object obj, Object obj2) {
        C24750yX.A0I(obj, obj2);
        C42579KCz.A00(this.A00).setVisibility(8);
        C18960nH.A0G("SelfieCameraModeController", "Unable to apply selfie effect");
    }

    @Override // p000X.C36821iQ, p000X.C4G2
    public /* bridge */ /* synthetic */ void CCl(Object obj, Object obj2) {
        C21065A0w c21065A0w = (C21065A0w) obj2;
        C24750yX.A0G(c21065A0w, 1);
        LinkedHashMap linkedHashMap = c21065A0w.A03;
        if (linkedHashMap != null && !linkedHashMap.isEmpty()) {
            Collection collectionValues = linkedHashMap.values();
            C24750yX.A0C(collectionValues);
            Object objA0N = AbstractC12100Xa.A0N(collectionValues);
            C24750yX.A0C(objA0N);
            ImmutableCollection immutableCollection = (ImmutableCollection) objA0N;
            if (!immutableCollection.isEmpty()) {
                C4GG c4ggA0e = C18N.A0e(immutableCollection);
                while (c4ggA0e.hasNext()) {
                    BaseItem baseItem = (BaseItem) c4ggA0e.next();
                    if (baseItem instanceof EffectItem) {
                        C42579KCz c42579KCz = this.A00;
                        EffectItem effectItem = (EffectItem) baseItem;
                        if ("118767162366310".equals(effectItem.A0d)) {
                            ListenableFuture listenableFutureA00 = Kb3.A00(ECH.A0p(c42579KCz.A04), effectItem, c42579KCz, 7);
                            C273418w.A0J(c42579KCz.A05, new KJI(c42579KCz, effectItem, 8), listenableFutureA00);
                            return;
                        }
                    }
                }
            }
        }
        C42579KCz.A00(this.A00).setVisibility(8);
        C18960nH.A0G("SelfieCameraModeController", "Unable to apply selfie effect");
    }
}
