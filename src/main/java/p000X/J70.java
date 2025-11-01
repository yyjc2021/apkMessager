package p000X;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.content.Context;

/* loaded from: classes8.dex */
public final class J70 {
    public Context A00;

    public BluetoothAdapter A00() {
        BluetoothManager bluetoothManager;
        Object systemService = this.A00.getSystemService("bluetooth");
        if (!(systemService instanceof BluetoothManager) || (bluetoothManager = (BluetoothManager) systemService) == null) {
            return null;
        }
        return bluetoothManager.getAdapter();
    }
}
