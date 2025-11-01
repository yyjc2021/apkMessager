package p000X;

import android.os.StrictMode;
import com.facebook.common.stringformat.StringFormatUtil;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.HashMap;

/* renamed from: X.0Og, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C10100Og {
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x0081: MOVE (r10 I:??[OBJECT, ARRAY]) = (r9 I:??[OBJECT, ARRAY]) (LINE:129), block:B:34:0x0081 */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final HashMap A00() throws Throwable {
        File fileA0G;
        Object obj;
        String line;
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        HashMap mapA0w = AnonymousClass001.A0w();
        Object obj2 = null;
        try {
            try {
                fileA0G = AnonymousClass001.A0G("/proc/self/task");
            } catch (Exception e) {
                e = e;
                fileA0G = null;
            } catch (Throwable th) {
                th = th;
                if (obj2 != null) {
                }
                throw th;
            }
            try {
                File[] fileArrListFiles = fileA0G.listFiles();
                if (fileArrListFiles != null) {
                    C09U c09u = new C09U(fileArrListFiles);
                    while (c09u.hasNext()) {
                        File file = (File) c09u.next();
                        String name = file.getName();
                        C24750yX.A0C(name);
                        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("/proc/self/task/%s/comm", name);
                        try {
                            RandomAccessFile randomAccessFile = new RandomAccessFile(strLocaleSafe, "r");
                            try {
                                line = randomAccessFile.readLine();
                                randomAccessFile.close();
                            } catch (Throwable th2) {
                                try {
                                    throw th2;
                                } catch (Throwable th3) {
                                    C0GM.A00(randomAccessFile, th2);
                                    throw th3;
                                }
                            }
                        } catch (IOException e2) {
                            AbstractC19000nL.A00(C10100Og.class, AbstractC10760Rg.A0Z("Failed to read thread name from file: ", strLocaleSafe), e2, new Object[0]);
                            line = null;
                        }
                        if (line != null) {
                            mapA0w.put(file.getName(), line);
                        }
                    }
                }
                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                return mapA0w;
            } catch (Exception e3) {
                e = e3;
                String strLocaleSafe2 = StringFormatUtil.formatStrLocaleSafe("Error getting threads from task directory: %s", "/proc/self/task");
                C24750yX.A0F(strLocaleSafe2);
                C18960nH.A06(C10100Og.class, strLocaleSafe2, e);
                if (fileA0G == null) {
                    return null;
                }
                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                return null;
            }
        } catch (Throwable th4) {
            th = th4;
            obj2 = obj;
            if (obj2 != null) {
                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            }
            throw th;
        }
    }
}
