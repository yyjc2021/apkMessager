package p000X;

import android.bluetooth.BluetoothAdapter;
import com.meta.common.monad.railway.Result;
import java.util.UUID;

/* renamed from: X.KPx, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42896KPx implements InterfaceC44400Kw3 {
    public J70 A00;
    public String A01;
    public String A02;
    public C4D0 A03;
    public C0WC A04;

    @Override // p000X.InterfaceC44400Kw3
    public Object ACg(UUID uuid, InterfaceC09350Kg interfaceC09350Kg) {
        Result resultA00;
        C39705ItX c39705ItX = C39705ItX.A00;
        String str = this.A02;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MEDIUM: [session=");
        sbA0k.append(uuid);
        AbstractC42362K4q.A06(c39705ItX, "] Creating RFCOMM socket", str, sbA0k);
        String str2 = (String) this.A04.getValue();
        if (str2 == null) {
            str2 = this.A01;
        }
        try {
            BluetoothAdapter bluetoothAdapterA00 = this.A00.A00();
            if (bluetoothAdapterA00 == null) {
                AbstractC42362K4q.A04(c39705ItX, "] BluetoothAdapter is null, cannot get remote device", this.A02, AbstractC36438HSt.A0y(uuid, "MEDIUM: [session="));
                resultA00 = AbstractC42006Jte.A00(C0RG.A00, "BluetoothAdapter is null, likely because Bluetooth is not available on this device", 1040);
            } else {
                resultA00 = AbstractC42006Jte.A02(bluetoothAdapterA00.getRemoteDevice(str2));
            }
        } catch (IllegalArgumentException e) {
            AbstractC42362K4q.A07(c39705ItX, "] Failed to get remote bluetooth device using BTC mac address", this.A02, AbstractC36438HSt.A0y(uuid, "MEDIUM: [session="), e);
            resultA00 = AbstractC42006Jte.A00(C0RG.A01, AbstractC18280lx.A0m(AbstractC10760Rg.A0k("\n                  Getting the remote device using the BTC MAC address failed due to an IllegalArgumentException: ", e.getMessage(), "\n                  ")), 1045);
        }
        return resultA00.A02(new HVe(0, uuid, this));
    }
}
