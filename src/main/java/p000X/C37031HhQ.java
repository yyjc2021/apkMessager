package p000X;

import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import kotlin.jvm.functions.Function1;

/* renamed from: X.HhQ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37031HhQ extends BroadcastReceiver {
    public Context A00;
    public Handler A01;
    public HandlerThread A02;
    public C40989JaJ A03;
    public Object A04;
    public Function1 A05;

    public static String A00(BluetoothDevice bluetoothDevice, StringBuilder sb) {
        sb.append(bluetoothDevice.getName());
        sb.append(':');
        return bluetoothDevice.getAddress();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x013d  */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onReceive(Context context, Intent intent) {
        int i;
        boolean z;
        EnumC39787Iuu enumC39787Iuu;
        EnumC39787Iuu enumC39787Iuu2;
        String str;
        int intExtra;
        C40989JaJ c40989JaJ;
        EnumC39787Iuu enumC39787Iuu3;
        int type;
        int iA01 = C0DX.A01(2098971556);
        if (intent == null) {
            i = 1137313679;
        } else {
            BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
            if (bluetoothDevice == null) {
                i = 527959403;
            } else {
                String action = intent.getAction();
                if (action != null) {
                    switch (action.hashCode()) {
                        case -301431627:
                            if (action.equals("android.bluetooth.device.action.ACL_CONNECTED")) {
                                z = true;
                                enumC39787Iuu = EnumC39787Iuu.A02;
                                enumC39787Iuu2 = EnumC39787Iuu.A04;
                                type = bluetoothDevice.getType();
                                if (type != 1) {
                                    C39705ItX c39705ItX = C39705ItX.A00;
                                    StringBuilder sbA0n = AnonymousClass001.A0n("[Device=");
                                    sbA0n.append(A00(bluetoothDevice, sbA0n));
                                    sbA0n.append("] Action=");
                                    sbA0n.append(z ? "ACTION_ACL_CONNECTED" : "ACTION_ACL_DISCONNECTED");
                                    sbA0n.append(" - Device Type ");
                                    sbA0n.append(bluetoothDevice.getType());
                                    AbstractC42362K4q.A05(c39705ItX, "=BluetoothDevice.DEVICE_TYPE_CLASSIC", "BluetoothConnectivityIndicatorBroadcastReceiver", sbA0n);
                                    this.A03.A03(bluetoothDevice, enumC39787Iuu);
                                    break;
                                } else if (type == 2) {
                                    C39705ItX c39705ItX2 = C39705ItX.A00;
                                    StringBuilder sbA0n2 = AnonymousClass001.A0n("[Device=");
                                    sbA0n2.append(A00(bluetoothDevice, sbA0n2));
                                    sbA0n2.append("] Action=");
                                    sbA0n2.append(z ? "ACTION_ACL_CONNECTED" : "ACTION_ACL_DISCONNECTED");
                                    sbA0n2.append(" - Device Type ");
                                    sbA0n2.append(bluetoothDevice.getType());
                                    AbstractC42362K4q.A05(c39705ItX2, "=BluetoothDevice.DEVICE_TYPE_LE", "BluetoothConnectivityIndicatorBroadcastReceiver", sbA0n2);
                                    this.A03.A02(bluetoothDevice, enumC39787Iuu);
                                    break;
                                } else {
                                    C39705ItX c39705ItX3 = C39705ItX.A00;
                                    StringBuilder sbA0n3 = AnonymousClass001.A0n("[Device=");
                                    sbA0n3.append(A00(bluetoothDevice, sbA0n3));
                                    sbA0n3.append("] Action=");
                                    if (type != 3) {
                                        sbA0n3.append(z ? "ACTION_ACL_CONNECTED" : "ACTION_ACL_DISCONNECTED");
                                        sbA0n3.append(" - Unknown Device Type ");
                                        sbA0n3.append(bluetoothDevice.getType());
                                    } else {
                                        sbA0n3.append(z ? "ACTION_ACL_CONNECTED" : "ACTION_ACL_DISCONNECTED");
                                        sbA0n3.append(" - Device Type ");
                                        sbA0n3.append(bluetoothDevice.getType());
                                        sbA0n3.append("=BluetoothDevice.DEVICE_TYPE_DUAL");
                                    }
                                    c39705ItX3.mo3i("BluetoothConnectivityIndicatorBroadcastReceiver", sbA0n3.toString());
                                    C40989JaJ c40989JaJ2 = this.A03;
                                    c40989JaJ2.A02(bluetoothDevice, enumC39787Iuu2);
                                    c40989JaJ2.A03(bluetoothDevice, enumC39787Iuu2);
                                    break;
                                }
                            }
                            break;
                        case 545516589:
                            if (action.equals(AbstractC165597oP.A00(145))) {
                                str = "BluetoothHeadset.ACTION_CONNECTION_STATE_CHANGED";
                                intExtra = intent.getIntExtra(AbstractC165597oP.A00(417), -1);
                                if (intExtra != 0) {
                                    C39705ItX c39705ItX4 = C39705ItX.A00;
                                    StringBuilder sbA0n4 = AnonymousClass001.A0n("[Device=");
                                    AnonymousClass001.A1F(A00(bluetoothDevice, sbA0n4), "] Action=", str, sbA0n4);
                                    AbstractC42362K4q.A05(c39705ItX4, " - Profile Disconnected", "BluetoothConnectivityIndicatorBroadcastReceiver", sbA0n4);
                                    c40989JaJ = this.A03;
                                    enumC39787Iuu3 = EnumC39787Iuu.A03;
                                } else if (intExtra == 2) {
                                    C39705ItX c39705ItX5 = C39705ItX.A00;
                                    StringBuilder sbA0n5 = AnonymousClass001.A0n("[Device=");
                                    AnonymousClass001.A1F(A00(bluetoothDevice, sbA0n5), "] Action=", str, sbA0n5);
                                    AbstractC42362K4q.A05(c39705ItX5, " - Profile Connected", "BluetoothConnectivityIndicatorBroadcastReceiver", sbA0n5);
                                    c40989JaJ = this.A03;
                                    enumC39787Iuu3 = EnumC39787Iuu.A02;
                                }
                                c40989JaJ.A03(bluetoothDevice, enumC39787Iuu3);
                                break;
                            }
                            break;
                        case 1244161670:
                            if (action.equals("android.bluetooth.a2dp.profile.action.CONNECTION_STATE_CHANGED")) {
                                str = "BluetoothA2dp.ACTION_CONNECTION_STATE_CHANGED";
                                intExtra = intent.getIntExtra(AbstractC165597oP.A00(417), -1);
                                if (intExtra != 0) {
                                }
                                c40989JaJ.A03(bluetoothDevice, enumC39787Iuu3);
                                break;
                            }
                            break;
                        case 1821585647:
                            if (action.equals("android.bluetooth.device.action.ACL_DISCONNECTED")) {
                                z = false;
                                enumC39787Iuu = EnumC39787Iuu.A03;
                                enumC39787Iuu2 = enumC39787Iuu;
                                type = bluetoothDevice.getType();
                                if (type != 1) {
                                }
                            }
                            break;
                    }
                }
                i = -1915229685;
            }
        }
        C0DX.A0D(i, iA01, intent);
    }
}
