package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.6DD, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6DD extends C0JW {
    public static final AnonymousClass289 A01;
    public final int A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(C6DD.class, null);
    }

    public C6DD(int i) {
        this.A00 = i;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C6DD) && this.A00 == ((C6DD) obj).A00);
    }

    public int hashCode() {
        return this.A00;
    }
}
