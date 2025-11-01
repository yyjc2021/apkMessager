package p000X;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

/* renamed from: X.1Kb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC29601Kb {
    public static int A00 = -1;

    public static int A00() throws IOException {
        int i = A00;
        if (i == -1 || i == -2) {
            File file = new File("/sys/devices/system/cpu/possible");
            if (file.exists()) {
                try {
                    BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
                    try {
                        String line = bufferedReader.readLine();
                        bufferedReader.close();
                        int iIndexOf = line.indexOf(45);
                        i = iIndexOf != -1 ? Integer.parseInt(line.substring(iIndexOf + 1)) + 1 : Integer.parseInt(line) + 1;
                    } catch (Throwable th) {
                        bufferedReader.close();
                        throw th;
                    }
                } catch (Exception unused) {
                    i = -1;
                }
            } else {
                i = -2;
            }
            A00 = i;
        }
        return i;
    }

    public static int A01(String str) throws IOException {
        File file = new File(str);
        if (!file.exists()) {
            return -2;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            try {
                String line = bufferedReader.readLine();
                bufferedReader.close();
                return Integer.parseInt(line);
            } catch (Throwable th) {
                bufferedReader.close();
                throw th;
            }
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    public static int[] A02(int i) {
        try {
            return new int[]{A01(AbstractC10760Rg.A0i("/sys/devices/system/cpu/cpu", "/cpufreq/cpuinfo_min_freq", i)), A01(AbstractC10760Rg.A0i("/sys/devices/system/cpu/cpu", "/cpufreq/cpuinfo_max_freq", i))};
        } catch (IOException unused) {
            return new int[]{-1, -1};
        }
    }
}
