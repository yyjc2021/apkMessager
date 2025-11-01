package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.9I8, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9I8 extends C0JW implements InterfaceC21899AcJ {
    public static final AnonymousClass289 A02;
    public String A00;
    public String A01;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A02 = new AnonymousClass289(C9I8.class, null);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C9I8) {
                C9I8 c9i8 = (C9I8) obj;
                if (!C24750yX.areEqual(this.A00, c9i8.A00) || !C24750yX.areEqual(this.A01, c9i8.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A01, AbstractC93734aB.A03(this.A00));
    }
}
