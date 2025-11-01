package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.7JP, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7JP extends C0JW implements InterfaceC161477hB {
    public static final AnonymousClass289 A01;
    public String A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(C7JP.class, null);
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C7JP) && C24750yX.areEqual(this.A00, ((C7JP) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
