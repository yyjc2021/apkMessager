package p000X;

import android.app.Activity;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.chatheads.service.ChatHeadService;

/* renamed from: X.GJp */
/* loaded from: classes7.dex */
public final class C34354GJp {
    public static final String A01 = AbstractC10760Rg.A0Z("com.facebook.orca", ".returntochatheadshelper.EXTRA_RETURN_TO_CHAT_HEADS_ACTION");
    public final C34155G9s A00 = (C34155G9s) C272118f.A01(98400);

    public final void A00(Activity activity, FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        String str = ((FbUserSessionImpl) fbUserSession).A00;
        Intent intent = activity.getIntent();
        String str2 = A01;
        if (intent.hasExtra(str2)) {
            Intent intentA0E = C18N.A0E(this.A00.A00, ChatHeadService.class);
            intentA0E.setAction(intent.getStringExtra(str2));
            AbstractC76803hP.A0N(intent, intentA0E, "com.facebook.orca.chatheads.EXTRA_THREAD_KEY_STRING");
            AbstractC76803hP.A0N(intent, intentA0E, AnonymousClass000.A00(9));
            intentA0E.putExtra(C18M.A00(168), str);
            AbstractC10200Or.A00(activity.getApplicationContext(), intentA0E);
        }
    }
}
