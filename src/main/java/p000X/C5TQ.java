package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.5TQ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5TQ extends C0JW implements InterfaceC161477hB {
    public static final AnonymousClass289 A01;
    public String A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(C5TQ.class, null);
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C5TQ) && C24750yX.areEqual(this.A00, ((C5TQ) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
