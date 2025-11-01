package p000X;

import com.facebook.http.observer.AdaptiveParameter;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;
import java.util.Locale;

/* renamed from: X.6JG, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6JG {
    public final HashMap A00;

    @NeverInline
    public C6JG() {
        AdaptiveParameter adaptiveParameter = new AdaptiveParameter(HucClient.DEFAULT_READ_TIMEOUT_MILLISECONDS);
        HashMap map = new HashMap();
        this.A00 = map;
        map.put("living_room", adaptiveParameter);
    }

    public final int A00(PlayerOrigin playerOrigin, int i) {
        String lowerCase;
        AdaptiveParameter adaptiveParameter;
        C24750yX.A0G(playerOrigin, 0);
        String str = playerOrigin.A01;
        if (str != null) {
            lowerCase = str.toLowerCase(Locale.ROOT);
            C24750yX.A0C(lowerCase);
        } else {
            lowerCase = null;
        }
        String lowerCase2 = "living_room";
        if (!C24750yX.areEqual(lowerCase, "living_room")) {
            lowerCase2 = playerOrigin.A00.toLowerCase(Locale.ROOT);
            C24750yX.A0C(lowerCase2);
        }
        if (lowerCase2.length() == 0) {
            return i;
        }
        HashMap map = this.A00;
        return (!map.containsKey(lowerCase2) || (adaptiveParameter = (AdaptiveParameter) map.get(lowerCase2)) == null) ? i : adaptiveParameter.A00;
    }
}
