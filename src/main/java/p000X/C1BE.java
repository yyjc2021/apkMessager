package p000X;

import android.content.Context;
import com.facebook.common.build.BuildConstants;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

/* renamed from: X.1BE, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1BE {
    public static C1BE A02;
    public String A00;
    public final File A01;

    public C1BE(File file, String str) {
        this.A01 = file;
        BuildConstants.A01();
        this.A00 = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005c A[PHI: r3
      0x005c: PHI (r3v1 java.lang.String) = (r3v0 java.lang.String), (r3v0 java.lang.String), (r3v0 java.lang.String), (r3v2 java.lang.String) binds: [B:18:0x0036, B:20:0x003c, B:22:0x0046, B:25:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized C1BE A00(Context context) {
        C1BE c1be;
        BufferedReader bufferedReaderA0E;
        c1be = A02;
        if (c1be == null) {
            File file = new File(AbstractC14970eT.A00(context, 998546933), "ota_version");
            boolean zCanRead = file.canRead();
            String str = ConstantsKt.CAMERA_ID_FRONT;
            if (zCanRead) {
                String line = null;
                try {
                    bufferedReaderA0E = AnonymousClass001.A0E(file);
                } catch (FileNotFoundException unused) {
                } catch (IOException unused2) {
                }
                try {
                    line = bufferedReaderA0E.readLine();
                    bufferedReaderA0E.close();
                    String str2 = "-1";
                    if (line == null || line.isEmpty()) {
                        str = str2;
                    } else {
                        String[] strArrSplit = line.split("-", 2);
                        if (strArrSplit.length == 2) {
                            if (strArrSplit[0].equals(Integer.toString(BuildConstants.A01()))) {
                                str2 = strArrSplit[1];
                                str = str2;
                            }
                        }
                    }
                } catch (Throwable th) {
                    try {
                        bufferedReaderA0E.close();
                    } catch (Throwable th2) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    }
                    throw th;
                }
            }
            c1be = new C1BE(file, str);
            A02 = c1be;
        }
        return c1be;
    }

    public synchronized String A01() {
        return this.A00;
    }
}
