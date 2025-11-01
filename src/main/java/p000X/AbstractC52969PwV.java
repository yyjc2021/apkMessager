package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.PwV, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC52969PwV {
    public static String A00(Integer num) {
        if (num == null) {
            return StrictModeDI.empty;
        }
        switch (num.intValue()) {
            case 1:
                return "APPLICATION_LOADED_UI_IDLE_HIGH_PRIORITY";
            case 2:
                return "APPLICATION_LOADED_UI_IDLE";
            case 3:
                return "APPLICATION_LOADED_UI_IDLE_LOW_PRIORITY";
            default:
                return "APPLICATION_LOADED_HIGH_PRIORITY";
        }
    }
}
