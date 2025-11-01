package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.6rF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C145776rF extends C0JW implements InterfaceC161477hB {
    public static final AnonymousClass289 A01;
    public int A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(C145776rF.class, null);
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C145776rF) && this.A00 == ((C145776rF) obj).A00);
    }

    public int hashCode() {
        return this.A00;
    }
}
