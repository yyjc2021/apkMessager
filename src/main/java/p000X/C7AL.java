package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import java.util.List;

/* renamed from: X.7AL, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C7AL {
    public static final long A00(String str, boolean z) {
        if (str == null || str.length() == 0) {
            return -1L;
        }
        List listA0w = C18O.A0w(str, ":", 0);
        if (listA0w.size() == 2) {
            str = C18N.A0w(listA0w, 1);
        }
        Long lA0g = AbstractC18180ln.A0g(str);
        if (lA0g != null) {
            return lA0g.longValue();
        }
        if (z) {
            return str.hashCode();
        }
        return -1L;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000e A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A01(String str) {
        boolean zEquals;
        C24750yX.A0G(str, 0);
        String str2 = "background_player";
        switch (str.hashCode()) {
            case -1763531186:
                str2 = "watch_scroll_app_background";
                break;
            case -1542289296:
                str2 = "huddle_mini";
                break;
            case -1530271683:
                str2 = "watch_scroll";
                break;
            case -1458652173:
                str2 = "social_player";
                break;
            case -1396891758:
                str2 = "facebook_native_room_cowatch_player";
                break;
            case -1367706280:
                str2 = "canvas";
                break;
            case -1183997287:
                str2 = "inline";
                break;
            case -1008505828:
                str2 = "full_screen";
                break;
            case -915229934:
                break;
            case -891780473:
                str2 = "huddle_background";
                break;
            case -669984032:
                str2 = "channel_full_screen";
                break;
            case 3714:
                str2 = "tv";
                break;
            case 92046178:
                str2 = "watch_and_browse";
                break;
            case 112903375:
                str2 = "watch";
                break;
            case 148022087:
                str2 = "watch_with_overlay";
                break;
            case 711125615:
                str2 = "gaming_with_injected_story";
                break;
            case 738950403:
                str2 = "channel";
                break;
            case 1194594928:
                str2 = "instant_game_player";
                break;
            case 1313012645:
                zEquals = str.equals("background_play");
                return zEquals ? XplatRemoteAsset.UNKNOWN : str2;
            case 2094339324:
                str2 = "huddle_in_room";
                break;
        }
        zEquals = str.equals(str2);
        if (zEquals) {
        }
    }
}
