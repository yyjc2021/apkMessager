package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.73d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1515273d extends C0JW implements InterfaceC876546f {
    public static final AnonymousClass289 A02;
    public final String A00;
    public final String A01;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A02 = new AnonymousClass289(C1515273d.class, null);
    }

    public C1515273d(String str, String str2) {
        this.A00 = str;
        this.A01 = str2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C1515273d) {
                C1515273d c1515273d = (C1515273d) obj;
                if (!C24750yX.areEqual(this.A00, c1515273d.A00) || !C24750yX.areEqual(this.A01, c1515273d.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A03(this.A00) + C18P.A05(this.A01);
    }
}
