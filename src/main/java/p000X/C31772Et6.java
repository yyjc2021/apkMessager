package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.Et6, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31772Et6 extends C0JW implements InterfaceC30046E6j {
    public static final AnonymousClass289 A04;
    public String A00;
    public String A01;
    public String A02;
    public String A03;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A04 = new AnonymousClass289(C31772Et6.class, null);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C31772Et6) {
                C31772Et6 c31772Et6 = (C31772Et6) obj;
                if (!C24750yX.areEqual(this.A00, c31772Et6.A00) || !C24750yX.areEqual(this.A01, c31772Et6.A01) || !C24750yX.areEqual(this.A03, c31772Et6.A03) || !C24750yX.areEqual(this.A02, c31772Et6.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A02, AnonymousClass001.A04(this.A03, (AbstractC93734aB.A03(this.A00) + C18P.A05(this.A01)) * 31));
    }
}
