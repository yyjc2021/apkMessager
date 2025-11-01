package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.6rS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C145906rS extends C0JW implements InterfaceC161477hB {
    public static final AnonymousClass289 A02;
    public EnumC182658ij A00;
    public boolean A01;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A02 = new AnonymousClass289(C145906rS.class, null);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C145906rS) {
                C145906rS c145906rS = (C145906rS) obj;
                if (this.A01 != c145906rS.A01 || this.A00 != c145906rS.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A06(this.A01) + AnonymousClass001.A00(this.A00);
    }
}
