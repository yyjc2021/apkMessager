package p000X;

import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.build.BuildConstants;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.mapbox.mapboxsdk.BuildConfig;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;

/* renamed from: X.1Rs */
/* loaded from: classes2.dex */
public final class C31201Rs {
    public static final C28051Cd A08 = (C28051Cd) AbstractC28041Cc.A04.A06("display_metrics");
    public boolean A00;
    public InterfaceC76673fl A01;
    public final C0M4 A02;
    public final C0M4 A03;
    public final C0M4 A04;
    public final C0M4 A05;
    public final C0M4 A06;
    public final Set A07;

    public C31201Rs(C45U c45u) {
        C271918d c271918d = new C271918d((InterfaceC76673fl) null, 66026);
        this.A02 = c271918d;
        this.A03 = new C271818c(16469);
        this.A05 = new C271818c(65933);
        this.A06 = new C27801Bb((Context) c271918d.get(), 131203);
        this.A04 = new C271818c(98393);
        this.A07 = (Set) AbstractC272018e.A08(null, null, 119);
        this.A01 = c45u.BBz();
    }

    public static String A00(String str) {
        return AbstractC29281Ij.A0A(str) ? StrictModeDI.empty : AbstractC29281Ij.A05(str).replace("/", "-").replace(";", "-");
    }

    public String A01() {
        String property = System.getProperty("http.agent");
        C0M4 c0m4 = this.A02;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08((Context) c0m4.get(), null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        Object obj = this.A04.get();
        C0M4 c0m42 = this.A05;
        c0m42.get();
        String strA00 = A00(BuildConfig.VERSION_NAME);
        String packageName = ((Context) c0m4.get()).getPackageName();
        String strA002 = A00(this.A00 ? ((C1D3) this.A03.get()).A02() : Locale.getDefault().toString());
        c0m42.get();
        Integer numValueOf = Integer.valueOf(BuildConstants.A01());
        String strA003 = A00(((TelephonyManager) this.A06.get()).getNetworkOperatorName());
        String strA004 = A00(Build.MANUFACTURER);
        String strA005 = A00(Build.BRAND);
        String strA006 = A00(Build.MODEL);
        String strA007 = A00(Build.VERSION.RELEASE);
        String strA008 = A00(Build.CPU_ABI);
        String strA009 = A00(Build.CPU_ABI2);
        DisplayMetrics displayMetrics = ((Context) c0m4.get()).getResources().getDisplayMetrics();
        Point point = new Point(displayMetrics.widthPixels, displayMetrics.heightPixels);
        WindowManager windowManager = (WindowManager) ((Context) c0m4.get()).getSystemService("window");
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
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s/%s;%s/%s;%s/%s;%s/%s;%s/%s;%s/%s;%s/%s;%s/%s;%s/%s;%s/%s;%s/%s:%s;%s/%s;FB_FW/1;", "FBAN", obj, "FBAV", strA00, "FBPN", packageName, "FBLC", strA002, "FBBV", numValueOf, "FBCR", strA003, "FBMF", strA004, "FBBD", strA005, "FBDV", strA006, "FBSV", strA007, "FBCA", strA008, strA009, "FBDM", A00(sb.toString()));
        Iterator it = this.A07.iterator();
        if (!it.hasNext()) {
            return AbstractC10760Rg.A0x(property, " [", strLocaleSafe, "]");
        }
        it.next();
        throw AnonymousClass001.A0R("getName");
    }
}
