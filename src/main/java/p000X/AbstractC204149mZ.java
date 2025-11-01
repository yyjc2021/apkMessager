package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.stash.core.Stash;

/* renamed from: X.9mZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC204149mZ {
    public static final void A00(Context context, View view, C0X0 c0x0, FbUserSession fbUserSession, ThreadKey threadKey, MigColorScheme migColorScheme, String str, boolean z) {
        C24750yX.A0G(fbUserSession, 0);
        C18Q.A0J(1, view, context, c0x0, migColorScheme);
        C24750yX.A0G(threadKey, 7);
        if (((C130046Ad) C1C7.A02(null, fbUserSession, 69469)).A00(threadKey) || C18N.A1X(C1CO.A03(), 72341736190451292L)) {
            C166737qk c166737qk = (C166737qk) C1C7.A02(null, fbUserSession, 68534);
            if (str != null && str.length() != 0) {
                ((Stash) c166737qk.A01.getValue()).write(str);
            }
        }
        ((C93834aM) AbstractC272018e.A07(context, 67082)).A01(new ViewOnClickListenerC48799NbC(3, context, c0x0, z), view, migColorScheme, null, C18N.A0t(context, 2132026758), !z ? context.getString(2132026759) : null, 0);
    }
}
