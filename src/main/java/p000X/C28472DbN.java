package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.DbN, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28472DbN implements C4BY {
    public static final AnonymousClass289 A01;
    public final String A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(C28472DbN.class, null);
    }

    public boolean equals(Object obj) {
        return (obj instanceof C28472DbN) && C24750yX.areEqual(this.A00, ((C28472DbN) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return AbstractC93764aE.A0b("PresenceSnippetTextThreadMetadata(presenceSnippetText=", this.A00);
    }
}
