package p000X;

import com.facebook.forker.Process;
import com.facebook.forker.ProcessBuilder;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* renamed from: X.O7c */
/* loaded from: classes9.dex */
public final class RunnableC49982O7c implements Runnable {
    public static final String __redex_internal_original_name = "LogcatFbSdcardLogger$startLogging$1";
    public final /* synthetic */ C96804g6 A00;

    public RunnableC49982O7c(C96804g6 c96804g6) {
        this.A00 = c96804g6;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        String str;
        try {
            C96804g6 c96804g6 = this.A00;
            File file = c96804g6.A05;
            if (file == null) {
                throw AnonymousClass001.A0O();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(AbstractC10760Rg.A0Z(file.getCanonicalPath(), "/lock"));
            try {
                fileOutputStream.getChannel().lock();
                synchronized (c96804g6) {
                    try {
                        c96804g6.A08 = false;
                        if (c96804g6.A04 == null && c96804g6.A07) {
                            String strA0V = AbstractC10760Rg.A0V("-r", c96804g6.A00);
                            String strA0V2 = AbstractC10760Rg.A0V("-n", c96804g6.A01);
                            ProcessBuilder processBuilder = new ProcessBuilder("/system/bin/logcat", new String[0]);
                            File file2 = c96804g6.A05;
                            if (file2 == null) {
                                throw AnonymousClass001.A0O();
                            }
                            processBuilder.addArguments("-v", "threadtime,year,zone", "-f", AbstractC10760Rg.A0Z(file2.getCanonicalPath(), "/logs"), strA0V, strA0V2);
                            processBuilder.mTmpDir = ProcessBuilder.genDefaultTmpDir(c96804g6.A02);
                            Process processCreate = processBuilder.create();
                            c96804g6.A04 = processCreate;
                            try {
                                processCreate.waitForUninterruptibly();
                                processCreate.destroy();
                                synchronized (c96804g6) {
                                    if (C24750yX.areEqual(c96804g6.A04, processCreate)) {
                                        c96804g6.A04 = null;
                                    }
                                }
                            } catch (Throwable th) {
                                processCreate.destroy();
                                synchronized (c96804g6) {
                                    if (C24750yX.areEqual(c96804g6.A04, processCreate)) {
                                        c96804g6.A04 = null;
                                    }
                                    throw th;
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                fileOutputStream.close();
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    C0GM.A00(fileOutputStream, th3);
                }
            }
        } catch (IOException e) {
            e = e;
            str = "failed to log to sdcard";
            C18960nH.A0J("LogcatFbSdcardLogger", str, e);
        } catch (RuntimeException e2) {
            e = e2;
            str = "failed to launch logcat process";
            C18960nH.A0J("LogcatFbSdcardLogger", str, e);
        }
    }
}
