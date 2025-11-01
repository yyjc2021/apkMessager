package p000X;

import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;
import java.util.BitSet;

/* renamed from: X.8u5, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8u5 extends AbstractC36470HUl {
    @Override // p000X.AbstractC36470HUl
    public C1GB A00(C41681s6 c41681s6, C6I3 c6i3, PlayerOrigin playerOrigin, C167227rv c167227rv, C6IX c6ix, C6J9 c6j9, C6IC c6ic, L6Q l6q, AnonymousClass899 anonymousClass899, String str) {
        C24750yX.A0H(c41681s6, 0, c6j9);
        C24750yX.A0G(c6ix, 6);
        if (c6ix == C6IX.A08) {
            return null;
        }
        C8uA c8uA = new C8uA(c41681s6, new C8uB());
        VideoPlayerParams videoPlayerParams = c6j9.A03;
        C8uB c8uB = c8uA.A01;
        c8uB.A01 = videoPlayerParams;
        BitSet bitSet = c8uA.A02;
        bitSet.set(1);
        c8uB.A00 = c6j9.A01;
        bitSet.set(0);
        AbstractC88894Cm.A00(bitSet, c8uA.A03);
        C18Q.A0O(c8uA);
        return c8uB;
    }

    @Override // p000X.L6U
    public Integer AYz() {
        return C0RG.A0j;
    }

    @Override // p000X.L6U
    public String Awp() {
        return "VideoDurationPluginDescriptor";
    }

    @Override // p000X.InterfaceC44345Kv6
    public boolean BZZ(C6I3 c6i3, PlayerOrigin playerOrigin, C6J9 c6j9) {
        return true;
    }
}
