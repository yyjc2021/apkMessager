package p000X;

import android.content.Intent;
import android.net.Uri;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;

/* renamed from: X.3vC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C83943vC {
    public final C0M4 A00 = new C271818c(65727);

    public boolean A00(String str, Intent intent) {
        if (str == null) {
            if (intent == null) {
                return false;
            }
            str = String.valueOf(intent.getData());
        }
        Uri uriA02 = C0C4.A02(new C83953vD((C0NH) this.A00.get(), "SecureUriParser"), str);
        return uriA02 != null && "msite_notification_login_form_abandonment".equals(uriA02.getAuthority()) && "/notification".equals(uriA02.getPath()) && uriA02.getQueryParameter("no_active_session") != null && uriA02.getQueryParameter("no_active_session").equals(ConstantsKt.CAMERA_ID_BACK);
    }
}
