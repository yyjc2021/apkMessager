package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.2V5, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2V5 extends C0JW implements C4BY {
    public static final AnonymousClass289 A01;
    public final String A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(C2V5.class, null);
    }

    public C2V5(String str) {
        this.A00 = str;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C2V5) && C24750yX.areEqual(this.A00, ((C2V5) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
