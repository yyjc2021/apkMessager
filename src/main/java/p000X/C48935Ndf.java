package p000X;

import com.android.billingclient.api.PurchaseHistoryRecord;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Ndf, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48935Ndf implements InterfaceC50434OSn {
    public C47949Mr0 A00;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // p000X.InterfaceC50434OSn
    public void CNQ(NEj nEj, List list) {
        ArrayList arrayListA1R;
        ?? A1S;
        Nv2 nv2A00 = Nv2.A00(nEj);
        if (list != null) {
            arrayListA1R = AnonymousClass177.A1R(list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayListA1R.add(new C47798MoR((PurchaseHistoryRecord) it.next()));
            }
        } else {
            arrayListA1R = null;
        }
        C47949Mr0 c47949Mr0 = this.A00;
        if (nv2A00.A01 != MGn.A0A) {
            c47949Mr0.A01.invoke(c47949Mr0.A00);
            return;
        }
        List list2 = c47949Mr0.A00;
        HashSet hashSetA0y = C18N.A0y(list2);
        if (arrayListA1R != null) {
            A1S = AnonymousClass177.A1S(arrayListA1R);
            Iterator it2 = arrayListA1R.iterator();
            while (it2.hasNext()) {
                A1S.add(((C47798MoR) it2.next()).A00);
            }
        } else {
            A1S = C17700kr.A00;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : A1S) {
            if (!hashSetA0y.contains(obj)) {
                arrayListA0t.add(obj);
            }
        }
        ArrayList arrayListA1S = AnonymousClass177.A1S(arrayListA0t);
        Iterator it3 = arrayListA0t.iterator();
        while (it3.hasNext()) {
            arrayListA1S.add(AbstractC10760Rg.A0Z("purchase_history.", AnonymousClass001.A0h(it3)));
        }
        c47949Mr0.A01.invoke(AbstractC12100Xa.A0e(arrayListA1S, list2));
    }
}
