package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.6Qf */
/* loaded from: classes4.dex */
public final class C133806Qf extends AnonymousClass797 {
    public final C273418w A00;

    public C133806Qf(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = AbstractC29061Hl.A02(fbUserSession, 68576);
    }

    @Override // p000X.InterfaceC164377m3
    @NeverInline
    /* renamed from: A00 */
    public C5O2 Aid(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 0);
        return ((C61X) this.A00.A00.get()).A00(AbstractC10760Rg.A0Z("HIDDEN_MESSAGE_STATE_UI_STATE_PREFIX", String.valueOf(threadKey.A0x())));
    }
}
