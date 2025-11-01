package p000X;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public final class JPH {
    public Context A00;

    public static final Integer A00(JPH jph, String str) {
        List listA0N;
        try {
            PackageInfo packageInfo = Build.VERSION.SDK_INT >= 33 ? jph.A00.getPackageManager().getPackageInfo(str, PackageManager.PackageInfoFlags.of(0L)) : jph.A00.getPackageManager().getPackageInfo(str, 128);
            C39705ItX.A00.mo3i("CompanionAppVersionGating", AbstractC10760Rg.A0x("packageName=", str, " | versionName=", packageInfo.versionName));
            String str2 = packageInfo.versionName;
            if (str2 != null && (listA0N = AbstractC18130li.A0N(str2, new String[]{"."}, 0)) != null) {
                ArrayList arrayListA1R = AnonymousClass177.A1R(listA0N);
                Iterator it = listA0N.iterator();
                while (it.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(it);
                    AnonymousClass001.A1J(arrayListA1R, strA0h.length() == 0 ? 0 : Integer.parseInt(strA0h));
                }
                return (Integer) AbstractC12100Xa.A0V(arrayListA1R);
            }
        } catch (PackageManager.NameNotFoundException | NumberFormatException unused) {
        }
        return null;
    }
}
