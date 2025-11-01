package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.base.Preconditions;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class CYX {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C4D0 A05;

    public final ThreadKey A00(String str) {
        ThreadKey threadKey;
        C24750yX.A0G(str, 0);
        User userA0i = AbstractC22355AkG.A0i(AbstractC22352AkD.A0g(), str);
        UserKey userKeyA0a = C18N.A0a(str);
        C51S c51s = (C51S) C273418w.A0D(this.A04);
        C24750yX.A0F(userKeyA0a);
        C24750yX.A0G(userKeyA0a, 0);
        ThreadKey threadKeyA00 = C51S.A00(c51s, userKeyA0a);
        C32974FgS c32974FgS = (C32974FgS) C273418w.A0D(this.A01);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            throw AnonymousClass001.A0O();
        }
        ThreadSummary threadSummary = (ThreadSummary) c32974FgS.A01(fbUserSession, userA0i).get();
        return (threadSummary == null || (threadKey = threadSummary.A0i) == null || !threadKey.A15()) ? threadKeyA00 : threadKey;
    }

    public final void A01(Message message) throws NumberFormatException {
        C5QV c5qv = C5QV.A1R;
        NavigationTrigger navigationTriggerA03 = NavigationTrigger.A03(XplatRemoteAsset.UNKNOWN);
        Preconditions.checkNotNull(navigationTriggerA03, "mNavigationTrigger should not be null");
        CUD cud = new CUD();
        cud.A03 = XplatRemoteAsset.UNKNOWN;
        cud.A01 = navigationTriggerA03;
        cud.A00 = c5qv;
        cud.A02 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C5QQ c5qq = (C5QQ) C273418w.A0D(this.A03);
        String str = cud.A03;
        c5qq.A0N(cud.A00, null, message, null, cud.A01, str, null, false);
    }
}
