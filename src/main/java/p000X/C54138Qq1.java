package p000X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

/* renamed from: X.Qq1 */
/* loaded from: classes10.dex */
public final class C54138Qq1 implements Handler.Callback {
    public static volatile Handler A00;

    public static synchronized Handler A00() {
        if (A00 == null) {
            A00 = new Handler(Looper.getMainLooper(), new C54138Qq1());
        }
        return A00;
    }

    public static void A01(Bitmap bitmap, InterfaceC55791Rph interfaceC55791Rph, C52437PnJ c52437PnJ, QHF qhf) {
        if (!A0A()) {
            C18N.A1C(A00(), new Object[]{interfaceC55791Rph, bitmap, c52437PnJ, qhf}, 5);
            return;
        }
        if (interfaceC55791Rph instanceof InterfaceC56117RwH) {
            ((InterfaceC56117RwH) interfaceC55791Rph).Brx(bitmap);
        } else {
            if (!(interfaceC55791Rph instanceof R2P)) {
                throw AnonymousClass001.A0T("Callback instance must be either PhotoBitmapCallback or PhotoBitmapInfoCallback");
            }
            ((R2P) interfaceC55791Rph).A01(bitmap, c52437PnJ);
        }
        if (qhf != null) {
            qhf.A00.A06.Aqv("Lite-Controller-Thread").post(qhf.A01);
        }
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x00aa: INVOKE (r2 I:java.io.Closeable), (r1 I:java.lang.Throwable) STATIC call: X.0GM.A00(java.io.Closeable, java.lang.Throwable):void A[Catch: Exception -> 0x00b6, MD:(java.io.Closeable, java.lang.Throwable):void (m)], block:B:77:0x00aa */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0096 A[Catch: Exception -> 0x00b6, TRY_LEAVE, TryCatch #2 {Exception -> 0x00b6, blocks: (B:56:0x0016, B:58:0x0020, B:60:0x0026, B:62:0x002c, B:64:0x003e, B:67:0x0051, B:69:0x0073, B:70:0x007e, B:77:0x00aa, B:79:0x00b5, B:78:0x00ae, B:71:0x0096, B:73:0x00a3, B:63:0x0037, B:68:0x0070, B:72:0x00a0, B:75:0x00a8), top: B:94:0x0016, inners: #0, #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A02(InterfaceC55791Rph interfaceC55791Rph, C52437PnJ c52437PnJ, QHF qhf, byte[] bArr) throws IOException {
        Closeable closeableA00;
        if (!A0A()) {
            C18N.A1C(A00(), new Object[]{interfaceC55791Rph, bArr, c52437PnJ, qhf}, 6);
            return;
        }
        if (!(interfaceC55791Rph instanceof R2O)) {
            throw AnonymousClass001.A0T("Callback instance must be either PhotoJpegCallback or PhotoJpegInfoCallback");
        }
        R2O r2o = (R2O) interfaceC55791Rph;
        C24750yX.A0G(bArr, 0);
        try {
            C52801Ptc c52801Ptc = r2o.A00;
            long j = c52801Ptc.A02;
            try {
                if (j > 0) {
                    int length = bArr.length;
                    if (length > j) {
                        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, length);
                        if (bitmapDecodeByteArray == null) {
                            throw AnonymousClass001.A0P("unable to decode jpeg");
                        }
                        String str = c52801Ptc.A0B;
                        C24750yX.A0G(str, 0);
                        FileOutputStream fileOutputStream = new FileOutputStream(str);
                        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
                        bitmapDecodeByteArray.compress(compressFormat, 90, fileOutputStream);
                        fileOutputStream.close();
                        int width = bitmapDecodeByteArray.getWidth();
                        int height = bitmapDecodeByteArray.getHeight();
                        for (long jA0N = AbstractC50864Ofz.A0N(str); jA0N > j; jA0N = AbstractC50864Ofz.A0N(str)) {
                            AnonymousClass001.A0G(str).delete();
                            width = (int) (width * 0.95f);
                            height = (int) (height * 0.95f);
                            AbstractC11090Sv.A00(bitmapDecodeByteArray);
                            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeByteArray, width, height, true);
                            C24750yX.A0C(bitmapCreateScaledBitmap);
                            FileOutputStream fileOutputStream2 = new FileOutputStream(str);
                            bitmapCreateScaledBitmap.compress(compressFormat, 90, fileOutputStream2);
                            fileOutputStream2.close();
                            bitmapCreateScaledBitmap.recycle();
                        }
                        int iA02 = AbstractC53799QbV.A02(bArr).A02("Orientation", 1);
                        C54098Qox c54098Qox = new C54098Qox(str);
                        c54098Qox.A0Y("Orientation", String.valueOf(iA02));
                        c54098Qox.A0X();
                    } else {
                        String str2 = c52801Ptc.A0B;
                        C24750yX.A0G(str2, 0);
                        FileOutputStream fileOutputStream3 = new FileOutputStream(str2);
                        fileOutputStream3.write(bArr);
                        fileOutputStream3.close();
                    }
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    C0GM.A00(closeableA00, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            QPL qpl = r2o.A00.A07;
            if (qpl != null) {
                qpl.A01(e);
            }
        }
        if (qhf != null) {
            qhf.A00.A06.Aqv("Lite-Controller-Thread").post(qhf.A01);
        }
    }

    public static void A03(InterfaceC55791Rph interfaceC55791Rph, Exception exc) {
        if (A0A()) {
            interfaceC55791Rph.BtV(exc);
        } else {
            C18N.A1C(A00(), new Object[]{interfaceC55791Rph, exc}, 9);
        }
    }

    public static void A04(InterfaceC55792Rpi interfaceC55792Rpi, File file, Exception exc) {
        if (!A0A()) {
            C18N.A1C(A00(), new Object[]{interfaceC55792Rpi, file, exc}, 14);
        } else if (exc == null) {
            interfaceC55792Rpi.C5b(file);
        } else {
            interfaceC55792Rpi.C5a(exc);
        }
    }

    public static void A05(InterfaceC55902Rs4 interfaceC55902Rs4, Exception exc) {
        if (A0A()) {
            interfaceC55902Rs4.CON(exc);
        } else {
            C18N.A1C(A00(), new Object[]{interfaceC55902Rs4, exc}, 12);
        }
    }

    public static void A06(C53995QlD c53995QlD, String str, String str2, List list) {
        if (!A0A()) {
            C18N.A1C(A00(), new Object[]{list, str, str2, c53995QlD}, 4);
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            ((InterfaceC55901Rs3) list.get(i)).Bst(str, str2);
        }
        if (c53995QlD != null) {
            c53995QlD.A05(str, str2);
        }
    }

    public static void A07(Exception exc, List list) {
        if (!A0A()) {
            C18N.A1C(A00(), new Object[]{exc, list}, 3);
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            ((InterfaceC55901Rs3) list.get(i)).Bsl(exc);
        }
    }

    public static void A08(List list) {
        if (!A0A()) {
            C18N.A1C(A00(), list, 1);
            return;
        }
        AnonymousClass066.A00(list);
        for (int i = 0; i < list.size(); i++) {
            ((InterfaceC55901Rs3) list.get(i)).Bsp();
        }
    }

    public static void A09(List list) {
        if (!A0A()) {
            C18N.A1C(A00(), list, 2);
            return;
        }
        AnonymousClass066.A00(list);
        for (int i = 0; i < list.size(); i++) {
            ((InterfaceC55901Rs3) list.get(i)).Bsx();
        }
    }

    public static boolean A0A() {
        return AbstractC36437HSs.A15() == Thread.currentThread();
    }

    public static Object[] A0B(Message message) {
        Object obj = message.obj;
        AnonymousClass066.A00(obj);
        return (Object[]) obj;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) throws IOException {
        Object[] objArr;
        Handler handlerA00;
        int i;
        switch (message.what) {
            case 1:
                A08((List) message.obj);
                return false;
            case 2:
                A09((List) message.obj);
                return false;
            case 3:
                Object[] objArrA0B = A0B(message);
                A07((Exception) objArrA0B[0], (List) objArrA0B[1]);
                return false;
            case 4:
                Object[] objArrA0B2 = A0B(message);
                List list = (List) objArrA0B2[0];
                A06((C53995QlD) objArrA0B2[3], (String) objArrA0B2[1], (String) objArrA0B2[2], list);
                return false;
            case 5:
                Object[] objArrA0B3 = A0B(message);
                A01((Bitmap) objArrA0B3[1], (InterfaceC55791Rph) objArrA0B3[0], (C52437PnJ) objArrA0B3[2], (QHF) objArrA0B3[3]);
                return false;
            case 6:
                Object[] objArrA0B4 = A0B(message);
                A02((InterfaceC55791Rph) objArrA0B4[0], (C52437PnJ) objArrA0B4[2], (QHF) objArrA0B4[3], (byte[]) objArrA0B4[1]);
                return false;
            case 7:
                objArr = null;
                if (!A0A()) {
                    handlerA00 = A00();
                    i = 7;
                    break;
                } else {
                    AnonymousClass066.A00(null);
                    throw C0RU.createAndThrow();
                }
            case 8:
                Object[] objArrA0B5 = A0B(message);
                InterfaceC55791Rph interfaceC55791Rph = (InterfaceC55791Rph) objArrA0B5[0];
                Exception exc = (Exception) objArrA0B5[1];
                if (A0A()) {
                    interfaceC55791Rph.BtS();
                    return false;
                }
                C18N.A1C(A00(), new Object[]{interfaceC55791Rph, exc}, 8);
                return false;
            case 9:
                Object[] objArrA0B6 = A0B(message);
                A03((InterfaceC55791Rph) objArrA0B6[0], (Exception) objArrA0B6[1]);
                return false;
            case 10:
                Object[] objArrA0B7 = A0B(message);
                InterfaceC55902Rs4 interfaceC55902Rs4 = (InterfaceC55902Rs4) objArrA0B7[0];
                C52828Pu7 c52828Pu7 = (C52828Pu7) objArrA0B7[1];
                if (A0A()) {
                    interfaceC55902Rs4.COM(c52828Pu7);
                    return false;
                }
                C18N.A1C(A00(), new Object[]{interfaceC55902Rs4, c52828Pu7}, 10);
                return false;
            case 11:
                Object[] objArrA0B8 = A0B(message);
                InterfaceC55902Rs4 interfaceC55902Rs42 = (InterfaceC55902Rs4) objArrA0B8[0];
                C52828Pu7 c52828Pu72 = (C52828Pu7) objArrA0B8[1];
                if (A0A()) {
                    interfaceC55902Rs42.COV();
                    return false;
                }
                C18N.A1C(A00(), new Object[]{interfaceC55902Rs42, c52828Pu72}, 11);
                return false;
            case 12:
                Object[] objArrA0B9 = A0B(message);
                A05((InterfaceC55902Rs4) objArrA0B9[0], (Exception) objArrA0B9[1]);
                return false;
            case 13:
                Object[] objArrA0B10 = A0B(message);
                InterfaceC55902Rs4 interfaceC55902Rs43 = (InterfaceC55902Rs4) objArrA0B10[0];
                double dA01 = AbstractC50863Ofy.A01(objArrA0B10[1]);
                if (A0A()) {
                    interfaceC55902Rs43.COR();
                    return false;
                }
                C18N.A1C(A00(), new Object[]{interfaceC55902Rs43, Double.valueOf(dA01)}, 13);
                return false;
            case 14:
                Object[] objArrA0B11 = A0B(message);
                A04((InterfaceC55792Rpi) objArrA0B11[0], (File) objArrA0B11[1], (Exception) objArrA0B11[2]);
                return false;
            case 15:
                Object[] objArrA0B12 = A0B(message);
                Object obj = objArrA0B12[1];
                Object obj2 = objArrA0B12[2];
                if (!A0A()) {
                    handlerA00 = A00();
                    objArr = new Object[]{null, obj, obj2};
                    i = 15;
                    break;
                } else {
                    if (obj != null) {
                        throw AnonymousClass001.A0R("onPostViewReady");
                    }
                    return false;
                }
            case 16:
                Object obj3 = A0B(message)[0];
                if (!A0A()) {
                    handlerA00 = A00();
                    objArr = new Object[]{obj3};
                    i = 16;
                    break;
                }
                return false;
            case 17:
                Object obj4 = A0B(message)[0];
                if (!A0A()) {
                    handlerA00 = A00();
                    objArr = new Object[]{obj4};
                    i = 17;
                    break;
                }
                return false;
            default:
                return false;
        }
        handlerA00.sendMessage(handlerA00.obtainMessage(i, objArr));
        return false;
    }
}
