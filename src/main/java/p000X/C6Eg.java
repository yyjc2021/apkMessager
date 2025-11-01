package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.6Eg, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6Eg extends C0JW {
    public static final AnonymousClass289 A01;
    public final String A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(C6Eg.class, null);
    }

    public C6Eg(String str) {
        this.A00 = str;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C6Eg) && C24750yX.areEqual(this.A00, ((C6Eg) obj).A00));
    }

    public int hashCode() {
        String str = this.A00;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public C6Eg() {
        this(null);
    }
}
