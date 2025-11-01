package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* loaded from: classes6.dex */
public final class BVn extends C0JW implements InterfaceC30046E6j {
    public static final AnonymousClass289 A01;
    public boolean A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(BVn.class, null);
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof BVn) && this.A00 == ((BVn) obj).A00);
    }

    public int hashCode() {
        return AbstractC56782gY.A02(this.A00);
    }
}
