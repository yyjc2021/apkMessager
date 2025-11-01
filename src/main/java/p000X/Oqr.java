package p000X;

import android.app.ActivityManager;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanResult;
import com.facebook.common.stringformat.StringFormatUtil;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class Oqr extends ScanCallback {
    public final /* synthetic */ C53564QOg A00;

    public Oqr(C53564QOg c53564QOg) {
        this.A00 = c53564QOg;
    }

    @Override // android.bluetooth.le.ScanCallback
    public void onBatchScanResults(List list) {
        super.onBatchScanResults(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            onScanResult(1, (ScanResult) it.next());
        }
    }

    @Override // android.bluetooth.le.ScanCallback
    public void onScanFailed(int i) {
        super.onScanFailed(i);
        this.A00.A00 = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:145:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0061 A[Catch: Exception -> 0x0117, Exception -> 0x0136, TryCatch #1 {Exception -> 0x0117, blocks: (B:128:0x001b, B:130:0x0027, B:132:0x002b, B:134:0x002f, B:136:0x0035, B:140:0x0041, B:142:0x0049, B:170:0x0099, B:173:0x009f, B:177:0x00a6, B:183:0x00b3, B:184:0x00c5, B:186:0x00cb, B:143:0x004c, B:147:0x0056, B:149:0x005e, B:150:0x0061, B:154:0x006b, B:156:0x0073, B:157:0x0076, B:159:0x007a, B:169:0x0097), top: B:216:0x001b, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0076 A[Catch: Exception -> 0x0117, Exception -> 0x0136, TryCatch #1 {Exception -> 0x0117, blocks: (B:128:0x001b, B:130:0x0027, B:132:0x002b, B:134:0x002f, B:136:0x0035, B:140:0x0041, B:142:0x0049, B:170:0x0099, B:173:0x009f, B:177:0x00a6, B:183:0x00b3, B:184:0x00c5, B:186:0x00cb, B:143:0x004c, B:147:0x0056, B:149:0x005e, B:150:0x0061, B:154:0x006b, B:156:0x0073, B:157:0x0076, B:159:0x007a, B:169:0x0097), top: B:216:0x001b, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x007a A[Catch: Exception -> 0x0117, Exception -> 0x0136, TryCatch #1 {Exception -> 0x0117, blocks: (B:128:0x001b, B:130:0x0027, B:132:0x002b, B:134:0x002f, B:136:0x0035, B:140:0x0041, B:142:0x0049, B:170:0x0099, B:173:0x009f, B:177:0x00a6, B:183:0x00b3, B:184:0x00c5, B:186:0x00cb, B:143:0x004c, B:147:0x0056, B:149:0x005e, B:150:0x0061, B:154:0x006b, B:156:0x0073, B:157:0x0076, B:159:0x007a, B:169:0x0097), top: B:216:0x001b, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0097 A[SYNTHETIC] */
    @Override // android.bluetooth.le.ScanCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onScanResult(int i, ScanResult scanResult) {
        int length;
        int length2;
        int i2;
        super.onScanResult(i, scanResult);
        C53564QOg c53564QOg = this.A00;
        if (c53564QOg.A06 != null) {
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (runningAppProcessInfo.importance != 100) {
                c53564QOg.A01();
                return;
            }
        }
        try {
            try {
                byte[] bytes = scanResult.getScanRecord().getBytes();
                byte[] bArr = AbstractC53840Qh6.A00;
                if (bytes != null) {
                    int length3 = bytes.length;
                    int i3 = 0;
                    while (i3 < length3) {
                        byte b = bytes[i3];
                        if (b <= 0) {
                            break;
                        }
                        int i4 = b + 1;
                        if (i3 + i4 > length3) {
                            break;
                        }
                        int i5 = i3 + 1;
                        byte[] bArr2 = AbstractC53840Qh6.A02;
                        int length4 = bArr2.length;
                        if (i5 + length4 <= length3) {
                            for (int i6 = 0; i6 < length4; i6++) {
                                if (bytes[i5 + i6] != bArr2[i6]) {
                                    byte[] bArr3 = AbstractC53840Qh6.A00;
                                    length = bArr3.length;
                                    if (i5 + length > length3) {
                                        for (int i7 = 0; i7 < length; i7++) {
                                            if (bytes[i5 + i7] != bArr3[i7]) {
                                                byte[] bArr4 = AbstractC53840Qh6.A01;
                                                length2 = bArr4.length;
                                                if (i3 + length2 > length3) {
                                                    for (int i8 = 0; i8 < length2; i8++) {
                                                        if (bytes[i3 + i8] != bArr4[i8]) {
                                                            i2 = i3 + 5;
                                                            if (i2 >= length3) {
                                                                byte b2 = bytes[i3];
                                                                byte b3 = bytes[i5];
                                                                byte b4 = bytes[i3 + 4];
                                                                byte b5 = bytes[i2];
                                                                if (b2 == 27 && b3 == -1 && b4 == -66 && b5 == -84) {
                                                                    if (length3 != 0) {
                                                                        int i9 = 0;
                                                                        do {
                                                                            byte b6 = bytes[i9];
                                                                            if (b6 == 0) {
                                                                                break;
                                                                            } else if (b6 < 0) {
                                                                                break;
                                                                            } else {
                                                                                i9 += b6 + 1;
                                                                            }
                                                                        } while (i9 < length3);
                                                                        i9 = length3;
                                                                        StringBuffer stringBuffer = new StringBuffer();
                                                                        if (i9 < 0 || i9 > length3) {
                                                                            i9 = length3;
                                                                        }
                                                                        for (int i10 = 0; i10 < i9; i10++) {
                                                                            stringBuffer.append(StringFormatUtil.formatStrLocaleSafe("%02x", Byte.valueOf(bytes[i10])));
                                                                        }
                                                                        String string = stringBuffer.toString();
                                                                        if (string != null) {
                                                                            String address = scanResult.getDevice().getAddress();
                                                                            scanResult.getTimestampNanos();
                                                                            long jNow = c53564QOg.A07.now();
                                                                            int rssi = scanResult.getRssi();
                                                                            C52585Pps c52585Pps = new C52585Pps();
                                                                            c52585Pps.A01 = jNow;
                                                                            c52585Pps.A02 = address;
                                                                            c52585Pps.A00 = rssi;
                                                                            c52585Pps.A03 = string;
                                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                            List list = c53564QOg.A09;
                                                                            if (!list.isEmpty()) {
                                                                                Iterator it = list.iterator();
                                                                                if (it.hasNext()) {
                                                                                    it.next();
                                                                                    throw AnonymousClass001.A0R("onBleScanResult");
                                                                                }
                                                                                return;
                                                                            }
                                                                            List list2 = c53564QOg.A0A;
                                                                            synchronized (list2) {
                                                                                try {
                                                                                    list2.add(c52585Pps);
                                                                                } catch (Throwable th) {
                                                                                    throw th;
                                                                                }
                                                                            }
                                                                            return;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            i3 += i4;
                                                        }
                                                    }
                                                    if (length3 != 0) {
                                                    }
                                                } else {
                                                    i2 = i3 + 5;
                                                    if (i2 >= length3) {
                                                    }
                                                    i3 += i4;
                                                }
                                            }
                                        }
                                        if (length3 != 0) {
                                        }
                                    } else {
                                        byte[] bArr42 = AbstractC53840Qh6.A01;
                                        length2 = bArr42.length;
                                        if (i3 + length2 > length3) {
                                        }
                                    }
                                }
                            }
                            if (length3 != 0) {
                            }
                        } else {
                            byte[] bArr32 = AbstractC53840Qh6.A00;
                            length = bArr32.length;
                            if (i5 + length > length3) {
                            }
                        }
                    }
                }
            } catch (Exception e) {
                C18960nH.A05(C53564QOg.class, "Couldn't parse BLE payload", e);
            }
            C52435PnG c52435PnG = c53564QOg.A04;
            if (c52435PnG != null) {
                scanResult.getScanRecord().getBytes();
                scanResult.getDevice().getAddress();
                synchronized (c52435PnG) {
                }
            }
        } catch (Exception e2) {
            C18960nH.A05(C53564QOg.class, "Couldn't handle BLE scanresult", e2);
        }
    }
}
