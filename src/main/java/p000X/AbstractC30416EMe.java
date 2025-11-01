package p000X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* renamed from: X.EMe, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC30416EMe implements HNY {
    @Override // p000X.HNY
    public ImmutableList Bkr(ImmutableList immutableList) {
        C24750yX.A0G(immutableList, 0);
        if (immutableList.isEmpty()) {
            return immutableList;
        }
        LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableList);
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            G4C g4c = (G4C) it.next();
            C24750yX.A0G(g4c, 0);
            ImmutableList immutableList2 = g4c.A01;
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator<E> it2 = immutableList2.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                C30246EEu c30246EEu = (C30246EEu) next;
                C24750yX.A0G(c30246EEu, 0);
                Object objA08 = c30246EEu.A08(EF0.A00);
                if (objA08 == null) {
                    objA08 = C18P.A0i();
                }
                if (linkedHashSetA1B.add(objA08) && next != null) {
                    arrayListA0t.add(next);
                }
            }
            ImmutableList immutableListA0d = C18N.A0d(arrayListA0t);
            arrayListA1R.add(new G4C(g4c.A00, immutableListA0d, g4c.A02, g4c.A03, g4c.A04));
        }
        return C18N.A0d(arrayListA1R);
    }

    public String toString() {
        return "FirstSectionDedupMutateFunction";
    }
}
