package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.BVp, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23974BVp extends C0JW implements InterfaceC30046E6j {
    public static final AnonymousClass289 A01;
    public String A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(C23974BVp.class, null);
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C23974BVp) && C24750yX.areEqual(this.A00, ((C23974BVp) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
