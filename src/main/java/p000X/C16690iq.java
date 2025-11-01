package p000X;

import com.facebook.common.dextricks.DalvikInternals;
import java.util.List;

/* renamed from: X.0iq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C16690iq extends AbstractC16610ii {
    public List A00;

    @Override // p000X.AbstractC16610ii
    public boolean A00() {
        long j;
        int i;
        boolean z = true;
        for (C16790j0 c16790j0 : this.A00) {
            try {
                j = c16790j0.A01;
                i = c16790j0.A00;
            } catch (Exception e) {
                AbstractC16560id.A02("MlockOptimizationResult", "Exception while unlocking %s: %s", c16790j0.A05, e.getMessage());
            }
            if (DalvikInternals.munlock(j, i) != 0) {
                AbstractC16560id.A02("MlockOptimizationResult", "Failed to unlock 0x%x (%d bytes) for %s", Long.valueOf(j), Integer.valueOf(i), c16790j0.A05);
                z = false;
            }
        }
        return z;
    }
}
