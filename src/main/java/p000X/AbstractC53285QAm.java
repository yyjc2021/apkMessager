package p000X;

import java.util.Iterator;
import java.util.List;

/* renamed from: X.QAm, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53285QAm {
    public static String A00(List list) {
        Iterator it = list.iterator();
        boolean z = false;
        String str = null;
        while (it.hasNext()) {
            String str2 = ((QOX) it.next()).A03.A08.A0b;
            if (AbstractC116985ea.A09(str2)) {
                return "video/mp4";
            }
            if (AbstractC116985ea.A05(str2)) {
                z = true;
            } else if (AbstractC116985ea.A06(str2)) {
                if (AbstractC57752iI.A00(str2, "image/heic")) {
                    str = "image/heif";
                } else if (AbstractC57752iI.A00(str2, "image/avif")) {
                    str = "image/avif";
                }
            }
        }
        return z ? "audio/mp4" : str == null ? "application/mp4" : str;
    }
}
