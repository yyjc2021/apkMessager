package p000X;

import android.bluetooth.BluetoothDevice;
import java.util.Map;

/* renamed from: X.JaJ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40989JaJ {
    public final C0WC A01;
    public final C0WF A02;
    public final C0WF A03;
    public final C0WC A05;
    public final Object A00 = AnonymousClass001.A0S();
    public final Map A04 = C18N.A10();

    public C40989JaJ() {
        EnumC39786Iut enumC39786Iut = EnumC39786Iut.A04;
        C0VW c0vwA10 = AbstractC22352AkD.A10(enumC39786Iut);
        this.A05 = c0vwA10;
        this.A02 = AbstractC22352AkD.A0z(c0vwA10);
        C0VW c0vwA102 = AbstractC22352AkD.A10(enumC39786Iut);
        this.A01 = c0vwA102;
        this.A03 = AbstractC22352AkD.A0z(c0vwA102);
    }

    public final InterfaceC12030Wt A00(String str) {
        InterfaceC12030Wt interfaceC12030Wt;
        C24750yX.A0G(str, 0);
        synchronized (this.A00) {
            Map map = this.A04;
            Object c40800JTb = map.get(str);
            if (c40800JTb == null) {
                c40800JTb = new C40800JTb(str);
                map.put(str, c40800JTb);
            }
            interfaceC12030Wt = ((C40800JTb) c40800JTb).A03;
        }
        return interfaceC12030Wt;
    }

    public final InterfaceC12030Wt A01(String str) {
        InterfaceC12030Wt interfaceC12030Wt;
        C24750yX.A0G(str, 0);
        synchronized (this.A00) {
            Map map = this.A04;
            Object c40800JTb = map.get(str);
            if (c40800JTb == null) {
                c40800JTb = new C40800JTb(str);
                map.put(str, c40800JTb);
            }
            interfaceC12030Wt = ((C40800JTb) c40800JTb).A04;
        }
        return interfaceC12030Wt;
    }

    public final void A02(BluetoothDevice bluetoothDevice, EnumC39787Iuu enumC39787Iuu) {
        synchronized (this.A00) {
            Map map = this.A04;
            String address = bluetoothDevice.getAddress();
            Object c40800JTb = map.get(address);
            if (c40800JTb == null) {
                String address2 = bluetoothDevice.getAddress();
                C24750yX.A0C(address2);
                c40800JTb = new C40800JTb(address2);
                map.put(address, c40800JTb);
            }
            C40800JTb c40800JTb2 = (C40800JTb) c40800JTb;
            EnumC39787Iuu enumC39787Iuu2 = c40800JTb2.A00;
            if (enumC39787Iuu2 == EnumC39787Iuu.A02 && enumC39787Iuu == EnumC39787Iuu.A04) {
                C39705ItX.A00.mo4w("DeviceConnectivityStateMachine", AbstractC10760Rg.A0k("[deviceAddress=", c40800JTb2.A02, "] BLE cannot go from CONNECTED to UNCERTAIN_CONNECTION. Ignoring..."));
            } else {
                C39705ItX c39705ItX = C39705ItX.A00;
                StringBuilder sbA0n = AnonymousClass001.A0n("[deviceAddress=");
                sbA0n.append(c40800JTb2.A02);
                sbA0n.append("] BLE state changed from ");
                sbA0n.append(enumC39787Iuu2);
                AbstractC42362K4q.A02(c39705ItX, enumC39787Iuu, " to ", "DeviceConnectivityStateMachine", sbA0n);
                c40800JTb2.A00 = enumC39787Iuu;
                c40800JTb2.A03.DG3(enumC39787Iuu);
            }
        }
    }

    public final void A03(BluetoothDevice bluetoothDevice, EnumC39787Iuu enumC39787Iuu) {
        synchronized (this.A00) {
            Map map = this.A04;
            String address = bluetoothDevice.getAddress();
            Object c40800JTb = map.get(address);
            if (c40800JTb == null) {
                String address2 = bluetoothDevice.getAddress();
                C24750yX.A0C(address2);
                c40800JTb = new C40800JTb(address2);
                map.put(address, c40800JTb);
            }
            C40800JTb c40800JTb2 = (C40800JTb) c40800JTb;
            EnumC39787Iuu enumC39787Iuu2 = c40800JTb2.A01;
            if (enumC39787Iuu2 == EnumC39787Iuu.A02 && enumC39787Iuu == EnumC39787Iuu.A04) {
                C39705ItX.A00.mo4w("DeviceConnectivityStateMachine", AbstractC10760Rg.A0k("[deviceAddress=", c40800JTb2.A02, "] BTC cannot go from CONNECTED to UNCERTAIN_CONNECTION. Ignoring..."));
            } else {
                C39705ItX c39705ItX = C39705ItX.A00;
                StringBuilder sbA0n = AnonymousClass001.A0n("[deviceAddress=");
                sbA0n.append(c40800JTb2.A02);
                sbA0n.append("] BTC state changed from ");
                sbA0n.append(enumC39787Iuu2);
                AbstractC42362K4q.A02(c39705ItX, enumC39787Iuu, " to ", "DeviceConnectivityStateMachine", sbA0n);
                c40800JTb2.A01 = enumC39787Iuu;
                c40800JTb2.A04.DG3(enumC39787Iuu);
            }
        }
    }

    public final void A04(EnumC39786Iut enumC39786Iut) {
        synchronized (this.A00) {
            C39705ItX c39705ItX = C39705ItX.A00;
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Bluetooth system state changed from ");
            C0WC c0wc = this.A05;
            sbA0k.append(c0wc.getValue());
            AbstractC42362K4q.A02(c39705ItX, enumC39786Iut, " to ", "ConnectivityIndicator", sbA0k);
            c0wc.D60(enumC39786Iut);
        }
    }
}
