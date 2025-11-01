package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.9iz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC202459iz {
    public static String A00(Integer num) {
        if (num == null) {
            return StrictModeDI.empty;
        }
        switch (num.intValue()) {
            case 1:
                return "PROGRESS";
            case 2:
                return "DISABLED";
            default:
                return "DEFAULT";
        }
    }
}
