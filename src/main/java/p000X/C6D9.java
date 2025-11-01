package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.6D9, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6D9 extends C0JW {
    public static final AnonymousClass289 A01;
    public static final C6D9 A02;
    public final long A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(C6D9.class, null);
        A02 = new C6D9(-1L);
    }

    public C6D9(long j) {
        this.A00 = j;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C6D9) && this.A00 == ((C6D9) obj).A00);
    }

    public int hashCode() {
        long j = this.A00;
        return (int) (j ^ (j >>> 32));
    }
}
