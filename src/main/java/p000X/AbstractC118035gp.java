package p000X;

import java.io.File;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.5gp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC118035gp {
    /* JADX WARN: Removed duplicated region for block: B:17:0x0032 A[LOOP:0: B:15:0x002c->B:17:0x0032, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A00(String str, List list, int i) {
        String str2;
        String str3;
        Iterator it;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        if (i == 3) {
            str2 = "cache";
        } else {
            if (i == 4) {
                str3 = "app_";
                sbA0k.append(str3);
                sbA0k.append(str);
                sbA0k.append(File.separator);
                if (list != null && !list.isEmpty()) {
                    it = list.iterator();
                    while (it.hasNext()) {
                        sbA0k.append(AnonymousClass001.A0h(it));
                        sbA0k.append(File.separator);
                    }
                }
                return C24750yX.A03(sbA0k);
            }
            if (i != 5) {
                throw C18O.A0V("Invalid location value provided = ", i);
            }
            str2 = "files";
        }
        sbA0k.append(str2);
        str3 = File.separator;
        sbA0k.append(str3);
        sbA0k.append(str);
        sbA0k.append(File.separator);
        if (list != null) {
            it = list.iterator();
            while (it.hasNext()) {
            }
        }
        return C24750yX.A03(sbA0k);
    }
}
