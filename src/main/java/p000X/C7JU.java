package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.7JU, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7JU extends C0JW implements InterfaceC21899AcJ {
    public static final AnonymousClass289 A01;
    public String A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(C7JU.class, null);
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C7JU) && C24750yX.areEqual(this.A00, ((C7JU) obj).A00));
    }

    public int hashCode() {
        String str = this.A00;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }
}
