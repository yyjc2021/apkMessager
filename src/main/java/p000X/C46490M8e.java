package p000X;

import android.util.SparseArray;

/* renamed from: X.M8e */
/* loaded from: classes9.dex */
public final class C46490M8e extends M8U {
    public SparseArray A00;

    public static final O2H A00(C46490M8e c46490M8e, int i) {
        SparseArray sparseArray = c46490M8e.A00;
        if (sparseArray.size() <= i) {
            return null;
        }
        return (O2H) sparseArray.get(sparseArray.keyAt(i));
    }

    @Override // p000X.M8U, p000X.AbstractC48406N3h
    public final void A03() {
        this.A03 = true;
        SparseArray sparseArray = this.A00;
        String.valueOf(sparseArray);
        if (this.A01.get() == null) {
            for (int i = 0; i < sparseArray.size(); i++) {
                O2H o2hA00 = A00(this, i);
                if (o2hA00 != null) {
                    o2hA00.A01.A07();
                }
            }
        }
    }

    @Override // p000X.M8U, p000X.AbstractC48406N3h
    public final void A04() {
        this.A03 = false;
        for (int i = 0; i < this.A00.size(); i++) {
            O2H o2hA00 = A00(this, i);
            if (o2hA00 != null) {
                o2hA00.A01.A08();
            }
        }
    }
}
