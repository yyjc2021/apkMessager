package p000X;

import android.util.LongSparseArray;
import java.util.Arrays;

/* renamed from: X.AuQ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22953AuQ {
    public final LongSparseArray A00;
    public final C49592Gk A01;

    public C22953AuQ(C49632Go c49632Go, HTZ htz) {
        this.A00 = new LongSparseArray(htz.A0J().size());
        this.A01 = (C49592Gk) c49632Go.A06.getValue();
    }

    public final C36667HbG A00(HTZ htz, boolean z) {
        C24750yX.A0G(htz, 0);
        long jHashCode = Arrays.hashCode(new Object[]{Integer.valueOf(htz.A04), Boolean.valueOf(z)});
        C36667HbG c36667HbG = (C36667HbG) this.A00.get(jHashCode);
        if (c36667HbG != null) {
            return c36667HbG;
        }
        C36667HbG c36667HbG2 = (C36667HbG) this.A01.A00(Long.valueOf(jHashCode));
        if (c36667HbG2 == null) {
            return null;
        }
        return c36667HbG2;
    }

    public final void A01(C36667HbG c36667HbG, HTZ htz, boolean z) {
        C24750yX.A0G(htz, 0);
        C24750yX.A0G(c36667HbG, 1);
        long jHashCode = Arrays.hashCode(new Object[]{Integer.valueOf(htz.A04), Boolean.valueOf(z)});
        this.A00.put(jHashCode, c36667HbG);
        this.A01.A01(Long.valueOf(jHashCode), c36667HbG);
    }
}
