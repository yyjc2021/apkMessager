package p000X;

import android.content.Context;
import android.provider.Settings;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;

/* renamed from: X.0pX, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0pX {
    public static String A00(Context context) {
        try {
            String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
            return string == null ? ConstantsKt.CAMERA_ID_FRONT : string;
        } catch (Exception e) {
            AbstractC23000uN.A00().C3q("GetAndroidID", e, null);
            C18960nH.A0H("lacrima", "Failed to fetch the constant field ANDROID_ID", e);
            return ConstantsKt.CAMERA_ID_FRONT;
        }
    }
}
