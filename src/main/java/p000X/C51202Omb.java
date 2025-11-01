package p000X;

import android.bluetooth.BluetoothAdapter;
import com.meta.wearable.warp.core.utils.logging.WarpLog;
import java.util.Iterator;
import java.util.UUID;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.Omb, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51202Omb implements InterfaceC44618Kzc {
    public InterfaceC56011RuG A00;
    public String A01;
    public String A02;
    public Function0 A03;
    public C52774PtA A04;

    @Override // p000X.InterfaceC44618Kzc
    public synchronized void AAa(String str) {
        C24750yX.A0G(str, 0);
        WarpLog.Companion.m478d("WARP.TransportEventLog", AbstractC10760Rg.A0Z("Attach WARP session: ", str));
        String str2 = this.A01;
        if (str2 != null && !str2.equals(str) && !str2.equals("initial_device_discovery")) {
            AO7(str2);
        }
        this.A01 = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.lang.String, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r10v4 */
    @Override // p000X.InterfaceC44618Kzc
    public synchronized void AO7(String str) {
        String str2;
        String str3;
        C24750yX.A0G(str, 0);
        if (C24750yX.areEqual(this.A01, str)) {
            WarpLog.Companion companion = WarpLog.Companion;
            companion.m478d("WARP.TransportEventLog", AbstractC10760Rg.A0Z("Detach WARP session: ", str));
            C52774PtA c52774PtA = this.A04;
            if (c52774PtA != null) {
                long jA07 = AnonymousClass001.A07(c52774PtA.A03.invoke()) - c52774PtA.A00;
                BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
                int i = 0;
                if (!(defaultAdapter != null ? defaultAdapter.isEnabled() : false)) {
                    str2 = 0;
                    str3 = "Transport state validation skipped. Bluetooth adapter disabled";
                } else if (jA07 < 10000) {
                    str2 = 0;
                    str3 = "Transport state validation skipped. Session too short";
                } else {
                    Iterator itA0u = C18O.A0u(c52774PtA.A02);
                    while (itA0u.hasNext()) {
                        C52685Prd c52685Prd = (C52685Prd) itA0u.next();
                        if (c52685Prd.A06 && !c52685Prd.A05) {
                            String strA0x = AbstractC10760Rg.A0x("Last Error: ", c52685Prd.A02, ", Last Tracing: ", c52685Prd.A03);
                            InterfaceC56011RuG interfaceC56011RuG = c52774PtA.A01;
                            String str4 = c52685Prd.A01;
                            String str5 = c52685Prd.A04;
                            interfaceC56011RuG.handleConnectivityErrorMessage("Device Disconnected Unexpectedly at Session End", strA0x, str4, str5, str);
                            interfaceC56011RuG.onWearableDisconnected(str, str4, str5);
                            i++;
                        }
                    }
                    c52774PtA.A01.handleConnectivityTracingMessage(AbstractC10760Rg.A0V("Transport state validated: devicesWithErrors = ", i), null, null, null, str);
                }
                companion.m486w("WARP.TransportEventLog", str3, (Throwable) str2);
                c52774PtA.A01.handleConnectivityTracingMessage(str3, str2, str2, str2, str);
                c52774PtA.A01.handleConnectivityTracingMessage(AbstractC10760Rg.A0V("Transport state validated: devicesWithErrors = ", i), null, null, null, str);
            }
            this.A02 = this.A01;
            this.A01 = null;
        }
    }

    @Override // p000X.InterfaceC44618Kzc
    public void BpR(String str, String str2, boolean z) {
        C24750yX.A0G(str, 0);
        this.A00.onAppLinkConnectedStateChanged(this.A01, str, z, str2);
    }

    @Override // p000X.InterfaceC44618Kzc
    public void C0M(C46119Lqo c46119Lqo) {
        C24750yX.A0G(c46119Lqo, 0);
        InterfaceC56011RuG interfaceC56011RuG = this.A00;
        String strA03 = C24750yX.A03(c46119Lqo.A01);
        String str = c46119Lqo.A05;
        String str2 = c46119Lqo.A06;
        String str3 = c46119Lqo.A03;
        EnumC39954Ixb enumC39954Ixb = (EnumC39954Ixb) c46119Lqo.A00;
        interfaceC56011RuG.onWearableDeviceInfoUpdated(strA03, str, str2, str3, enumC39954Ixb != null ? enumC39954Ixb.deviceName : null, c46119Lqo.A04);
    }

    @Override // p000X.InterfaceC44618Kzc
    public void C0N(Integer num, String str, String str2, boolean z) {
        String str3;
        String str4;
        String str5;
        C52685Prd c52685PrdA00;
        C24750yX.A0G(str, 0);
        C52774PtA c52774PtA = this.A04;
        if (c52774PtA != null && (c52685PrdA00 = c52774PtA.A00(str, str2)) != null) {
            c52685PrdA00.A05 = z;
        }
        C52774PtA c52774PtA2 = this.A04;
        C52685Prd c52685PrdA002 = c52774PtA2 != null ? c52774PtA2.A00(str, str2) : null;
        String str6 = this.A01;
        InterfaceC56011RuG interfaceC56011RuG = this.A00;
        interfaceC56011RuG.handleConnectivityTracingMessage(z ? "Device Connected" : "Device Disconnected", null, str, str2, str6);
        if (c52685PrdA002 != null) {
            if (!z) {
                String str7 = this.A01;
                if (str7 == null) {
                    str7 = this.A02;
                }
                interfaceC56011RuG.onWearableDisconnected(str7, str, str2);
                return;
            }
            C46119Lqo c46119Lqo = c52685PrdA002.A00;
            if (c46119Lqo != null) {
                str3 = c46119Lqo.A06;
                str4 = c46119Lqo.A03;
                EnumC39954Ixb enumC39954Ixb = (EnumC39954Ixb) c46119Lqo.A00;
                if (enumC39954Ixb != null) {
                    str5 = enumC39954Ixb.deviceName;
                }
                interfaceC56011RuG.onWearableConnected(str6, str, num, str2, str3, str4, str5, str);
            }
            str3 = null;
            str4 = null;
            str5 = null;
            String str8 = c46119Lqo != null ? c46119Lqo.A04 : null;
            interfaceC56011RuG.onWearableConnected(str6, str, num, str2, str3, str4, str5, str8);
        }
    }

    @Override // p000X.InterfaceC44618Kzc
    public void C0O(C46119Lqo c46119Lqo, String str, String str2) {
        String str3 = this.A01;
        InterfaceC56011RuG interfaceC56011RuG = this.A00;
        String str4 = c46119Lqo.A06;
        String str5 = c46119Lqo.A03;
        EnumC39954Ixb enumC39954Ixb = (EnumC39954Ixb) c46119Lqo.A00;
        interfaceC56011RuG.onWearableDiscovered(str3, str, str2, str4, str5, enumC39954Ixb != null ? enumC39954Ixb.deviceName : null, c46119Lqo.A04);
    }

    @Override // p000X.InterfaceC44618Kzc
    public void C0P(String str, String str2, String str3, String str4, String str5) {
        C24750yX.A0G(str, 0);
        this.A00.onWearableIneligible(this.A01, str, str2, str3, str4, str5);
    }

    @Override // p000X.InterfaceC44618Kzc
    public void C0T(C46119Lqo c46119Lqo, String str, String str2, boolean z) {
        C52685Prd c52685PrdA00;
        C52685Prd c52685PrdA002;
        C24750yX.A0G(str, 0);
        C52774PtA c52774PtA = this.A04;
        if (c52774PtA != null && (c52685PrdA002 = c52774PtA.A00(str, str2)) != null) {
            c52685PrdA002.A06 = z;
        }
        C52774PtA c52774PtA2 = this.A04;
        if (c52774PtA2 != null && (c52685PrdA00 = c52774PtA2.A00(str, str2)) != null) {
            c52685PrdA00.A00 = c46119Lqo;
        }
        InterfaceC56011RuG interfaceC56011RuG = this.A00;
        interfaceC56011RuG.handleConnectivityTracingMessage(z ? "Device Ready" : "Device Not Ready", null, str, str2, this.A01);
        String str3 = this.A01;
        String str4 = c46119Lqo.A06;
        String str5 = c46119Lqo.A03;
        EnumC39954Ixb enumC39954Ixb = (EnumC39954Ixb) c46119Lqo.A00;
        if (z) {
            interfaceC56011RuG.onWearableReady(str3, str, str2, str4, str5, enumC39954Ixb != null ? enumC39954Ixb.deviceName : null, c46119Lqo.A04);
        } else {
            interfaceC56011RuG.onWearableNotReady(str3, str, str2, str4, str5, enumC39954Ixb != null ? enumC39954Ixb.deviceName : null, c46119Lqo.A04, null);
        }
    }

    @Override // p000X.InterfaceC44618Kzc
    public void C0U(String str, String str2, String str3, String str4) {
        C52685Prd c52685PrdA00;
        String strA0Z;
        AbstractC93754aD.A1K(str, str3);
        C52774PtA c52774PtA = this.A04;
        if (c52774PtA != null && (c52685PrdA00 = c52774PtA.A00(str, str2)) != null) {
            if (str4 == null || (strA0Z = AbstractC10760Rg.A0Z(": ", str4)) == null) {
                strA0Z = "";
            }
            c52685PrdA00.A02 = AbstractC10760Rg.A0Z(str3, strA0Z);
        }
        InterfaceC56011RuG interfaceC56011RuG = this.A00;
        String str5 = this.A01;
        if (str5 == null) {
            str5 = this.A02;
        }
        interfaceC56011RuG.handleConnectivitySoftErrorMessage(str3, str4, str, str2, str5);
    }

    @Override // p000X.InterfaceC44618Kzc
    public void C0V(String str, String str2, String str3) {
        C52685Prd c52685PrdA00;
        AbstractC93754aD.A1K(str, str3);
        C52774PtA c52774PtA = this.A04;
        if (c52774PtA != null && (c52685PrdA00 = c52774PtA.A00(str, str2)) != null) {
            c52685PrdA00.A03 = str3;
        }
        InterfaceC56011RuG interfaceC56011RuG = this.A00;
        String str4 = this.A01;
        if (str4 == null) {
            str4 = this.A02;
        }
        interfaceC56011RuG.handleConnectivityTracingMessage(str3, null, str, str2, str4);
    }

    @Override // p000X.InterfaceC44618Kzc
    public void Cbg(String str, String str2) {
        C24750yX.A0G(str, 0);
        InterfaceC56011RuG interfaceC56011RuG = this.A00;
        String str3 = this.A01;
        if (str3 == null) {
            str3 = this.A02;
        }
        interfaceC56011RuG.handleConnectivitySoftErrorMessage(str, str2, null, null, str3);
    }

    @Override // p000X.InterfaceC44618Kzc
    public void Cbh(Integer num, String str) {
        C24750yX.A0G(num, 0);
        WarpLog.Companion companion = WarpLog.Companion;
        int iIntValue = num.intValue();
        companion.m478d("WARP.TransportEventLog", AbstractC10760Rg.A0x("Transport Start: ", iIntValue != 1 ? "ACDC" : "AppLinks", " - ", str));
        String str2 = this.A01;
        if (str2 == null) {
            str2 = "initial_device_discovery";
            this.A01 = "initial_device_discovery";
        }
        InterfaceC56011RuG interfaceC56011RuG = this.A00;
        interfaceC56011RuG.handleTransportStart(AbstractC10760Rg.A0Z("Type: ", iIntValue != 1 ? "ACDC" : "AppLinks"), str, str2);
        Function0 function0 = this.A03;
        C24750yX.A0G(function0, 2);
        C52774PtA c52774PtA = new C52774PtA();
        c52774PtA.A01 = interfaceC56011RuG;
        c52774PtA.A03 = function0;
        C24750yX.A0C(UUID.randomUUID().toString());
        c52774PtA.A00 = AnonymousClass001.A07(function0.invoke());
        c52774PtA.A02 = C18N.A10();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A04 = c52774PtA;
    }

    @Override // p000X.InterfaceC44618Kzc
    public void Cbi() {
        this.A04 = null;
    }

    @Override // p000X.InterfaceC44618Kzc
    public void Cbj(String str) {
        C24750yX.A0G(str, 0);
        InterfaceC56011RuG interfaceC56011RuG = this.A00;
        String str2 = this.A01;
        if (str2 == null) {
            str2 = this.A02;
        }
        interfaceC56011RuG.handleConnectivityTracingMessage(str, null, null, null, str2);
    }

    @Override // p000X.InterfaceC44618Kzc
    public void Cep(String str, boolean z) {
        C24750yX.A0G(str, 0);
        this.A00.onWifiDirectConnectedStateChanged(this.A01, str, z, null);
    }

    @Override // p000X.InterfaceC44618Kzc
    public void Ceq(String str) {
        C24750yX.A0G(str, 0);
        this.A00.onWifiDirectConnecting(this.A01, str, null);
    }
}
