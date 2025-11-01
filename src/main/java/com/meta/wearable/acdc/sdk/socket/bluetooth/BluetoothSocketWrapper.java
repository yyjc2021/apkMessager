package com.meta.wearable.acdc.sdk.socket.bluetooth;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothSocket;
import com.meta.common.monad.railway.Result;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import java.io.OutputStream;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC18280lx;
import p000X.AbstractC36438HSt;
import p000X.AbstractC42006Jte;
import p000X.AbstractC52734PsS;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0RG;
import p000X.C18P;
import p000X.C28996Dkm;
import p000X.C39705ItX;
import p000X.C43336Kdd;
import p000X.C4D0;
import p000X.EnumC39827IvY;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC44567Kyn;
import p000X.Q91;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class BluetoothSocketWrapper implements InterfaceC44567Kyn {
    public BluetoothGatt A00;
    public BluetoothSocket A01;
    public EnumC39827IvY A02;
    public UUID A03;
    public AtomicBoolean A04;
    public Function1 A05;
    public C4D0 A06;

    @NeverInline
    public BluetoothSocketWrapper(EnumC39827IvY enumC39827IvY, UUID uuid, Function1 function1, C4D0 c4d0) {
        C18P.A1J(c4d0, uuid);
        this.A06 = c4d0;
        this.A05 = function1;
        this.A03 = uuid;
        this.A02 = enumC39827IvY;
        this.A00 = null;
        this.A04 = new AtomicBoolean();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC44567Kyn
    public AbstractC52734PsS ACe() {
        BluetoothSocket bluetoothSocket = this.A01;
        if (bluetoothSocket != null) {
            return Q91.A00(bluetoothSocket);
        }
        throw AnonymousClass001.A0P("bluetooth socket not available!");
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x006a, code lost:
    
        if (p000X.AbstractC43451vZ.A01(r5, r0) == r7) goto L69;
     */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:98:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:75:0x0099 -> B:63:0x002e). Please report as a decompilation issue!!! */
    @Override // p000X.InterfaceC44567Kyn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object AHi(InterfaceC09350Kg interfaceC09350Kg) {
        C28996Dkm c28996Dkm;
        BluetoothSocketWrapper bluetoothSocketWrapper;
        Result result;
        int i;
        if (C28996Dkm.A00(3, interfaceC09350Kg)) {
            c28996Dkm = (C28996Dkm) interfaceC09350Kg;
            int i2 = c28996Dkm.A01;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c28996Dkm.A01 = i2 - Integer.MIN_VALUE;
            } else {
                c28996Dkm = new C28996Dkm(this, interfaceC09350Kg, 3);
            }
        }
        Object objA03 = c28996Dkm.A03;
        C0AY c0ay = C0AY.A02;
        int i3 = c28996Dkm.A01;
        if (i3 == 0) {
            C0AX.A01(objA03);
            if (this.A04.get()) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("\n                The ");
                sbA0k.append(this.A02);
                return AbstractC42006Jte.A00(C0RG.A01, AbstractC18280lx.A0m(AnonymousClass001.A0e(" socket failed because it has been closed before a connection\n                attempt. From this point, bluetoothSocket.connect() will not work. This error\n                likely indicates that a bluetooth socket is being held for longer than its\n                intended lifecycle.\n                ", sbA0k)), 1037);
            }
            c28996Dkm.A02 = this;
            c28996Dkm.A01 = 1;
            BluetoothSocket bluetoothSocket = this.A01;
            if (bluetoothSocket != null) {
                try {
                    bluetoothSocket.close();
                } catch (Throwable unused) {
                }
            }
            objA03 = ((Result) this.A05.invoke(this.A03)).A03(c28996Dkm, new C43336Kdd(this, null, 34));
            if (objA03 != c0ay) {
                bluetoothSocketWrapper = this;
            }
            return c0ay;
        }
        if (i3 == 1) {
            bluetoothSocketWrapper = (BluetoothSocketWrapper) c28996Dkm.A02;
            C0AX.A01(objA03);
        } else if (i3 == 2) {
            i = c28996Dkm.A00;
            bluetoothSocketWrapper = (BluetoothSocketWrapper) c28996Dkm.A02;
            C0AX.A01(objA03);
            c28996Dkm.A02 = bluetoothSocketWrapper;
            c28996Dkm.A00 = i;
            c28996Dkm.A01 = 3;
            BluetoothSocket bluetoothSocket2 = bluetoothSocketWrapper.A01;
            if (bluetoothSocket2 != null) {
                bluetoothSocket2.close();
            }
            objA03 = ((Result) bluetoothSocketWrapper.A05.invoke(bluetoothSocketWrapper.A03)).A03(c28996Dkm, new C43336Kdd(bluetoothSocketWrapper, null, 34));
            if (objA03 == c0ay) {
                return c0ay;
            }
            result = (Result) objA03;
            if (i >= 2) {
            }
            if (result.A01) {
            }
        } else {
            if (i3 != 3) {
                throw AnonymousClass001.A0N();
            }
            i = c28996Dkm.A00;
            bluetoothSocketWrapper = (BluetoothSocketWrapper) c28996Dkm.A02;
            C0AX.A01(objA03);
            result = (Result) objA03;
            if (i >= 2) {
                return result;
            }
            if (result.A01) {
                return result;
            }
            i++;
            long j = i * 4000;
            C39705ItX c39705ItX = C39705ItX.A00;
            StringBuilder sbA0w = AbstractC36438HSt.A0w();
            sbA0w.append(bluetoothSocketWrapper.A03);
            sbA0w.append("] Connection attempt failed. Retrying, attempt=");
            sbA0w.append(i);
            sbA0w.append(", delay=");
            sbA0w.append(j);
            c39705ItX.mo3i("BluetoothSocketWrapper", sbA0w.toString());
            c28996Dkm.A02 = bluetoothSocketWrapper;
            c28996Dkm.A00 = i;
            c28996Dkm.A01 = 2;
        }
        result = (Result) objA03;
        i = 0;
        if (result.A01) {
        }
    }

    @Override // p000X.InterfaceC44567Kyn
    public void close() {
        this.A04.set(true);
        BluetoothSocket bluetoothSocket = this.A01;
        if (bluetoothSocket != null) {
            try {
                bluetoothSocket.close();
            } catch (Throwable unused) {
            }
        }
        BluetoothGatt bluetoothGatt = this.A00;
        if (bluetoothGatt != null) {
            bluetoothGatt.close();
        }
    }

    @Override // p000X.InterfaceC44567Kyn
    public void write(byte[] bArr) throws IOException {
        OutputStream outputStream;
        BluetoothSocket bluetoothSocket = this.A01;
        if (bluetoothSocket == null || (outputStream = bluetoothSocket.getOutputStream()) == null) {
            return;
        }
        outputStream.write(bArr);
    }
}
