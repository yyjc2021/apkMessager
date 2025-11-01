package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.3Es, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC69193Es {
    @NeverInline
    public static String A00(Integer num) {
        if (num == null) {
            return StrictModeDI.empty;
        }
        switch (num.intValue()) {
            case 1:
                return "DROP_OLDEST";
            case 2:
                return "DROP_LATEST";
            default:
                return "SUSPEND";
        }
    }
}
