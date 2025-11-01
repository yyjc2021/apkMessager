package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.9yP */
/* loaded from: classes5.dex */
public final class C209689yP {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:34:0x002c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0035 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A00(FbUserSession fbUserSession, String str) {
        String str2;
        if (C18N.A1X(C1CO.A0B(fbUserSession, 0), 2342154767268515855L)) {
            switch (str.hashCode()) {
                case -563101569:
                    str2 = "available_interactive_effects_request";
                    return str.equals(str2);
                case -41932892:
                    str2 = "rtc_effect_changed";
                    if (str.equals(str2)) {
                    }
                    break;
                case 283905024:
                    if (str.equals("rtc_effect_download_complete")) {
                        return true;
                    }
                    break;
                case 1750873851:
                    str2 = "rtc_effect_download_start";
                    if (str.equals(str2)) {
                    }
                    break;
                case 1881589295:
                    str2 = "available_interactive_effects";
                    if (str.equals(str2)) {
                    }
                    break;
                case 1972372578:
                    str2 = "rtc_capture_notification";
                    if (str.equals(str2)) {
                    }
                    break;
            }
        }
        return false;
    }
}
