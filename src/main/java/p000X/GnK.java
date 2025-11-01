package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* loaded from: classes7.dex */
public final class GnK implements InterfaceC76203ef {
    public final /* synthetic */ F01 A00;

    public GnK(F01 f01) {
        this.A00 = f01;
    }

    @Override // p000X.InterfaceC76203ef
    public void CZd(ThreadKey threadKey) {
        F01 f01 = this.A00;
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A03();
        if (mobileConfigUnsafeContext.Ac4(72342874355672288L) || mobileConfigUnsafeContext.Ac4(72342874355737825L)) {
            C33721FuV c33721FuV = f01.A04;
            if (c33721FuV != null) {
                c33721FuV.A00.A17(null);
                return;
            }
            return;
        }
        C33721FuV c33721FuV2 = f01.A04;
        if (c33721FuV2 != null) {
            c33721FuV2.A00.A1V(threadKey, "leave_conversation");
        }
    }

    @Override // p000X.InterfaceC76203ef
    public void CZr(ThreadKey threadKey) {
        C33721FuV c33721FuV = this.A00.A04;
        if (c33721FuV != null) {
            c33721FuV.A00.A1V(threadKey, "leave_conversation");
        }
    }
}
