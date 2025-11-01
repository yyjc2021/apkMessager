package p000X;

import android.util.SparseArray;

/* renamed from: X.1ow, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C40081ow implements InterfaceC88584Aw {
    public static final C40081ow A00 = new C40081ow();

    @Override // p000X.InterfaceC88584Aw
    public boolean BVC(SparseArray sparseArray, C4J5 c4j5) {
        C24750yX.A0G(sparseArray, 0);
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            int iKeyAt = sparseArray.keyAt(i);
            sparseArray.valueAt(i);
            if (!c4j5.BWA(iKeyAt)) {
                return false;
            }
        }
        return true;
    }
}
