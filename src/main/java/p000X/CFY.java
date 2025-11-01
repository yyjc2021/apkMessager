package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class CFY extends AbstractC36470HUl {
    @Override // p000X.AbstractC36470HUl
    public C1GB A00(C41681s6 c41681s6, C6I3 c6i3, PlayerOrigin playerOrigin, C167227rv c167227rv, C6IX c6ix, C6J9 c6j9, C6IC c6ic, L6Q l6q, AnonymousClass899 anonymousClass899, String str) {
        int iA04 = AbstractC93754aD.A04(c41681s6, c6j9, 0);
        FbUserSession fbUserSessionA00 = AbstractC175878It.A00(C41681s6.A00(c41681s6), "MediaSyncGrootLiveStatusPluginDescriptor");
        C25288Btp c25288Btp = new C25288Btp();
        C24024BXx c24024BXx = new C24024BXx(c25288Btp, c41681s6, 0, 0);
        String[] strArr = {"fbUserSession", "isLive"};
        c24024BXx.A03 = strArr;
        BitSet bitSetA1D = AbstractC93734aB.A1D(iA04);
        c24024BXx.A02 = bitSetA1D;
        c24024BXx.A01 = c25288Btp;
        c24024BXx.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c25288Btp.A00 = fbUserSessionA00;
        bitSetA1D.set(0);
        c25288Btp.A01 = c6j9.A04();
        AbstractC93744aC.A1G(c24024BXx, bitSetA1D, strArr, 1, iA04);
        C25288Btp c25288Btp2 = c24024BXx.A01;
        C24750yX.A0C(c25288Btp2);
        return c25288Btp2;
    }

    @Override // p000X.L6U
    public Integer AYz() {
        return C0RG.A01;
    }

    @Override // p000X.L6U
    public String Awp() {
        return "MediaSyncGrootLiveStatusPluginDescriptor";
    }

    @Override // p000X.InterfaceC44345Kv6
    public boolean BZZ(C6I3 c6i3, PlayerOrigin playerOrigin, C6J9 c6j9) {
        return true;
    }
}
