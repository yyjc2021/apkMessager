package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* loaded from: classes5.dex */
public final class AIG implements InterfaceC21899AcJ {
    public static final AnonymousClass289 A01;
    public MVj A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(AIG.class, null);
    }

    public boolean equals(Object obj) {
        return (obj instanceof AIG) && C24750yX.areEqual(this.A00, ((AIG) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        MVj mVj = this.A00;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("GraphQLQuickPromotionClientBannerMetadata(qpViewModel=");
        return AnonymousClass001.A0a(mVj, sbA0k);
    }
}
