package p000X;

import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.EffectItem;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* renamed from: X.OzH, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51721OzH extends C36821iQ {
    public final /* synthetic */ C52532Poz A00;

    public C51721OzH(C52532Poz c52532Poz) {
        this.A00 = c52532Poz;
    }

    @Override // p000X.C36821iQ, p000X.C4G2
    public /* bridge */ /* synthetic */ void CCM(Object obj, Object obj2) {
        QXU qxu = this.A00.A02.A01;
        qxu.A09.A00(0);
        C273418w.A0C(QXU.A00(qxu).A00).markerEnd(5505185, (short) 3);
    }

    @Override // p000X.C36821iQ, p000X.C4G2
    public /* bridge */ /* synthetic */ void CCl(Object obj, Object obj2) {
        LinkedHashMap linkedHashMap;
        C21065A0w c21065A0w = (C21065A0w) obj2;
        if (c21065A0w != null && (linkedHashMap = c21065A0w.A03) != null && !linkedHashMap.isEmpty()) {
            Collection collectionValues = linkedHashMap.values();
            C24750yX.A0C(collectionValues);
            ArrayList arrayListA1T = AnonymousClass177.A1T(collectionValues);
            if (!arrayListA1T.isEmpty()) {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                Iterator it = arrayListA1T.iterator();
                boolean z = false;
                while (it.hasNext()) {
                    BaseItem baseItem = (BaseItem) it.next();
                    if (baseItem instanceof EffectItem) {
                        EffectItem effectItem = (EffectItem) baseItem;
                        String str = effectItem.A0d;
                        if (str != null && str.hashCode() == -1698629786 && str.equals("1568834613233542")) {
                            QWQ qwq = this.A00.A02;
                            QXU qxu = qwq.A01;
                            C273418w.A0J(qxu.A05, new REE(qwq, effectItem, 0), ((AnonymousClass469) C273418w.A0D(qxu.A02)).submit(new CallableC55032RXu(0, qxu, effectItem, qwq)));
                            z = true;
                        } else {
                            arrayListA0t.add(effectItem);
                        }
                    }
                }
                arrayListA0t.isEmpty();
                if (z) {
                    return;
                }
            }
        }
        QXU qxu2 = this.A00.A02.A01;
        qxu2.A09.A00(0);
        C273418w.A0C(QXU.A00(qxu2).A00).markerEnd(5505185, (short) 3);
    }
}
