package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.7JR, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7JR extends C0JW implements InterfaceC161477hB {
    public static final AnonymousClass289 A06;
    public Double A01 = null;
    public Integer A03 = null;
    public Double A00 = null;
    public Integer A02 = null;
    public String A04 = null;
    public String A05 = null;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A06 = new AnonymousClass289(C7JR.class, null);
    }

    public C7JR() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C7JR) {
                C7JR c7jr = (C7JR) obj;
                if (!C24750yX.areEqual(this.A01, c7jr.A01) || !C24750yX.areEqual(this.A03, c7jr.A03) || !C24750yX.areEqual(this.A00, c7jr.A00) || !C24750yX.areEqual(this.A02, c7jr.A02) || !C24750yX.areEqual(this.A04, c7jr.A04) || !C24750yX.areEqual(this.A05, c7jr.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((((AnonymousClass001.A00(this.A01) * 31) + AnonymousClass001.A00(this.A03)) * 31) + AnonymousClass001.A00(this.A00)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + C18P.A05(this.A04)) * 31) + AbstractC93734aB.A04(this.A05);
    }
}
