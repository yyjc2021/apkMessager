package com.meta.wearable.acdc.sdk.socketfactory.ble;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.content.Context;
import com.facebook.wearable.connectivity.bluetooth.gattreader2.GattReader2;
import com.meta.common.monad.railway.Result;
import java.util.UUID;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC22352AkD;
import p000X.AbstractC36438HSt;
import p000X.AbstractC42006Jte;
import p000X.AbstractC42362K4q;
import p000X.AnonymousClass001;
import p000X.C07370Ao;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Am;
import p000X.C0RG;
import p000X.C22684Apk;
import p000X.C23011AvP;
import p000X.C24750yX;
import p000X.C29005Dkv;
import p000X.C29008Dky;
import p000X.C29049DmB;
import p000X.C39705ItX;
import p000X.C43303Kcl;
import p000X.C43328KdV;
import p000X.C43336Kdd;
import p000X.C4D0;
import p000X.InterfaceC09350Kg;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class GattHandler {
    public BluetoothAdapter A00;
    public Context A01;
    public String A02;
    public C4D0 A03;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(BluetoothGatt bluetoothGatt, GattHandler gattHandler, InterfaceC09350Kg interfaceC09350Kg, Function1 function1) {
        C43303Kcl c43303Kcl;
        if (C43303Kcl.A00(2, interfaceC09350Kg)) {
            c43303Kcl = (C43303Kcl) interfaceC09350Kg;
            int i = c43303Kcl.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43303Kcl.A00 = i - Integer.MIN_VALUE;
            } else {
                c43303Kcl = new C43303Kcl(gattHandler, interfaceC09350Kg, 2);
            }
        }
        Object obj = c43303Kcl.A02;
        Object obj2 = C0AY.A02;
        int i2 = c43303Kcl.A00;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                return obj;
            }
            C0AX.A01(obj);
            c43303Kcl.A01 = bluetoothGatt;
            c43303Kcl.A00 = 1;
            Object objInvoke = function1.invoke(c43303Kcl);
            return objInvoke == obj2 ? obj2 : objInvoke;
        } catch (Throwable th) {
            bluetoothGatt.close();
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0055 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0132 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x015f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x018c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(GattHandler gattHandler, UUID uuid, InterfaceC09350Kg interfaceC09350Kg) {
        C29008Dky c29008Dky;
        Object objA0x;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        GattHandler gattHandler2 = gattHandler;
        Object obj9 = uuid;
        if (C29008Dky.A02(33, interfaceC09350Kg)) {
            c29008Dky = (C29008Dky) interfaceC09350Kg;
            int i = c29008Dky.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29008Dky.A00 = i - Integer.MIN_VALUE;
            } else {
                c29008Dky = new C29008Dky(gattHandler2, interfaceC09350Kg, 33);
            }
        }
        Object objA03 = c29008Dky.A05;
        C0AY c0ay = C0AY.A02;
        switch (c29008Dky.A00) {
            case 0:
                C0AX.A01(objA03);
                C39705ItX c39705ItX = C39705ItX.A00;
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("LOW: [session=");
                sbA0k.append(obj9);
                c39705ItX.mo0d("GattHandler", AnonymousClass001.A0e("] Connecting to gatt", sbA0k));
                BluetoothAdapter bluetoothAdapter = gattHandler2.A00;
                if (bluetoothAdapter == null) {
                    AbstractC42362K4q.A04(c39705ItX, "] BluetoothAdapter is null, cannot connect to GATT", "GattHandler", AbstractC36438HSt.A0y(obj9, "LOW: [session="));
                    return AbstractC42006Jte.A00(C0RG.A00, "BluetoothAdapter is null, likely because Bluetooth is not available on this device", 1040);
                }
                objA0x = AbstractC22352AkD.A0x();
                C4D0 c4d0 = gattHandler2.A03;
                C24750yX.A0G(c4d0, 1);
                C23011AvP c23011AvP = new C23011AvP();
                c23011AvP.A00 = c4d0;
                C07370Ao c07370AoA00 = C0Am.A00(C0RG.A00, 5, 0);
                c23011AvP.A01 = c07370AoA00;
                c23011AvP.A02 = c07370AoA00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                GattReader2 gattReader2 = new GattReader2();
                gattReader2.A00 = c23011AvP;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                Context context = gattHandler2.A01;
                BluetoothDevice remoteDevice = bluetoothAdapter.getRemoteDevice(gattHandler2.A02);
                C24750yX.A0C(remoteDevice);
                c29008Dky.A01 = gattHandler2;
                C29008Dky.A00(obj9, objA0x, gattReader2, c29008Dky, 1);
                objA03 = gattReader2.A03(remoteDevice, context, c29008Dky, 2000L, true);
                obj6 = gattReader2;
                obj5 = gattHandler2;
                if (objA03 == c0ay) {
                    return c0ay;
                }
                C22684Apk c22684Apk = new C22684Apk(obj6, obj5, obj9, objA0x, (InterfaceC09350Kg) null, 45, 42);
                c29008Dky.A01 = obj5;
                c29008Dky.A02 = obj9;
                c29008Dky.A03 = objA0x;
                c29008Dky.A04 = obj6;
                c29008Dky.A00 = 2;
                objA03 = ((Result) objA03).A03(c29008Dky, c22684Apk);
                obj4 = obj6;
                obj3 = obj5;
                if (objA03 == c0ay) {
                    return c0ay;
                }
                C29049DmB c29049DmB = new C29049DmB(obj9, (InterfaceC09350Kg) null, obj3, obj4, 45);
                c29008Dky.A01 = obj3;
                c29008Dky.A02 = obj9;
                c29008Dky.A03 = objA0x;
                c29008Dky.A04 = obj4;
                c29008Dky.A00 = 3;
                objA03 = ((Result) objA03).A03(c29008Dky, c29049DmB);
                obj2 = obj4;
                obj = obj3;
                if (objA03 == c0ay) {
                    return c0ay;
                }
                C29049DmB c29049DmB2 = new C29049DmB(obj9, (InterfaceC09350Kg) null, obj, obj2, 46);
                c29008Dky.A01 = obj;
                c29008Dky.A02 = obj9;
                c29008Dky.A03 = objA0x;
                c29008Dky.A04 = null;
                c29008Dky.A00 = 4;
                objA03 = ((Result) objA03).A03(c29008Dky, c29049DmB2);
                obj8 = obj;
                if (objA03 == c0ay) {
                    return c0ay;
                }
                C43336Kdd c43336KddA00 = C43336Kdd.A00(obj8, obj9, null, 37);
                c29008Dky.A01 = obj8;
                c29008Dky.A02 = obj9;
                c29008Dky.A03 = objA0x;
                c29008Dky.A00 = 5;
                objA03 = ((Result) objA03).A03(c29008Dky, c43336KddA00);
                obj7 = obj8;
                if (objA03 == c0ay) {
                    return c0ay;
                }
                Result result = (Result) objA03;
                C43328KdV c43328KdV = new C43328KdV(19, null);
                C29049DmB c29049DmB3 = new C29049DmB(obj9, (InterfaceC09350Kg) null, obj7, objA0x, 47);
                c29008Dky.A01 = null;
                c29008Dky.A02 = null;
                c29008Dky.A03 = null;
                c29008Dky.A00 = 6;
                boolean z = result.A01;
                Object obj10 = result.A00;
                Object objInvoke = !z ? c43328KdV.invoke(obj10, c29008Dky) : c29049DmB3.invoke(obj10, c29008Dky);
                return objInvoke != c0ay ? c0ay : objInvoke;
            case 1:
                Object obj11 = c29008Dky.A04;
                objA0x = c29008Dky.A03;
                obj9 = c29008Dky.A02;
                Object obj12 = c29008Dky.A01;
                C0AX.A01(objA03);
                obj6 = obj11;
                obj5 = obj12;
                C22684Apk c22684Apk2 = new C22684Apk(obj6, obj5, obj9, objA0x, (InterfaceC09350Kg) null, 45, 42);
                c29008Dky.A01 = obj5;
                c29008Dky.A02 = obj9;
                c29008Dky.A03 = objA0x;
                c29008Dky.A04 = obj6;
                c29008Dky.A00 = 2;
                objA03 = ((Result) objA03).A03(c29008Dky, c22684Apk2);
                obj4 = obj6;
                obj3 = obj5;
                if (objA03 == c0ay) {
                }
                C29049DmB c29049DmB4 = new C29049DmB(obj9, (InterfaceC09350Kg) null, obj3, obj4, 45);
                c29008Dky.A01 = obj3;
                c29008Dky.A02 = obj9;
                c29008Dky.A03 = objA0x;
                c29008Dky.A04 = obj4;
                c29008Dky.A00 = 3;
                objA03 = ((Result) objA03).A03(c29008Dky, c29049DmB4);
                obj2 = obj4;
                obj = obj3;
                if (objA03 == c0ay) {
                }
                C29049DmB c29049DmB22 = new C29049DmB(obj9, (InterfaceC09350Kg) null, obj, obj2, 46);
                c29008Dky.A01 = obj;
                c29008Dky.A02 = obj9;
                c29008Dky.A03 = objA0x;
                c29008Dky.A04 = null;
                c29008Dky.A00 = 4;
                objA03 = ((Result) objA03).A03(c29008Dky, c29049DmB22);
                obj8 = obj;
                if (objA03 == c0ay) {
                }
                C43336Kdd c43336KddA002 = C43336Kdd.A00(obj8, obj9, null, 37);
                c29008Dky.A01 = obj8;
                c29008Dky.A02 = obj9;
                c29008Dky.A03 = objA0x;
                c29008Dky.A00 = 5;
                objA03 = ((Result) objA03).A03(c29008Dky, c43336KddA002);
                obj7 = obj8;
                if (objA03 == c0ay) {
                }
                Result result2 = (Result) objA03;
                C43328KdV c43328KdV2 = new C43328KdV(19, null);
                C29049DmB c29049DmB32 = new C29049DmB(obj9, (InterfaceC09350Kg) null, obj7, objA0x, 47);
                c29008Dky.A01 = null;
                c29008Dky.A02 = null;
                c29008Dky.A03 = null;
                c29008Dky.A00 = 6;
                boolean z2 = result2.A01;
                Object obj102 = result2.A00;
                if (!z2) {
                }
                if (objInvoke != c0ay) {
                }
                break;
            case 2:
                Object obj13 = c29008Dky.A04;
                objA0x = c29008Dky.A03;
                obj9 = c29008Dky.A02;
                Object obj14 = c29008Dky.A01;
                C0AX.A01(objA03);
                obj4 = obj13;
                obj3 = obj14;
                C29049DmB c29049DmB42 = new C29049DmB(obj9, (InterfaceC09350Kg) null, obj3, obj4, 45);
                c29008Dky.A01 = obj3;
                c29008Dky.A02 = obj9;
                c29008Dky.A03 = objA0x;
                c29008Dky.A04 = obj4;
                c29008Dky.A00 = 3;
                objA03 = ((Result) objA03).A03(c29008Dky, c29049DmB42);
                obj2 = obj4;
                obj = obj3;
                if (objA03 == c0ay) {
                }
                C29049DmB c29049DmB222 = new C29049DmB(obj9, (InterfaceC09350Kg) null, obj, obj2, 46);
                c29008Dky.A01 = obj;
                c29008Dky.A02 = obj9;
                c29008Dky.A03 = objA0x;
                c29008Dky.A04 = null;
                c29008Dky.A00 = 4;
                objA03 = ((Result) objA03).A03(c29008Dky, c29049DmB222);
                obj8 = obj;
                if (objA03 == c0ay) {
                }
                C43336Kdd c43336KddA0022 = C43336Kdd.A00(obj8, obj9, null, 37);
                c29008Dky.A01 = obj8;
                c29008Dky.A02 = obj9;
                c29008Dky.A03 = objA0x;
                c29008Dky.A00 = 5;
                objA03 = ((Result) objA03).A03(c29008Dky, c43336KddA0022);
                obj7 = obj8;
                if (objA03 == c0ay) {
                }
                Result result22 = (Result) objA03;
                C43328KdV c43328KdV22 = new C43328KdV(19, null);
                C29049DmB c29049DmB322 = new C29049DmB(obj9, (InterfaceC09350Kg) null, obj7, objA0x, 47);
                c29008Dky.A01 = null;
                c29008Dky.A02 = null;
                c29008Dky.A03 = null;
                c29008Dky.A00 = 6;
                boolean z22 = result22.A01;
                Object obj1022 = result22.A00;
                if (!z22) {
                }
                if (objInvoke != c0ay) {
                }
                break;
            case 3:
                Object obj15 = c29008Dky.A04;
                objA0x = c29008Dky.A03;
                obj9 = c29008Dky.A02;
                Object obj16 = c29008Dky.A01;
                C0AX.A01(objA03);
                obj2 = obj15;
                obj = obj16;
                C29049DmB c29049DmB2222 = new C29049DmB(obj9, (InterfaceC09350Kg) null, obj, obj2, 46);
                c29008Dky.A01 = obj;
                c29008Dky.A02 = obj9;
                c29008Dky.A03 = objA0x;
                c29008Dky.A04 = null;
                c29008Dky.A00 = 4;
                objA03 = ((Result) objA03).A03(c29008Dky, c29049DmB2222);
                obj8 = obj;
                if (objA03 == c0ay) {
                }
                C43336Kdd c43336KddA00222 = C43336Kdd.A00(obj8, obj9, null, 37);
                c29008Dky.A01 = obj8;
                c29008Dky.A02 = obj9;
                c29008Dky.A03 = objA0x;
                c29008Dky.A00 = 5;
                objA03 = ((Result) objA03).A03(c29008Dky, c43336KddA00222);
                obj7 = obj8;
                if (objA03 == c0ay) {
                }
                Result result222 = (Result) objA03;
                C43328KdV c43328KdV222 = new C43328KdV(19, null);
                C29049DmB c29049DmB3222 = new C29049DmB(obj9, (InterfaceC09350Kg) null, obj7, objA0x, 47);
                c29008Dky.A01 = null;
                c29008Dky.A02 = null;
                c29008Dky.A03 = null;
                c29008Dky.A00 = 6;
                boolean z222 = result222.A01;
                Object obj10222 = result222.A00;
                if (!z222) {
                }
                if (objInvoke != c0ay) {
                }
                break;
            case 4:
                objA0x = c29008Dky.A03;
                obj9 = c29008Dky.A02;
                Object obj17 = c29008Dky.A01;
                C0AX.A01(objA03);
                obj8 = obj17;
                C43336Kdd c43336KddA002222 = C43336Kdd.A00(obj8, obj9, null, 37);
                c29008Dky.A01 = obj8;
                c29008Dky.A02 = obj9;
                c29008Dky.A03 = objA0x;
                c29008Dky.A00 = 5;
                objA03 = ((Result) objA03).A03(c29008Dky, c43336KddA002222);
                obj7 = obj8;
                if (objA03 == c0ay) {
                }
                Result result2222 = (Result) objA03;
                C43328KdV c43328KdV2222 = new C43328KdV(19, null);
                C29049DmB c29049DmB32222 = new C29049DmB(obj9, (InterfaceC09350Kg) null, obj7, objA0x, 47);
                c29008Dky.A01 = null;
                c29008Dky.A02 = null;
                c29008Dky.A03 = null;
                c29008Dky.A00 = 6;
                boolean z2222 = result2222.A01;
                Object obj102222 = result2222.A00;
                if (!z2222) {
                }
                if (objInvoke != c0ay) {
                }
                break;
            case 5:
                objA0x = c29008Dky.A03;
                obj9 = c29008Dky.A02;
                Object obj18 = c29008Dky.A01;
                C0AX.A01(objA03);
                obj7 = obj18;
                Result result22222 = (Result) objA03;
                C43328KdV c43328KdV22222 = new C43328KdV(19, null);
                C29049DmB c29049DmB322222 = new C29049DmB(obj9, (InterfaceC09350Kg) null, obj7, objA0x, 47);
                c29008Dky.A01 = null;
                c29008Dky.A02 = null;
                c29008Dky.A03 = null;
                c29008Dky.A00 = 6;
                boolean z22222 = result22222.A01;
                Object obj1022222 = result22222.A00;
                if (!z22222) {
                }
                if (objInvoke != c0ay) {
                }
                break;
            case 6:
                C0AX.A01(objA03);
                return objA03;
            default:
                throw AnonymousClass001.A0N();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x004c, code lost:
    
        if (p000X.AbstractC43451vZ.A01(r8, 1000) == r6) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0038 A[PHI: r2 r3 r7 r10
      0x0038: PHI (r2v3 com.meta.wearable.acdc.sdk.socketfactory.ble.GattHandler) = 
      (r2v1 com.meta.wearable.acdc.sdk.socketfactory.ble.GattHandler)
      (r2v4 com.meta.wearable.acdc.sdk.socketfactory.ble.GattHandler)
     binds: [B:28:0x0087, B:14:0x0036] A[DONT_GENERATE, DONT_INLINE]
      0x0038: PHI (r3v3 int) = (r3v1 int), (r3v5 int) binds: [B:28:0x0087, B:14:0x0036] A[DONT_GENERATE, DONT_INLINE]
      0x0038: PHI (r7v6 com.meta.common.monad.railway.Result) = (r7v3 com.meta.common.monad.railway.Result), (r7v8 com.meta.common.monad.railway.Result) binds: [B:28:0x0087, B:14:0x0036] A[DONT_GENERATE, DONT_INLINE]
      0x0038: PHI (r10v3 java.util.UUID) = (r10v1 java.util.UUID), (r10v4 java.util.UUID) binds: [B:28:0x0087, B:14:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0068 -> B:13:0x0034). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A02(UUID uuid, InterfaceC09350Kg interfaceC09350Kg) {
        C29005Dkv c29005Dkv;
        GattHandler gattHandler;
        Result result;
        int i;
        if (C29005Dkv.A01(10, interfaceC09350Kg)) {
            c29005Dkv = (C29005Dkv) interfaceC09350Kg;
            int i2 = c29005Dkv.A01;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c29005Dkv.A01 = i2 - Integer.MIN_VALUE;
            } else {
                c29005Dkv = new C29005Dkv(this, interfaceC09350Kg, 10);
            }
        }
        Object objA01 = c29005Dkv.A04;
        C0AY c0ay = C0AY.A02;
        int i3 = c29005Dkv.A01;
        if (i3 == 0) {
            C0AX.A01(objA01);
            c29005Dkv.A02 = this;
            c29005Dkv.A03 = uuid;
            c29005Dkv.A01 = 1;
            objA01 = A01(this, uuid, c29005Dkv);
            if (objA01 != c0ay) {
                gattHandler = this;
            }
            return c0ay;
        }
        if (i3 != 1) {
            if (i3 == 2) {
                i = c29005Dkv.A00;
                uuid = (UUID) c29005Dkv.A03;
                gattHandler = (GattHandler) c29005Dkv.A02;
                C0AX.A01(objA01);
                c29005Dkv.A02 = gattHandler;
                c29005Dkv.A03 = uuid;
                c29005Dkv.A00 = i;
                c29005Dkv.A01 = 3;
                objA01 = A01(gattHandler, uuid, c29005Dkv);
                if (objA01 == c0ay) {
                    return c0ay;
                }
                result = (Result) objA01;
                if (i < 3) {
                }
                return result;
            }
            if (i3 != 3) {
                throw AnonymousClass001.A0N();
            }
            i = c29005Dkv.A00;
            uuid = (UUID) c29005Dkv.A03;
            gattHandler = (GattHandler) c29005Dkv.A02;
            C0AX.A01(objA01);
            result = (Result) objA01;
            if (i < 3) {
                if (!result.A01) {
                    i++;
                    c29005Dkv.A02 = gattHandler;
                    c29005Dkv.A03 = uuid;
                    c29005Dkv.A00 = i;
                    c29005Dkv.A01 = 2;
                }
            }
            return result;
        }
        uuid = (UUID) c29005Dkv.A03;
        gattHandler = (GattHandler) c29005Dkv.A02;
        C0AX.A01(objA01);
        result = (Result) objA01;
        i = 0;
        if (!result.A01) {
        }
        return result;
    }
}
