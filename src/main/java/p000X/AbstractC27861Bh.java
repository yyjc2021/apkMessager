package p000X;

import android.os.StrictMode;
import java.io.BufferedReader;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;

/* renamed from: X.1Bh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC27861Bh {
    public static final FileFilter A00 = C27871Bi.A00;

    public static final int A00(String str) throws Throwable {
        FileInputStream fileInputStream;
        InputStreamReader inputStreamReader;
        BufferedReader bufferedReader;
        int i;
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            try {
                fileInputStream = new FileInputStream(str);
                try {
                    inputStreamReader = new InputStreamReader(fileInputStream);
                    try {
                        bufferedReader = new BufferedReader(inputStreamReader);
                    } catch (IOException unused) {
                    } catch (Throwable th) {
                        th = th;
                    }
                } catch (IOException unused2) {
                } catch (Throwable th2) {
                    th = th2;
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                    throw th;
                }
                try {
                    String line = bufferedReader.readLine();
                    if (line == null || !new C03L("0-[\\d]+$").A08(line)) {
                        i = -1;
                    } else {
                        String strSubstring = line.substring(2);
                        C24750yX.A0C(strSubstring);
                        i = Integer.parseInt(strSubstring) + 1;
                    }
                    try {
                        bufferedReader.close();
                        inputStreamReader.close();
                        fileInputStream.close();
                    } catch (IOException unused3) {
                    }
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                    return i;
                } catch (IOException unused4) {
                    bufferedReader.close();
                    inputStreamReader.close();
                    fileInputStream.close();
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                    return -1;
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        bufferedReader.close();
                        inputStreamReader.close();
                        fileInputStream.close();
                    } catch (IOException unused5) {
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                        throw th;
                    }
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                    throw th;
                }
            } catch (IOException unused6) {
            }
        } catch (Throwable th4) {
            th = th4;
            fileInputStream = null;
        }
    }
}
