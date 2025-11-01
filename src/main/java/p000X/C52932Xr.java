package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.2Xr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C52932Xr implements C4BY {
    public static final AnonymousClass289 A01;
    public final String A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(C52932Xr.class, null);
    }

    public boolean equals(Object obj) {
        return (obj instanceof C52932Xr) && C24750yX.areEqual(this.A00, ((C52932Xr) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return AbstractC10760Rg.A0a("CommunityNameThreadMetadata(communityName=", this.A00, ')');
    }
}
