package p000X;

import android.content.Context;
import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fixie.fixes.signal.AppDeathSignalService;

/* renamed from: X.Nla */
/* loaded from: classes9.dex */
public final class C49295Nla implements InterfaceC13200bS {
    public Context A00;
    public Handler A01;
    public FbUserSession A02;

    @Override // p000X.InterfaceC13200bS
    public void BpL() {
        if (AppDeathSignalService.A01 || !C19510oB.A09()) {
            return;
        }
        this.A01.post(new RunnableC50000O7u(this));
    }

    @Override // p000X.InterfaceC13200bS
    public void BpQ() {
    }
}
