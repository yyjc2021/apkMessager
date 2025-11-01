package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.73j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1515873j extends C0JW implements InterfaceC876546f {
    public static final AnonymousClass289 A03;
    public Integer A00;
    public Long A01;
    public Long A02;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A03 = new AnonymousClass289(C1515873j.class, null);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C1515873j) {
                C1515873j c1515873j = (C1515873j) obj;
                if (!C24750yX.areEqual(this.A02, c1515873j.A02) || !C24750yX.areEqual(this.A01, c1515873j.A01) || !C24750yX.areEqual(this.A00, c1515873j.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((AnonymousClass001.A00(this.A02) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AbstractC93734aB.A02(this.A00);
    }
}
