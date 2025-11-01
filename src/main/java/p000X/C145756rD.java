package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.6rD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C145756rD extends C0JW implements InterfaceC161477hB {
    public static final AnonymousClass289 A01;
    public EnumC177648We A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(C145756rD.class, null);
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C145756rD) && this.A00 == ((C145756rD) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
