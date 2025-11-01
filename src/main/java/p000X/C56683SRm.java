package p000X;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;

/* renamed from: X.SRm, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56683SRm extends AbstractC56687SRq {
    public static boolean A05;
    public C58422TEq A00;
    public Object A01;
    public String A02;
    public boolean A03;
    public AdvertisingIdClient.Info A04;

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r13v0 X.SRm) */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0034 A[Catch: all -> 0x0158, TryCatch #4 {, blocks: (B:3:0x0001, B:5:0x000b, B:6:0x0011, B:13:0x002f, B:15:0x0034, B:16:0x0036, B:18:0x003d, B:19:0x004a, B:76:0x0144, B:75:0x0143, B:77:0x0152, B:8:0x001b, B:10:0x001f, B:11:0x0028, B:78:0x0154, B:20:0x004b, B:23:0x0052, B:25:0x0069, B:27:0x0078, B:28:0x0082, B:29:0x0087, B:34:0x0091, B:35:0x009d, B:42:0x00be, B:44:0x00d0, B:46:0x00d2, B:48:0x00da, B:50:0x00dc, B:52:0x00e2, B:53:0x00ef, B:65:0x011a, B:64:0x0119, B:66:0x0123, B:67:0x012f, B:36:0x00a2, B:39:0x00ac, B:41:0x00b0, B:69:0x0131, B:70:0x013d, B:55:0x00f1, B:57:0x0104, B:58:0x010c, B:59:0x010e, B:61:0x0110), top: B:89:0x0001, inners: #0, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003d A[Catch: all -> 0x0158, TryCatch #4 {, blocks: (B:3:0x0001, B:5:0x000b, B:6:0x0011, B:13:0x002f, B:15:0x0034, B:16:0x0036, B:18:0x003d, B:19:0x004a, B:76:0x0144, B:75:0x0143, B:77:0x0152, B:8:0x001b, B:10:0x001f, B:11:0x0028, B:78:0x0154, B:20:0x004b, B:23:0x0052, B:25:0x0069, B:27:0x0078, B:28:0x0082, B:29:0x0087, B:34:0x0091, B:35:0x009d, B:42:0x00be, B:44:0x00d0, B:46:0x00d2, B:48:0x00da, B:50:0x00dc, B:52:0x00e2, B:53:0x00ef, B:65:0x011a, B:64:0x0119, B:66:0x0123, B:67:0x012f, B:36:0x00a2, B:39:0x00ac, B:41:0x00b0, B:69:0x0131, B:70:0x013d, B:55:0x00f1, B:57:0x0104, B:58:0x010c, B:59:0x010e, B:61:0x0110), top: B:89:0x0001, inners: #0, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d0 A[Catch: all -> 0x0141, DONT_GENERATE, TryCatch #0 {, blocks: (B:20:0x004b, B:23:0x0052, B:25:0x0069, B:27:0x0078, B:28:0x0082, B:29:0x0087, B:34:0x0091, B:35:0x009d, B:42:0x00be, B:44:0x00d0, B:46:0x00d2, B:48:0x00da, B:50:0x00dc, B:52:0x00e2, B:53:0x00ef, B:65:0x011a, B:64:0x0119, B:66:0x0123, B:67:0x012f, B:36:0x00a2, B:39:0x00ac, B:41:0x00b0, B:69:0x0131, B:70:0x013d, B:55:0x00f1, B:57:0x0104, B:58:0x010c, B:59:0x010e, B:61:0x0110), top: B:86:0x004b, outer: #4, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d2 A[Catch: all -> 0x0141, TryCatch #0 {, blocks: (B:20:0x004b, B:23:0x0052, B:25:0x0069, B:27:0x0078, B:28:0x0082, B:29:0x0087, B:34:0x0091, B:35:0x009d, B:42:0x00be, B:44:0x00d0, B:46:0x00d2, B:48:0x00da, B:50:0x00dc, B:52:0x00e2, B:53:0x00ef, B:65:0x011a, B:64:0x0119, B:66:0x0123, B:67:0x012f, B:36:0x00a2, B:39:0x00ac, B:41:0x00b0, B:69:0x0131, B:70:0x013d, B:55:0x00f1, B:57:0x0104, B:58:0x010c, B:59:0x010e, B:61:0x0110), top: B:86:0x004b, outer: #4, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0144 A[Catch: all -> 0x0158, TryCatch #4 {, blocks: (B:3:0x0001, B:5:0x000b, B:6:0x0011, B:13:0x002f, B:15:0x0034, B:16:0x0036, B:18:0x003d, B:19:0x004a, B:76:0x0144, B:75:0x0143, B:77:0x0152, B:8:0x001b, B:10:0x001f, B:11:0x0028, B:78:0x0154, B:20:0x004b, B:23:0x0052, B:25:0x0069, B:27:0x0078, B:28:0x0082, B:29:0x0087, B:34:0x0091, B:35:0x009d, B:42:0x00be, B:44:0x00d0, B:46:0x00d2, B:48:0x00da, B:50:0x00dc, B:52:0x00e2, B:53:0x00ef, B:65:0x011a, B:64:0x0119, B:66:0x0123, B:67:0x012f, B:36:0x00a2, B:39:0x00ac, B:41:0x00b0, B:69:0x0131, B:70:0x013d, B:55:0x00f1, B:57:0x0104, B:58:0x010c, B:59:0x010e, B:61:0x0110), top: B:89:0x0001, inners: #0, #8 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final synchronized AdvertisingIdClient.Info A00(C56683SRm c56683SRm) {
        AdvertisingIdClient.Info info;
        String str;
        boolean zA02;
        String str2;
        String strA01;
        Future futureSubmit;
        synchronized (c56683SRm) {
            C58422TEq c58422TEq = c56683SRm.A00;
            if (c58422TEq.A00(1000L)) {
                c58422TEq.A00 = SystemClock.elapsedRealtime();
                try {
                    info = AdvertisingIdClient.A00(((TVA) c56683SRm).A00.A00);
                } catch (IllegalStateException unused) {
                    TVA.A0F(c56683SRm, "IllegalStateException getting Ad Id Info. If you would like to see Audience reports, please ensure that you have added '<meta-data android:name=\"com.google.android.gms.version\" android:value=\"@integer/google_play_services_version\" />' to your application manifest file. See http://goo.gl/naFqQk for details.", 5);
                    info = null;
                    AdvertisingIdClient.Info info2 = c56683SRm.A04;
                    if (info != null) {
                    }
                    if (!TextUtils.isEmpty(str)) {
                    }
                    c56683SRm.A04 = info;
                    return c56683SRm.A04;
                } catch (Exception e) {
                    if (!A05) {
                        A05 = true;
                        c56683SRm.A0J("Error getting advertiser id", e);
                    }
                    info = null;
                    AdvertisingIdClient.Info info22 = c56683SRm.A04;
                    if (info != null) {
                    }
                    if (!TextUtils.isEmpty(str)) {
                    }
                    c56683SRm.A04 = info;
                    return c56683SRm.A04;
                }
                AdvertisingIdClient.Info info222 = c56683SRm.A04;
                str = info != null ? info.A00 : null;
                if (!TextUtils.isEmpty(str)) {
                    C56679SRi c56679SRi = ((TVA) c56683SRm).A00.A08;
                    TRs.A01(c56679SRi);
                    String strA0O = c56679SRi.A0O();
                    synchronized (c56683SRm.A01) {
                        if (!c56683SRm.A03) {
                            String str3 = null;
                            try {
                                Context context = ((TVA) c56683SRm).A00.A00;
                                FileInputStream fileInputStreamOpenFileInput = context.openFileInput("gaClientIdData");
                                byte[] bArr = new byte[128];
                                int i = fileInputStreamOpenFileInput.read(bArr, 0, 128);
                                if (fileInputStreamOpenFileInput.available() > 0) {
                                    TVA.A0F(c56683SRm, "Hash file seems corrupted, deleting it.", 5);
                                    fileInputStreamOpenFileInput.close();
                                    context.deleteFile("gaClientIdData");
                                } else if (i <= 0) {
                                    TVA.A0F(c56683SRm, "Hash file is empty.", 2);
                                    fileInputStreamOpenFileInput.close();
                                } else {
                                    String str4 = new String(bArr, 0, i);
                                    try {
                                        fileInputStreamOpenFileInput.close();
                                    } catch (FileNotFoundException unused2) {
                                    } catch (IOException e2) {
                                        e = e2;
                                        str3 = str4;
                                        c56683SRm.A0J("Error reading Hash file, deleting it", e);
                                        ((TVA) c56683SRm).A00.A00.deleteFile("gaClientIdData");
                                        c56683SRm.A02 = str3;
                                        c56683SRm.A03 = true;
                                        strA01 = A01(AbstractC56687SRq.A06(String.valueOf(str), strA0O));
                                        if (TextUtils.isEmpty(strA01)) {
                                        }
                                    }
                                    str3 = str4;
                                }
                            } catch (FileNotFoundException unused3) {
                            } catch (IOException e3) {
                                e = e3;
                            }
                            c56683SRm.A02 = str3;
                            c56683SRm.A03 = true;
                        } else if (TextUtils.isEmpty(c56683SRm.A02)) {
                            if (info222 == null || (str2 = info222.A00) == null) {
                                zA02 = c56683SRm.A02(AbstractC56687SRq.A06(String.valueOf(str), strA0O));
                                if (zA02) {
                                    TVA.A0F(c56683SRm, "Failed to reset client id on adid change. Not using adid", 6);
                                    info = new AdvertisingIdClient.Info("", false);
                                }
                            } else {
                                c56683SRm.A02 = A01(AbstractC56687SRq.A06(String.valueOf(str2), strA0O));
                            }
                        }
                        strA01 = A01(AbstractC56687SRq.A06(String.valueOf(str), strA0O));
                        if (TextUtils.isEmpty(strA01)) {
                            String str5 = c56683SRm.A02;
                            if (!strA01.equals(str5)) {
                                if (!TextUtils.isEmpty(str5)) {
                                    TVA.A0F(c56683SRm, "Resetting the client id because Advertising Id changed.", 2);
                                    C56679SRi c56679SRi2 = ((TVA) c56683SRm).A00.A08;
                                    TRs.A01(c56679SRi2);
                                    synchronized (c56679SRi2) {
                                        c56679SRi2.A01 = null;
                                        C58400TDc c58400TDcA0A = TVA.A0A(c56679SRi2);
                                        CallableC59791Txj callableC59791Txj = new CallableC59791Txj(c56679SRi2);
                                        if (Thread.currentThread() instanceof C55186Rc8) {
                                            FutureTask futureTask = new FutureTask(callableC59791Txj);
                                            futureTask.run();
                                            futureSubmit = futureTask;
                                        } else {
                                            futureSubmit = c58400TDcA0A.A02.submit(callableC59791Txj);
                                        }
                                        c56679SRi2.A00 = futureSubmit;
                                    }
                                    strA0O = c56679SRi2.A0O();
                                    c56683SRm.A0H("New client Id", strA0O);
                                }
                                zA02 = c56683SRm.A02(AbstractC56687SRq.A06(String.valueOf(str), strA0O));
                                if (zA02) {
                                }
                            }
                        } else {
                            TVA.A0F(c56683SRm, "Failed to reset client id on adid change. Not using adid", 6);
                            info = new AdvertisingIdClient.Info("", false);
                        }
                    }
                }
                c56683SRm.A04 = info;
            }
        }
        return c56683SRm.A04;
    }

    public static String A01(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest;
        int i = 0;
        while (true) {
            if (i >= 2) {
                messageDigest = null;
                break;
            }
            try {
                messageDigest = MessageDigest.getInstance("MD5");
            } catch (NoSuchAlgorithmException unused) {
            }
            if (messageDigest != null) {
                break;
            }
            i++;
        }
        if (messageDigest == null) {
            return null;
        }
        return String.format(Locale.US, "%032X", new BigInteger(1, messageDigest.digest(str.getBytes())));
    }

    private final boolean A02(String str) throws NoSuchAlgorithmException, IOException {
        try {
            String strA01 = A01(str);
            TVA.A0F(this, "Storing hashed adid.", 2);
            FileOutputStream fileOutputStreamOpenFileOutput = ((TVA) this).A00.A00.openFileOutput("gaClientIdData", 0);
            fileOutputStreamOpenFileOutput.write(strA01.getBytes());
            fileOutputStreamOpenFileOutput.close();
            this.A02 = strA01;
            return true;
        } catch (IOException e) {
            A0K("Error creating hash file", e);
            return false;
        }
    }
}
