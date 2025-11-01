package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.6Ec, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C130986Ec extends C0JW {
    public static final AnonymousClass289 A01;
    public final C6Ed A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(C130986Ec.class, null);
    }

    public C130986Ec(C6Ed c6Ed) {
        this.A00 = c6Ed;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C130986Ec) && C24750yX.areEqual(this.A00, ((C130986Ec) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
