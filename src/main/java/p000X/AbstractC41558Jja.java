package p000X;

import android.content.Context;
import android.util.SparseIntArray;

/* renamed from: X.Jja, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41558Jja {
    public static final JON A02 = new JON();
    public static final SparseIntArray A00 = new SparseIntArray();
    public static final C273418w A01 = C273518x.A00(65728);

    public static final void A00(Context context, int i, int i2) throws InterruptedException {
        A00.put(i, 1);
        for (int i3 = 0; i3 < i2; i3++) {
            new C40892JWv(context).A00(C41184JdY.A00, i);
        }
    }
}
