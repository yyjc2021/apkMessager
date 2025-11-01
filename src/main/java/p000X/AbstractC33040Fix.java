package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.plugins.pausechat.pausechatthreadsettingrow.PauseChatThreadSettingRowImplementation;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.Fix, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33040Fix {
    public static PauseChatThreadSettingRowImplementation A00(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadSummary threadSummary, MigColorScheme migColorScheme) {
        AbstractC165637oT.A1P(context, c0x0, fbUserSession);
        C24750yX.A0G(migColorScheme, 5);
        PauseChatThreadSettingRowImplementation pauseChatThreadSettingRowImplementation = new PauseChatThreadSettingRowImplementation();
        pauseChatThreadSettingRowImplementation.A00 = context;
        pauseChatThreadSettingRowImplementation.A01 = c0x0;
        pauseChatThreadSettingRowImplementation.A04 = threadSummary;
        pauseChatThreadSettingRowImplementation.A02 = fbUserSession;
        pauseChatThreadSettingRowImplementation.A05 = migColorScheme;
        pauseChatThreadSettingRowImplementation.A03 = AbstractC22354AkF.A0O();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pauseChatThreadSettingRowImplementation;
    }
}
