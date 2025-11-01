package p000X;

import com.facebook.messaging.wearable.plugins.hera.impl.HeraMessengerPluginImplementation;
import com.facebook.wearable.mediastream.model.SUPToggleState;
import com.meta.wearable.warp.core.utils.logging.WarpLog;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RGy implements InterfaceC44401Kw4 {
    public final /* synthetic */ HeraMessengerPluginImplementation A00;

    public RGy(HeraMessengerPluginImplementation heraMessengerPluginImplementation) {
        this.A00 = heraMessengerPluginImplementation;
    }

    @Override // p000X.InterfaceC44401Kw4
    public final void invoke(C46119Lqo c46119Lqo, J1K j1k) {
        Throwable th;
        HeraMessengerPluginImplementation heraMessengerPluginImplementation;
        C51240OoF c51240OoF;
        StringBuilder sbA0k;
        String str;
        AbstractC51233Onv pba;
        boolean zA0Q = C24750yX.A0Q(0, c46119Lqo, j1k);
        WarpLog.Companion companion = WarpLog.Companion;
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        sbA0k2.append("Device ");
        Object obj = c46119Lqo.A00;
        sbA0k2.append(obj);
        companion.m478d("Hera.MsgrPluginImpl", AnonymousClass001.A0Z(j1k, " state changed: ", sbA0k2));
        if (j1k instanceof C39708Itd) {
            HeraMessengerPluginImplementation heraMessengerPluginImplementation2 = this.A00;
            if (heraMessengerPluginImplementation2.A0R.contains(obj)) {
                c51240OoF = (C51240OoF) heraMessengerPluginImplementation2.A0a.getValue();
                if (c51240OoF != null) {
                    companion.m478d("Warp.WarpToggleButton", "Device discovered");
                    SUPToggleState.deviceIsReadyToConnect = Boolean.valueOf(zA0Q);
                    pba = Pbd.A00;
                    C51240OoF.A03(c51240OoF, pba);
                    C51240OoF.A02(c51240OoF);
                }
            } else {
                sbA0k = AnonymousClass001.A0k();
                str = "Unsupported device type discovered: ";
                companion.m481e("Hera.MsgrPluginImpl", AnonymousClass001.A0Z(obj, str, sbA0k), new String[0]);
            }
        } else {
            if (j1k instanceof C39709Ite) {
                heraMessengerPluginImplementation = this.A00;
                if (!heraMessengerPluginImplementation.A0R.contains(obj)) {
                    sbA0k = AnonymousClass001.A0k();
                    str = "Unsupported device type gone: ";
                    companion.m481e("Hera.MsgrPluginImpl", AnonymousClass001.A0Z(obj, str, sbA0k), new String[0]);
                }
            } else if (j1k instanceof C39707Itc) {
                c51240OoF = (C51240OoF) this.A00.A0a.getValue();
                if (c51240OoF != null) {
                    boolean z = ((C39707Itc) j1k).A00 == EnumC39789Iuw.A04;
                    companion.m478d("Warp.WarpToggleButton", AbstractC10760Rg.A1D("Device connecting, isWifi = ", z));
                    c51240OoF.A05 = c51240OoF.A02 instanceof Pbb;
                    pba = new Pba(z);
                    C51240OoF.A03(c51240OoF, pba);
                    C51240OoF.A02(c51240OoF);
                }
            } else if (j1k instanceof C39706Itb) {
                C51240OoF c51240OoF2 = (C51240OoF) this.A00.A0a.getValue();
                if (c51240OoF2 != null) {
                    c51240OoF2.A07(((C39706Itb) j1k).A00 == EnumC39789Iuw.A04);
                }
            } else if (j1k instanceof PbY) {
                th = ((PbY) j1k).A00;
                heraMessengerPluginImplementation = this.A00;
                if (th != null) {
                    c51240OoF = (C51240OoF) heraMessengerPluginImplementation.A0a.getValue();
                    if (c51240OoF != null) {
                        companion.m478d("Warp.WarpToggleButton", "Device connectivity error");
                        Pbc pbc = new Pbc(false);
                        pbc.A00 = th;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        pba = pbc;
                    }
                }
                C51240OoF.A03(c51240OoF, pba);
                C51240OoF.A02(c51240OoF);
            }
            c51240OoF = (C51240OoF) heraMessengerPluginImplementation.A0a.getValue();
            if (c51240OoF != null) {
                companion.m478d("Warp.WarpToggleButton", "Device disconnected");
                c51240OoF.A09.A03(P7K.A00);
                AbstractC51233Onv abstractC51233Onv = c51240OoF.A02;
                boolean z2 = abstractC51233Onv instanceof Pbc;
                pba = abstractC51233Onv;
                if (!z2) {
                    th = null;
                    Pbc pbc2 = new Pbc(false);
                    pbc2.A00 = th;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    pba = pbc2;
                }
                C51240OoF.A03(c51240OoF, pba);
                C51240OoF.A02(c51240OoF);
            }
        }
        this.A00.A0U.set(j1k);
    }
}
