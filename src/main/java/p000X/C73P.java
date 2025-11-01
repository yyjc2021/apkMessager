package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.73P, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C73P extends C0JW implements InterfaceC876546f {
    public static final C73P A01;
    public static final AnonymousClass289 A02;
    public final boolean A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A02 = new AnonymousClass289(C73P.class, null);
        A01 = new C73P(false);
    }

    public C73P(boolean z) {
        this.A00 = z;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C73P) && this.A00 == ((C73P) obj).A00);
    }

    public int hashCode() {
        return AbstractC56782gY.A02(this.A00);
    }
}
