package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.6rB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C145736rB extends C0JW implements InterfaceC161477hB {
    public static final AnonymousClass289 A01;
    public final EnumC168457uG A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(C145736rB.class, null);
    }

    public C145736rB(EnumC168457uG enumC168457uG) {
        this.A00 = enumC168457uG;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C145736rB) && this.A00 == ((C145736rB) obj).A00);
    }

    public int hashCode() {
        EnumC168457uG enumC168457uG = this.A00;
        if (enumC168457uG == null) {
            return 0;
        }
        return enumC168457uG.hashCode();
    }
}
