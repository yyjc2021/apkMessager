package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.9I7, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9I7 extends C0JW implements InterfaceC21899AcJ {
    public static final AnonymousClass289 A01;
    public EnumC198489Zf A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(InterfaceC21899AcJ.class, null);
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C9I7) && this.A00 == ((C9I7) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
