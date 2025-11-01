package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.7JQ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7JQ extends C0JW implements InterfaceC161477hB {
    public static final AnonymousClass289 A02;
    public Long A00;
    public String A01;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A02 = new AnonymousClass289(C7JQ.class, null);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C7JQ) {
                C7JQ c7jq = (C7JQ) obj;
                if (!C24750yX.areEqual(this.A01, c7jq.A01) || !C24750yX.areEqual(this.A00, c7jq.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C18P.A05(this.A01) * 31) + AbstractC93734aB.A02(this.A00);
    }
}
