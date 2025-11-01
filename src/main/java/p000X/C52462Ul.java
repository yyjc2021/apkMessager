package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.2Ul, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C52462Ul extends C0JW implements C4BY {
    public static final AnonymousClass289 A01;
    public final String A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(C52462Ul.class, null);
    }

    public C52462Ul(String str) {
        this.A00 = str;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C52462Ul) && C24750yX.areEqual(this.A00, ((C52462Ul) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
