package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.BQz, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23922BQz extends C0JW {
    public static final AnonymousClass289 A02;
    public String A00;
    public boolean A01;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A02 = new AnonymousClass289(C23922BQz.class, null);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C23922BQz) {
                C23922BQz c23922BQz = (C23922BQz) obj;
                if (this.A01 != c23922BQz.A01 || !C24750yX.areEqual(this.A00, c23922BQz.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A06(this.A01) + C18P.A05(this.A00);
    }
}
