package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.BVq, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23975BVq extends C0JW implements InterfaceC30046E6j {
    public static final AnonymousClass289 A02;
    public String A00;
    public String A01;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A02 = new AnonymousClass289(C23975BVq.class, null);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C23975BVq) {
                C23975BVq c23975BVq = (C23975BVq) obj;
                if (!C24750yX.areEqual(this.A00, c23975BVq.A00) || !C24750yX.areEqual(this.A01, c23975BVq.A01)) {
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
