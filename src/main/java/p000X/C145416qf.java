package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.6qf */
/* loaded from: classes4.dex */
public final class C145416qf extends AnonymousClass797 {
    public final FbUserSession A00;

    public C145416qf(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC164377m3
    /* renamed from: A00 */
    public C5O2 Aid(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 0);
        return ((C61X) AbstractC29061Hl.A06(this.A00, 68576)).A00(AbstractC10760Rg.A0Z("VOICE_MODE_UI_STATE_PREFIX", String.valueOf(threadKey.A0x())));
    }
}
