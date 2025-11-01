package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.2Yk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C53092Yk extends C0JW implements C4BY {
    public static final AnonymousClass289 A01;
    public Integer A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(C53092Yk.class, null);
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C53092Yk) && this.A00 == ((C53092Yk) obj).A00);
    }

    public int hashCode() {
        String str;
        int iIntValue = this.A00.intValue();
        switch (iIntValue) {
            case 1:
                str = "READ_ALL_UNBOLD";
                break;
            case 2:
                str = "UNREAD";
                break;
            case 3:
                str = "UNREAD_ALL_BOLD";
                break;
            case 4:
                str = "READ_ALL_UNBOLD_CUSTOM";
                break;
            default:
                str = "READ";
                break;
        }
        return str.hashCode() + iIntValue;
    }
}
