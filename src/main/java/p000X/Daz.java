package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.pinnedmessages.bottomsheet.MsysPinnedMessagesListBottomSheet;

/* loaded from: classes6.dex */
public final class Daz implements E90 {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ ThreadKey A01;
    public final /* synthetic */ MsysPinnedMessagesListBottomSheet A02;
    public final /* synthetic */ C168337u4 A03;

    public Daz(FbUserSession fbUserSession, ThreadKey threadKey, MsysPinnedMessagesListBottomSheet msysPinnedMessagesListBottomSheet, C168337u4 c168337u4) {
        this.A02 = msysPinnedMessagesListBottomSheet;
        this.A01 = threadKey;
        this.A00 = fbUserSession;
        this.A03 = c168337u4;
    }

    @Override // p000X.E90
    public void CXl(BTS bts) {
        MsysPinnedMessagesListBottomSheet msysPinnedMessagesListBottomSheet = this.A02;
        if (msysPinnedMessagesListBottomSheet.mView != null) {
            ThreadKey threadKey = this.A01;
            FbUserSession fbUserSession = this.A00;
            C168337u4 c168337u4 = this.A03;
            MsysPinnedMessagesListBottomSheet.A06(fbUserSession, bts, threadKey, msysPinnedMessagesListBottomSheet, c168337u4);
            AbstractC42681u7.A02(null, null, new C29049DmB(fbUserSession, msysPinnedMessagesListBottomSheet, c168337u4, threadKey, null, 15), AbstractC22356AkH.A13(msysPinnedMessagesListBottomSheet.getViewLifecycleOwner()), 3);
        }
    }
}
