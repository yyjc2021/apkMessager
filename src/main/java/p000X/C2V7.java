package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.2V7, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2V7 extends C0JW implements C4BY {
    public static final AnonymousClass289 A02;
    public final long A00;
    public final boolean A01;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A02 = new AnonymousClass289(C2V7.class, null);
    }

    public C2V7(long j, boolean z) {
        this.A00 = j;
        this.A01 = z;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2V7) {
                C2V7 c2v7 = (C2V7) obj;
                if (this.A00 != c2v7.A00 || this.A01 != c2v7.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C18O.A00(this.A00) * 31) + AbstractC56782gY.A02(this.A01);
    }
}
