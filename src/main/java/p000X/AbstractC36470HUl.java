package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import java.util.BitSet;
import kotlin.Deprecated;
import redex.C$StoreFenceHelper;

/* renamed from: X.HUl */
/* loaded from: classes8.dex */
public abstract class AbstractC36470HUl implements L6U {
    /* JADX WARN: Multi-variable type inference failed */
    public C1GB A00(C41681s6 c41681s6, C6I3 c6i3, PlayerOrigin playerOrigin, C167227rv c167227rv, C6IX c6ix, C6J9 c6j9, C6IC c6ic, L6Q l6q, AnonymousClass899 anonymousClass899, String str) {
        C1GB c1gb;
        C38584IRa c38584IRa;
        boolean z;
        if (this instanceof C36468HUj) {
            C18Q.A0J(0, c41681s6, c6j9, c6ic, anonymousClass899);
            AbstractC22360AkL.A1P(c6ix, playerOrigin);
            if (c6ix != C6IX.A08) {
                return null;
            }
            IJL ijlA05 = IVZ.A05(c41681s6);
            FbUserSession fbUserSession = c6j9.A01;
            IVZ ivz = ijlA05.A01;
            ivz.A00 = fbUserSession;
            BitSet bitSet = ijlA05.A02;
            bitSet.set(0);
            ivz.A00 = fbUserSession;
            bitSet.set(0);
            String strA03 = c6j9.A03();
            ivz.A04 = strA03;
            bitSet.set(4);
            ivz.A02 = c6ic;
            bitSet.set(2);
            ivz.A03 = anonymousClass899;
            bitSet.set(5);
            ivz.A01 = playerOrigin;
            bitSet.set(3);
            C24750yX.A0B(fbUserSession);
            C167327sI c167327sIA05 = anonymousClass899.A05(playerOrigin, strA03);
            if (c167327sIA05 == null) {
                z = false;
            } else {
                z = false;
                if (!AbstractC18130li.A0V(C24750yX.A03(c167327sIA05.A1v), "Audio:", false)) {
                    z = true;
                }
            }
            ijlA05.A01.A05 = z;
            BitSet bitSet2 = ijlA05.A02;
            bitSet2.set(1);
            AbstractC165617oR.A1K(ijlA05, bitSet2, ijlA05.A03);
            return ijlA05.A01;
        }
        if (this instanceof C8u6) {
            C18Q.A0J(0, c41681s6, c6j9, c6ic, anonymousClass899);
            C18O.A1Q(playerOrigin, 7, c6i3);
            C36472HUn c36472HUn = new C36472HUn(c41681s6, new C36471HUm());
            C36471HUm c36471HUm = c36472HUn.A01;
            c36471HUm.A04 = l6q;
            BitSet bitSet3 = c36472HUn.A02;
            bitSet3.set(1);
            HUa hUa = new HUa();
            hUa.A00(c6ic);
            c36471HUm.A03 = hUa;
            bitSet3.set(0);
            c36471HUm.A02 = c6j9;
            bitSet3.set(4);
            c36472HUn.A0R();
            c36471HUm.A01 = playerOrigin;
            bitSet3.set(2);
            c36471HUm.A00 = c6i3;
            bitSet3.set(3);
            c36471HUm.A05 = anonymousClass899;
            bitSet3.set(5);
            AbstractC165627oS.A1F(c36472HUn, bitSet3, c36472HUn.A03, 6);
            return c36471HUm;
        }
        if (!(this instanceof C39177Ihy)) {
            if (this instanceof C39176Ihx) {
                AbstractC93764aE.A0j(0, c41681s6, c6j9, c6ic);
                AbstractC22360AkL.A1P(c6ix, playerOrigin);
                C24750yX.A0G(c6i3, 9);
                InterfaceC44617Kzb interfaceC44617KzbA00 = JJE.A00.A00(playerOrigin, (String) c6j9.A02("PlayerBehaviorKey"), C18O.A1W(c6i3, C6I3.A0Q));
                IV3 iv3 = new IV3();
                IJ0 ij0 = new IJ0(iv3, c41681s6, 0, 0);
                String[] strArr = {"currentPlayerState", "fbUserSession", "playerOrigin", "richVideoPlayerEventBus", "richVideoPlayerParams"};
                ij0.A03 = strArr;
                BitSet bitSetA1D = AbstractC93734aB.A1D(5);
                ij0.A02 = bitSetA1D;
                ij0.A01 = iv3;
                ij0.A00 = c41681s6;
                bitSetA1D.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                iv3.A00 = c6j9.A01;
                bitSetA1D.set(1);
                iv3.A04 = c6ic;
                bitSetA1D.set(3);
                iv3.A03 = c6j9;
                bitSetA1D.set(4);
                iv3.A02 = c6ix;
                bitSetA1D.set(0);
                iv3.A01 = playerOrigin;
                bitSetA1D.set(2);
                iv3.A05 = interfaceC44617KzbA00;
                ij0.A0q(100.0f);
                ij0.A0b(100.0f);
                AbstractC88894Cm.A05(bitSetA1D, strArr, 5);
                ij0.A0D();
                return ij0.A01;
            }
            if (this instanceof C39175Ihw) {
                C18Q.A0J(0, c41681s6, c6j9, c6ic, anonymousClass899);
                C18O.A1Q(playerOrigin, 7, c6i3);
                C38640ITg c38640ITg = new C38640ITg();
                IJ4 ij4 = new IJ4(c38640ITg, c41681s6, 0, 0);
                String[] strArr2 = {"fbUserSession", "playbackController", "playerOrigin", "playerType", "richVideoPlayerEventBus", "richVideoPlayerParams", "videoPlaybackStatusProvider"};
                ij4.A03 = strArr2;
                BitSet bitSetA1D2 = AbstractC93734aB.A1D(7);
                ij4.A02 = bitSetA1D2;
                ij4.A01 = c38640ITg;
                ij4.A00 = c41681s6;
                bitSetA1D2.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                FbUserSession fbUserSession2 = c6j9.A01;
                c38640ITg.A00 = fbUserSession2;
                bitSetA1D2.set(0);
                c38640ITg.A00 = fbUserSession2;
                bitSetA1D2.set(0);
                c38640ITg.A04 = c6ic;
                bitSetA1D2.set(4);
                c38640ITg.A05 = l6q;
                bitSetA1D2.set(1);
                c38640ITg.A02 = playerOrigin;
                bitSetA1D2.set(2);
                c38640ITg.A01 = c6i3;
                bitSetA1D2.set(3);
                c38640ITg.A03 = c6j9;
                bitSetA1D2.set(5);
                c38640ITg.A06 = anonymousClass899;
                AbstractC93744aC.A1G(ij4, bitSetA1D2, strArr2, 6, 7);
                return ij4.A01;
            }
            if (this instanceof C39174Ihv) {
                C24750yX.A0G(c41681s6, 0);
                AbstractC22363AkO.A1U(c167227rv, c6j9, c6ic, anonymousClass899);
                C18O.A1Q(playerOrigin, 7, c6i3);
                C38639ITf c38639ITf = new C38639ITf();
                IHX ihx = new IHX(c38639ITf, c41681s6, 0, 0);
                String[] strArr3 = {"defaultVideoState", "playbackController", "playerOrigin", "playerType", "richPlayerEventBus", "richVideoPlayerParams", "videoPlaybackStatusProvider"};
                ihx.A03 = strArr3;
                BitSet bitSetA1D3 = AbstractC93734aB.A1D(7);
                ihx.A02 = bitSetA1D3;
                ihx.A01 = c38639ITf;
                ihx.A00 = c41681s6;
                bitSetA1D3.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c38639ITf.A02 = c167227rv;
                bitSetA1D3.set(0);
                c38639ITf.A05 = l6q;
                bitSetA1D3.set(1);
                c38639ITf.A04 = c6ic;
                bitSetA1D3.set(4);
                c38639ITf.A03 = c6j9;
                bitSetA1D3.set(5);
                c38639ITf.A01 = playerOrigin;
                bitSetA1D3.set(2);
                c38639ITf.A00 = c6i3;
                bitSetA1D3.set(3);
                c38639ITf.A06 = anonymousClass899;
                AbstractC93744aC.A1G(ihx, bitSetA1D3, strArr3, 6, 7);
                c1gb = ihx.A01;
            } else {
                if (this instanceof C39173Ihu) {
                    FbUserSession fbUserSessionA00 = AbstractC175878It.A00(c41681s6.A0C, "MediaSyncVideoControlsPluginDescriptor");
                    ITX itx = new ITX();
                    IHW ihw = new IHW(itx, c41681s6, 0, 0);
                    String[] strArr4 = {"fbUserSession", "playerOrigin", "richPlayerEventBus", "richVideoPlayerParams", "videoPlaybackStatusProvider"};
                    ihw.A03 = strArr4;
                    BitSet bitSetA1D4 = AbstractC93734aB.A1D(5);
                    ihw.A02 = bitSetA1D4;
                    ihw.A01 = itx;
                    ihw.A00 = c41681s6;
                    bitSetA1D4.clear();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    itx.A00 = fbUserSessionA00;
                    bitSetA1D4.set(0);
                    itx.A03 = c6ic;
                    bitSetA1D4.set(2);
                    itx.A02 = c6j9;
                    bitSetA1D4.set(3);
                    itx.A01 = playerOrigin;
                    bitSetA1D4.set(1);
                    itx.A04 = anonymousClass899;
                    bitSetA1D4.set(4);
                    AbstractC88894Cm.A04(bitSetA1D4, strArr4);
                    ihw.A0D();
                    return ihw.A01;
                }
                if (this instanceof C39172Iht) {
                    C24750yX.A0G(c41681s6, 0);
                    AbstractC22363AkO.A1U(c167227rv, c6j9, c6ic, anonymousClass899);
                    C18O.A1Q(playerOrigin, 7, c6i3);
                    C38642ITi c38642ITi = new C38642ITi();
                    IHV ihv = new IHV(c38642ITi, c41681s6, 0, 0);
                    String[] strArr5 = {"playbackController", "playerOrigin", "playerType", "richVideoPlayerEventBus", "richVideoPlayerParams", "videoPlaybackStatusProvider", "videoState"};
                    ihv.A03 = strArr5;
                    BitSet bitSetA1D5 = AbstractC93734aB.A1D(7);
                    ihv.A02 = bitSetA1D5;
                    ihv.A01 = c38642ITi;
                    ihv.A00 = c41681s6;
                    bitSetA1D5.clear();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c38642ITi.A05 = l6q;
                    bitSetA1D5.set(0);
                    c38642ITi.A01 = playerOrigin;
                    bitSetA1D5.set(1);
                    c38642ITi.A00 = c6i3;
                    bitSetA1D5.set(2);
                    c38642ITi.A04 = c6ic;
                    bitSetA1D5.set(3);
                    c38642ITi.A03 = c6j9;
                    bitSetA1D5.set(4);
                    c38642ITi.A06 = anonymousClass899;
                    bitSetA1D5.set(5);
                    c38642ITi.A02 = c167227rv;
                    AbstractC93744aC.A1G(ihv, bitSetA1D5, strArr5, 6, 7);
                    return ihv.A01;
                }
                if (this instanceof C39171Ihs) {
                    C18O.A1L(c41681s6, 0, c6ic);
                    FbUserSession fbUserSessionA002 = AbstractC175878It.A00(C41681s6.A00(c41681s6), "MediaSyncStopWatchingPluginDescriptor");
                    C38641ITh c38641ITh = new C38641ITh();
                    IHU ihu = new IHU(c38641ITh, c41681s6, 0, 0);
                    String[] strArr6 = {"fbUserSession", "grootPlayerEventBus"};
                    ihu.A03 = strArr6;
                    BitSet bitSetA1D6 = AbstractC93734aB.A1D(2);
                    ihu.A02 = bitSetA1D6;
                    ihu.A01 = c38641ITh;
                    ihu.A00 = c41681s6;
                    bitSetA1D6.clear();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c38641ITh.A00 = fbUserSessionA002;
                    bitSetA1D6.set(0);
                    c38641ITh.A01 = c6ic;
                    bitSetA1D6.set(1);
                    AbstractC88894Cm.A00(bitSetA1D6, strArr6);
                    ihu.A0D();
                    return ihu.A01;
                }
                if (this instanceof C39170Ihr) {
                    C24750yX.A0G(c41681s6, 0);
                    AbstractC22363AkO.A1U(c167227rv, c6j9, c6ic, anonymousClass899);
                    C18O.A1Q(playerOrigin, 7, c6i3);
                    C38638ITe c38638ITe = new C38638ITe();
                    IHT iht = new IHT(c38638ITe, c41681s6, 0, 0);
                    String[] strArr7 = {"defaultVideoState", "playbackController", "playerOrigin", "playerType", "richPlayerEventBus", "richVideoPlayerParams", "videoPlaybackStatusProvider"};
                    iht.A03 = strArr7;
                    BitSet bitSetA1D7 = AbstractC93734aB.A1D(7);
                    iht.A02 = bitSetA1D7;
                    iht.A01 = c38638ITe;
                    iht.A00 = c41681s6;
                    bitSetA1D7.clear();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c38638ITe.A02 = c167227rv;
                    bitSetA1D7.set(0);
                    c38638ITe.A05 = l6q;
                    bitSetA1D7.set(1);
                    c38638ITe.A04 = c6ic;
                    bitSetA1D7.set(4);
                    c38638ITe.A03 = c6j9;
                    bitSetA1D7.set(5);
                    c38638ITe.A01 = playerOrigin;
                    bitSetA1D7.set(2);
                    c38638ITe.A00 = c6i3;
                    bitSetA1D7.set(3);
                    c38638ITe.A06 = anonymousClass899;
                    AbstractC93744aC.A1G(iht, bitSetA1D7, strArr7, 6, 7);
                    c1gb = iht.A01;
                } else if (this instanceof C39169Ihq) {
                    C24750yX.A0G(c41681s6, 0);
                    AbstractC22363AkO.A1U(c167227rv, c6j9, c6ic, anonymousClass899);
                    C18O.A1Q(playerOrigin, 7, c6i3);
                    C38637ITd c38637ITd = new C38637ITd();
                    IHS ihs = new IHS(c38637ITd, c41681s6, 0, 0);
                    String[] strArr8 = {"defaultVideoState", "playbackController", "playerOrigin", "playerType", "richPlayerEventBus", "richVideoPlayerParams", "videoPlaybackStatusProvider"};
                    ihs.A03 = strArr8;
                    BitSet bitSetA1D8 = AbstractC93734aB.A1D(7);
                    ihs.A02 = bitSetA1D8;
                    ihs.A01 = c38637ITd;
                    ihs.A00 = c41681s6;
                    bitSetA1D8.clear();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c38637ITd.A02 = c167227rv;
                    bitSetA1D8.set(0);
                    c38637ITd.A05 = l6q;
                    bitSetA1D8.set(1);
                    c38637ITd.A04 = c6ic;
                    bitSetA1D8.set(4);
                    c38637ITd.A03 = c6j9;
                    bitSetA1D8.set(5);
                    c38637ITd.A01 = playerOrigin;
                    bitSetA1D8.set(2);
                    c38637ITd.A00 = c6i3;
                    bitSetA1D8.set(3);
                    c38637ITd.A06 = anonymousClass899;
                    AbstractC93744aC.A1G(ihs, bitSetA1D8, strArr8, 6, 7);
                    c1gb = ihs.A01;
                } else {
                    if (this instanceof C39168Ihp) {
                        int iA04 = AbstractC93754aD.A04(c41681s6, c6j9, 0);
                        C24750yX.A0G(c6ic, 3);
                        MigColorScheme migColorSchemeA0Z = AbstractC93754aD.A0Z(c41681s6.A0C, 66204);
                        ITT itt = new ITT();
                        IHR ihr = new IHR(itt, c41681s6, 0, 0);
                        String[] strArr9 = {"migColorScheme", "richVideoPlayerEventBus", "richVideoPlayerParams"};
                        ihr.A03 = strArr9;
                        BitSet bitSetA1D9 = AbstractC93734aB.A1D(3);
                        ihr.A02 = bitSetA1D9;
                        ihr.A01 = itt;
                        ihr.A00 = c41681s6;
                        bitSetA1D9.clear();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        itt.A01 = c6j9;
                        bitSetA1D9.set(iA04);
                        itt.A02 = c6ic;
                        bitSetA1D9.set(1);
                        itt.A00 = migColorSchemeA0Z;
                        AbstractC93744aC.A1G(ihr, bitSetA1D9, strArr9, 0, 3);
                        return ihr.A01;
                    }
                    if (this instanceof C39163Ihk) {
                        boolean zA0Q = C24750yX.A0Q(0, c41681s6, c167227rv);
                        FbUserSession fbUserSessionA09 = AbstractC93764aE.A09(c41681s6);
                        IS0 is0 = new IS0();
                        IHQ ihq = new IHQ(is0, c41681s6, 0, 0);
                        ihq.A03 = new String[]{"colorScheme", "fbUserSession", "videoState"};
                        BitSet bitSetA1D10 = AbstractC93734aB.A1D(3);
                        ihq.A02 = bitSetA1D10;
                        ihq.A01 = is0;
                        ihq.A00 = c41681s6;
                        bitSetA1D10.clear();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        is0.A00 = fbUserSessionA09;
                        bitSetA1D10.set(zA0Q ? 1 : 0);
                        is0.A02 = c167227rv;
                        bitSetA1D10.set(2);
                        ihq.A01.A01 = AbstractC165627oS.A0o(((C39163Ihk) this).A01);
                        BitSet bitSet4 = ihq.A02;
                        bitSet4.set(0);
                        AbstractC88894Cm.A03(bitSet4, ihq.A03);
                        ihq.A0D();
                        return ihq.A01;
                    }
                    if (this instanceof C39167Iho) {
                        C38636ITc c38636ITc = new C38636ITc();
                        IHB ihb = new IHB(c38636ITc, c41681s6, 0, 0);
                        ihb.A03 = new String[]{"defaultVideoState", "playbackController", "playerOrigin", "playerType", "richVideoPlayerEventBus", "richVideoPlayerParams", "videoPlaybackStatusProvider"};
                        BitSet bitSetA1D11 = AbstractC93734aB.A1D(7);
                        ihb.A02 = bitSetA1D11;
                        ihb.A01 = c38636ITc;
                        ihb.A00 = c41681s6;
                        bitSetA1D11.clear();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c38636ITc.A02 = c167227rv;
                        bitSetA1D11.set(0);
                        c38636ITc.A05 = l6q;
                        bitSetA1D11.set(1);
                        c38636ITc.A04 = c6ic;
                        bitSetA1D11.set(4);
                        c38636ITc.A03 = c6j9;
                        bitSetA1D11.set(5);
                        c38636ITc.A01 = playerOrigin;
                        bitSetA1D11.set(2);
                        ihb.A25(C2GD.RELATIVE);
                        C38636ITc c38636ITc2 = ihb.A01;
                        c38636ITc2.A00 = c6i3;
                        BitSet bitSet5 = ihb.A02;
                        bitSet5.set(3);
                        c38636ITc2.A06 = anonymousClass899;
                        bitSet5.set(6);
                        AbstractC88894Cm.A05(bitSet5, ihb.A03, 7);
                        ihb.A0D();
                        return ihb.A01;
                    }
                    if (this instanceof C39166Ihn) {
                        C24750yX.A0G(c41681s6, 0);
                        AbstractC22363AkO.A1U(c167227rv, c6j9, c6ic, anonymousClass899);
                        C18O.A1Q(playerOrigin, 7, c6i3);
                        C38635ITb c38635ITb = new C38635ITb();
                        IHA iha = new IHA(c38635ITb, c41681s6, 0, 0);
                        iha.A03 = new String[]{"defaultVideoState", "playbackController", "playerOrigin", "playerType", "richVideoPlayerEventBus", "richVideoPlayerParams", "videoPlaybackStatusProvider"};
                        BitSet bitSetA1D12 = AbstractC93734aB.A1D(7);
                        iha.A02 = bitSetA1D12;
                        iha.A01 = c38635ITb;
                        iha.A00 = c41681s6;
                        bitSetA1D12.clear();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c38635ITb.A02 = c167227rv;
                        bitSetA1D12.set(0);
                        c38635ITb.A05 = l6q;
                        bitSetA1D12.set(1);
                        c38635ITb.A04 = c6ic;
                        bitSetA1D12.set(4);
                        c38635ITb.A03 = c6j9;
                        bitSetA1D12.set(5);
                        c38635ITb.A01 = playerOrigin;
                        bitSetA1D12.set(2);
                        iha.A25(C2GD.RELATIVE);
                        C38635ITb c38635ITb2 = iha.A01;
                        c38635ITb2.A00 = c6i3;
                        BitSet bitSet6 = iha.A02;
                        bitSet6.set(3);
                        c38635ITb2.A06 = anonymousClass899;
                        bitSet6.set(6);
                        AbstractC88894Cm.A05(bitSet6, iha.A03, 7);
                        iha.A0D();
                        return iha.A01;
                    }
                    C24750yX.A0G(c41681s6, 0);
                    AbstractC22363AkO.A1U(c167227rv, c6j9, c6ic, anonymousClass899);
                    AbstractC22360AkL.A1P(c6ix, playerOrigin);
                    C24750yX.A0G(c6i3, 9);
                    C38584IRa c38584IRa2 = new C38584IRa();
                    c38584IRa2.A01 = playerOrigin;
                    c38584IRa2.A00 = c6i3;
                    c38584IRa2.A04 = anonymousClass899;
                    c38584IRa2.A02 = c6j9;
                    c38584IRa2.A03 = c6ic;
                    c38584IRa = c38584IRa2;
                }
            }
            C24750yX.A0C(c1gb);
            return c1gb;
        }
        C24750yX.A0G(c41681s6, 0);
        AbstractC22363AkO.A1U(c167227rv, c6j9, c6ic, anonymousClass899);
        AbstractC22360AkL.A1P(c6ix, playerOrigin);
        C24750yX.A0G(c6i3, 9);
        C38597IRo c38597IRo = new C38597IRo();
        c38597IRo.A02 = c167227rv;
        c38597IRo.A03 = c6j9;
        c38597IRo.A01 = playerOrigin;
        c38597IRo.A00 = c6i3;
        c38597IRo.A06 = anonymousClass899;
        c38597IRo.A05 = l6q;
        c38597IRo.A04 = c6ic;
        c38584IRa = c38597IRo;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c38584IRa;
    }

    public void A01(C188658uq c188658uq, String str) {
    }

    public void A02(Long l) {
    }

    @Override // p000X.L6U
    @Deprecated(message = "Use getGrootComponent instead")
    public C1GB AfL(C41681s6 c41681s6, C6I3 c6i3, PlayerOrigin playerOrigin, C167227rv c167227rv, C6IX c6ix, C6J9 c6j9, HUa hUa, L6Q l6q, AnonymousClass899 anonymousClass899, String str) {
        return null;
    }
}
