package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.73N, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C73N extends C0JW implements InterfaceC876546f {
    public static final C73N A01;
    public static final AnonymousClass289 A02;
    public final long A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A02 = new AnonymousClass289(C73N.class, null);
        A01 = new C73N(0L);
    }

    public C73N(long j) {
        this.A00 = j;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C73N) && this.A00 == ((C73N) obj).A00);
    }

    public int hashCode() {
        return C18O.A00(this.A00);
    }
}
