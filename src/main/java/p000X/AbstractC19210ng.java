package p000X;

import android.content.Context;
import java.io.File;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: X.0ng, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC19210ng {
    public static final Set A00 = new LinkedHashSet();

    public static final C15G A00(Context context, String str) {
        String[] strArr = context.getApplicationInfo().splitSourceDirs;
        if (strArr != null) {
            for (String str2 : strArr) {
                if (str2 == null) {
                    C24750yX.A08();
                    throw C0RU.createAndThrow();
                }
                C24750yX.A0G(str, 1);
                String strA0k = AbstractC10760Rg.A0k("split_", str, ".apk");
                C24750yX.A0G(strA0k, 1);
                if (str2.endsWith(strA0k)) {
                    File fileA01 = AbstractC14970eT.A01(context, 1819339815);
                    fileA01.mkdirs();
                    return C15240ew.A01(fileA01, AnonymousClass001.A0G(str2), str);
                }
            }
        }
        return null;
    }
}
