package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.73T, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C73T extends C0JW implements InterfaceC876546f {
    public static final AnonymousClass289 A01;
    public static final C73T A02;
    public final Capabilities A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(C73T.class, null);
        A02 = new C73T(null);
    }

    public C73T(Capabilities capabilities) {
        this.A00 = capabilities;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C73T) && C24750yX.areEqual(this.A00, ((C73T) obj).A00));
    }

    public int hashCode() {
        Capabilities capabilities = this.A00;
        if (capabilities == null) {
            return 0;
        }
        return capabilities.hashCode();
    }
}
