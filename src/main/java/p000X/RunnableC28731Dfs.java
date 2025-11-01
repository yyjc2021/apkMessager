package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.internalprefs.presence.MessengerInternalPresenceDebugActivity;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Dfs, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28731Dfs implements Runnable {
    public static final String __redex_internal_original_name = "MessengerInternalPresenceDebugActivity$filterAndRenderUsersToListItems$1$1";
    public final /* synthetic */ MessengerInternalPresenceDebugActivity A00;
    public final /* synthetic */ ImmutableList A01;

    public RunnableC28731Dfs(MessengerInternalPresenceDebugActivity messengerInternalPresenceDebugActivity, ImmutableList immutableList) {
        this.A00 = messengerInternalPresenceDebugActivity;
        this.A01 = immutableList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MessengerInternalPresenceDebugActivity messengerInternalPresenceDebugActivity = this.A00;
        ImmutableList immutableList = this.A01;
        LithoView lithoView = (LithoView) messengerInternalPresenceDebugActivity.A0I.getValue();
        FbUserSession fbUserSessionA2g = messengerInternalPresenceDebugActivity.A2g();
        MigColorScheme migColorSchemeA0Y = AbstractC93754aD.A0Y(messengerInternalPresenceDebugActivity);
        List list = messengerInternalPresenceDebugActivity.A05;
        int iIntValue = messengerInternalPresenceDebugActivity.A02.intValue();
        E8T e8t = messengerInternalPresenceDebugActivity.A0C;
        InterfaceC82763se interfaceC82763se = messengerInternalPresenceDebugActivity.A0B;
        C18Q.A0W(fbUserSessionA2g, migColorSchemeA0Y, list);
        C24750yX.A0G(e8t, 5);
        C24678Bjf c24678Bjf = new C24678Bjf();
        c24678Bjf.A01 = fbUserSessionA2g;
        c24678Bjf.A03 = migColorSchemeA0Y;
        c24678Bjf.A06 = list;
        c24678Bjf.A00 = iIntValue;
        c24678Bjf.A04 = e8t;
        c24678Bjf.A05 = immutableList;
        c24678Bjf.A02 = interfaceC82763se;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoView.A11(c24678Bjf);
    }
}
