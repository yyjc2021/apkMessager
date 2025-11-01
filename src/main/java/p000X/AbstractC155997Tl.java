package p000X;

import android.os.StrictMode;
import com.facebook.device.resourcemonitor.DataUsageBytes;
import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.math.BigInteger;
import java.util.NoSuchElementException;
import java.util.StringTokenizer;

/* renamed from: X.7Tl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC155997Tl {
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static DataUsageBytes A00(int i, int i2) throws Throwable {
        DataUsageBytes dataUsageBytes;
        StringTokenizer stringTokenizer;
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        DataInputStream dataInputStream = null;
        try {
            try {
                DataInputStream dataInputStream2 = new DataInputStream(new FileInputStream(AnonymousClass001.A0G("/proc/net/xt_qtaguid/stats")));
                try {
                    DataUsageBytes dataUsageBytes2 = DataUsageBytes.A02;
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    try {
                        byte[] bArr = new byte[4096];
                        boolean z = true;
                        for (int i3 = dataInputStream2.read(bArr); i3 > 0; i3 = dataInputStream2.read(bArr)) {
                            int i4 = 0;
                            do {
                                char c = (char) bArr[i4];
                                if (c == '\n') {
                                    String string = sbA0k.toString();
                                    sbA0k.setLength(0);
                                    if (z) {
                                        z = false;
                                    } else {
                                        try {
                                            stringTokenizer = new StringTokenizer(string);
                                            stringTokenizer.nextToken();
                                        } catch (NoSuchElementException unused) {
                                            dataUsageBytes = dataUsageBytes2;
                                        }
                                        if (!stringTokenizer.nextToken().equalsIgnoreCase("lo")) {
                                            String strNextToken = stringTokenizer.nextToken();
                                            if ((strNextToken.equals("0x0") || new BigInteger(strNextToken.substring(2, strNextToken.length() - 8), 16).intValue() == 0) && Integer.parseInt(stringTokenizer.nextToken()) == i && Integer.parseInt(stringTokenizer.nextToken()) == i2) {
                                                long j = Long.parseLong(stringTokenizer.nextToken());
                                                stringTokenizer.nextToken();
                                                dataUsageBytes = new DataUsageBytes(j, Long.parseLong(stringTokenizer.nextToken()));
                                            } else {
                                                dataUsageBytes = dataUsageBytes2;
                                            }
                                            if (dataUsageBytes != dataUsageBytes2) {
                                                dataUsageBytes2 = new DataUsageBytes(dataUsageBytes2.A00 + dataUsageBytes.A00, dataUsageBytes2.A01 + dataUsageBytes.A01);
                                            }
                                        }
                                    }
                                } else {
                                    sbA0k.append(c);
                                }
                                i4++;
                            } while (i4 < i3);
                        }
                        try {
                            dataInputStream2.close();
                        } catch (IOException unused2) {
                        }
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                        return dataUsageBytes2;
                    } catch (IOException e) {
                        throw new C7Mm(e);
                    } catch (NumberFormatException e2) {
                        throw new C7Mm(e2);
                    }
                } catch (FileNotFoundException e3) {
                    e = e3;
                    dataInputStream = dataInputStream2;
                    throw new C7Mm(e);
                } catch (Throwable th) {
                    th = th;
                    dataInputStream = dataInputStream2;
                    try {
                        dataInputStream.close();
                    } catch (IOException unused3) {
                    }
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                if (dataInputStream != null) {
                }
                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                throw th;
            }
        } catch (FileNotFoundException e4) {
            e = e4;
        }
    }
}
