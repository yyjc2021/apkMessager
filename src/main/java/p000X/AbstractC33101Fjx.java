package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.groups.plugins.core.threadsettings.addmembersaction.AddMembersThreadSettingsAction;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import redex.C$StoreFenceHelper;

/* renamed from: X.Fjx, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33101Fjx {
    public static AddMembersThreadSettingsAction A00(Context context, AbstractC10740Re abstractC10740Re, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, HRZ hrz) {
        C18Q.A0W(context, threadKey, hrz);
        C24750yX.A0G(fbUserSession, 5);
        AddMembersThreadSettingsAction addMembersThreadSettingsAction = new AddMembersThreadSettingsAction();
        addMembersThreadSettingsAction.A00 = context;
        addMembersThreadSettingsAction.A03 = threadKey;
        addMembersThreadSettingsAction.A05 = hrz;
        addMembersThreadSettingsAction.A01 = abstractC10740Re;
        addMembersThreadSettingsAction.A02 = fbUserSession;
        addMembersThreadSettingsAction.A04 = threadSummary;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return addMembersThreadSettingsAction;
    }
}
