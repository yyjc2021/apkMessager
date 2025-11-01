package p000X;

import android.bluetooth.BluetoothGatt;
import com.facebook.wearable.common.comms.rtc.hera.video.mixer.RawVideoMixer;
import com.facebook.wearable.common.comms.rtc.hera.video.util.RawVideoFrameDistributor;
import com.facebook.wearable.connectivity.bluetooth.gattreader2.GattReader2;
import com.meta.common.monad.railway.Result;
import com.meta.compose.material3.bottomsheet.AnchoredDraggableKt;
import com.meta.compose.material3.bottomsheet.AnchoredDraggableState;
import java.util.UUID;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Kct */
/* loaded from: classes8.dex */
public final class C43309Kct extends C0NU implements Function1 {

    /* renamed from: $t */
    public final int f2500$t;
    public int A00;
    public Object A01;
    public Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43309Kct(RawVideoMixer rawVideoMixer, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(1, interfaceC09350Kg);
        this.f2500$t = i;
        this.A03 = rawVideoMixer;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(InterfaceC09350Kg interfaceC09350Kg) {
        RawVideoMixer rawVideoMixer;
        int i;
        Object obj;
        Object obj2;
        Object obj3;
        int i2;
        switch (this.f2500$t) {
            case 0:
                rawVideoMixer = (RawVideoMixer) this.A03;
                i = 0;
                break;
            case 1:
                rawVideoMixer = (RawVideoMixer) this.A03;
                i = 1;
                break;
            case 2:
                rawVideoMixer = (RawVideoMixer) this.A03;
                i = 2;
                break;
            case 3:
                obj = this.A03;
                obj2 = this.A02;
                obj3 = this.A01;
                i2 = 3;
                return new C43309Kct(obj2, obj3, obj, interfaceC09350Kg, i2);
            case 4:
                obj2 = this.A02;
                obj3 = this.A01;
                obj = this.A03;
                i2 = 4;
                return new C43309Kct(obj2, obj3, obj, interfaceC09350Kg, i2);
            case 5:
                obj2 = this.A02;
                obj3 = this.A01;
                obj = this.A03;
                i2 = 5;
                return new C43309Kct(obj2, obj3, obj, interfaceC09350Kg, i2);
            default:
                obj2 = this.A02;
                obj3 = this.A01;
                obj = this.A03;
                i2 = 6;
                return new C43309Kct(obj2, obj3, obj, interfaceC09350Kg, i2);
        }
        return new C43309Kct(rawVideoMixer, interfaceC09350Kg, i);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((C43309Kct) create((InterfaceC09350Kg) obj)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0038 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:257:? A[RETURN, SYNTHETIC] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        RawVideoMixer rawVideoMixer;
        C48M c48m;
        RawVideoMixer rawVideoMixer2;
        C48M c48m2;
        RawVideoMixer rawVideoMixer3;
        C48M c48m3;
        C0AY c0ay;
        Result result;
        Function2 c36564HYr;
        C36564HYr c36564HYr2;
        switch (this.f2500$t) {
            case 0:
                C0AY c0ay2 = C0AY.A02;
                int i = this.A00;
                try {
                    if (i == 0) {
                        C0AX.A01(obj);
                        rawVideoMixer = (RawVideoMixer) this.A03;
                        c48m = rawVideoMixer.A03;
                        this.A01 = c48m;
                        this.A02 = rawVideoMixer;
                        this.A00 = 1;
                        if (c48m.Bej(this) == c0ay2) {
                            return c0ay2;
                        }
                    } else {
                        if (i != 1) {
                            c48m = (C48M) this.A01;
                            try {
                                C0AX.A01(obj);
                                C51860P6t c51860P6t = (C51860P6t) obj;
                                c48m.DGa(null);
                                return c51860P6t;
                            } catch (Throwable th) {
                                th = th;
                                c48m.DGa(null);
                                throw th;
                            }
                        }
                        rawVideoMixer = (RawVideoMixer) this.A02;
                        c48m = (C48M) this.A01;
                        C0AX.A01(obj);
                    }
                    HandlerThreadC51365Orl handlerThreadC51365Orl = rawVideoMixer.A05;
                    if (handlerThreadC51365Orl == null) {
                        throw AnonymousClass001.A0P("Thread is not initialized!");
                    }
                    Rfy rfy = Rfy.A00;
                    this.A01 = c48m;
                    this.A02 = null;
                    this.A00 = 2;
                    obj = handlerThreadC51365Orl.A02(this, rfy);
                    if (obj == c0ay2) {
                        return c0ay2;
                    }
                    C51860P6t c51860P6t2 = (C51860P6t) obj;
                    c48m.DGa(null);
                    return c51860P6t2;
                } catch (Throwable th2) {
                    th = th2;
                    c48m.DGa(null);
                    throw th;
                }
            case 1:
                C0AY c0ay3 = C0AY.A02;
                int i2 = this.A00;
                try {
                    if (i2 == 0) {
                        C0AX.A01(obj);
                        rawVideoMixer3 = (RawVideoMixer) this.A03;
                        c48m3 = rawVideoMixer3.A03;
                        this.A01 = c48m3;
                        this.A02 = rawVideoMixer3;
                        this.A00 = 1;
                        if (c48m3.Bej(this) == c0ay3) {
                            return c0ay3;
                        }
                    } else {
                        if (i2 != 1) {
                            c48m3 = (C48M) this.A01;
                            try {
                                C0AX.A01(obj);
                                C51861P6u c51861P6u = (C51861P6u) obj;
                                c48m3.DGa(null);
                                return c51861P6u;
                            } catch (Throwable th3) {
                                th = th3;
                                c48m3.DGa(null);
                                throw th;
                            }
                        }
                        rawVideoMixer3 = (RawVideoMixer) this.A02;
                        c48m3 = (C48M) this.A01;
                        C0AX.A01(obj);
                    }
                    HandlerThreadC51365Orl handlerThreadC51365Orl2 = rawVideoMixer3.A05;
                    if (handlerThreadC51365Orl2 == null) {
                        throw AnonymousClass001.A0P("Thread is not initialized!");
                    }
                    Rfz rfz = Rfz.A00;
                    this.A01 = c48m3;
                    this.A02 = null;
                    this.A00 = 2;
                    obj = handlerThreadC51365Orl2.A02(this, rfz);
                    if (obj == c0ay3) {
                        return c0ay3;
                    }
                    C51861P6u c51861P6u2 = (C51861P6u) obj;
                    c48m3.DGa(null);
                    return c51861P6u2;
                } catch (Throwable th4) {
                    th = th4;
                    c48m3.DGa(null);
                    throw th;
                }
            case 2:
                C0AY c0ay4 = C0AY.A02;
                int i3 = this.A00;
                try {
                    if (i3 == 0) {
                        C0AX.A01(obj);
                        rawVideoMixer2 = (RawVideoMixer) this.A03;
                        c48m2 = rawVideoMixer2.A03;
                        this.A01 = c48m2;
                        this.A02 = rawVideoMixer2;
                        this.A00 = 1;
                        if (c48m2.Bej(this) == c0ay4) {
                            return c0ay4;
                        }
                    } else {
                        if (i3 != 1) {
                            c48m2 = (C48M) this.A01;
                            try {
                                C0AX.A01(obj);
                                C0Es c0Es = C0Es.A00;
                                c48m2.DGa(null);
                                return c0Es;
                            } catch (Throwable th5) {
                                th = th5;
                                c48m2.DGa(null);
                                throw th;
                            }
                        }
                        rawVideoMixer2 = (RawVideoMixer) this.A02;
                        c48m2 = (C48M) this.A01;
                        C0AX.A01(obj);
                    }
                    HandlerThreadC51365Orl handlerThreadC51365Orl3 = rawVideoMixer2.A05;
                    if (handlerThreadC51365Orl3 != null) {
                        handlerThreadC51365Orl3.A01().post(new ROT(handlerThreadC51365Orl3));
                        handlerThreadC51365Orl3.quitSafely();
                        handlerThreadC51365Orl3.join();
                        rawVideoMixer2.A05 = null;
                    }
                    RawVideoFrameDistributor rawVideoFrameDistributor = rawVideoMixer2.A02;
                    this.A01 = c48m2;
                    this.A02 = null;
                    this.A00 = 2;
                    if (rawVideoFrameDistributor.stop(this) == c0ay4) {
                        return c0ay4;
                    }
                    C0Es c0Es2 = C0Es.A00;
                    c48m2.DGa(null);
                    return c0Es2;
                } catch (Throwable th6) {
                    th = th6;
                    c48m2.DGa(null);
                    throw th;
                }
            case 3:
                C0AY c0ay5 = C0AY.A02;
                int i4 = this.A00;
                if (i4 == 0) {
                    C0AX.A01(obj);
                    AnchoredDraggableState anchoredDraggableState = (AnchoredDraggableState) this.A03;
                    anchoredDraggableState.A05.D60(this.A02);
                    C50368OOe c50368OOe = new C50368OOe(anchoredDraggableState, 36);
                    C43336Kdd c43336KddA00 = C43336Kdd.A00(anchoredDraggableState, this.A01, null, 7);
                    this.A00 = 1;
                    if (AnchoredDraggableKt.A00(this, c50368OOe, c43336KddA00) == c0ay5) {
                        return c0ay5;
                    }
                } else {
                    if (i4 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                return C0Es.A00;
            case 4:
                c0ay = C0AY.A02;
                int i5 = this.A00;
                if (i5 != 0) {
                    if (i5 == 1) {
                        C0AX.A01(obj);
                    }
                    C0AX.A01(obj);
                    return obj;
                }
                C0AX.A01(obj);
                GattReader2 gattReader2 = (GattReader2) this.A02;
                BluetoothGatt bluetoothGatt = (BluetoothGatt) this.A01;
                this.A00 = 1;
                obj = gattReader2.A07(bluetoothGatt, this, 2000L);
                if (obj == c0ay) {
                    return c0ay;
                }
                result = (Result) obj;
                Object obj2 = this.A03;
                c36564HYr = new C36564HYr(this.A01, obj2, (InterfaceC09350Kg) null, 41);
                c36564HYr2 = new C36564HYr(obj2, (InterfaceC09350Kg) null, 42, 42);
                this.A00 = 2;
                boolean z = result.A01;
                Object obj3 = result.A00;
                Object objInvoke = z ? c36564HYr.invoke(obj3, this) : c36564HYr2.invoke(obj3, this);
                return objInvoke == c0ay ? c0ay : objInvoke;
            case 5:
                c0ay = C0AY.A02;
                int i6 = this.A00;
                if (i6 != 0) {
                    if (i6 == 1) {
                        C0AX.A01(obj);
                    }
                    C0AX.A01(obj);
                    return obj;
                }
                C0AX.A01(obj);
                GattReader2 gattReader22 = (GattReader2) this.A02;
                BluetoothGatt bluetoothGatt2 = (BluetoothGatt) this.A01;
                UUID uuidFromString = UUID.fromString("0000FD5F-0000-1000-8000-00805F9B34FB");
                C24750yX.A0C(uuidFromString);
                UUID uuidFromString2 = UUID.fromString("05ACBE9F-6F61-4CA9-80BF-C8BBB52991C0");
                C24750yX.A0C(uuidFromString2);
                this.A00 = 1;
                obj = gattReader22.A05(bluetoothGatt2, uuidFromString, uuidFromString2, this, 2000L);
                if (obj == c0ay) {
                    return c0ay;
                }
                result = (Result) obj;
                Object obj4 = this.A03;
                c36564HYr = new C43336Kdd(obj4, this.A01, null, 36);
                c36564HYr2 = new C36564HYr(obj4, (InterfaceC09350Kg) null, 43, 42);
                this.A00 = 2;
                boolean z2 = result.A01;
                Object obj32 = result.A00;
                if (z2) {
                }
                if (objInvoke == c0ay) {
                }
                break;
            default:
                c0ay = C0AY.A02;
                int i7 = this.A00;
                if (i7 != 0) {
                    if (i7 == 1) {
                        C0AX.A01(obj);
                    }
                    C0AX.A01(obj);
                    return obj;
                }
                C0AX.A01(obj);
                GattReader2 gattReader23 = (GattReader2) this.A02;
                BluetoothGatt bluetoothGatt3 = (BluetoothGatt) this.A01;
                this.A00 = 1;
                obj = gattReader23.A06(bluetoothGatt3, this, 512, 2000L);
                if (obj == c0ay) {
                    return c0ay;
                }
                result = (Result) obj;
                Object obj5 = this.A03;
                c36564HYr = new C36564HYr(this.A01, obj5, (InterfaceC09350Kg) null, 44);
                c36564HYr2 = new C36564HYr(obj5, (InterfaceC09350Kg) null, 45, 42);
                this.A00 = 2;
                boolean z22 = result.A01;
                Object obj322 = result.A00;
                if (z22) {
                }
                if (objInvoke == c0ay) {
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43309Kct(Object obj, Object obj2, Object obj3, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(1, interfaceC09350Kg);
        this.f2500$t = i;
        this.A02 = obj;
        this.A01 = obj2;
        this.A03 = obj3;
    }
}
