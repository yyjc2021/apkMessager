package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.7JW, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7JW extends C0JW implements InterfaceC21899AcJ {
    public static final AnonymousClass289 A04;
    public final Long A00;
    public final String A01;
    public final String A02;
    public final String A03;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A04 = new AnonymousClass289(C7JW.class, null);
    }

    public C7JW(Long l, String str, String str2, String str3) {
        this.A02 = str;
        this.A00 = l;
        this.A01 = str2;
        this.A03 = str3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C7JW) {
                C7JW c7jw = (C7JW) obj;
                if (!C24750yX.areEqual(this.A02, c7jw.A02) || !C24750yX.areEqual(this.A00, c7jw.A00) || !C24750yX.areEqual(this.A01, c7jw.A01) || !C24750yX.areEqual(this.A03, c7jw.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((AbstractC93734aB.A03(this.A02) + AnonymousClass001.A00(this.A00)) * 31) + C18P.A05(this.A01)) * 31) + AbstractC93734aB.A04(this.A03);
    }
}
