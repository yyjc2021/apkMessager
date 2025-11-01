package p000X;

import com.facebook.messaging.montage.model.art.ArtItem;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* renamed from: X.HyK */
/* loaded from: classes8.dex */
public final class C37825HyK extends C36821iQ {
    public final /* synthetic */ C37627Hu0 A00;

    public C37825HyK(C37627Hu0 c37627Hu0) {
        this.A00 = c37627Hu0;
    }

    @Override // p000X.C36821iQ, p000X.C4G2
    public /* bridge */ /* synthetic */ void CCl(Object obj, Object obj2) {
        LinkedHashMap linkedHashMap;
        String str;
        C201629hV c201629hV = (C201629hV) obj;
        C21065A0w c21065A0w = (C21065A0w) obj2;
        if (c21065A0w == null || (linkedHashMap = c21065A0w.A03) == null || linkedHashMap.isEmpty()) {
            return;
        }
        if (linkedHashMap.size() != 1) {
            throw C18N.A0k();
        }
        Collection collectionValues = linkedHashMap.values();
        C24750yX.A0C(collectionValues);
        ImmutableList immutableListA01 = (ImmutableList) AbstractC12100Xa.A0O(collectionValues);
        if (immutableListA01 != null) {
            C37627Hu0 c37627Hu0 = this.A00;
            if (c37627Hu0.A0H != null) {
                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                C4GG c4ggA0e = C18N.A0e(immutableListA01);
                while (c4ggA0e.hasNext()) {
                    BaseItem baseItem = (BaseItem) c4ggA0e.next();
                    C24750yX.A0K(baseItem, "null cannot be cast to non-null type com.facebook.messaging.montage.model.art.ArtItem");
                    if (!AbstractC40428JDx.A00((ArtItem) baseItem) || AbstractC1277960g.A00(c37627Hu0.A05)) {
                        builderA0x.add((Object) baseItem);
                    }
                }
                immutableListA01 = C1C4.A01(builderA0x);
            }
            C37491Hrm c37491Hrm = (C37491Hrm) C273418w.A0D(c37627Hu0.A09);
            c37491Hrm.A03 = immutableListA01;
            C37491Hrm.A00(c37491Hrm);
            ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListA01);
            Iterator<E> it = immutableListA01.iterator();
            while (it.hasNext()) {
                arrayListA1R.add(String.valueOf(((BaseItem) it.next()).A09));
            }
            ImmutableList immutableListA0d = C18N.A0d(arrayListA1R);
            Object objA05 = AbstractC272018e.A05(100813);
            if (c201629hV == null || (str = c201629hV.A08) == null) {
                str = StrictModeDI.empty;
            }
            immutableListA0d.stream().forEach(new C50218OHd(new C22481AmL(str, objA05, 21), 1));
        }
    }
}
