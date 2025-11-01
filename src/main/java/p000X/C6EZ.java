package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.6EZ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6EZ extends C0JW {
    public static final AnonymousClass289 A01;
    public final int A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(C6EZ.class, null);
    }

    public C6EZ(int i) {
        this.A00 = i;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C6EZ) && this.A00 == ((C6EZ) obj).A00);
    }

    public int hashCode() {
        return this.A00;
    }

    public String toString() {
        return AbstractC10760Rg.A0R("ThreadTypeMetadata(threadType=", ')', this.A00);
    }
}
