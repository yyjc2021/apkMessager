package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.6r9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C145716r9 extends C0JW implements InterfaceC161477hB {
    public static final AnonymousClass289 A01;
    public final boolean A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(C145716r9.class, null);
    }

    public C145716r9(boolean z) {
        this.A00 = z;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C145716r9) && this.A00 == ((C145716r9) obj).A00);
    }

    public int hashCode() {
        return AbstractC56782gY.A02(this.A00);
    }
}
