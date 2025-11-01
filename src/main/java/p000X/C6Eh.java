package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.6Eh, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6Eh extends C0JW {
    public static final AnonymousClass289 A01;
    public final Integer A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(C6Eh.class, null);
        new C6Eh(C0RG.A0C);
    }

    public C6Eh(Integer num) {
        C24750yX.A0G(num, 1);
        this.A00 = num;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C6Eh) && this.A00 == ((C6Eh) obj).A00);
    }

    public int hashCode() {
        String str;
        int iIntValue = this.A00.intValue();
        switch (iIntValue) {
            case 1:
                str = "UNCHECKED";
                break;
            case 2:
                str = "NONE";
                break;
            default:
                str = "CHECKED";
                break;
        }
        return str.hashCode() + iIntValue;
    }
}
