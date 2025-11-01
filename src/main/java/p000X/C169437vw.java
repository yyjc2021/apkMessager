package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.7vw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C169437vw extends C0JW {
    public static final AnonymousClass289 A01;
    public Boolean A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(C169437vw.class, null);
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C169437vw) && C24750yX.areEqual(this.A00, ((C169437vw) obj).A00));
    }

    public int hashCode() {
        Boolean bool = this.A00;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }
}
