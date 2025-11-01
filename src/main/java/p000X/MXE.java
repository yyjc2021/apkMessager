package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class MXE {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;

    public final C45034LLc A00(FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(fbUserSession, 0);
        E9N e9n = (E9N) C273418w.A0D(this.A01);
        C30299EHe c30299EHe = (C30299EHe) C273418w.A0D(this.A02);
        AbstractC22360AkL.A1O(e9n, c30299EHe);
        C45034LLc c45034LLc = new C45034LLc();
        c45034LLc.A00 = fbUserSession;
        c45034LLc.A03 = threadKey;
        c45034LLc.A01 = e9n;
        c45034LLc.A02 = c30299EHe;
        c45034LLc.A05 = AnonymousClass001.A0w();
        c45034LLc.A06 = AnonymousClass001.A0w();
        c45034LLc.addSource(e9n.AU7(threadKey), LBf.A00(c45034LLc, 12));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c45034LLc;
    }
}
