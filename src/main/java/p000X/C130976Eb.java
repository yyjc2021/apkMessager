package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.6Eb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C130976Eb extends C0JW {
    public static final AnonymousClass289 A01;
    public final boolean A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(C130976Eb.class, null);
    }

    public C130976Eb(boolean z) {
        this.A00 = z;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C130976Eb) && this.A00 == ((C130976Eb) obj).A00);
    }

    public int hashCode() {
        return AbstractC56782gY.A02(this.A00);
    }
}
