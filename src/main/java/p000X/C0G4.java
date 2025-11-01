package p000X;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: X.0G4 */
/* loaded from: classes.dex */
public abstract class C0G4 {
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0014, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String A00(Context context) throws PackageManager.NameNotFoundException {
        int[] iArr;
        C07890Cs c07890Cs = (C07890Cs) AbstractC07800Ch.A00;
        for (String str : Arrays.asList(c07890Cs.A06, c07890Cs.A05)) {
            C071709r c071709r = C071709r.A02;
            if (AbstractC072309x.A01(context, c071709r, str)) {
                C0DN c0dnA01 = c071709r.A01(context, str, 4160);
                AbstractC072309x.A00(context, c0dnA01);
                if (c0dnA01.A02 == C0RG.A15 && c0dnA01.A01 != null && c0dnA01.A01.applicationInfo != null) {
                    PackageInfo packageInfo = c0dnA01.A01;
                    int i = packageInfo.applicationInfo.flags;
                    if ((i & 1) != 0 || (i & 128) != 0) {
                        String[] strArr = packageInfo.requestedPermissions;
                        if (strArr != null && (iArr = packageInfo.requestedPermissionsFlags) != null) {
                            Set set = c07890Cs.A0A;
                            int i2 = 0;
                            for (int i3 = 0; i3 < strArr.length && i3 < iArr.length; i3++) {
                                if (set.contains(strArr[i3])) {
                                    if ((iArr[i3] & 2) != 0) {
                                        i2++;
                                        if (set.size() == i2) {
                                            return str;
                                        }
                                    }
                                }
                            }
                            if (set.size() == i2) {
                                return str;
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    public static void A01(Context context, List list, List list2) throws PackageManager.NameNotFoundException {
        Iterator it = ((C07890Cs) AbstractC07800Ch.A00).A09.iterator();
        while (it.hasNext()) {
            C0DN c0dnA01 = C071709r.A02.A01(context, AnonymousClass001.A0h(it), 64);
            AbstractC072309x.A00(context, c0dnA01);
            if (c0dnA01.A02 == C0RG.A0Y || c0dnA01.A02 == C0RG.A0C || c0dnA01.A02 == C0RG.A15 || c0dnA01.A02 == C0RG.A0j) {
                list.add(c0dnA01.A00);
            }
            if (c0dnA01.A02 == C0RG.A15) {
                list2.add(c0dnA01.A00);
            }
        }
    }

    public static boolean A02(String str) {
        C07890Cs c07890Cs = (C07890Cs) AbstractC07800Ch.A00;
        return c07890Cs.A06.equals(str) || c07890Cs.A05.equals(str);
    }
}
