package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes7.dex */
public final class G7v {
    public final C273418w A00 = C273318u.A00(99740);

    public final void A00(Context context, Intent intent, FbUserSession fbUserSession) {
        C18O.A1K(fbUserSession, 0, context);
        if (intent != null && intent.getBooleanExtra("added_to_group_key", false) && intent.getBooleanExtra("show_admin_approval_education_dialog_v2", false)) {
            GI9.A00(context, null, (GI9) C273418w.A0D(this.A00));
        }
    }
}
