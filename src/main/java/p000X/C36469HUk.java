package p000X;

import android.content.Context;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.HUk, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36469HUk implements L6U {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;

    public C36469HUk(Context context) {
        C24750yX.A0G(context, 1);
        this.A01 = AbstractC165607oQ.A0O();
        this.A06 = C273318u.A01(context, 98486);
        this.A05 = C273318u.A00(100723);
        this.A03 = C273318u.A00(100722);
        this.A04 = C273318u.A00(98485);
        this.A02 = C273318u.A00(98487);
        this.A07 = C273318u.A00(100724);
        this.A00 = C273318u.A00(115016);
    }

    @Override // p000X.L6U
    public Integer AYz() {
        return C0RG.A0u;
    }

    @Override // p000X.L6U
    public C1GB AfL(C41681s6 c41681s6, C6I3 c6i3, PlayerOrigin playerOrigin, C167227rv c167227rv, C6IX c6ix, C6J9 c6j9, HUa hUa, L6Q l6q, AnonymousClass899 anonymousClass899, String str) {
        C24750yX.A0G(c6ix, 6);
        if (hUa.A00 == null) {
            C273418w.A06(this.A01).DBR("Groot_no_event_bus", "DebugOverlayDescriptor");
            return null;
        }
        AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
        anonymousClass273A00.A13(0.0f);
        anonymousClass273A00.A0R();
        anonymousClass273A00.A0q(100.0f);
        anonymousClass273A00.A0b(100.0f);
        ITQ itq = new ITQ();
        C38376IIz c38376IIz = new C38376IIz(itq, c41681s6, 0, 0);
        c38376IIz.A03 = new String[]{"barcodeGenerator", "defaultVideoState", "isVideoCustomSpecEnabled", "isVideoLatencyOnlySpecEnabled", "isVideoQualityOnlySpecEnabled", "isVideoSpecDisplayBarCodeEnabled", "playerOrigin", "productKey", "richVideoPlayerEventBus", "richVideoPlayerParams", "videoCustomSpecFields"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(11);
        c38376IIz.A02 = bitSetA1D;
        c38376IIz.A01 = itq;
        c38376IIz.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        itq.A02 = c167227rv;
        bitSetA1D.set(1);
        itq.A03 = c6j9;
        bitSetA1D.set(9);
        C6IC c6ic = hUa.A00;
        C24750yX.A0K(c6ic, "null cannot be cast to non-null type com.facebook.video.player.events.common.RichVideoPlayerEventBus");
        ITQ itq2 = c38376IIz.A01;
        itq2.A04 = c6ic;
        BitSet bitSet = c38376IIz.A02;
        bitSet.set(8);
        itq2.A00 = playerOrigin;
        bitSet.set(6);
        itq2.A05 = str;
        bitSet.set(7);
        c38376IIz.A01.A0A = C273418w.A0K(this.A05);
        c38376IIz.A02.set(5);
        c38376IIz.A01.A08 = C273418w.A0K(this.A03);
        c38376IIz.A02.set(3);
        c38376IIz.A01.A09 = C273418w.A0K(this.A04);
        c38376IIz.A02.set(4);
        c38376IIz.A01.A01 = (JFX) C273418w.A0D(this.A00);
        c38376IIz.A02.set(0);
        c38376IIz.A01.A07 = C273418w.A0K(this.A02);
        c38376IIz.A02.set(2);
        c38376IIz.A01.A06 = (String) C273418w.A0D(this.A07);
        BitSet bitSet2 = c38376IIz.A02;
        bitSet2.set(10);
        AbstractC88894Cm.A05(bitSet2, c38376IIz.A03, 11);
        c38376IIz.A0D();
        return AbstractC22352AkD.A0S(c38376IIz.A01, anonymousClass273A00);
    }

    @Override // p000X.L6U
    public String Awp() {
        return "DebugOverlayDescriptor";
    }

    @Override // p000X.InterfaceC44345Kv6
    public boolean BZZ(C6I3 c6i3, PlayerOrigin playerOrigin, C6J9 c6j9) {
        return C273418w.A0K(this.A06);
    }
}
