package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.6Ee, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6Ee extends C0JW {
    public static final AnonymousClass289 A01;
    public final C6Ef A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(C6Ee.class, null);
    }

    public C6Ee(C6Ef c6Ef) {
        this.A00 = c6Ef;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C6Ee) && this.A00 == ((C6Ee) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
