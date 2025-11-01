package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.2Uu, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2Uu implements C4BY {
    public static final AnonymousClass289 A01;
    public final C2ZY A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(C2Uu.class, null);
    }

    public boolean equals(Object obj) {
        return (obj instanceof C2Uu) && this.A00 == ((C2Uu) obj).A00;
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        C2ZY c2zy = this.A00;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SendStateMetadata(sendState=");
        return AnonymousClass001.A0a(c2zy, sbA0k);
    }
}
