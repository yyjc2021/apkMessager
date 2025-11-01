package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.2ne, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C59842ne implements C4BY {
    public static final AnonymousClass289 A01;
    public final EnumC681638s A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(C59842ne.class, null);
    }

    public boolean equals(Object obj) {
        return (obj instanceof C59842ne) && this.A00 == ((C59842ne) obj).A00;
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        EnumC681638s enumC681638s = this.A00;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ThreadActionSystemMetadata(tasLabel=");
        return AnonymousClass001.A0a(enumC681638s, sbA0k);
    }
}
