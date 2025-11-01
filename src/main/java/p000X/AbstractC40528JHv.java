package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.JHv, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40528JHv {
    public static String A00(Integer num) {
        if (num == null) {
            return StrictModeDI.empty;
        }
        switch (num.intValue()) {
            case 1:
                return "REGRETTABLE_ERROR";
            case 2:
                return "UNSURE";
            default:
                return "NORMAL";
        }
    }
}
