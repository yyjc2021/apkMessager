package p000X;

import android.os.Build;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

/* renamed from: X.7aF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC157567aF {
    public static boolean A00() {
        String str;
        try {
            List<C116975eZ> listA04 = C116805eG.A04("video/av01", false, false);
            if (listA04 != null) {
                for (C116975eZ c116975eZ : listA04) {
                    if (c116975eZ != null && (str = c116975eZ.A03) != null && str.equals("c2.android.av1-dav1d.decoder")) {
                        return true;
                    }
                }
            }
        } catch (C52280Pjn e) {
            AbstractC103564sq.A03("AV1Helper", "Failed to query AV1 decoders on device with exception %s.", e.getMessage());
        }
        return false;
    }

    public static boolean A01(HashMap map, boolean z) {
        String str;
        if (!z) {
            return false;
        }
        try {
            List<C116975eZ> listA04 = C116805eG.A04("video/av01", false, false);
            if (listA04 == null) {
                return false;
            }
            for (C116975eZ c116975eZ : listA04) {
                if (c116975eZ != null && (str = c116975eZ.A03) != null && !c116975eZ.A07 && c116975eZ.A05) {
                    if (map == null || map.isEmpty()) {
                        return true;
                    }
                    String lowerCase = str.toLowerCase(Locale.ROOT);
                    if (!map.containsKey(lowerCase)) {
                        return true;
                    }
                    int iA01 = AnonymousClass001.A01(map.get(lowerCase));
                    if (iA01 != -1 && Build.VERSION.SDK_INT >= iA01) {
                        return true;
                    }
                }
            }
            return false;
        } catch (C52280Pjn e) {
            AbstractC103564sq.A03("AV1Helper", "Failed to query AV1 decoders on device with exception %s.", e.getMessage());
            return false;
        }
    }
}
