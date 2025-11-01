package p000X;

import com.facebook.messaging.montage.model.art.EffectItem;
import com.google.common.collect.ImmutableList;
import java.util.Collection;

/* renamed from: X.HyN, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37828HyN extends C36821iQ {
    public final C0M4 A00;
    public final C0M4 A01;
    public final /* synthetic */ K56 A02;

    public C37828HyN(C0M4 c0m4, C0M4 c0m42, K56 k56) {
        this.A02 = k56;
        this.A00 = c0m4;
        this.A01 = c0m42;
    }

    @Override // p000X.C36821iQ, p000X.C4G2
    public /* bridge */ /* synthetic */ void CCl(Object obj, Object obj2) {
        EffectItem effectItem;
        C21065A0w c21065A0w = (C21065A0w) obj2;
        if (c21065A0w == null || c21065A0w.A02 != null) {
            return;
        }
        Collection collectionValues = c21065A0w.A03.values();
        C24750yX.A0C(collectionValues);
        ImmutableList immutableList = (ImmutableList) AbstractC12100Xa.A0O(collectionValues);
        if (immutableList != null) {
            Object objA0V = AbstractC12100Xa.A0V(immutableList);
            if (!(objA0V instanceof EffectItem) || (effectItem = (EffectItem) objA0V) == null) {
                return;
            }
            ((AbstractC36549HYc) this.A00.get()).A05(null, new KCY(this, 1), effectItem, true);
        }
    }
}
