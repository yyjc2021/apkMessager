package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.7JT, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7JT extends C0JW implements InterfaceC21899AcJ {
    public static final AnonymousClass289 A01;
    public boolean A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(C7JT.class, null);
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C7JT) && this.A00 == ((C7JT) obj).A00);
    }

    public int hashCode() {
        return AbstractC56782gY.A02(this.A00);
    }
}
