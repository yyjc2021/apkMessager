package p000X;

import android.content.Context;
import android.util.SparseIntArray;

/* renamed from: X.1rw */
/* loaded from: classes2.dex */
public final class C41601rw {
    public static C41611rx A02 = new C41611rx();
    public final Context A00;
    public final SparseIntArray A01;

    public C41601rw(Context context, SparseIntArray sparseIntArray) {
        C24750yX.A0G(context, 1);
        this.A00 = context;
        this.A01 = sparseIntArray;
    }

    public final int A00(EnumC41571rt enumC41571rt) {
        int iIndexOfKey;
        C24750yX.A0G(enumC41571rt, 0);
        SparseIntArray sparseIntArray = this.A01;
        return (sparseIntArray == null || (iIndexOfKey = sparseIntArray.indexOfKey(enumC41571rt.attr)) < 0) ? A02.A03(this.A00, enumC41571rt) : sparseIntArray.valueAt(iIndexOfKey);
    }

    public final C41601rw A01() {
        return new C41601rw(AbstractC41929Jru.A01(this.A00), this.A01);
    }
}
