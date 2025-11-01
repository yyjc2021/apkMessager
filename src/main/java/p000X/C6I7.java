package p000X;

import com.facebook.video.common.playerorigin.PlayerOrigin;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.6I7 */
/* loaded from: classes4.dex */
public final class C6I7 extends AbstractC36470HUl {
    @Override // p000X.AbstractC36470HUl
    public C1GB A00(C41681s6 c41681s6, C6I3 c6i3, PlayerOrigin playerOrigin, C167227rv c167227rv, C6IX c6ix, C6J9 c6j9, C6IC c6ic, L6Q l6q, AnonymousClass899 anonymousClass899, String str) {
        C24750yX.A0G(c41681s6, 0);
        C18Q.A0J(1, c167227rv, c6j9, c6ic, anonymousClass899);
        C18O.A1Q(playerOrigin, 7, c6i3);
        C38634ITa c38634ITa = new C38634ITa();
        C7KW c7kw = new C7KW(c38634ITa, c41681s6, 0, 0);
        String[] strArr = {"defaultVideoState", "playerOrigin", "playerType", "richVideoPlayerEventBus", "richVideoPlayerParams", "videoPlaybackStatusProvider"};
        c7kw.A03 = strArr;
        BitSet bitSetA1D = AbstractC93734aB.A1D(6);
        c7kw.A02 = bitSetA1D;
        c7kw.A01 = c38634ITa;
        c7kw.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c38634ITa.A02 = c167227rv;
        bitSetA1D.set(0);
        c38634ITa.A01 = playerOrigin;
        bitSetA1D.set(1);
        c38634ITa.A00 = c6i3;
        bitSetA1D.set(2);
        c38634ITa.A04 = c6ic;
        bitSetA1D.set(3);
        c38634ITa.A03 = c6j9;
        bitSetA1D.set(4);
        c38634ITa.A05 = anonymousClass899;
        AbstractC93744aC.A1G(c7kw, bitSetA1D, strArr, 5, 6);
        return c7kw.A01;
    }

    @Override // p000X.L6U
    public Integer AYz() {
        return C0RG.A0N;
    }

    @Override // p000X.L6U
    public String Awp() {
        return "FallbackPlayIconDescriptor";
    }

    @Override // p000X.InterfaceC44345Kv6
    public boolean BZZ(C6I3 c6i3, PlayerOrigin playerOrigin, C6J9 c6j9) {
        return true;
    }
}
