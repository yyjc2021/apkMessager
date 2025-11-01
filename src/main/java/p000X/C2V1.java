package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.2V1, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2V1 extends C0JW implements C4BY {
    public static final AnonymousClass289 A01;
    public final long A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(C2V1.class, null);
    }

    public C2V1(long j) {
        this.A00 = j;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C2V1) && this.A00 == ((C2V1) obj).A00);
    }

    public int hashCode() {
        return C18O.A00(this.A00);
    }
}
