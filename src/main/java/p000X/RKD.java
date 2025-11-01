package p000X;

import android.os.Bundle;

/* loaded from: classes10.dex */
public final class RKD implements Comparable {
    public int A00;
    public int A01;
    public Bundle A02;
    public AbstractC53780Qb1 A03;
    public boolean A04;
    public boolean A05;

    @Override // java.lang.Comparable
    /* renamed from: A00 */
    public int compareTo(RKD rkd) {
        int size;
        C24750yX.A0G(rkd, 0);
        boolean z = this.A05;
        if (!z || rkd.A05) {
            if (z || !rkd.A05) {
                int i = this.A00 - rkd.A00;
                if (i <= 0) {
                    if (i >= 0) {
                        Bundle bundle = this.A02;
                        Bundle bundle2 = rkd.A02;
                        if (bundle != null) {
                            if (bundle2 != null && (size = bundle.size() - bundle2.size()) <= 0) {
                                if (size < 0) {
                                    return -1;
                                }
                            }
                        } else if (bundle2 != null) {
                            return -1;
                        }
                        if (this.A04) {
                            if (!rkd.A04) {
                                return 1;
                            }
                        } else if (rkd.A04) {
                            return -1;
                        }
                        return this.A01 - rkd.A01;
                    }
                }
            }
            return -1;
        }
        return 1;
    }
}
