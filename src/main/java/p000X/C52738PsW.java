package p000X;

import android.content.Context;
import android.util.Pair;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipInputStream;
import redex.C$StoreFenceHelper;

/* renamed from: X.PsW, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52738PsW {
    public QYF A00;

    /* JADX WARN: Removed duplicated region for block: B:12:0x0044 A[Catch: FileNotFoundException -> 0x004b, PHI: r4
      0x0044: PHI (r4v15 java.io.File) = (r4v14 java.io.File), (r4v16 java.io.File), (r4v17 java.io.File) binds: [B:7:0x001a, B:9:0x002e, B:11:0x0042] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #11 {FileNotFoundException -> 0x004b, blocks: (B:6:0x0007, B:8:0x001c, B:10:0x0030, B:12:0x0044), top: B:134:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f0 A[Catch: Exception -> 0x01ef, all -> 0x0261, TryCatch #2 {Exception -> 0x01ef, blocks: (B:14:0x004e, B:15:0x0068, B:17:0x0071, B:20:0x0080, B:22:0x008c, B:24:0x0094, B:26:0x009c, B:28:0x00ad, B:30:0x00b9, B:32:0x00c5, B:34:0x00d3, B:36:0x00d7, B:38:0x00db, B:39:0x00e8, B:40:0x00ec, B:42:0x00f0, B:44:0x00f4, B:46:0x0116, B:47:0x012d, B:48:0x0133, B:50:0x0137, B:52:0x013b, B:53:0x014a, B:54:0x0155, B:56:0x0159, B:58:0x015d, B:59:0x0170, B:62:0x017e, B:76:0x01e5, B:65:0x0189, B:69:0x01cb, B:70:0x01ce, B:72:0x01d7, B:73:0x01da, B:75:0x01dc), top: B:119:0x004e, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0116 A[Catch: Exception -> 0x01ef, all -> 0x0261, TryCatch #2 {Exception -> 0x01ef, blocks: (B:14:0x004e, B:15:0x0068, B:17:0x0071, B:20:0x0080, B:22:0x008c, B:24:0x0094, B:26:0x009c, B:28:0x00ad, B:30:0x00b9, B:32:0x00c5, B:34:0x00d3, B:36:0x00d7, B:38:0x00db, B:39:0x00e8, B:40:0x00ec, B:42:0x00f0, B:44:0x00f4, B:46:0x0116, B:47:0x012d, B:48:0x0133, B:50:0x0137, B:52:0x013b, B:53:0x014a, B:54:0x0155, B:56:0x0159, B:58:0x015d, B:59:0x0170, B:62:0x017e, B:76:0x01e5, B:65:0x0189, B:69:0x01cb, B:70:0x01ce, B:72:0x01d7, B:73:0x01da, B:75:0x01dc), top: B:119:0x004e, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C5NP A00(Context context, String str, String str2) throws IOException {
        C5NP c5np;
        String message;
        Ph3 ph3;
        QYF qyf;
        QYF qyf2;
        File fileA0F;
        File fileA0G;
        QYF qyf3;
        InputStream gZIPInputStream;
        QYF qyf4;
        QYF qyf5;
        C5NP c5npA02;
        HttpURLConnection httpURLConnection = null;
        if (str2 != null && (qyf5 = this.A00) != null) {
            try {
                File fileA00 = QYF.A00(qyf5);
                Ph3 ph32 = Ph3.JSON;
                File fileA0F2 = AnonymousClass001.A0F(fileA00, QYF.A01(ph32, str, false));
                if (!fileA0F2.exists()) {
                    fileA0F2 = AnonymousClass001.A0F(QYF.A00(qyf5), QYF.A01(Ph3.ZIP, str, false));
                    if (!fileA0F2.exists()) {
                        fileA0F2 = AnonymousClass001.A0F(QYF.A00(qyf5), QYF.A01(Ph3.GZIP, str, false));
                        if (fileA0F2.exists()) {
                            FileInputStream fileInputStream = new FileInputStream(fileA0F2);
                            if (fileA0F2.getAbsolutePath().endsWith(".zip")) {
                                ph32 = Ph3.ZIP;
                            } else if (fileA0F2.getAbsolutePath().endsWith(".gz")) {
                                ph32 = Ph3.GZIP;
                            }
                            fileA0F2.getAbsolutePath();
                            Pair pairA0e = AbstractC36435HSq.A0e(ph32, fileInputStream);
                            Ph3 ph33 = (Ph3) pairA0e.first;
                            InputStream inputStream = (InputStream) pairA0e.second;
                            int iOrdinal = ph33.ordinal();
                            if (iOrdinal == 1) {
                                c5npA02 = AbstractC54061QnR.A02(context, str2, new ZipInputStream(inputStream));
                            } else if (iOrdinal != 2) {
                                c5npA02 = AbstractC54061QnR.A03(inputStream, str2);
                            } else {
                                try {
                                    c5npA02 = AbstractC54061QnR.A03(new GZIPInputStream(inputStream), str2);
                                } catch (IOException e) {
                                    c5npA02 = new C5NP((Throwable) e);
                                }
                            }
                            Object obj = c5npA02.A00;
                            if (obj != null) {
                                return new C5NP(obj);
                            }
                        }
                    }
                }
            } catch (FileNotFoundException unused) {
            }
        }
        try {
            try {
                HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL(str).openConnection();
                httpURLConnection2.setRequestMethod("GET");
                C0F9.A02(httpURLConnection2, 826277727);
                httpURLConnection = httpURLConnection2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (httpURLConnection2.getResponseCode() / 100 == 2) {
                    C0FV c0fvA00 = C0F9.A00(httpURLConnection2, 414090128);
                    String contentType = httpURLConnection2.getContentType();
                    if (contentType == null) {
                        contentType = "application/json";
                    }
                    if (contentType.contains(C18M.A00(159)) || contentType.contains("application/x-zip") || contentType.contains("application/x-zip-compressed") || str.split("\\?")[0].endsWith(".lottie")) {
                        ph3 = Ph3.ZIP;
                        c5np = (str2 == null || (qyf = this.A00) == null) ? AbstractC54061QnR.A02(context, null, new ZipInputStream(c0fvA00)) : AbstractC54061QnR.A02(context, str, new ZipInputStream(new FileInputStream(qyf.A02(ph3, c0fvA00, str))));
                    } else if (contentType.contains(AnonymousClass000.A00(289)) || contentType.contains(C18M.A00(949)) || str.split("\\?")[0].endsWith(".tgs")) {
                        ph3 = Ph3.GZIP;
                        if (str2 == null || (qyf3 = this.A00) == null) {
                            c5np = AbstractC54061QnR.A03(new GZIPInputStream(c0fvA00), null);
                        } else {
                            gZIPInputStream = new GZIPInputStream(new FileInputStream(qyf3.A02(ph3, c0fvA00, str)));
                            c5np = AbstractC54061QnR.A03(gZIPInputStream, str);
                            if (c5np.A00 != null && (qyf2 = this.A00) != null) {
                                fileA0F = AnonymousClass001.A0F(QYF.A00(qyf2), QYF.A01(ph3, str, true));
                                fileA0G = AnonymousClass001.A0G(fileA0F.getAbsolutePath().replace(".temp", ""));
                                if (!fileA0F.renameTo(fileA0G)) {
                                    QSc.A00(AbstractC10760Rg.A12("Unable to rename cache file ", fileA0F.getAbsolutePath(), " to ", fileA0G.getAbsolutePath(), "."));
                                }
                            }
                        }
                    } else {
                        ph3 = Ph3.JSON;
                        if (str2 == null || (qyf4 = this.A00) == null) {
                            c5np = AbstractC54061QnR.A03(c0fvA00, null);
                        } else {
                            gZIPInputStream = new FileInputStream(qyf4.A02(ph3, c0fvA00, str).getAbsolutePath());
                            c5np = AbstractC54061QnR.A03(gZIPInputStream, str);
                            if (c5np.A00 != null) {
                                fileA0F = AnonymousClass001.A0F(QYF.A00(qyf2), QYF.A01(ph3, str, true));
                                fileA0G = AnonymousClass001.A0G(fileA0F.getAbsolutePath().replace(".temp", ""));
                                if (!fileA0F.renameTo(fileA0G)) {
                                }
                            }
                        }
                    }
                    if (str2 != null) {
                        if (c5np.A00 != null) {
                        }
                    }
                } else {
                    try {
                        try {
                        } catch (IOException e2) {
                            QSc.A01("get error failed ", e2);
                            message = e2.getMessage();
                        }
                    } catch (IOException unused2) {
                    }
                    if (httpURLConnection2.getResponseCode() / 100 == 2) {
                        message = null;
                    } else {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("Unable to fetch ");
                        sbA0k.append(httpURLConnection2.getURL());
                        sbA0k.append(". Failed with ");
                        sbA0k.append(httpURLConnection2.getResponseCode());
                        sbA0k.append("\n");
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection2.getErrorStream()));
                        StringBuilder sbA0k2 = AnonymousClass001.A0k();
                        while (true) {
                            try {
                                String line = bufferedReader.readLine();
                                if (line != null) {
                                    sbA0k2.append(line);
                                    sbA0k2.append('\n');
                                } else {
                                    try {
                                        break;
                                    } catch (Exception unused3) {
                                    }
                                }
                            } finally {
                                try {
                                    bufferedReader.close();
                                } catch (Exception unused4) {
                                }
                            }
                        }
                        AnonymousClass001.A1H(sbA0k, sbA0k2);
                        message = sbA0k.toString();
                    }
                    c5np = new C5NP((Throwable) AnonymousClass001.A0L(message));
                }
            } catch (Exception e3) {
                c5np = new C5NP((Throwable) e3);
                if (0 == 0) {
                    return c5np;
                }
            }
            try {
                httpURLConnection.disconnect();
                return c5np;
            } catch (IOException e4) {
                QSc.A01("LottieFetchResult close failed ", e4);
                return c5np;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                try {
                    httpURLConnection.disconnect();
                    throw th;
                } catch (IOException e5) {
                    QSc.A01("LottieFetchResult close failed ", e5);
                    throw th;
                }
            }
            throw th;
        }
    }
}
