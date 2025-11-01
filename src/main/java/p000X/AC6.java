package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;

/* loaded from: classes5.dex */
public final class AC6 implements InterfaceC75793dd {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C51S A02;
    public final /* synthetic */ C135486Wt A03;
    public final /* synthetic */ UserKey A04;
    public final /* synthetic */ C140626hx A05;

    public AC6(Context context, FbUserSession fbUserSession, C51S c51s, C135486Wt c135486Wt, UserKey userKey, C140626hx c140626hx) {
        this.A05 = c140626hx;
        this.A02 = c51s;
        this.A04 = userKey;
        this.A03 = c135486Wt;
        this.A00 = context;
        this.A01 = fbUserSession;
    }

    @Override // p000X.InterfaceC75793dd
    public final void CQL(User user) {
        if (user == null) {
            C140626hx c140626hx = this.A05;
            C135486Wt c135486Wt = this.A03;
            Context context = this.A00;
            Intent intentA00 = c135486Wt.A00(context, c140626hx.BIw());
            intentA00.putExtra(C18M.A00(12), EnumC28021Bz.A2M.toString());
            AbstractC10200Or.A09(context, intentA00);
            return;
        }
        C51S c51s = this.A02;
        UserKey userKey = this.A04;
        C135486Wt c135486Wt2 = this.A03;
        Context context2 = this.A00;
        FbUserSession fbUserSession = this.A01;
        if (!user.A0B()) {
            c51s.A07(new ACJ(1, context2, fbUserSession, user), userKey);
            return;
        }
        ThreadKey threadKeyA01 = c51s.A01(AbstractC93734aB.A09(user.A17));
        if (threadKeyA01 != null) {
            AbstractC10200Or.A09(context2, c135486Wt2.A00(context2, threadKeyA01));
        }
    }
}
