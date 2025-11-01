package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.Gii */
/* loaded from: classes7.dex */
public final class C34990Gii implements E7F {
    public final /* synthetic */ EW0 A00;

    public C34990Gii(EW0 ew0) {
        this.A00 = ew0;
    }

    @Override // p000X.E7F
    public void CAR(C31737Erc c31737Erc, ThreadKey threadKey, int i) {
        C24750yX.A0G(threadKey, 0);
        C24750yX.A0G(c31737Erc, 0);
        Integer num = c31737Erc.A0C ? C0RG.A0Y : c31737Erc.A0B ? C0RG.A0j : C0RG.A0u;
        EW0 ew0 = this.A00;
        Context contextRequireContext = ew0.requireContext();
        C0X0 c0x0 = ew0.mFragmentManager;
        C24750yX.A0C(c0x0);
        FbUserSession fbUserSession = ew0.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        GEf.A00(contextRequireContext, c0x0, fbUserSession, c31737Erc, threadKey, num, i);
    }
}
