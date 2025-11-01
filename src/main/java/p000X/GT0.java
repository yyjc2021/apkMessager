package p000X;

import android.content.Context;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.wearable.mediastream.sessionx.session.jni.telemetry.MediaStreamLoggerHybrid;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes7.dex */
public final class GT0 {
    public QZV A00;
    public InterfaceC36386HQl A01;
    public final C273418w A03 = C273518x.A00(98308);
    public final C273418w A02 = C273518x.A00(98309);

    public static G6w A00(GT0 gt0) {
        return (G6w) A01(gt0).A07.getValue();
    }

    public static final C95584dk A01(GT0 gt0) {
        return (C95584dk) C273418w.A0D(gt0.A03);
    }

    private final XiK A02() {
        A01(this).A00.getValue();
        Integer num = C0RG.A00;
        Integer num2 = C0RG.A01;
        A01(this).A00.getValue();
        A01(this).A00.getValue();
        return new XiK(num, num2, -1, -2);
    }

    public static final void A03(InterfaceC36386HQl interfaceC36386HQl) {
        QuickPerformanceLogger quickPerformanceLoggerA0m = AbstractC22359AkK.A0m();
        if (quickPerformanceLoggerA0m instanceof C28781Gf) {
            C28781Gf c28781Gf = (C28781Gf) quickPerformanceLoggerA0m;
            interfaceC36386HQl.D2j(new XlZ(c28781Gf));
            interfaceC36386HQl.Cxq(new XlY(c28781Gf));
        }
        InterfaceC12540aG interfaceC12540aG = (InterfaceC12540aG) C272118f.A01(16518);
        interfaceC36386HQl.D3l(new MediaStreamLoggerHybrid(0, null, 3, null));
        interfaceC36386HQl.Cyz(new XiX(interfaceC12540aG));
    }

    private final void A04(InterfaceC36413HRn interfaceC36413HRn) {
        A01(this);
        AbstractC95744e2.A01.A00("sup:MediaStreamLibraryInitializer", AbstractC10760Rg.A0k("Using ", "applinks", " connection framework"));
        interfaceC36413HRn.CxK(new Xlr((XmS) null, (String) null, (DefaultConstructorMarker) null, 3));
    }

    public static void A05(GT0 gt0) {
        A01(gt0).A01.getValue();
    }

