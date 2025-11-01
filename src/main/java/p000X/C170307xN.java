package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.7xN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C170307xN extends C0JW {
    public static final AnonymousClass289 A01;
    public boolean A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(C170307xN.class, null);
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C170307xN) && this.A00 == ((C170307xN) obj).A00);
    }

    public int hashCode() {
        return AbstractC56782gY.A02(this.A00);
    }
}
