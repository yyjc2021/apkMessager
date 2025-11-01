package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.marketplace.plugins.threadsettings.threadsettingsaction.ViewListingThreadSettingsAction;
import com.facebook.messaging.model.threadkey.ThreadKey;
import redex.C$StoreFenceHelper;

/* renamed from: X.Fki, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33145Fki {
    public static ViewListingThreadSettingsAction A00(Context context, FbUserSession fbUserSession, ThreadKey threadKey, HRZ hrz, C33901cz c33901cz) {
        AbstractC22363AkO.A1U(context, threadKey, c33901cz, hrz);
        C24750yX.A0G(fbUserSession, 5);
        ViewListingThreadSettingsAction viewListingThreadSettingsAction = new ViewListingThreadSettingsAction();
        viewListingThreadSettingsAction.A00 = context;
        viewListingThreadSettingsAction.A03 = threadKey;
        viewListingThreadSettingsAction.A05 = c33901cz;
        viewListingThreadSettingsAction.A04 = hrz;
        viewListingThreadSettingsAction.A01 = fbUserSession;
        viewListingThreadSettingsAction.A02 = C27791Ba.A00(context, 99832);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return viewListingThreadSettingsAction;
    }
}
