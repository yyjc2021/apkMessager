package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* loaded from: classes6.dex */
public final class BR5 extends C0JW {
    public static final AnonymousClass289 A03;
    public Long A00;
    public String A01;
    public boolean A02;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A03 = new AnonymousClass289(BR5.class, null);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BR5) {
                BR5 br5 = (BR5) obj;
                if (this.A02 != br5.A02 || !C24750yX.areEqual(this.A00, br5.A00) || !C24750yX.areEqual(this.A01, br5.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AbstractC93734aB.A06(this.A02) + AnonymousClass001.A00(this.A00)) * 31) + AbstractC93734aB.A04(this.A01);
    }
}
