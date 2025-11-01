package p000X;

import android.bluetooth.BluetoothDevice;
import com.meta.wearable.acdc.sdk.socketfactory.ble.BluetoothLowEnergySocketFactory;
import java.io.IOException;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Kks, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43770Kks extends C0RQ implements Function1 {
    public final /* synthetic */ BluetoothDevice $bluetoothDevice;
    public final /* synthetic */ int $psm;
    public final /* synthetic */ BluetoothLowEnergySocketFactory this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43770Kks(BluetoothDevice bluetoothDevice, BluetoothLowEnergySocketFactory bluetoothLowEnergySocketFactory, int i) {
        super(1);
        this.this$0 = bluetoothLowEnergySocketFactory;
        this.$bluetoothDevice = bluetoothDevice;
        this.$psm = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C39705ItX c39705ItXA00 = AbstractC42362K4q.A00(obj);
        String str = this.this$0.A03;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("LOW: [session=");
        sbA0k.append(obj);
        AbstractC42362K4q.A06(c39705ItXA00, "] Creating L2CAP socket", str, sbA0k);
        try {
            return AbstractC42006Jte.A02(this.$bluetoothDevice.createL2capChannel(this.$psm));
        } catch (IOException e) {
            AbstractC42362K4q.A07(c39705ItXA00, "] Failed to create L2Cap channel to airshield psm", this.this$0.A03, AbstractC36438HSt.A0y(obj, "LOW: [session="), e);
            return AbstractC42006Jte.A00(C0RG.A0C, AbstractC18280lx.A0m(AbstractC10760Rg.A0k("\n                                Failed to create L2Cap channel for airshield psm due to IOException: ", e.getMessage(), "\n                                ")), 1018);
        }
    }
}
