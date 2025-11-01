package p000X;

import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.util.Locale;

/* renamed from: X.3iO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC77293iO {
    public static String A00(Context context, String str) throws IOException {
        String str2;
        StringWriter stringWriter = new StringWriter();
        C08360Ew c08360Ew = new C08360Ew(stringWriter);
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            stringWriter.append((CharSequence) System.getProperty("http.agent")).append((CharSequence) " [");
            A02(stringWriter, "FBAN", str);
            C50312Jl.A00(context);
            A01(stringWriter, c08360Ew, "FBAV", C50312Jl.A00);
            A02(stringWriter, "FBPN", context.getPackageName());
            Locale locale = Locale.getDefault();
            if (locale == null) {
                locale = AbstractC69243Ex.A00;
            }
            String string = locale.toString();
            C24750yX.A0C(string);
            if (string.length() == 0) {
                string = "en_US";
            }
            A01(stringWriter, c08360Ew, "FBLC", string);
            C50312Jl.A00(context);
            A02(stringWriter, "FBBV", Integer.toString(C50312Jl.A01));
            A01(stringWriter, c08360Ew, "FBCR", telephonyManager != null ? telephonyManager.getNetworkOperatorName() : "");
            A01(stringWriter, c08360Ew, "FBMF", Build.MANUFACTURER);
            A01(stringWriter, c08360Ew, "FBBD", Build.BRAND);
            A01(stringWriter, c08360Ew, "FBDV", Build.MODEL);
            A01(stringWriter, c08360Ew, "FBSV", Build.VERSION.RELEASE);
            String[] strArr = Build.SUPPORTED_32_BIT_ABIS;
            int length = strArr.length;
            if (length > 0) {
                str2 = strArr[0];
            } else {
                strArr = Build.SUPPORTED_ABIS;
                str2 = strArr[0];
                length = strArr.length;
            }
            String str3 = length > 1 ? strArr[1] : "";
            stringWriter.append((CharSequence) "FBCA").append('/');
            c08360Ew.append((CharSequence) str2);
            stringWriter.append(':');
            c08360Ew.append((CharSequence) str3);
            stringWriter.append(';');
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            Point point = new Point(displayMetrics.widthPixels, displayMetrics.heightPixels);
            stringWriter.append((CharSequence) "FBDM").append('/').append((CharSequence) "{density=").append((CharSequence) Float.toString(displayMetrics.density)).append((CharSequence) ",width=").append((CharSequence) Integer.toString(point.x)).append((CharSequence) ",height=").append((CharSequence) Integer.toString(point.y)).append('}').append(';');
            stringWriter.append(']');
            String string2 = stringWriter.toString();
            try {
                c08360Ew.close();
                stringWriter.close();
                return string2;
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        } catch (Throwable th) {
            try {
                c08360Ew.close();
                stringWriter.close();
                throw th;
            } catch (IOException e2) {
                throw new RuntimeException(e2);
            }
        }
    }

    public static void A01(Writer writer, Writer writer2, String str, String str2) throws IOException {
        writer.append((CharSequence) str).append('/');
        writer2.append((CharSequence) str2);
        writer.append(';');
    }

    public static void A02(Writer writer, String str, String str2) throws IOException {
        writer.append((CharSequence) str).append('/').append((CharSequence) str2).append(';');
    }
}
