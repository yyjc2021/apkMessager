package com.facebook.wearable.connectivity.bluetooth.gattreader2;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattService;
import android.content.Context;
import com.meta.common.monad.railway.Result;
import java.util.UUID;
import p000X.AbstractC12960b4;
import p000X.AbstractC42006Jte;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C22416AlG;
import p000X.C22471AmB;
import p000X.C22479AmJ;
import p000X.C22611AoV;
import p000X.C23000AvB;
import p000X.C23011AvP;
import p000X.C28954DjU;
import p000X.C29049DmB;
import p000X.C43307Kcp;
import p000X.C43332KdZ;
import p000X.C5U2;
import p000X.C77013hp;
import p000X.CFb;
import p000X.CFd;
import p000X.CFf;
import p000X.CFg;
import p000X.CFh;
import p000X.CFj;
import p000X.CFk;
import p000X.CFl;
import p000X.CFm;
import p000X.E2V;
import p000X.E2W;
import p000X.E2X;
import p000X.E2Y;
import p000X.E2Z;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC17500kW;

/* loaded from: classes6.dex */
public final class GattReader2 {
    public C23011AvP A00;

    /* JADX WARN: Removed duplicated region for block: B:49:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(BluetoothGatt bluetoothGatt, GattReader2 gattReader2, InterfaceC09350Kg interfaceC09350Kg) {
        C23000AvB c23000AvB;
        Object obj;
        if (C23000AvB.A01(23, interfaceC09350Kg)) {
            c23000AvB = (C23000AvB) interfaceC09350Kg;
            int i = c23000AvB.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c23000AvB.A00 = i - Integer.MIN_VALUE;
            } else {
                c23000AvB = new C23000AvB(gattReader2, interfaceC09350Kg, 23);
            }
        }
        Object objA03 = c23000AvB.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c23000AvB.A00;
        if (i2 == 0) {
            C0AX.A01(objA03);
            C22479AmJ c22479AmJ = new C22479AmJ(gattReader2.A00.A02, 26);
            if (!bluetoothGatt.discoverServices()) {
                obj = CFm.A00;
                return AbstractC42006Jte.A01(obj);
            }
            c23000AvB.A00 = 1;
            objA03 = AbstractC12960b4.A03(c23000AvB, c22479AmJ);
            if (objA03 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA03);
        }
        Result result = (Result) objA03;
        if (result != null) {
            return result.A04(E2V.A00, E2W.A00);
        }
        obj = CFh.A00;
        return AbstractC42006Jte.A01(obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(BluetoothGatt bluetoothGatt, GattReader2 gattReader2, InterfaceC09350Kg interfaceC09350Kg, int i) {
        C23000AvB c23000AvB;
        Object obj;
        if (C23000AvB.A01(26, interfaceC09350Kg)) {
            c23000AvB = (C23000AvB) interfaceC09350Kg;
            int i2 = c23000AvB.A00;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c23000AvB.A00 = i2 - Integer.MIN_VALUE;
            } else {
                c23000AvB = new C23000AvB(gattReader2, interfaceC09350Kg, 26);
            }
        }
        Object objA03 = c23000AvB.A01;
        C0AY c0ay = C0AY.A02;
        int i3 = c23000AvB.A00;
        if (i3 == 0) {
            C0AX.A01(objA03);
            C28954DjU c28954DjU = new C28954DjU(gattReader2.A00.A02, i);
            if (!bluetoothGatt.requestMtu(i)) {
                obj = CFm.A00;
                return AbstractC42006Jte.A01(obj);
            }
            c23000AvB.A00 = 1;
            objA03 = AbstractC12960b4.A03(c23000AvB, c28954DjU);
            if (objA03 == c0ay) {
                return c0ay;
            }
        } else {
            if (i3 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA03);
        }
        Result result = (Result) objA03;
        if (result != null) {
            return result.A04(E2Y.A00, E2Z.A00);
        }
        obj = CFh.A00;
        return AbstractC42006Jte.A01(obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A02(BluetoothGatt bluetoothGatt, GattReader2 gattReader2, InterfaceC09350Kg interfaceC09350Kg, InterfaceC17500kW interfaceC17500kW) {
        C43307Kcp c43307Kcp;
        Object obj;
        if (C43307Kcp.A01(5, interfaceC09350Kg)) {
            c43307Kcp = (C43307Kcp) interfaceC09350Kg;
            int i = c43307Kcp.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43307Kcp.A00 = i - Integer.MIN_VALUE;
            } else {
                c43307Kcp = new C43307Kcp(gattReader2, interfaceC09350Kg, 5);
            }
        }
        Object objA03 = c43307Kcp.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c43307Kcp.A00;
        if (i2 == 0) {
            C0AX.A01(objA03);
            c43307Kcp.A01 = bluetoothGatt;
            c43307Kcp.A00 = 1;
            objA03 = AbstractC12960b4.A03(c43307Kcp, interfaceC17500kW);
            obj = bluetoothGatt;
            if (objA03 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            Object obj2 = c43307Kcp.A01;
            C0AX.A01(objA03);
            obj = obj2;
        }
        Result result = (Result) objA03;
        return result == null ? AbstractC42006Jte.A01(CFh.A00) : result.A04(new C22611AoV(obj, 9), new C22611AoV(obj, 10));
    }

    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0075: INVOKE (r7 I:android.bluetooth.BluetoothGatt) VIRTUAL call: android.bluetooth.BluetoothGatt.close():void A[MD:():void (c)], block:B:63:0x0075 */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A03(BluetoothDevice bluetoothDevice, Context context, InterfaceC09350Kg interfaceC09350Kg, long j, boolean z) {
        C43307Kcp c43307Kcp;
        BluetoothGatt bluetoothGattClose;
        if (C43307Kcp.A01(3, interfaceC09350Kg)) {
            c43307Kcp = (C43307Kcp) interfaceC09350Kg;
            int i = c43307Kcp.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43307Kcp.A00 = i - Integer.MIN_VALUE;
            } else {
                c43307Kcp = new C43307Kcp(this, interfaceC09350Kg, 3);
            }
        }
        Object objA02 = c43307Kcp.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c43307Kcp.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA02);
                C23011AvP c23011AvP = this.A00;
                C22479AmJ c22479AmJ = new C22479AmJ(c23011AvP.A02, 25);
                BluetoothGatt bluetoothGattConnectGatt = bluetoothDevice.connectGatt(context, z, c23011AvP, 2);
                if (bluetoothGattConnectGatt == null) {
                    return AbstractC42006Jte.A01(CFg.A00);
                }
                if (j > 0) {
                    C22471AmB c22471AmB = new C22471AmB(bluetoothGattConnectGatt, c22479AmJ, this, null, 36);
                    c43307Kcp.A01 = bluetoothGattConnectGatt;
                    c43307Kcp.A00 = 1;
                    objA02 = C5U2.A00(c43307Kcp, c22471AmB, j);
                } else {
                    c43307Kcp.A00 = 2;
                    objA02 = A02(bluetoothGattConnectGatt, this, c43307Kcp, c22479AmJ);
                }
                if (objA02 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 == 1) {
                    C0AX.A01(objA02);
                    return objA02;
                }
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA02);
            }
            return objA02;
        } catch (C77013hp unused) {
            bluetoothGattClose.close();
            return AbstractC42006Jte.A01(CFd.A00);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A04(BluetoothGatt bluetoothGatt, UUID uuid, UUID uuid2, InterfaceC09350Kg interfaceC09350Kg) {
        C43307Kcp c43307Kcp;
        Object obj;
        Object obj2;
        if (C43307Kcp.A01(4, interfaceC09350Kg)) {
            c43307Kcp = (C43307Kcp) interfaceC09350Kg;
            int i = c43307Kcp.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43307Kcp.A00 = i - Integer.MIN_VALUE;
            } else {
                c43307Kcp = new C43307Kcp(this, interfaceC09350Kg, 4);
            }
        }
        Object objA03 = c43307Kcp.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c43307Kcp.A00;
        if (i2 == 0) {
            C0AX.A01(objA03);
            C23011AvP c23011AvP = this.A00;
            c23011AvP.A01.Cs4();
            C22479AmJ c22479AmJ = new C22479AmJ(c23011AvP.A02, 27);
            BluetoothGattService service = bluetoothGatt.getService(uuid);
            if (service == null) {
                obj = CFl.A00;
            } else {
                BluetoothGattCharacteristic characteristic = service.getCharacteristic(uuid2);
                if (characteristic == null) {
                    obj = CFb.A00;
                } else if (bluetoothGatt.readCharacteristic(characteristic)) {
                    c43307Kcp.A01 = uuid2;
                    c43307Kcp.A00 = 1;
                    objA03 = AbstractC12960b4.A03(c43307Kcp, c22479AmJ);
                    obj2 = uuid2;
                    if (objA03 == c0ay) {
                        return c0ay;
                    }
                } else {
                    obj = CFm.A00;
                }
            }
            return AbstractC42006Jte.A01(obj);
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        Object obj3 = c43307Kcp.A01;
        C0AX.A01(objA03);
        obj2 = obj3;
        Result result = (Result) objA03;
        if (result != null) {
            return result.A04(new C22611AoV(obj2, 8), E2X.A00);
        }
        obj = CFh.A00;
        return AbstractC42006Jte.A01(obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A05(BluetoothGatt bluetoothGatt, UUID uuid, UUID uuid2, InterfaceC09350Kg interfaceC09350Kg, long j) {
        C23000AvB c23000AvB;
        if (C23000AvB.A01(24, interfaceC09350Kg)) {
            c23000AvB = (C23000AvB) interfaceC09350Kg;
            int i = c23000AvB.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c23000AvB.A00 = i - Integer.MIN_VALUE;
            } else {
                c23000AvB = new C23000AvB(this, interfaceC09350Kg, 24);
            }
        }
        Object obj = c23000AvB.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c23000AvB.A00;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                return obj;
            }
            C0AX.A01(obj);
            C29049DmB c29049DmB = new C29049DmB(uuid2, this, bluetoothGatt, uuid, null, 31);
            c23000AvB.A00 = 1;
            Object objA00 = C5U2.A00(c23000AvB, c29049DmB, j);
            return objA00 == c0ay ? c0ay : objA00;
        } catch (C77013hp unused) {
            return AbstractC42006Jte.A01(CFj.A00);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A06(BluetoothGatt bluetoothGatt, InterfaceC09350Kg interfaceC09350Kg, int i, long j) {
        C23000AvB c23000AvB;
        if (C23000AvB.A01(25, interfaceC09350Kg)) {
            c23000AvB = (C23000AvB) interfaceC09350Kg;
            int i2 = c23000AvB.A00;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c23000AvB.A00 = i2 - Integer.MIN_VALUE;
            } else {
                c23000AvB = new C23000AvB(this, interfaceC09350Kg, 25);
            }
        }
        Object obj = c23000AvB.A01;
        C0AY c0ay = C0AY.A02;
        int i3 = c23000AvB.A00;
        try {
            if (i3 != 0) {
                if (i3 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                return obj;
            }
            C0AX.A01(obj);
            C43332KdZ c43332KdZ = new C43332KdZ(this, bluetoothGatt, null, i, 3);
            c23000AvB.A00 = 1;
            Object objA00 = C5U2.A00(c23000AvB, c43332KdZ, j);
            return objA00 == c0ay ? c0ay : objA00;
        } catch (C77013hp unused) {
            return AbstractC42006Jte.A01(CFf.A00);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A07(BluetoothGatt bluetoothGatt, InterfaceC09350Kg interfaceC09350Kg, long j) {
        C23000AvB c23000AvB;
        if (C23000AvB.A01(22, interfaceC09350Kg)) {
            c23000AvB = (C23000AvB) interfaceC09350Kg;
            int i = c23000AvB.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c23000AvB.A00 = i - Integer.MIN_VALUE;
            } else {
                c23000AvB = new C23000AvB(this, interfaceC09350Kg, 22);
            }
        }
        Object obj = c23000AvB.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c23000AvB.A00;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                return obj;
            }
            C0AX.A01(obj);
            C22416AlG c22416AlG = new C22416AlG(bluetoothGatt, this, null, 35);
            c23000AvB.A00 = 1;
            Object objA00 = C5U2.A00(c23000AvB, c22416AlG, j);
            return objA00 == c0ay ? c0ay : objA00;
        } catch (C77013hp unused) {
            return AbstractC42006Jte.A01(CFk.A00);
        }
    }
}
