package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.7xR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C170347xR extends C0JW {
    public static final AnonymousClass289 A03;
    public long A00;
    public BTO A01;
    public String A02;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A03 = new AnonymousClass289(C170347xR.class, null);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C170347xR) {
                C170347xR c170347xR = (C170347xR) obj;
                if (!C24750yX.areEqual(this.A02, c170347xR.A02) || !C24750yX.areEqual(this.A01, c170347xR.A01) || this.A00 != c170347xR.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A01, AbstractC93734aB.A03(this.A02)) + C18O.A00(this.A00);
    }
}
