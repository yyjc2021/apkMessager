package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.6DB, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6DB extends C0JW {
    public static final AnonymousClass289 A01;
    public final C6DC A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(C6DB.class, null);
    }

    public C6DB(C6DC c6dc) {
        this.A00 = c6dc;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C6DB) && this.A00 == ((C6DB) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
