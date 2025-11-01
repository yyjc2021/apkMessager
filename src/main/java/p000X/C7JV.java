package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.7JV, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7JV extends C0JW implements InterfaceC21899AcJ {
    public static final AnonymousClass289 A06;
    public long A00;
    public long A01;
    public Long A02;
    public String A03;
    public String A04;
    public String A05;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A06 = new AnonymousClass289(C7JV.class, null);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C7JV) {
                C7JV c7jv = (C7JV) obj;
                if (!C24750yX.areEqual(this.A04, c7jv.A04) || !C24750yX.areEqual(this.A03, c7jv.A03) || !C24750yX.areEqual(this.A05, c7jv.A05) || this.A00 != c7jv.A00 || !C24750yX.areEqual(this.A02, c7jv.A02) || this.A01 != c7jv.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A02(this.A01, (AnonymousClass002.A01(this.A00, AnonymousClass001.A04(this.A05, AnonymousClass001.A04(this.A03, AbstractC93734aB.A03(this.A04)))) + AnonymousClass001.A00(this.A02)) * 31);
    }
}
