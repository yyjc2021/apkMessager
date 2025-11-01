package p000X;

import com.facebook.graphservice.interfaces.Summary;

/* renamed from: X.Hfv, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36945Hfv {
    public EnumC36982HgW A01 = EnumC36982HgW.UNSET;
    public boolean A03 = false;
    public boolean A04 = false;
    public boolean A02 = false;
    public boolean A05 = false;
    public long A00 = 0;

    public static void A00(InterfaceC140006gt interfaceC140006gt, Summary summary, EnumC36982HgW enumC36982HgW, J36 j36, C36945Hfv c36945Hfv, long j, boolean z, boolean z2) {
        long j2;
        long j3;
        boolean z3 = c36945Hfv.A02;
        if (z2) {
            if (z3 && !c36945Hfv.A05) {
                interfaceC140006gt.markerPoint(AbstractC10760Rg.A0Z(j36.A00, "_mounted_after_unmounted"));
                c36945Hfv.A05 = true;
            }
        } else if (!z3) {
            interfaceC140006gt.CkP(j36.A00);
            c36945Hfv.A02 = true;
        }
        EnumC36982HgW enumC36982HgW2 = c36945Hfv.A01;
        if (enumC36982HgW2 != enumC36982HgW) {
            if (enumC36982HgW == EnumC36982HgW.FROM_LOCAL_CACHE || enumC36982HgW == EnumC36982HgW.FROM_LOCAL_STALE_CACHE) {
                if (enumC36982HgW2 != EnumC36982HgW.FROM_NETWORK) {
                    boolean z4 = j36.A01 && ((summary != null && (summary.isFinal || (summary.isNetworkComplete && summary.freshResponse))) || enumC36982HgW != EnumC36982HgW.FROM_LOCAL_STALE_CACHE);
                    String str = j36.A00;
                    if (summary != null) {
                        interfaceC140006gt.AD4(summary, str, j, z4);
                    } else {
                        interfaceC140006gt.AD1(0L, str, z4, j);
                    }
                    synchronized (c36945Hfv) {
                        j2 = c36945Hfv.A00;
                    }
                    interfaceC140006gt.BiZ(AbstractC10760Rg.A0k("render_cc_for_", str, "_render_count"), j2);
                    c36945Hfv.A01 = enumC36982HgW;
                    return;
                }
                return;
            }
            EnumC36982HgW enumC36982HgW3 = EnumC36982HgW.FROM_NETWORK;
            if (enumC36982HgW == enumC36982HgW3) {
                String str2 = j36.A00;
                if (summary != null) {
                    interfaceC140006gt.BlE(summary, str2, z);
                } else {
                    interfaceC140006gt.BlC(j, str2, z);
                }
                synchronized (c36945Hfv) {
                    j3 = c36945Hfv.A00;
                }
                interfaceC140006gt.BiZ(AbstractC10760Rg.A0k("render_nc_for_", str2, "_render_count"), j3);
                c36945Hfv.A01 = enumC36982HgW3;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A01(InterfaceC140006gt interfaceC140006gt, Summary summary, J36 j36, long j, boolean z, boolean z2) {
        EnumC36982HgW enumC36982HgW;
        String str = summary.source;
        int iHashCode = str.hashCode();
        if (iHashCode != 94416770) {
            enumC36982HgW = (iHashCode != 1561714200 && iHashCode == 1843485230 && str.equals("network")) ? EnumC36982HgW.FROM_NETWORK : EnumC36982HgW.FROM_LOCAL_CACHE;
        } else if (str.equals("cache") && !summary.isNetworkComplete) {
            enumC36982HgW = EnumC36982HgW.FROM_LOCAL_STALE_CACHE;
        }
        A00(interfaceC140006gt, summary, enumC36982HgW, j36, this, j, z, z2);
    }

    public synchronized void A02(InterfaceC140006gt interfaceC140006gt, EnumC36982HgW enumC36982HgW, J36 j36) {
        String str;
        this.A00++;
        int iOrdinal = enumC36982HgW.ordinal();
        if (iOrdinal == 2 || iOrdinal == 3) {
            if (!this.A03) {
                this.A03 = true;
                str = "start_render_cc_for_";
                interfaceC140006gt.Bio(AbstractC10760Rg.A0Z(str, j36.A00), -1L);
            }
        } else if (iOrdinal == 1 && !this.A04) {
            this.A04 = true;
            str = "start_render_nc_for_";
            interfaceC140006gt.Bio(AbstractC10760Rg.A0Z(str, j36.A00), -1L);
        }
    }
}
