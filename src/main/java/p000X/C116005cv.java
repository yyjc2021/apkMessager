package p000X;

import com.facebook.http.historical.NetworkInfoMap;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.5cv */
/* loaded from: classes4.dex */
public final class C116005cv {
    public String A00;
    public String A01;

    public void A00(List list) throws Throwable {
        BufferedWriter bufferedWriter = null;
        try {
            try {
                try {
                    String str = this.A00;
                    File file = new File(str);
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    File file2 = new File(str, this.A01);
                    if (!file2.exists()) {
                        file2.createNewFile();
                    }
                    BufferedWriter bufferedWriter2 = new BufferedWriter(new FileWriter(file2));
                    try {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            bufferedWriter2.write(AbstractC10760Rg.A0Z((String) it.next(), "\n"));
                        }
                        bufferedWriter2.flush();
                        bufferedWriter2.close();
                    } catch (IOException | NullPointerException | SecurityException unused) {
                        bufferedWriter = bufferedWriter2;
                        NetworkInfoMap networkInfoMap = NetworkInfoMap.A08;
                        if (bufferedWriter != null) {
                            bufferedWriter.close();
                        }
                    } catch (Throwable th) {
                        th = th;
                        bufferedWriter = bufferedWriter2;
                        try {
                            bufferedWriter.close();
                            throw th;
                        } catch (IOException unused2) {
                            NetworkInfoMap networkInfoMap2 = NetworkInfoMap.A08;
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (bufferedWriter != null) {
                    }
                    throw th;
                }
            } catch (IOException | NullPointerException | SecurityException unused3) {
            }
        } catch (IOException unused4) {
            NetworkInfoMap networkInfoMap3 = NetworkInfoMap.A08;
        }
    }
}
