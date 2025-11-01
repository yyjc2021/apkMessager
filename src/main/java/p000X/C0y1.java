package p000X;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Process;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* renamed from: X.0y1 */
/* loaded from: classes.dex */
public abstract class C0y1 {
    public static final C24370xe A00() {
        try {
            Object objNewInstance = Class.forName("com.facebook.messenger.crashloop.MessengerCrashLoopRemedyHandler").newInstance();
            C24750yX.A0K(objNewInstance, "null cannot be cast to non-null type com.facebook.nobreak.CrashLoopRemedy");
            C24370xe c24370xe = (C24370xe) objNewInstance;
            if (c24370xe != null) {
                return c24370xe;
            }
        } catch (Throwable th) {
            Log.e("CatchMeIfYouCan", "instantiating custom remedy class failed; continuing", th);
        }
        return new C24370xe();
    }

    public static final void A01(Context context) {
        int i;
        Object systemService = context.getSystemService("activity");
        C24750yX.A0K(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        ActivityManager activityManager = (ActivityManager) systemService;
        int iMyPid = Process.myPid();
        int iMyUid = Process.myUid();
        if (activityManager.getRunningAppProcesses() != null) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : activityManager.getRunningAppProcesses()) {
                if (runningAppProcessInfo.uid == iMyUid && (i = runningAppProcessInfo.pid) != iMyPid) {
                    C24750yX.A0C(String.format(Locale.US, "killing sibling process %d (%s)", Arrays.copyOf(new Object[]{Integer.valueOf(i), runningAppProcessInfo.processName}, 2)));
                    Process.killProcess(runningAppProcessInfo.pid);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A03(Context context, long j, boolean z) {
        C24550y8 c24550y8;
        C0y7 c0y7;
        long j2;
        long j3 = z ? 3600000L : 86400000L;
        C24550y8 c24550y82 = null;
        try {
            c0y7 = C24550y8.A02;
            File fileA00 = C0y7.A00(context, z);
            RandomAccessFile randomAccessFileA0I = AnonymousClass001.A0I(fileA00);
            try {
                int i = randomAccessFileA0I.readInt();
                randomAccessFileA0I.close();
                c24550y8 = new C24550y8(fileA00.lastModified(), i);
                j2 = j - c24550y8.A01;
                if (C0y3.A07) {
                    C24750yX.A0C(String.format(Locale.US, "previous crash remedy level %d applied %d milliseconds ago (remedy applications forgotten after %d milliseconds)", Arrays.copyOf(new Object[]{Integer.valueOf(c24550y8.A00), Long.valueOf(j2), Long.valueOf(j3)}, 3)));
                }
            } finally {
            }
        } catch (Throwable th) {
            C0y7 c0y72 = C24550y8.A02;
            if (C0y7.A00(context, z).exists()) {
                Log.w("CatchMeIfYouCan", "unable to read remedy log file", th);
            }
            c0y72.A01(context, z);
            c24550y8 = null;
        }
        if (j2 >= 0) {
            if (j2 >= j3) {
                c0y7.A01(context, z);
            }
            if (z) {
                C0y3.A0H = c24550y82;
                return;
            } else {
                C0y3.A0G = c24550y82;
                return;
            }
        }
        Log.w("CatchMeIfYouCan", "remedy is from the future!");
        c24550y82 = c24550y8;
        if (z) {
        }
    }

    public static final void A02(Context context, int i, int i2, long j, boolean z) throws IOException {
        C24560y9 c24560y9A00;
        C24370xe c24370xeA00 = A00();
        if (z) {
            C03S.A01(new C03R("number_of_crashes", Long.valueOf(C0y3.A06)));
            c24560y9A00 = c24370xeA00.A03(context, i, i2);
        } else {
            C03S.A01(new C03R("number_of_crashes", Long.valueOf(C0y3.A05)));
            c24560y9A00 = C24370xe.A00(context, c24370xeA00, i, i2);
        }
        if (c24560y9A00.A01) {
            if (z) {
                C0y3.A0A = i;
            } else {
                C0y3.A09 = i;
            }
            try {
                C24550y8 c24550y8 = new C24550y8();
                c24550y8.A01 = j;
                c24550y8.A00 = i;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                File fileA00 = C0y7.A00(context, z);
                RandomAccessFile randomAccessFile = new RandomAccessFile(fileA00, "rw");
                try {
                    randomAccessFile.writeInt(c24550y8.A00);
                    randomAccessFile.setLength(randomAccessFile.getFilePointer());
                    randomAccessFile.close();
                    if (!fileA00.setLastModified(c24550y8.A01)) {
                        Log.w("CrashLoopRemedyLog", "unable to set remedy log last modified timestamp");
                    }
                    if (z) {
                        C0y3.A0G = c24550y8;
                    } else {
                        C0y3.A0H = c24550y8;
                    }
                } finally {
                }
            } catch (IOException e) {
                Log.w("CatchMeIfYouCan", "error recording remedy log", e);
            }
        }
        if (!c24560y9A00.A00) {
            return;
        }
        try {
            A01(context);
        } catch (Throwable th) {
            Log.w("CatchMeIfYouCan", "error killing sibling processes", th);
        }
        Log.e("CatchMeIfYouCan", "CatchMeIfYouCan is killing this process");
        Process.killProcess(Process.myPid());
        System.exit(10);
        while (true) {
        }
    }
}
