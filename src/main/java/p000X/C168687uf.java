package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.7uf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C168687uf extends C0JW {
    public static final AnonymousClass289 A04;
    public final int A00;
    public final int A01;
    public final boolean A02 = true;
    public final boolean A03;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A04 = new AnonymousClass289(C168687uf.class, null);
    }

    public C168687uf(int i, int i2, boolean z) {
        this.A01 = i;
        this.A00 = i2;
        this.A03 = z;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C168687uf) {
                C168687uf c168687uf = (C168687uf) obj;
                if (this.A02 != c168687uf.A02 || this.A01 != c168687uf.A01 || this.A00 != c168687uf.A00 || this.A03 != c168687uf.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((AbstractC56782gY.A02(this.A02) * 31) + this.A01) * 31) + this.A00) * 31) + AbstractC56782gY.A02(this.A03);
    }
}
