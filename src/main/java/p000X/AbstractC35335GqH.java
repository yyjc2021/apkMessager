package p000X;

import com.google.common.collect.ImmutableList;
import java.util.LinkedHashMap;

/* renamed from: X.GqH, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC35335GqH implements HNY {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0034 A[SYNTHETIC] */
    @Override // p000X.HNY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ImmutableList Bkr(ImmutableList immutableList) {
        String id;
        C24750yX.A0G(immutableList, 0);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        int size = immutableList.size();
        for (int i = 0; i < size; i++) {
            E e = immutableList.get(i);
            if (this instanceof F3L) {
                EEv eEv = (EEv) e;
                C24750yX.A0G(eEv, 0);
                id = (String) eEv.A03(F3L.A02);
            } else if (this instanceof F3K) {
                HPQ hpq = (HPQ) e;
                C24750yX.A0G(hpq, 0);
                id = hpq.getId();
            } else if (this instanceof F3J) {
                id = ((C32897FeH) e).A03;
            } else if (this instanceof F3I) {
                id = ((C32855FdS) e).A01;
            } else {
                InterfaceC36419HRz interfaceC36419HRz = ((C32662FUg) e).A00;
                if (interfaceC36419HRz instanceof EYC) {
                    id = ((EYC) interfaceC36419HRz).A06.A17;
                }
                id = C18O.A0e();
                if (linkedHashMapA10.containsKey(id)) {
                    linkedHashMapA10.put(id, e);
                }
            }
            if (id == null) {
                id = C18O.A0e();
            }
            if (linkedHashMapA10.containsKey(id)) {
            }
        }
        return C18N.A0d(linkedHashMapA10.values());
    }

    public String toString() {
        return "FirstMatchingKeyWinsDedupMutateFunction";
    }
}
