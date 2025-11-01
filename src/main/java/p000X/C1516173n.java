package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.73n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1516173n extends C0JW implements InterfaceC876546f {
    public static final AnonymousClass289 A01;
    public boolean A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(C1516173n.class, null);
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C1516173n) && this.A00 == ((C1516173n) obj).A00);
    }

    public int hashCode() {
        return AbstractC56782gY.A02(this.A00);
    }
}
