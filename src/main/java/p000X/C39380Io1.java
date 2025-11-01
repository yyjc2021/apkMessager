package p000X;

import android.util.SparseArray;
import redex.C$StoreFenceHelper;

/* renamed from: X.Io1, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39380Io1 extends J2Z {
    public final SparseArray A00;
    public final AbstractC56237Ryl A01;
    public final String[] A02;

    public C39380Io1(SparseArray sparseArray, AbstractC56237Ryl abstractC56237Ryl, Object obj, String[] strArr) {
        super.A00 = obj;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = strArr;
        this.A01 = abstractC56237Ryl;
        this.A00 = sparseArray;
    }
}
