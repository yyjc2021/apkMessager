package p000X;

import com.meta.wearable.warp.core.utils.logging.WarpLog;
import java.util.List;

/* renamed from: X.Jl9, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41650Jl9 {
    public static final C41650Jl9 A00 = new C41650Jl9();

    public final boolean A00(String str, String str2) {
        C24750yX.A0G(str, 0);
        List listA0N = AbstractC18130li.A0N(str, new String[]{"."}, 0);
        List listA0w = C18O.A0w(str2, ".", 0);
        if (!C18N.A0w(listA0N, 0).equals("eng")) {
            if (listA0N.size() != listA0w.size()) {
                WarpLog.Companion companion = WarpLog.Companion;
                companion.m486w("VersionChecker", "version string is not in the correct length/format", (Throwable) null);
                companion.m478d("VersionChecker", AbstractC10760Rg.A1D("Setting versionUpgradeRequired = ", true));
                return true;
            }
            for (int i = 0; i < listA0N.size() && i < listA0w.size() && Long.parseLong(C18N.A0w(listA0N, i)) <= Long.parseLong(C18N.A0w(listA0w, i)); i++) {
                try {
                    if (Long.parseLong(C18N.A0w(listA0N, i)) < Long.parseLong(C18N.A0w(listA0w, i))) {
                        WarpLog.Companion.m478d("VersionChecker", AbstractC10760Rg.A1D("Setting versionUpgradeRequired = ", true));
                        return true;
                    }
                } catch (NumberFormatException e) {
                    WarpLog.Companion companion2 = WarpLog.Companion;
                    companion2.m480e("VersionChecker", "Error parsing version string, invalid format", e);
                    companion2.m478d("VersionChecker", AbstractC10760Rg.A1D("Setting versionUpgradeRequired = ", true));
                    return true;
                }
            }
        }
        return false;
    }
}
