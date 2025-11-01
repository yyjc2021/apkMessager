package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.61b */
/* loaded from: classes4.dex */
public final class C1279761b extends AnonymousClass797 {
    public final C273418w A00;

    public C1279761b(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = AbstractC29061Hl.A02(fbUserSession, 68576);
    }

    @Override // p000X.InterfaceC164377m3
    /* renamed from: A00 */
    public C5O2 Aid(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 0);
        return ((C61X) this.A00.A00.get()).A00(AbstractC10760Rg.A0Z("ANCHORED_MESSAGE_UI_STATE", String.valueOf(threadKey.A0x())));
    }

    @NeverInline
    public final void A01(ThreadKey threadKey, C6CW c6cw) {
        C24750yX.A0G(c6cw, 1);
        Aid(threadKey).A01.A00(c6cw);
    }
}
