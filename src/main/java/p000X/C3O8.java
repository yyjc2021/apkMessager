package p000X;

import android.util.SparseArray;

/* renamed from: X.3O8, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3O8 implements InterfaceC88584Aw {
    public static final C3O8 A00 = new C3O8();

    @Override // p000X.InterfaceC88584Aw
    public boolean BVC(SparseArray sparseArray, C4J5 c4j5) {
        C24750yX.A0G(sparseArray, 0);
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            int iKeyAt = sparseArray.keyAt(i);
            sparseArray.valueAt(i);
            if (c4j5.BWA(iKeyAt)) {
                return true;
            }
        }
        return false;
    }
}
