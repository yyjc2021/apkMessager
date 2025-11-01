package p000X;

import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class BS1 extends C0JW {
    public final BT2 A00;
    public final BTK A01;
    public final BTO A02;
    public final BRV A03;
    public final List A04;
    public final List A05;
    public final Map A06;
    public final Map A07;

    public /* synthetic */ BS1(BT2 bt2, int i) {
        bt2 = (i & 1) != 0 ? new BT2(null, 7) : bt2;
        BTK btk = new BTK(null, null, null, null, null, 15, 4);
        C17700kr c17700kr = C17700kr.A00;
        BTO bto = new BTO();
        BRV brv = new BRV();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C08540Fu c08540FuA0E = C05A.A0E();
        C18P.A1J(bt2, c17700kr);
        C18O.A1P(c17700kr, 4, c08540FuA0E);
        C24750yX.A0G(c08540FuA0E, 8);
        this.A00 = bt2;
        this.A01 = btk;
        this.A05 = c17700kr;
        this.A04 = c17700kr;
        this.A02 = bto;
        this.A03 = brv;
        this.A07 = c08540FuA0E;
        this.A06 = c08540FuA0E;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BS1) {
                BS1 bs1 = (BS1) obj;
                if (!C24750yX.areEqual(this.A00, bs1.A00) || !C24750yX.areEqual(this.A01, bs1.A01) || !C24750yX.areEqual(this.A05, bs1.A05) || !C24750yX.areEqual(this.A04, bs1.A04) || !C24750yX.areEqual(this.A02, bs1.A02) || !C24750yX.areEqual(this.A03, bs1.A03) || !C24750yX.areEqual(this.A07, bs1.A07) || !C24750yX.areEqual(this.A06, bs1.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A06, AnonymousClass002.A03(this.A07, AnonymousClass002.A03(this.A02, AnonymousClass002.A03(this.A04, AnonymousClass002.A03(this.A05, AnonymousClass002.A03(this.A01, C18N.A06(this.A00))))) * 31)) * 31;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("VVPDebugInfo(playerStatus=");
        sbA0k.append(this.A00);
        sbA0k.append(", outputSurfaceInfo=");
        sbA0k.append(this.A01);
        sbA0k.append(", inputVideoMetadata=");
        sbA0k.append(this.A05);
        sbA0k.append(", inputAudioMetadata=");
        sbA0k.append(this.A04);
        sbA0k.append(", vvpMessageQueueState=");
        sbA0k.append(this.A02);
        sbA0k.append(", vvpPlaybackStatistics=");
        sbA0k.append(this.A03);
        sbA0k.append(", activeVideoTracksToEffectsMap=");
        sbA0k.append(this.A07);
        sbA0k.append(", activeAudioTracksToEffectsMap=");
        sbA0k.append(this.A06);
        sbA0k.append(", lastErrorStackTrace=");
        sbA0k.append((String) null);
        sbA0k.append(", forceRecomposeField=");
        sbA0k.append(0);
        return C18P.A0o(sbA0k);
    }

    public BS1() {
        this(null, 1023);
    }
}
