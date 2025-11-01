package p000X;

import java.util.Map;
import kotlin.Deprecated;

@Deprecated(message = "Use [com.facebook.video.heroplayer.setting.HeroPlayerSetting] instead.")
/* renamed from: X.5cq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC115965cq {
    public static final boolean A00(Map map) {
        if (!map.containsKey("dash.use_liger_for_vod")) {
            return false;
        }
        String str = (String) map.get("dash.use_liger_for_vod");
        if (str == null) {
            C24750yX.A0F(str);
        }
        return Integer.parseInt(str) != 0;
    }

    public static final boolean A01(Map map) {
        if (!map.containsKey("update_prefetch_priority")) {
            return false;
        }
        String str = (String) map.get("update_prefetch_priority");
        if (str == null) {
            C24750yX.A0F(str);
        }
        return Integer.parseInt(str) != 0;
    }
}
