package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes7.dex */
public final class EG1 implements HOW {
    public final /* synthetic */ int A00;
    public final /* synthetic */ EG0 A01;

    public EG1(EG0 eg0, int i) {
        this.A01 = eg0;
        this.A00 = i;
    }

    @Override // p000X.HOW
    public final void CHP(Object obj) {
        C24750yX.A0G(obj, 0);
        EG0 eg0 = this.A01;
        AtomicReference[] atomicReferenceArr = eg0.A02;
        atomicReferenceArr[this.A00].set(obj);
        ArrayList arrayListA0u = AnonymousClass001.A0u(atomicReferenceArr.length);
        for (AtomicReference atomicReference : atomicReferenceArr) {
            arrayListA0u.add(atomicReference.get());
        }
        List list = eg0.A00;
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (arrayListA0u.get(((Number) it.next()).intValue()) == null) {
                    return;
                }
            }
        }
        Object objInvoke = eg0.A01.invoke(arrayListA0u);
        if (!C24750yX.areEqual(eg0.A05, objInvoke)) {
            eg0.A09(objInvoke);
        }
        eg0.A05 = objInvoke;
    }
}
