package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.5TR, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5TR extends C0JW {
    public static final AnonymousClass289 A01;
    public final String A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(C5TR.class, null);
    }

    public C5TR(String str) {
        this.A00 = str;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C5TR) && C24750yX.areEqual(this.A00, ((C5TR) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