    public static void A06(GT0 gt0) {
        A01(gt0).A03.getValue();
        C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A05(65552));
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x04c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A07(GT0 gt0) {
        Integer num;
        if (gt0.A01 != null) {
            AbstractC95744e2.A01.A00("sup:MediaStreamLibraryInitializer", "MediaStreamController Module already initialized.  Return.");
            return true;
        }
        InterfaceC36413HRn interfaceC36413HRnB1l = ((InterfaceC36364HPp) C272118f.A01(245760)).B1l();
        Context contextA0D = C18N.A0D();
        C95754e3 c95754e3 = AbstractC95744e2.A01;
        A01(gt0);
        C1BN.A0G(AbstractC272018e.A05(65552));
        AbstractC95744e2.A00.A00 = C18N.A1X(C1CO.A08(), 36320141831585815L);
        if (!interfaceC36413HRnB1l.BZ3(contextA0D)) {
            c95754e3.A00("sup:MediaStreamLibraryInitializer", "MWA version is not valid");
            return false;
        }
        A01(gt0);
        ((MobileConfigUnsafeContext) ECJ.A0S()).Ac4(36320141832765470L);
        c95754e3.A00("sup:VersionEnforcementService", AbstractC10760Rg.A1D(AbstractC36434HSp.A00(245), false));
        A01(gt0);
        C24750yX.A0C(C18N.A0v(ECJ.A0S(), 36883091785975200L));
        A01(gt0);
        C24750yX.A0C(C18N.A0v(ECJ.A0S(), 36883091786040737L));
        A01(gt0);
        C24750yX.A0C(C18N.A0v(ECJ.A0S(), 36883091786106274L));
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("The following configurations are set:[eis_mode: ");
        A01(gt0).A04.getValue();
        C1BN.A09();
        int iA08 = C18N.A08(C1CO.A08(), 36601616808613751L);
        GQ5 gq5 = GQ5.A00;
        sbA0k.append(gq5.A01("debug.supernova.videocalling.eis.mode", iA08));
        sbA0k.append(", syncDecoderEnabled: ");
        A00(gt0);
        C1BN.A09();
        sbA0k.append(gq5.A01("debug.supernova.videocalling.sync.decoder.enabled", C18N.A1X(C1CO.A08(), 36320141832306716L) ? 1 : 0) == 1);
        sbA0k.append(", preferSoftwareCodec: ");
        A00(gt0);
        C1BN.A09();
        sbA0k.append(gq5.A01("debug.supernova.videocalling.prefer.software.codec", C18N.A1X(C1CO.A08(), 2342163151045804057L) ? 1 : 0) == 1);
        sbA0k.append(", bitrateLadder: ");
        A01(gt0).A03.getValue();
        C1BN.A09();
        sbA0k.append(AbstractC93744aC.A0r(AbstractC33387Fog.A00(C18O.A0k(C1CO.A08(), 36884964390143558L))));
        sbA0k.append(", initialBitrate: ");
        A00(gt0);
        C1BN.A09();
        sbA0k.append(gq5.A01("debug.supernova.videocalling.initial.bitrate.kbps", C18N.A08(C1CO.A08(), 36601616808679288L)));
        c95754e3.A00("sup:MediaStreamLibraryInitializer", AnonymousClass001.A0g(sbA0k, ']'));
        interfaceC36413HRnB1l.Cxp(contextA0D);
        c95754e3.A00("sup:MediaStreamController", AbstractC10760Rg.A1D("isReleaseBuild set to ", !C061504w.A00(contextA0D)));
        A01(gt0);
        interfaceC36413HRnB1l.CwF();
        A01(gt0);
        C273418w.A0G(((C33943Fya) C273418w.A0D(gt0.A02)).A00);
        C24750yX.A0C(C18N.A0v(ECJ.A0S(), 36883899240482274L));
        FFR ffr = new FFR(gt0);
        interfaceC36413HRnB1l.Cwf(ffr);
        interfaceC36413HRnB1l.D6F(ffr.A03());
        A01(gt0).A04.getValue();
        interfaceC36413HRnB1l.CyQ();
        interfaceC36413HRnB1l.CwP(gt0.A02());
        A01(gt0);
        if (!C18N.A1X(ECJ.A0S(), 36320141833027616L)) {
            String strA0k = C18O.A0k(C1CO.A08(), 36883091784598941L);
            if (strA0k.equals("TCP")) {
                num = C0RG.A00;
            } else if (strA0k.equals("BLE")) {
                num = C0RG.A01;
            } else if (strA0k.equals("BTC")) {
                num = C0RG.A0C;
            } else if (strA0k.equals("LINK_SWITCH")) {
                num = C0RG.A0N;
            } else if (strA0k.equals("MWA_BTC")) {
                num = C0RG.A0Y;
            } else {
                if (!strA0k.equals("MWA_WIFI_DIRECT")) {
                    throw AnonymousClass001.A0L(strA0k);
                }
                num = C0RG.A0j;
            }
        }
        interfaceC36413HRnB1l.D4x(num);
        A01(gt0).A04.getValue();
        C1BN.A09();
        gq5.A01("debug.supernova.videocalling.eis.mode", C18N.A08(C1CO.A08(), 36601616808613751L));
        A00(gt0);
        C1BN.A09();
        gq5.A01("debug.supernova.videocalling.prefer.software.codec", C18N.A1X(C1CO.A08(), 2342163151045804057L) ? 1 : 0);
        A00(gt0);
        C1BN.A09();
        gq5.A01("debug.supernova.videocalling.sync.decoder.enabled", C18N.A1X(C1CO.A08(), 36320141832306716L) ? 1 : 0);
        A01(gt0);
        ((MobileConfigUnsafeContext) ECJ.A0S()).AxI(36601616808220531L);
        A01(gt0).A07.getValue();
        gq5.A01("debug.supernova.videocalling.jitter.queue.max.size", C18N.A08(ECJ.A0S(), 36603489413962593L));
        C272118f.A01(131296);
        interfaceC36413HRnB1l.D1q(Integer.valueOf(C01892.sysnotif_facebook));
        A01(gt0);
        interfaceC36413HRnB1l.D3K(C18N.A1X(ECJ.A0S(), 2342163151045869594L));
        A01(gt0);
        ((MobileConfigUnsafeContext) ECJ.A0S()).AkJ(37164566762488442L);
        A01(gt0);
        ((MobileConfigUnsafeContext) ECJ.A0S()).AxI(36601616809793401L);
        A01(gt0).A02.getValue();
        ((MobileConfigUnsafeContext) ECJ.A0S()).AxI(36601616808351604L);
        A01(gt0).A02.getValue();
        ((MobileConfigUnsafeContext) ECJ.A0S()).AxI(36601616808548214L);
        A01(gt0).A02.getValue();
        ((MobileConfigUnsafeContext) ECJ.A0S()).Ac4(2342163151046131741L);
        A05(gt0);
        C24750yX.A0C(C18N.A0v(ECJ.A0S(), 36883091784664478L));
        A05(gt0);
        A05(gt0);
        ((MobileConfigUnsafeContext) ECJ.A0S()).AkJ(37164566761505400L);
        A05(gt0);
        ((MobileConfigUnsafeContext) ECJ.A0S()).AkJ(37164566761898617L);
        A05(gt0);
        ((MobileConfigUnsafeContext) ECJ.A0S()).AxI(36601616808154994L);
        A05(gt0);
        ((MobileConfigUnsafeContext) ECJ.A0S()).AxI(36601616808417141L);
        A06(gt0);
        if (gq5.A01("debug.supernova.videocalling.framerate.abr.enabled", C18N.A1X(C1CO.A08(), 2342165023649974784L) ? 1 : 0) == 1) {
            A06(gt0);
            long jA0B = C18N.A0B(C1CO.A08(), 36603489413045081L);
            A06(gt0);
            Xlp xlp = new Xlp((DefaultConstructorMarker) null, 4, jA0B, C18N.A0B(C1CO.A08(), 36603489413176155L), false);
            interfaceC36413HRnB1l.D0Z(xlp);
            XiM xiMA03 = ffr.A03();
            A06(gt0);
            C18N.A0B(C1CO.A08(), 36603489413307228L);
            A06(gt0);
            ((MobileConfigUnsafeContext) C1CO.A08()).AkJ(37166439366984387L);
            A06(gt0);
            C18N.A08(C1CO.A08(), 36603489413634910L);
            A06(gt0);
            C18N.A08(C1CO.A08(), 36603489413503837L);
            A06(gt0);
            C18N.A08(C1CO.A08(), 36603489413765983L);
            A06(gt0);
            String strA0r = AbstractC93744aC.A0r(AbstractC33387Fog.A00(C18O.A0k(C1CO.A08(), 36884964390405703L)));
            A01(gt0).A03.getValue();
            C1BN.A09();
            String strA0r2 = AbstractC93744aC.A0r(AbstractC33387Fog.A00(C18O.A0k(C1CO.A08(), 36884964390143558L)));
            A06(gt0);
            C18N.A08(C1CO.A08(), 36603489413897056L);
            A06(gt0);
            ((MobileConfigUnsafeContext) C1CO.A08()).AkJ(37166439366787778L);
            A06(gt0);
            C18N.A08(C1CO.A08(), 36603489413110618L);
            A06(gt0);
            ((MobileConfigUnsafeContext) C1CO.A08()).AkJ(37166439366656705L);
            interfaceC36413HRnB1l.Cw1(new Xla(xiMA03, xlp, strA0r, strA0r2));
        }
        A00(gt0).A00();
        Xls xls = new Xls(interfaceC36413HRnB1l);
        xls.A01(Xlf.A02);
        A03(xls);
        gt0.A04(interfaceC36413HRnB1l);
        gt0.A01 = xls;
        c95754e3.A01("sup:MediaStreamLibraryInitializer", "Successfully initialized Media Stream Controller");
        return true;
    }
}
