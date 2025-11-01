package p000X;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.os.Build;
import android.util.Base64;
import com.facebook.common.dextricks.Constants;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.util.List;

/* renamed from: X.04g, reason: invalid class name */
/* loaded from: classes.dex */
public final class C04g {
    public String A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final long A05;
    public final long A06;
    public final long A07;
    public final String A08;
    public final String A09;
    public final boolean A0A;

    public static C04g A00(Context context, int i, boolean z) {
        ApplicationExitInfo applicationExitInfo;
        ActivityManager activityManager = (ActivityManager) context.getSystemService(ActivityManager.class);
        if (activityManager == null) {
            return null;
        }
        String packageName = context.getPackageName();
        if (i == -1) {
            i = 0;
        }
        List<ApplicationExitInfo> historicalProcessExitReasons = activityManager.getHistoricalProcessExitReasons(packageName, i, 1);
        if (historicalProcessExitReasons == null || historicalProcessExitReasons.isEmpty() || (applicationExitInfo = historicalProcessExitReasons.get(0)) == null) {
            return null;
        }
        return new C04g(applicationExitInfo, ActivityManager.isLowMemoryKillReportSupported(), z);
    }

    public int A01() {
        return this.A01;
    }

    public int A02() {
        return this.A02;
    }

    public int A03() {
        return this.A03;
    }

    public int A04() {
        return this.A04;
    }

    public long A05() {
        return this.A05;
    }

    public long A06() {
        return this.A06;
    }

    public long A07() {
        return this.A07;
    }

    public String A08() {
        return this.A08;
    }

    public String A09() {
        return this.A09;
    }

    public String A0A() {
        return this.A00;
    }

    public boolean A0B() {
        return this.A0A;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C04g(ApplicationExitInfo applicationExitInfo, boolean z, boolean z2) {
        String strSubstring;
        InputStream traceInputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        String string;
        int iIndexOf;
        int iIndexOf2;
        this.A02 = applicationExitInfo.getPid();
        this.A08 = applicationExitInfo.getDescription();
        int reason = applicationExitInfo.getReason();
        this.A03 = reason;
        this.A04 = applicationExitInfo.getStatus();
        this.A01 = applicationExitInfo.getImportance();
        this.A07 = applicationExitInfo.getTimestamp();
        this.A0A = z;
        this.A05 = applicationExitInfo.getPss();
        this.A06 = applicationExitInfo.getRss();
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        if (Build.VERSION.SDK_INT == 30 || (iIndexOf = (string = applicationExitInfo.toString()).indexOf("subreason=")) == -1) {
            strSubstring = null;
        } else {
            int iIndexOf3 = string.indexOf(" status=", iIndexOf);
            int i = iIndexOf + 10;
            strSubstring = iIndexOf3 == -1 ? string.substring(i) : string.substring(i, iIndexOf3);
            int iIndexOf4 = strSubstring.indexOf(40);
            if (iIndexOf4 != -1 && (iIndexOf2 = strSubstring.indexOf(41, iIndexOf4)) != -1) {
                strSubstring = strSubstring.substring(iIndexOf4 + 1, iIndexOf2);
            }
        }
        this.A09 = strSubstring;
        if (z2) {
            try {
                traceInputStream = applicationExitInfo.getTraceInputStream();
            } catch (Throwable th) {
                th = th;
            }
            if (traceInputStream != null) {
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream(131072);
                } catch (Throwable th2) {
                    th = th2;
                    byteArrayOutputStream = null;
                }
                try {
                    byte[] bArr = new byte[Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET];
                    while (true) {
                        int i2 = traceInputStream.read(bArr);
                        if (i2 <= 0) {
                            break;
                        } else {
                            byteArrayOutputStream.write(bArr, 0, i2);
                        }
                    }
                    byteArrayOutputStream2 = byteArrayOutputStream;
                    traceInputStream.close();
                    if (byteArrayOutputStream2.size() == 0) {
                        if (reason == 5) {
                            this.A00 = Base64.encodeToString(byteArrayOutputStream2.toByteArray(), 2);
                            return;
                        }
                        try {
                            this.A00 = byteArrayOutputStream2.toString(StandardCharsets.UTF_8.name());
                        } catch (UnsupportedEncodingException e) {
                            C18960nH.A0H("AppExitInfo", "Error encoding trace", e);
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        try {
                            traceInputStream.close();
                        } catch (Throwable th4) {
                            th = th4;
                            byteArrayOutputStream2 = byteArrayOutputStream;
                            C18960nH.A0H("AppExitInfo", "Error reading from trace stream", th);
                            if (byteArrayOutputStream2 == null) {
                                return;
                            }
                            if (byteArrayOutputStream2.size() == 0) {
                            }
                        }
                    } catch (Throwable th5) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th5);
                    }
                    throw th;
                }
            }
        }
    }
}
