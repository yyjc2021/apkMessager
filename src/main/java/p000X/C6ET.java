package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.6ET, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6ET extends C0JW {
    public static final AnonymousClass289 A01;
    public final String A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(C6ET.class, null);
    }

    public C6ET(String str) {
        this.A00 = str;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C6ET) && C24750yX.areEqual(this.A00, ((C6ET) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return AbstractC93764aE.A0b("MessageTypeMetadata(messageType=", this.A00);
    }
}
