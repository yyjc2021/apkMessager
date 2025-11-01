package p000X;

import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import kotlinx.serialization.json.JsonObject;

/* loaded from: classes11.dex */
public abstract class Spe {
    public static final String A00(JsonObject jsonObject) {
        String strValueOf = String.valueOf(AbstractC56224RyX.A0O("thread_id", jsonObject));
        if (C24750yX.areEqual(strValueOf, ConstantsKt.CAMERA_ID_FRONT)) {
            return null;
        }
        return AbstractC10760Rg.A0Z("COMMUNITY_CHANNEL:", strValueOf);
    }
}
