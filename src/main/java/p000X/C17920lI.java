package p000X;

import android.os.StrictMode;
import android.system.ErrnoException;
import android.system.Os;
import androidx.core.view.inputmethod.EditorInfoCompat;
import java.io.FileDescriptor;
import java.io.InterruptedIOException;
import java.util.Set;

/* renamed from: X.0lI */
/* loaded from: classes.dex */
public final class C17920lI {
    public final Set A00 = AnonymousClass001.A0x();

    public static int A00(C17920lI c17920lI, String str, byte[] bArr) {
        Set set = c17920lI.A00;
        if (!set.contains(str)) {
            StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
            try {
                int length = bArr.length;
                try {
                    FileDescriptor fileDescriptorOpen = Os.open(str, 0, 0);
                    try {
                        int i = Os.read(fileDescriptorOpen, bArr, 0, length - 1);
                        try {
                            Os.close(fileDescriptorOpen);
                        } catch (ErrnoException unused) {
                        }
                        if (i != -2147483647) {
                            return i;
                        }
                    } catch (ErrnoException | InterruptedIOException unused2) {
                        Os.close(fileDescriptorOpen);
                    } catch (Throwable th) {
                        try {
                            Os.close(fileDescriptorOpen);
                        } catch (ErrnoException unused3) {
                        }
                        throw th;
                    }
                } catch (ErrnoException unused4) {
                }
                set.add(str);
                if (threadPolicyAllowThreadDiskReads != null) {
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                    return -1;
                }
            } finally {
                if (threadPolicyAllowThreadDiskReads != null) {
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                }
            }
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0084 A[PHI: r2
      0x0084: PHI (r2v0 boolean) = (r2v2 boolean), (r2v4 boolean) binds: [B:153:0x0082, B:151:0x007f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0097 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0097 A[EDGE_INSN: B:181:0x0097->B:205:? BREAK  A[LOOP:2: B:124:0x0034->B:149:0x0079], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x002b A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A01(String str, long[] jArr, String[] strArr, long j) {
        boolean z;
        int i;
        int i2;
        boolean z2;
        if (str == null || strArr == null) {
            throw AnonymousClass001.A0R("Cannot pass null values");
        }
        int length = strArr.length;
        if (length > jArr.length) {
            throw AnonymousClass001.A0L("Array lengths differ");
        }
        for (int i3 = 0; i3 < length; i3++) {
            jArr[i3] = j;
        }
        byte[] bArr = new byte[EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH];
        int iA00 = A00(this, str, bArr);
        if (iA00 >= 0) {
            z = true;
            if (iA00 < 2048) {
            }
            i = 0;
            int i4 = 0;
            while (i < iA00 && bArr[i] != 0 && i4 < length) {
                i2 = 0;
                while (true) {
                    if (i2 < length) {
                        break;
                    }
                    String str2 = strArr[i2];
                    int i5 = i;
                    int length2 = str2.length();
                    int i6 = 0;
                    while (i5 < 2048 && i6 < length2) {
                        if (bArr[i5] == str2.charAt(i6)) {
                            i5++;
                            i6++;
                        }
                    }
                    if (i6 == length2) {
                        int length3 = i + str2.length();
                        while (length3 < 2048) {
                            byte b = bArr[length3];
                            if (b != 0 && b != 32 && b != 9) {
                                break;
                            }
                            length3++;
                        }
                        int i7 = length3;
                        while (i7 < 2048) {
                            byte b2 = bArr[i7];
                            if (b2 < 48 || b2 > 57) {
                                z2 = false;
                                if (bArr[i7] != 10) {
                                    z2 = true;
                                    if (i7 < 2048) {
                                        if (bArr[i7] != 0) {
                                            bArr[i7] = 0;
                                            i7++;
                                        }
                                    }
                                    jArr[i2] = AbstractC17910lH.A00(bArr, length3);
                                    i4++;
                                    i = i7;
                                    if (!z2) {
                                    }
                                }
                            } else {
                                i7++;
                            }
                        }
                        z2 = true;
                        if (i7 < 2048) {
                        }
                        jArr[i2] = AbstractC17910lH.A00(bArr, length3);
                        i4++;
                        i = i7;
                        if (!z2) {
                        }
                    } else {
                        i2++;
                    }
                }
                while (i < iA00) {
                    byte b3 = bArr[i];
                    if (b3 == 0 || b3 == 10) {
                        break;
                    }
                    i++;
                }
                if (i >= 2048 && bArr[i] == 10) {
                    i++;
                }
            }
            return z;
        }
        z = false;
        iA00 = 0;
        bArr[iA00] = 0;
        i = 0;
        int i42 = 0;
        while (i < iA00) {
            i2 = 0;
            while (true) {
                if (i2 < length) {
                }
                i2++;
            }
            while (i < iA00) {
            }
            if (i >= 2048) {
            }
        }
        return z;
    }
}
