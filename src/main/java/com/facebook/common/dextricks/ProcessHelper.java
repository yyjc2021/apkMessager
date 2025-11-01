package com.facebook.common.dextricks;

import android.app.Application;
import android.os.Process;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import p000X.AbstractC10760Rg;
import p000X.AbstractC16560id;
import p000X.AnonymousClass001;

/* loaded from: classes.dex */
public class ProcessHelper {
    public static final String TAG = "ProcessHelper";
    public static String cachedProcessName;

    public static synchronized String getProcessNameByPid(int i) {
        String strTrim;
        strTrim = cachedProcessName;
        if (strTrim == null) {
            AbstractC16560id.A01(TAG, "Enter slow path of getProcessNameByPid");
            strTrim = "";
            try {
                File fileA0G = AnonymousClass001.A0G(AbstractC10760Rg.A0i("/proc/", "/cmdline", i));
                if (fileA0G.exists() && fileA0G.canRead()) {
                    BufferedReader bufferedReaderA0E = AnonymousClass001.A0E(fileA0G);
                    String line = bufferedReaderA0E.readLine();
                    strTrim = line != null ? line.trim() : "";
                    bufferedReaderA0E.close();
                }
            } catch (IOException e) {
                AbstractC16560id.A03(TAG, AbstractC10760Rg.A0V("Unable to get process name for pid from /proc", i), e);
            }
            cachedProcessName = strTrim;
        }
        return strTrim;
    }

    public static boolean isAppZygoteProcess(int i) {
        String processName = Application.getProcessName();
        if (processName == null) {
            processName = getProcessNameByPid(Process.myPid());
        }
        return processName.contains("_zygote");
    }

    public static boolean isIsolated() {
        return Process.isIsolated();
    }

    public static boolean isIsolatedOrAppZygoteProcess() {
        return Process.isIsolated() || isAppZygoteProcess(Process.myPid());
    }
}
