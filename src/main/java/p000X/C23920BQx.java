package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.BQx, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23920BQx extends C0JW {
    public static final AnonymousClass289 A02;
    public CQ1 A00;
    public boolean A01;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A02 = new AnonymousClass289(C23920BQx.class, null);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C23920BQx) {
                C23920BQx c23920BQx = (C23920BQx) obj;
                if (!C24750yX.areEqual(this.A00, c23920BQx.A00) || this.A01 != c23920BQx.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(C18N.A06(this.A00), this.A01);
    }
}
