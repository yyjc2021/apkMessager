package p000X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.EMc, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30414EMc extends AbstractC30416EMe {
    public static final HNY A00 = new C30414EMc();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC30416EMe, p000X.HNY
    public ImmutableList Bkr(ImmutableList immutableList) {
        ArrayList arrayListA0v = AbstractC22355AkG.A0v(immutableList, 0);
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((G4C) next).A04) {
                arrayListA0v.add(next);
            }
        }
        ImmutableList immutableListBkr = super.Bkr(C18N.A0d(arrayListA0v));
        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableList);
        Iterator<E> it2 = immutableList.iterator();
        while (it2.hasNext()) {
            G4C g4c = (G4C) it2.next();
            if (g4c.A04) {
                Iterator<E> it3 = immutableListBkr.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        Object next2 = it3.next();
                        if (((G4C) next2).A00 == g4c.A00) {
                            if (next2 != 0) {
                                g4c = next2;
                            }
                        }
                    }
                }
            }
            arrayListA1R.add(g4c);
        }
        return C18N.A0d(arrayListA1R);
    }
}
