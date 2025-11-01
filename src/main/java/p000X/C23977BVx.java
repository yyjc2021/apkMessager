package p000X;

import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapAudienceList;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.BVx, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23977BVx extends C0JW implements InterfaceC30049E6m {
    public MsgrQuicksnapAudienceList A00;

    @NeverInline
    public C23977BVx(MsgrQuicksnapAudienceList msgrQuicksnapAudienceList) {
        this.A00 = msgrQuicksnapAudienceList;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C23977BVx) && C24750yX.areEqual(this.A00, ((C23977BVx) obj).A00));
    }

    public int hashCode() {
        MsgrQuicksnapAudienceList msgrQuicksnapAudienceList = this.A00;
        if (msgrQuicksnapAudienceList == null) {
            return 0;
        }
        return msgrQuicksnapAudienceList.hashCode();
    }

    public C23977BVx() {
        this.A00 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
