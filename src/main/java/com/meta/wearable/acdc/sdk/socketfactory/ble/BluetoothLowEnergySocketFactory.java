package com.meta.wearable.acdc.sdk.socketfactory.ble;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.content.Context;
import com.meta.common.monad.railway.Result;
import com.meta.wearable.acdc.sdk.socket.bluetooth.BluetoothSocketWrapper;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165637oT;
import p000X.AbstractC18280lx;
import p000X.AbstractC36438HSt;
import p000X.AbstractC36439HSu;
import p000X.AbstractC42006Jte;
import p000X.AbstractC42362K4q;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0RG;
import p000X.C18P;
import p000X.C28997Dkn;
import p000X.C39705ItX;
import p000X.C43303Kcl;
import p000X.C43336Kdd;
import p000X.C43768Kkq;
import p000X.C43770Kks;
import p000X.C43994Kop;
import p000X.C4D0;
import p000X.EnumC39827IvY;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC44400Kw3;
import p000X.J70;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class BluetoothLowEnergySocketFactory implements InterfaceC44400Kw3 {
    public Context A00;
    public J70 A01;
    public String A02;
    public String A03;
    public C4D0 A04;

    public static final /* synthetic */ Result A00(BluetoothDevice bluetoothDevice, BluetoothGatt bluetoothGatt, BluetoothLowEnergySocketFactory bluetoothLowEnergySocketFactory, UUID uuid, int i) {
        C4D0 c4d0 = bluetoothLowEnergySocketFactory.A04;
        C43770Kks c43770Kks = new C43770Kks(bluetoothDevice, bluetoothLowEnergySocketFactory, i);
        EnumC39827IvY enumC39827IvY = EnumC39827IvY.A05;
        C18P.A1J(c4d0, uuid);
        BluetoothSocketWrapper bluetoothSocketWrapper = new BluetoothSocketWrapper();
        bluetoothSocketWrapper.A06 = c4d0;
        bluetoothSocketWrapper.A05 = c43770Kks;
        bluetoothSocketWrapper.A03 = uuid;
        bluetoothSocketWrapper.A02 = enumC39827IvY;
        bluetoothSocketWrapper.A00 = bluetoothGatt;
        bluetoothSocketWrapper.A04 = new AtomicBoolean();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC42006Jte.A02(bluetoothSocketWrapper);
    }

    public static final /* synthetic */ Result A01(BluetoothDevice bluetoothDevice, BluetoothLowEnergySocketFactory bluetoothLowEnergySocketFactory, UUID uuid) {
        C39705ItX c39705ItX = C39705ItX.A00;
        String str = bluetoothLowEnergySocketFactory.A03;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("LOW: [session=");
        sbA0k.append(uuid);
        AbstractC42362K4q.A06(c39705ItX, "] Verifying bonded state...", str, sbA0k);
        if (bluetoothDevice.getBondState() == 12) {
            return AbstractC42006Jte.A02(bluetoothDevice);
        }
        AbstractC42362K4q.A04(c39705ItX, "] Device is not bonded, failed to connect to BLE", str, AbstractC36438HSt.A0y(uuid, "LOW: [session="));
        return AbstractC42006Jte.A00(C0RG.A00, "Device is not bonded over BLE to the current phone", 1027);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object A02(BluetoothDevice bluetoothDevice, BluetoothLowEnergySocketFactory bluetoothLowEnergySocketFactory, UUID uuid, InterfaceC09350Kg interfaceC09350Kg) {
        C43303Kcl c43303Kcl;
        Object obj;
        if (C43303Kcl.A00(1, interfaceC09350Kg)) {
            c43303Kcl = (C43303Kcl) interfaceC09350Kg;
            int i = c43303Kcl.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43303Kcl.A00 = i - Integer.MIN_VALUE;
            } else {
                c43303Kcl = new C43303Kcl(bluetoothLowEnergySocketFactory, interfaceC09350Kg, 1);
            }
        }
        Object objA02 = c43303Kcl.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c43303Kcl.A00;
        if (i2 == 0) {
            C0AX.A01(objA02);
            C39705ItX c39705ItX = C39705ItX.A00;
            String str = bluetoothLowEnergySocketFactory.A03;
            StringBuilder sbA0x = AbstractC36438HSt.A0x();
            sbA0x.append(uuid);
            AbstractC42362K4q.A06(c39705ItX, "] Reading PSM from GATT...", str, sbA0x);
            BluetoothAdapter bluetoothAdapterA00 = bluetoothLowEnergySocketFactory.A01.A00();
            Context context = bluetoothLowEnergySocketFactory.A00;
            C4D0 c4d0 = bluetoothLowEnergySocketFactory.A04;
            String str2 = bluetoothLowEnergySocketFactory.A02;
            AbstractC165637oT.A11(1, context, c4d0, str2);
            GattHandler gattHandler = new GattHandler();
            gattHandler.A01 = context;
            gattHandler.A03 = c4d0;
            gattHandler.A00 = bluetoothAdapterA00;
            gattHandler.A02 = str2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c43303Kcl.A01 = bluetoothDevice;
            c43303Kcl.A00 = 1;
            objA02 = gattHandler.A02(uuid, c43303Kcl);
            obj = bluetoothDevice;
            if (objA02 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            Object obj2 = c43303Kcl.A01;
            C0AX.A01(objA02);
            obj = obj2;
        }
        return ((Result) objA02).A02(new C43768Kkq(obj, 49));
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00b0  */
    @Override // p000X.InterfaceC44400Kw3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object ACg(UUID uuid, InterfaceC09350Kg interfaceC09350Kg) {
        C28997Dkn c28997Dkn;
        Result resultA00;
        Object obj;
        Object obj2 = uuid;
        if (C28997Dkn.A00(42, interfaceC09350Kg)) {
            c28997Dkn = (C28997Dkn) interfaceC09350Kg;
            int i = c28997Dkn.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28997Dkn.A00 = i - Integer.MIN_VALUE;
            } else {
                c28997Dkn = new C28997Dkn(this, interfaceC09350Kg, 42);
            }
        }
        Object objA03 = c28997Dkn.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c28997Dkn.A00;
        if (i2 == 0) {
            C0AX.A01(objA03);
            String str = this.A02;
            try {
                BluetoothAdapter bluetoothAdapterA00 = this.A01.A00();
                if (bluetoothAdapterA00 == null) {
                    AbstractC42362K4q.A04(C39705ItX.A00, "] BluetoothAdapter is null, cannot get remote device", this.A03, AbstractC36438HSt.A0y(uuid, "LOW: [session="));
                    resultA00 = AbstractC42006Jte.A00(C0RG.A00, "BluetoothAdapter is null, likely because Bluetooth is not available on this device", 1040);
                } else {
                    resultA00 = AbstractC42006Jte.A02(bluetoothAdapterA00.getRemoteDevice(str));
                }
            } catch (IllegalArgumentException e) {
                AbstractC42362K4q.A07(C39705ItX.A00, "] Failed to get remote bluetooth device using BLE address", this.A03, AbstractC36438HSt.A0y(uuid, "LOW: [session="), e);
                resultA00 = AbstractC42006Jte.A00(C0RG.A01, AbstractC18280lx.A0m(AbstractC10760Rg.A0k("\n                  Getting the remote device using the BLE address failed due to an IllegalArgumentException: ", e.getMessage(), "\n                  ")), 1047);
            }
            Result resultA02 = resultA00.A02(new C43994Kop(48, uuid, this));
            C43336Kdd c43336Kdd = new C43336Kdd(this, obj2, (InterfaceC09350Kg) null, 35, 42);
            AbstractC36439HSu.A1V(this, uuid, c28997Dkn, 1);
            objA03 = resultA02.A03(c28997Dkn, c43336Kdd);
            if (objA03 == c0ay) {
                return c0ay;
            }
            obj = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            obj2 = c28997Dkn.A02;
            obj = c28997Dkn.A01;
            C0AX.A01(objA03);
        }
        return ((Result) objA03).A02(new C43994Kop(49, obj2, obj));
    }
}
