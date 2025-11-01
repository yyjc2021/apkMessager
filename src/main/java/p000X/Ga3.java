package p000X;

import android.content.Context;
import android.view.MenuItem;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.profile.logging.ContextualProfileLoggingData;
import com.google.common.collect.RegularImmutableMap;

/* loaded from: classes7.dex */
public final class Ga3 implements MenuItem.OnMenuItemClickListener {
    public ContextualProfileLoggingData A00 = ECG.A0g(null, RegularImmutableMap.A03, "group_requests", "user_list_item");
    public final /* synthetic */ Gk0 A01;
    public final /* synthetic */ User A02;

    public Ga3(Gk0 gk0, User user) {
        this.A01 = gk0;
        this.A02 = user;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        Gk0 gk0 = this.A01;
        C8VI c8vi = (C8VI) ((C32777FbY) gk0.A00).A03.get();
        FbUserSession fbUserSession = (FbUserSession) gk0.A02;
        c8vi.A03((Context) gk0.A01, (C0X0) gk0.A03, fbUserSession, null, this.A02, this.A00);
        return true;
    }
}
