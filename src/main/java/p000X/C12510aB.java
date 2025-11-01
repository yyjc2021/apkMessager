package p000X;

import android.os.StrictMode;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.dextricks.Constants;
import java.io.ByteArrayOutputStream;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;

/* renamed from: X.0aB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C12510aB {
    public static final int[] A03 = {288, 4384, 8224};
    public final long A00;
    public final long A01;
    public final long A02;

    /* JADX WARN: Removed duplicated region for block: B:110:0x0172 A[PHI: r10
      0x0172: PHI (r10v2 int) = (r10v1 int), (r10v3 int) binds: [B:72:0x00f9, B:99:0x014c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0060 A[ADDED_TO_REGION, LOOP:2: B:26:0x0060->B:103:0x015b, LOOP_START, PHI: r3 r5 r7 r12 r13
      0x0060: PHI (r3v3 long) = (r3v0 long), (r3v5 long) binds: [B:25:0x005e, B:103:0x015b] A[DONT_GENERATE, DONT_INLINE]
      0x0060: PHI (r5v4 long) = (r5v1 long), (r5v6 long) binds: [B:25:0x005e, B:103:0x015b] A[DONT_GENERATE, DONT_INLINE]
      0x0060: PHI (r7v3 long) = (r7v0 long), (r7v4 long) binds: [B:25:0x005e, B:103:0x015b] A[DONT_GENERATE, DONT_INLINE]
      0x0060: PHI (r12v1 int) = (r12v0 int), (r12v2 int) binds: [B:25:0x005e, B:103:0x015b] A[DONT_GENERATE, DONT_INLINE]
      0x0060: PHI (r13v1 int) = (r13v0 int), (r13v3 int) binds: [B:25:0x005e, B:103:0x015b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C12510aB() {
        int length;
        int i;
        boolean z;
        byte b;
        long j = 0;
        if (A00()) {
            StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
            byte[] byteArray = null;
            try {
                try {
                    FileInputStream fileInputStream = new FileInputStream("/proc/zoneinfo");
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byte[] bArr = new byte[4096];
                    length = 0;
                    while (true) {
                        try {
                            length = fileInputStream.read(bArr);
                            if (length == -1) {
                                break;
                            } else {
                                byteArrayOutputStream.write(bArr, 0, length);
                            }
                        } catch (IOException e) {
                            e = e;
                            Log.e("MemProcWatermarkReader", "/proc/zoneinfo", e);
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            long j2 = 0;
                            long j3 = 0;
                            int i2 = 1;
                            int i3 = 0;
                            if (byteArray != null) {
                            }
                            long jA00 = AbstractC08580Fz.A00();
                            this.A02 = j * jA00;
                            this.A01 = j2 * jA00;
                            this.A00 = j3 * jA00;
                        }
                    }
                    byteArray = byteArrayOutputStream.toByteArray();
                    length = byteArray.length;
                    fileInputStream.close();
                    if (length > 0) {
                        int i4 = 0;
                        while (true) {
                            if (byteArray[i4] != 0) {
                                i4++;
                                if (i4 >= length) {
                                    break;
                                }
                            } else {
                                length = i4;
                                break;
                            }
                        }
                    }
                } catch (IOException e2) {
                    e = e2;
                    length = 0;
                }
                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                long j22 = 0;
                long j32 = 0;
                int i22 = 1;
                int i32 = 0;
                if (byteArray != null) {
                    while (i22 < length) {
                        int i5 = i32;
                        while (i5 < length) {
                            byte b2 = byteArray[i5];
                            if (b2 == 10 || b2 == 0) {
                                break;
                            } else {
                                i5++;
                            }
                        }
                        i22 = i5 + 1;
                        int[] iArr = A03;
                        String[] strArr = new String[3];
                        long[] jArr = new long[3];
                        int length2 = byteArray.length;
                        int iMax = Math.max(3, Math.max(3, 0));
                        int i6 = i32;
                        int i7 = 0;
                        int i8 = 0;
                        do {
                            int i9 = iArr[i7];
                            if ((i9 & 512) != 0) {
                                i6 = i32 + 1;
                            } else if ((i9 & 1024) != 0) {
                                if (byteArray[i32] != 34) {
                                    i9 &= -1025;
                                }
                            }
                            byte b3 = (char) (i9 & 255);
                            if (i6 >= i22) {
                                break;
                            }
                            if ((i9 & 512) != 0) {
                                i = i6;
                                while (i < i22 && byteArray[i] != 41) {
                                    i++;
                                }
                            } else {
                                i = i6;
                                if ((i9 & 1024) == 0) {
                                    i = -1;
                                    i32 = i6;
                                    while (i32 < i22 && byteArray[i32] != b3) {
                                        i32++;
                                    }
                                    i = i < 0 ? i32 : i;
                                    if (i32 < i22) {
                                        i32++;
                                        if ((i9 & 256) != 0) {
                                            while (i32 < i22 && byteArray[i32] == b3) {
                                                i32++;
                                            }
                                        }
                                    }
                                    if ((i9 & 28672) == 0) {
                                        i7++;
                                        i6 = i32;
                                    } else {
                                        if (i < length2) {
                                            z = true;
                                            b = byteArray[i];
                                            byteArray[i] = 0;
                                        } else {
                                            z = false;
                                            b = 0;
                                        }
                                        if ((i9 & Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED) != 0 && i8 < 3) {
                                            jArr[i8] = (i9 & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) != 0 ? byteArray[i6] : AbstractC17910lH.A00(byteArray, i6);
                                        }
                                        if ((i9 & 4096) != 0 && i8 < 3) {
                                            int i10 = i6;
                                            while (true) {
                                                if (i10 >= length2) {
                                                    i10 = length2;
                                                    break;
                                                } else if (byteArray[i10] == 0) {
                                                    break;
                                                } else {
                                                    i10++;
                                                }
                                            }
                                            strArr[i8] = new String(byteArray, i6, i10 - i6);
                                        }
                                        if (z) {
                                            byteArray[i] = b;
                                        }
                                        i8++;
                                        if (i8 >= iMax) {
                                            break;
                                        }
                                    }
                                } else {
                                    while (byteArray[i] != 34 && i < i22) {
                                        i++;
                                    }
                                }
                            }
                            i32 = i + 1;
                            while (i32 < i22) {
                                i32++;
                            }
                            if (i < 0) {
                            }
                            if (i32 < i22) {
                            }
                            if ((i9 & 28672) == 0) {
                            }
                        } while (i7 < 3);
                        String str = strArr[0];
                        long j4 = jArr[1];
                        if ("min".equals(str)) {
                            j += j4;
                        } else if ("low".equals(str)) {
                            j22 += j4;
                        } else if ("high".equals(str)) {
                            j32 += j4;
                        }
                        i32 = i22;
                    }
                }
                long jA002 = AbstractC08580Fz.A00();
                this.A02 = j * jA002;
                this.A01 = j22 * jA002;
                this.A00 = j32 * jA002;
            } catch (Throwable th) {
                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                throw th;
            }
        }
    }

    public static boolean A00() throws ErrnoException {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        boolean zValid = false;
        FileDescriptor fileDescriptorOpen = null;
        try {
            fileDescriptorOpen = Os.open("/proc/zoneinfo", OsConstants.O_RDONLY, 0);
            zValid = fileDescriptorOpen.valid();
        } catch (ErrnoException | NullPointerException unused) {
            if (fileDescriptorOpen != null) {
            }
        } catch (Throwable th) {
            if (fileDescriptorOpen != null && fileDescriptorOpen.valid()) {
                try {
                    Os.close(fileDescriptorOpen);
                } catch (ErrnoException unused2) {
                }
            }
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            throw th;
        }
        if (fileDescriptorOpen.valid()) {
            try {
                Os.close(fileDescriptorOpen);
            } catch (ErrnoException unused3) {
            }
        }
        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        return zValid;
    }
}
