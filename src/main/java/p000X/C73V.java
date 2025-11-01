package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.73V, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C73V extends C0JW implements InterfaceC876546f {
    public static final C73V A01;
    public static final AnonymousClass289 A02;
    public final boolean A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A02 = new AnonymousClass289(C73V.class, null);
        A01 = new C73V(false);
    }

    public C73V(boolean z) {
        this.A00 = z;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C73V) && this.A00 == ((C73V) obj).A00);
    }

    public int hashCode() {
        return AbstractC56782gY.A02(this.A00);
    }
}
