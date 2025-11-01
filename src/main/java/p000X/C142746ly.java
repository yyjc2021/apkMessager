package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.6ly, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C142746ly extends C0JW {
    public static final AnonymousClass289 A01;
    public InterfaceC164647mX A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(C142746ly.class, null);
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C142746ly) && C24750yX.areEqual(this.A00, ((C142746ly) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
