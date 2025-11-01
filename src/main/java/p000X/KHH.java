package p000X;

import com.facebook.video.common.playerorigin.PlayerOrigin;
import java.util.BitSet;

/* loaded from: classes8.dex */
public final class KHH implements L6U {
    @Override // p000X.L6U
    public Integer AYz() {
        return C0RG.A0N;
    }

    @Override // p000X.L6U
    public C1GB AfL(C41681s6 c41681s6, C6I3 c6i3, PlayerOrigin playerOrigin, C167227rv c167227rv, C6IX c6ix, C6J9 c6j9, HUa hUa, L6Q l6q, AnonymousClass899 anonymousClass899, String str) {
        C36472HUn c36472HUn = new C36472HUn(c41681s6, new C36471HUm());
        C36471HUm c36471HUm = c36472HUn.A01;
        c36471HUm.A04 = null;
        BitSet bitSet = c36472HUn.A02;
        bitSet.set(1);
        c36471HUm.A03 = hUa;
        bitSet.set(0);
        c36471HUm.A02 = c6j9;
        bitSet.set(4);
        c36472HUn.A0R();
        c36471HUm.A01 = playerOrigin;
        bitSet.set(2);
        c36471HUm.A00 = c6i3;
        bitSet.set(3);
        c36471HUm.A05 = anonymousClass899;
        bitSet.set(5);
        C24750yX.A0B(c6j9.A01);
        if (C18N.A1X(C1CO.A08(), 36320455364067717L)) {
            c36472HUn.A0T();
        }
        AbstractC88894Cm.A05(bitSet, c36472HUn.A03, 6);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            c36472HUn.A0D();
        }
        return c36471HUm;
    }

    @Override // p000X.L6U
    public String Awp() {
        return "LoadingSpinnerPluginDescriptor";
    }

    @Override // p000X.InterfaceC44345Kv6
    public boolean BZZ(C6I3 c6i3, PlayerOrigin playerOrigin, C6J9 c6j9) {
        return true;
    }
}
