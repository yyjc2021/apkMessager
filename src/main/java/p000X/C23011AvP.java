package p000X;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.AvP */
/* loaded from: classes6.dex */
public final class C23011AvP extends BluetoothGattCallback {
    public C4D0 A00;
    public InterfaceC12030Wt A01;
    public InterfaceC12090Wz A02;

    public static final void A00(CQ0 cq0, C23011AvP c23011AvP) {
        AbstractC42681u7.A02(null, null, new C22416AlG(cq0, c23011AvP, null, 34), c23011AvP.A00, 3);
    }

    private final void A01(Function0 function0, int i, int i2) {
        if (i2 == 0) {
            function0.invoke();
            return;
        }
        CFa cFa = new CFa();
        cFa.A01 = i;
        cFa.A00 = i2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC42681u7.A02(null, null, new C22416AlG(cFa, this, null, 33), this.A00, 3);
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onCharacteristicRead(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i) {
        if (bluetoothGatt == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (bluetoothGattCharacteristic == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        byte[] value = bluetoothGattCharacteristic.getValue();
        C24750yX.A0C(value);
        onCharacteristicRead(bluetoothGatt, bluetoothGattCharacteristic, value, i);
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onConnectionStateChange(BluetoothGatt bluetoothGatt, int i, int i2) {
        A01(new C22500Ame(i2, 16, bluetoothGatt, this), 1, i);
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onMtuChanged(BluetoothGatt bluetoothGatt, int i, int i2) {
        A01(new C22500Ame(i, 17, bluetoothGatt, this), 3, i2);
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onReadRemoteRssi(BluetoothGatt bluetoothGatt, int i, int i2) {
        A01(new C22500Ame(i, 18, bluetoothGatt, this), 2, i2);
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onServicesDiscovered(BluetoothGatt bluetoothGatt, int i) {
        A01(new C22688Apo(37, bluetoothGatt, this), 4, i);
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onCharacteristicRead(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr, int i) {
        AbstractC93764aE.A13(bluetoothGatt, bluetoothGattCharacteristic, bArr);
        A01(new C22687Apn(27, bluetoothGatt, this, bluetoothGattCharacteristic, bArr), 5, i);
    }
}
