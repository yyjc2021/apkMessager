package p000X;

import android.bluetooth.BluetoothSocket;
import com.facebook.common.dextricks.Constants;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;

/* loaded from: classes10.dex */
public abstract class Q91 {
    public static final P70 A00(BluetoothSocket bluetoothSocket) throws IOException {
        EnumC39776Iuj enumC39776Iuj;
        int connectionType = bluetoothSocket.getConnectionType();
        if (connectionType == 1) {
            enumC39776Iuj = EnumC39776Iuj.A03;
        } else {
            if (connectionType != 3) {
                throw AnonymousClass001.A0H(AbstractC10760Rg.A0i("Error occurred attempting to map bluetooth socket connection type to transport type.Connection type ", " is unsupported!  Currently only support values are [1 : TYPE_RFCOMM ,and 2: TYPE_L2CAP]", bluetoothSocket.getConnectionType()));
            }
            enumC39776Iuj = EnumC39776Iuj.A02;
        }
        return new P70(enumC39776Iuj, new BufferedInputStream(bluetoothSocket.getInputStream(), Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED), new BufferedOutputStream(bluetoothSocket.getOutputStream(), Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED), null, null);
    }
}
