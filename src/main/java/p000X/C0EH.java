package p000X;

import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.os.DeadSystemException;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.Locale;
import java.util.Map;

/* renamed from: X.0EH, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0EH {
    public final Context A00;
    public final C0DM A01;
    public final String A02;
    public final String A03;
    public final String A04;

    private String A00(String str) {
        String string;
        String str2;
        if (str != null) {
            int length = str.length();
            StringBuilder sb = new StringBuilder(length);
            for (int i = 0; i < length; i++) {
                char cCharAt = str.charAt(i);
                if (cCharAt == '&') {
                    str2 = "&amp;";
                } else if (cCharAt < ' ' || cCharAt > '~') {
                    sb.append("&#");
                    sb.append(Integer.toString(cCharAt));
                    str2 = ";";
                } else {
                    sb.append(cCharAt);
                }
                sb.append(str2);
            }
            string = sb.toString();
        } else {
            string = "";
        }
        return string.replace("/", "-").replace(";", "-");
    }

    public String A01() {
        boolean zHasSystemFeature;
        String str = this.A04;
        if (str != null) {
            return str;
        }
        String str2 = this.A02;
        C0DM c0dm = this.A01;
        String str3 = c0dm.A01;
        String str4 = c0dm.A00;
        String string = "{density=0,width=0,height=0}";
        try {
            if (Build.VERSION.SDK_INT < 31 || this.A00.isUiContext()) {
                Context context = this.A00;
                DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                Point point = new Point(displayMetrics.widthPixels, displayMetrics.heightPixels);
                WindowManager windowManager = (WindowManager) C071709r.A02.A02(context, WindowManager.class, "window");
                if (windowManager != null && windowManager.getDefaultDisplay() != null) {
                    windowManager.getDefaultDisplay().getSize(point);
                }
                StringBuilder sb = new StringBuilder();
                sb.append("{density=");
                sb.append(displayMetrics.density);
                sb.append(",width=");
                sb.append(point.x);
                sb.append(",height=");
                sb.append(point.y);
                sb.append("}");
                string = sb.toString();
            }
        } catch (RuntimeException e) {
            if (!(e.getCause() instanceof DeadSystemException)) {
                throw e;
            }
        }
        String strA00 = A00(string);
        String string2 = this.A03;
        if (string2 == null) {
            string2 = Locale.getDefault().toString();
        }
        String str5 = String.format(null, "%s/%s;%s/%s;%s/%s;%s/%s;%s/%s;", "FBAN", str2, "FBAV", str3, "FBBV", str4, "FBDM", strA00, "FBLC", A00(string2));
        C071709r c071709r = C071709r.A02;
        Context context2 = this.A00;
        TelephonyManager telephonyManager = (TelephonyManager) c071709r.A02(context2, TelephonyManager.class, "phone");
        String strA002 = A00(telephonyManager != null ? telephonyManager.getNetworkOperatorName() : "");
        String strA003 = A00(Build.MANUFACTURER);
        String strA004 = A00(Build.BRAND);
        String packageName = context2.getPackageName();
        String strA005 = A00(Build.MODEL);
        String strA006 = A00(Build.VERSION.RELEASE);
        try {
            zHasSystemFeature = context2.getPackageManager().hasSystemFeature("android.hardware.ram.low");
        } catch (Exception unused) {
            zHasSystemFeature = false;
        }
        return AbstractC10760Rg.A13("[", str5, String.format(null, "%s/%s;%s/%s;%s/%s;%s/%s;%s/%s;%s/%s;%s/%s;", "FBCR", strA002, "FBMF", strA003, "FBBD", strA004, "FBPN", packageName, "FBDV", strA005, "FBSV", strA006, "FBLR", A00(zHasSystemFeature ? ConstantsKt.CAMERA_ID_BACK : ConstantsKt.CAMERA_ID_FRONT)), String.format(null, "%s/%s;", "FBBK", ConstantsKt.CAMERA_ID_BACK), String.format(null, "%s/%s:%s;", "FBCA", A00(Build.CPU_ABI), A00(Build.CPU_ABI2)), "]");
    }

    public C0EH(Context context, C0DM c0dm, String str, String str2, Map map) {
        this.A00 = context;
        this.A01 = c0dm;
        this.A02 = str;
        this.A04 = map != null ? (String) map.get("User-Agent") : null;
        this.A03 = str2;
    }
}
