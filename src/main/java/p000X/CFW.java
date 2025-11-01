package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class CFW extends AbstractC36470HUl {
    public FbUserSession A00;
    public C40901JXe A01;
    public ThreadKey A02;
    public InterfaceC90164Io A03;
    public boolean A04;

    @Override // p000X.AbstractC36470HUl
    public C1GB A00(C41681s6 c41681s6, C6I3 c6i3, PlayerOrigin playerOrigin, C167227rv c167227rv, C6IX c6ix, C6J9 c6j9, C6IC c6ic, L6Q l6q, AnonymousClass899 anonymousClass899, String str) {
        C24750yX.A0G(c41681s6, 0);
        AbstractC22363AkO.A1U(c167227rv, c6j9, c6ic, anonymousClass899);
        AbstractC22360AkL.A1P(c6ix, playerOrigin);
        C24750yX.A0G(c6i3, 9);
        if (this.A04 && c6j9.A07 && (c6ix == C6IX.A0B || c6ix == C6IX.A0C)) {
            return null;
        }
        FbUserSession fbUserSession = this.A00;
        ThreadKey threadKey = this.A02;
        C24750yX.A0G(fbUserSession, 7);
        C25260BtG c25260BtG = new C25260BtG();
        c25260BtG.A05 = c167227rv;
        c25260BtG.A04 = playerOrigin;
        c25260BtG.A03 = c6i3;
        c25260BtG.A06 = c6j9;
        c25260BtG.A07 = c6ic;
        c25260BtG.A09 = anonymousClass899;
        c25260BtG.A00 = fbUserSession;
        c25260BtG.A08 = l6q;
        c25260BtG.A02 = threadKey;
        c25260BtG.A01 = new C40901JXe();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c25260BtG;
    }

    @Override // p000X.L6U
    public Integer AYz() {
        return this.A01.A01(this.A00, this.A02) ? C0RG.A00 : C0RG.A0Y;
    }

    @Override // p000X.L6U
    public String Awp() {
        return "VideoMessageControlsPluginDescriptor";
    }

    @Override // p000X.InterfaceC44345Kv6
    public boolean BZZ(C6I3 c6i3, PlayerOrigin playerOrigin, C6J9 c6j9) {
        return true;
    }
}
