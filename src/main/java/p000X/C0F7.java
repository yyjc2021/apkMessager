package p000X;

import android.os.Build;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/* renamed from: X.0F7 */
/* loaded from: classes.dex */
public abstract class C0F7 {
    public static void A00(C21070r1 c21070r1, String str) throws IOException {
        boolean z;
        int iA01;
        C04g c04gA00;
        File fileA03;
        C0v3 c0v3A05 = c21070r1.A0B;
        if (c0v3A05 == null) {
            c0v3A05 = c21070r1.A05();
        }
        C0v3 c0v3A052 = c21070r1.A0B;
        if (c0v3A052 == null) {
            c0v3A052 = c21070r1.A05();
        }
        File fileA032 = c0v3A05.A03(c0v3A052.A07);
        if (fileA032 != null) {
            String name = fileA032.getName();
            String strSubstring = name.substring(name.indexOf(45) + 1);
            C20590qA c20590qA = C20590qA.A03;
            if (c20590qA == null) {
                throw AnonymousClass001.A0P("Did you call PreviousSessionHelper.init?");
            }
            C0v3 c0v3 = c20590qA.A01;
            if (c0v3 == null || (fileA03 = c0v3.A03("")) == null) {
                z = false;
            } else {
                C20380pj c20380pj = new C20380pj(new File(fileA03, "state.txt"));
                char cA08 = c20380pj.A08();
                char cA09 = c20380pj.A09();
                if (cA08 != 'c' && cA08 != 's' && cA08 != 'r' && ((cA08 != 'f' && cA08 != 'p') || cA09 == 'i')) {
                    File file = new File(fileA03, C19740oc.A00(EnumC20320pd.CRITICAL_REPORT, EnumC22360tE.A02, "_prop.txt", 0));
                    if (file.exists()) {
                        Properties properties = new Properties();
                        try {
                            properties.load(new FileInputStream(file));
                            if ("true".equals(properties.getProperty("anr_started_in_foreground_v2", "false"))) {
                            }
                        } catch (IOException e) {
                            AbstractC23000uN.A00().C3q("PrevSessIsFadV2", e, null);
                        }
                    }
                    z = false;
                }
                z = true;
            }
            C0F8.A02.A01(c21070r1.A08, fileA032, strSubstring, str, (Build.VERSION.SDK_INT < 30 || (iA01 = c20590qA.A01()) <= 0 || (c04gA00 = C04g.A00(c21070r1.A08, iA01, false)) == null) ? -1 : c04gA00.A03(), z);
        }
    }
}
