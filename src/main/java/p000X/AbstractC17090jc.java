package p000X;

import com.facebook.common.dextricks.Constants;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: X.0jc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC17090jc {
    public static boolean A00 = true;
    public static final boolean A01;

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0038, code lost:
    
        r7 = true;
     */
    static {
        boolean z = false;
        try {
            String property = System.getProperty("os.version");
            if (property != null && !property.isEmpty()) {
                String[] strArrSplit = property.split("\\.");
                int[] iArr = {2, 6, 33};
                int iMin = Math.min(strArrSplit.length, 3);
                int i = 0;
                while (true) {
                    if (i < iMin) {
                        int i2 = Integer.parseInt(strArrSplit[i]);
                        int i3 = iArr[i];
                        if (i2 >= i3) {
                            if (i2 > i3) {
                                break;
                            } else {
                                i++;
                            }
                        } else {
                            break;
                        }
                    } else if (iMin == 3) {
                        break;
                    }
                }
            }
        } catch (IllegalArgumentException | NullPointerException | SecurityException unused) {
        }
        A01 = z;
    }

    public static void A00(InputStream inputStream, OutputStream outputStream, int i) throws IOException {
        byte[] bArr = new byte[Constants.LOAD_RESULT_PGO];
        int i2 = 0;
        while (i2 < i) {
            int iMin = Math.min(Constants.LOAD_RESULT_PGO, i - i2);
            int i3 = 0;
            while (true) {
                if (i3 >= iMin) {
                    break;
                }
                int i4 = inputStream.read(bArr, i3, iMin - i3);
                if (i4 >= 0) {
                    i3 += i4;
                } else if (i4 == -1 && i3 == 0) {
                    return;
                }
            }
            if (i3 == -1) {
                return;
            }
            outputStream.write(bArr, 0, i3);
            i2 += i3;
        }
    }
}
