package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: X.2KY */
/* loaded from: classes2.dex */
public final class C2KY {
    public User A00;
    public final FbUserSession A01;
    public final C41321rL A02;

    public C2KY(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = fbUserSession;
        this.A02 = (C41321rL) C272118f.A01(66086);
    }

    public final ListenableFuture A00(ScheduledExecutorService scheduledExecutorService) {
        C24750yX.A0G(scheduledExecutorService, 0);
        SettableFuture settableFutureA0f = C18N.A0f();
        ((F83) AbstractC29061Hl.A06(this.A01, 99125)).A00(new ECY(settableFutureA0f, this, 15), -1);
        return C1E6.A08(settableFutureA0f, scheduledExecutorService, TimeUnit.SECONDS, 2L);
    }

    public final Long A01() {
        String str;
        Long lA02 = this.A02.A02(this.A01);
        if (lA02 != null) {
            return lA02;
        }
        User user = this.A00;
        if (user == null || (str = user.A17) == null) {
            return null;
        }
        return C18O.A0c(str);
    }
}
