package p000X;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattServerCallback;
import java.util.Arrays;
import java.util.UUID;

/* renamed from: X.Oqq, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51331Oqq extends BluetoothGattServerCallback {
    public final /* synthetic */ C53495QKe A00;

    public C51331Oqq(C53495QKe c53495QKe) {
        this.A00 = c53495QKe;
    }

    @Override // android.bluetooth.BluetoothGattServerCallback
    public void onCharacteristicReadRequest(BluetoothDevice bluetoothDevice, int i, int i2, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        AbstractC93754aD.A1L(bluetoothDevice, bluetoothGattCharacteristic);
        C53495QKe c53495QKe = this.A00;
        UUID uuid = C53495QKe.A07;
        String str = c53495QKe.A03;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("gatt characteristic read (");
        AbstractC51209Omj.A00(str, AnonymousClass001.A0a(bluetoothGattCharacteristic.getUuid(), sbA0k));
        C24750yX.areEqual(bluetoothGattCharacteristic.getUuid(), C53495QKe.A08);
    }

    @Override // android.bluetooth.BluetoothGattServerCallback
    public void onCharacteristicWriteRequest(BluetoothDevice bluetoothDevice, int i, BluetoothGattCharacteristic bluetoothGattCharacteristic, boolean z, boolean z2, int i2, byte[] bArr) {
        C53495QKe c53495QKe = this.A00;
        UUID uuid = C53495QKe.A07;
        String str = c53495QKe.A03;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("gatt characteristic write (");
        AbstractC51209Omj.A00(str, AnonymousClass001.A0a(bluetoothGattCharacteristic != null ? bluetoothGattCharacteristic.getUuid() : null, sbA0k));
        C24750yX.areEqual(bluetoothGattCharacteristic != null ? bluetoothGattCharacteristic.getUuid() : null, C53495QKe.A08);
    }

    @Override // android.bluetooth.BluetoothGattServerCallback
    public void onConnectionStateChange(BluetoothDevice bluetoothDevice, int i, int i2) {
        C24750yX.A0G(bluetoothDevice, 0);
        C53495QKe c53495QKe = this.A00;
        UUID uuid = C53495QKe.A07;
        String str = c53495QKe.A03;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("connection state changed ");
        sbA0k.append(bluetoothDevice);
        sbA0k.append(" connected=");
        sbA0k.append(AnonymousClass001.A1P(i2, 2));
        AbstractC51209Omj.A00(str, sbA0k.toString());
        if (i2 == 0) {
            c53495QKe.A04.remove(bluetoothDevice);
        }
    }

    @Override // android.bluetooth.BluetoothGattServerCallback
    public void onDescriptorReadRequest(BluetoothDevice bluetoothDevice, int i, int i2, BluetoothGattDescriptor bluetoothGattDescriptor) {
        AbstractC93754aD.A1L(bluetoothDevice, bluetoothGattDescriptor);
        C53495QKe c53495QKe = this.A00;
        UUID uuid = C53495QKe.A07;
        String str = c53495QKe.A03;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("gatt descriptor read (");
        AbstractC51209Omj.A00(str, AnonymousClass001.A0a(bluetoothGattDescriptor.getUuid(), sbA0k));
        if (C24750yX.areEqual(C53495QKe.A07, bluetoothGattDescriptor.getUuid())) {
            c53495QKe.A04.contains(bluetoothDevice);
        }
    }

    @Override // android.bluetooth.BluetoothGattServerCallback
    public void onDescriptorWriteRequest(BluetoothDevice bluetoothDevice, int i, BluetoothGattDescriptor bluetoothGattDescriptor, boolean z, boolean z2, int i2, byte[] bArr) {
        AbstractC93754aD.A1K(bluetoothDevice, bluetoothGattDescriptor);
        C53495QKe c53495QKe = this.A00;
        UUID uuid = C53495QKe.A07;
        String str = c53495QKe.A03;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("gatt descriptor write (");
        AbstractC51209Omj.A00(str, AnonymousClass001.A0a(bluetoothGattDescriptor.getUuid(), sbA0k));
        if (C24750yX.areEqual(C53495QKe.A07, bluetoothGattDescriptor.getUuid())) {
            if (Arrays.equals(BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE, bArr)) {
                AbstractC51209Omj.A00(str, AnonymousClass001.A0Z(bluetoothDevice, "subscribe gatt device ", AnonymousClass001.A0k()));
                c53495QKe.A04.add(bluetoothDevice);
            } else if (Arrays.equals(BluetoothGattDescriptor.DISABLE_NOTIFICATION_VALUE, bArr)) {
                AbstractC51209Omj.A00(str, AnonymousClass001.A0Z(bluetoothDevice, "unsubscribe gatt device ", AnonymousClass001.A0k()));
                c53495QKe.A04.remove(bluetoothDevice);
            }
        }
    }

    @Override // android.bluetooth.BluetoothGattServerCallback
    public void onMtuChanged(BluetoothDevice bluetoothDevice, int i) {
        C24750yX.A0G(bluetoothDevice, 0);
        C53495QKe c53495QKe = this.A00;
        UUID uuid = C53495QKe.A07;
        String str = c53495QKe.A03;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("mtu changed ");
        sbA0k.append(bluetoothDevice);
        sbA0k.append(" mtu=");
        AbstractC51209Omj.A00(str, AbstractC93734aB.A1A(sbA0k, i));
    }
}
