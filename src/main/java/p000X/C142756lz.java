package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.6lz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C142756lz extends C0JW {
    public static final AnonymousClass289 A01;
    public C186398pv A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(C142756lz.class, null);
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C142756lz) && C24750yX.areEqual(this.A00, ((C142756lz) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
