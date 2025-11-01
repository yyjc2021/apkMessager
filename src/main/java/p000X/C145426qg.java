package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.6qg */
/* loaded from: classes4.dex */
public final class C145426qg extends AnonymousClass797 {
    public final FbUserSession A00;

    public C145426qg(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
    }

    public final void A00(EnumC168457uG enumC168457uG, ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 0);
        ((C61X) AbstractC29061Hl.A06(this.A00, 68576)).A00(AbstractC10760Rg.A0Z("FRIENDING_BUTTON_VISIBILITY_STATE_PREFIX", AbstractC93744aC.A0n(threadKey))).A01.A00(enumC168457uG);
    }

    @Override // p000X.InterfaceC164377m3
    public /* bridge */ /* synthetic */ InterfaceC163977lN Aid(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 0);
        return ((C61X) AbstractC29061Hl.A06(this.A00, 68576)).A00(AbstractC10760Rg.A0Z("FRIENDING_BUTTON_VISIBILITY_STATE_PREFIX", String.valueOf(threadKey.A0x())));
    }
}
