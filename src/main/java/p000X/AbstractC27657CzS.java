package p000X;

import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;

/* renamed from: X.CzS, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC27657CzS {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000d A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long A00(String str) {
        C24750yX.A0G(str, 0);
        switch (str.hashCode()) {
            case -291702466:
                return str.equals("FRIENDS_AND_MUTUAL_GAME_PLAYERS") ? 3L : 0L;
            case 117888373:
                if (str.equals("FRIENDS")) {
                    return 1L;
                }
                break;
            case 1064604011:
                if (str.equals("EVERYONE")) {
                    return 2L;
                }
                break;
        }
    }

    public static final String A01(String str) {
        C24750yX.A0G(str, 0);
        switch (str.hashCode()) {
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return str.equals(ConstantsKt.CAMERA_ID_FRONT) ? "ONLY_ME" : "";
            case 49:
                return str.equals(ConstantsKt.CAMERA_ID_BACK) ? "FRIENDS" : "";
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                return str.equals("2") ? "EVERYONE" : "";
            case 51:
                return str.equals("3") ? "FRIENDS_AND_MUTUAL_GAME_PLAYERS" : "";
            default:
                return "";
        }
    }
}
