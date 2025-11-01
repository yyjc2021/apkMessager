package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Ccq, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C26399Ccq {
    public static final void A00(Context context, FbUserSession fbUserSession, String str, Function0 function0) {
        HXU.A00(context);
        GPN.A02(context, AbstractC44889LAi.A00(context, fbUserSession), "APP_SETTINGS", str, C05A.A07(C18N.A17("identity_id", AbstractC272018e.A07(context, 66274)), C18N.A17("option", "logins"), C18N.A17("platform", ConstantsKt.CAMERA_ID_FRONT)));
        AbstractC47192Me0.A00(context, function0);
    }
}
