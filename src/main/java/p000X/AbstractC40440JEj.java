package p000X;

import android.util.SparseArray;
import redex.C$StoreFenceHelper;

/* renamed from: X.JEj, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40440JEj {
    public static C42731KJe A00(int i, int i2) {
        C42731KJe c42731KJe = new C42731KJe();
        c42731KJe.A02 = false;
        c42731KJe.A00 = i;
        c42731KJe.A01 = new SparseArray(i2);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c42731KJe;
    }
}
