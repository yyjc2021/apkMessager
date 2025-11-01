package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.2V3, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2V3 extends C0JW implements C4BY {
    public static final AnonymousClass289 A01;
    public final int A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(C2V3.class, null);
    }

    public C2V3(int i) {
        this.A00 = i;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C2V3) && this.A00 == ((C2V3) obj).A00);
    }

    public int hashCode() {
        return this.A00;
    }
}
