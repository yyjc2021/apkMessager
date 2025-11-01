package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.6DA, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6DA extends C0JW {
    public static final AnonymousClass289 A01;
    public static final C6DA A02;
    public final C1CQ A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(C6DA.class, null);
        A02 = new C6DA(C1CQ.UNKNOWN);
    }

    public C6DA(C1CQ c1cq) {
        this.A00 = c1cq;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C6DA) && this.A00 == ((C6DA) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
