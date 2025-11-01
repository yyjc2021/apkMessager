package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.Ern, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31748Ern extends C0JW {
    public String A00;
    public boolean A01;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        new AnonymousClass289(C31748Ern.class, null);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C31748Ern) {
                C31748Ern c31748Ern = (C31748Ern) obj;
                if (this.A01 != c31748Ern.A01 || !C24750yX.areEqual(this.A00, c31748Ern.A00)) {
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
