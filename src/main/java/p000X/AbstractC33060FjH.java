package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.customthreads.plugins.core.customize.threadsettingsactionbutton.ThreadSettingsCustomizeChatActionButton;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import redex.C$StoreFenceHelper;

/* renamed from: X.FjH, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33060FjH {
    public static ThreadSettingsCustomizeChatActionButton A00(FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, InterfaceC30126E9m interfaceC30126E9m, InterfaceC30127E9n interfaceC30127E9n, Capabilities capabilities, long j) {
        C24750yX.A0G(fbUserSession, 1);
        AbstractC22363AkO.A0u(3, interfaceC30127E9n, interfaceC30126E9m, capabilities, threadKey);
        ThreadSettingsCustomizeChatActionButton threadSettingsCustomizeChatActionButton = new ThreadSettingsCustomizeChatActionButton();
        threadSettingsCustomizeChatActionButton.A03 = threadSummary;
        threadSettingsCustomizeChatActionButton.A05 = interfaceC30127E9n;
        threadSettingsCustomizeChatActionButton.A04 = interfaceC30126E9m;
        threadSettingsCustomizeChatActionButton.A06 = capabilities;
        threadSettingsCustomizeChatActionButton.A02 = threadKey;
        threadSettingsCustomizeChatActionButton.A00 = j;
        threadSettingsCustomizeChatActionButton.A01 = AbstractC29061Hl.A02(fbUserSession, 81932);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return threadSettingsCustomizeChatActionButton;
    }
}
