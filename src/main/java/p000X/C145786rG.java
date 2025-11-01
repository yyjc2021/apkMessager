package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.6rG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C145786rG extends C0JW implements InterfaceC161477hB {
    public static final AnonymousClass289 A02;
    public C9GL A01 = null;
    public C9GJ A00 = null;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A02 = new AnonymousClass289(C145786rG.class, null);
    }

    public C145786rG() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C145786rG) {
                C145786rG c145786rG = (C145786rG) obj;
                if (!C24750yX.areEqual(this.A01, c145786rG.A01) || !C24750yX.areEqual(this.A00, c145786rG.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (AnonymousClass001.A00(this.A01) * 31) + AbstractC93734aB.A02(this.A00);
    }
}
