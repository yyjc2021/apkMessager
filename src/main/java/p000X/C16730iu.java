package p000X;

import com.facebook.common.dextricks.DalvikInternals;
import java.util.List;

/* renamed from: X.0iu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C16730iu extends AbstractC16610ii {
    public List A00;

    @Override // p000X.AbstractC16610ii
    public boolean A00() {
        long j;
        int i;
        long j2;
        Integer num;
        boolean z = true;
        for (C16790j0 c16790j0 : this.A00) {
            try {
                j = c16790j0.A01;
                i = c16790j0.A00;
                j2 = i;
                num = c16790j0.A04;
            } catch (Exception e) {
                AbstractC16560id.A02("MprotectOptimizationResult", "Exception while restoring protection for %s: %s", c16790j0.A05, e.getMessage());
            }
            if (DalvikInternals.mprotect(j, j2, num != null ? num.intValue() : 0) != 0) {
                AbstractC16560id.A02("MprotectOptimizationResult", "Failed to restore protection flags for 0x%x (%d bytes) in %s", Long.valueOf(j), Integer.valueOf(i), c16790j0.A05);
                z = false;
            }
        }
        return z;
    }
}
