package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.9I9, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9I9 extends C0JW implements InterfaceC21899AcJ {
    public static final AnonymousClass289 A02;
    public long A00;
    public Long A01;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A02 = new AnonymousClass289(C9I9.class, null);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C9I9) {
                C9I9 c9i9 = (C9I9) obj;
                if (this.A00 != c9i9.A00 || !C24750yX.areEqual(this.A01, c9i9.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C18O.A00(this.A00) * 31) + AnonymousClass001.A00(this.A01);
    }
}
