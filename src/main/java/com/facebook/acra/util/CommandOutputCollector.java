package com.facebook.acra.util;

import java.io.IOException;
import java.io.InputStreamReader;
import p000X.AnonymousClass001;

/* loaded from: classes.dex */
public class CommandOutputCollector {
    public static String collect(String... strArr) throws IOException {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        Process processStart = new ProcessBuilder(strArr).redirectErrorStream(true).start();
        try {
            if (processStart.getOutputStream() != null) {
                processStart.getOutputStream().close();
            }
            InputStreamReader inputStreamReader = new InputStreamReader(processStart.getInputStream());
            try {
                char[] cArr = new char[4096];
                while (true) {
                    int i = inputStreamReader.read(cArr, 0, 4096);
                    if (i == -1) {
                        break;
                    }
                    sbA0k.append(cArr, 0, i);
                }
                inputStreamReader.close();
                try {
                    processStart.waitFor();
                } catch (InterruptedException unused) {
                    AnonymousClass001.A16();
                }
                processStart.destroy();
                return sbA0k.toString();
            } finally {
            }
        } catch (Throwable th) {
            processStart.destroy();
            throw th;
        }
    }
}
