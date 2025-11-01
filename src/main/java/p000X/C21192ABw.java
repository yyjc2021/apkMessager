package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Set;

/* renamed from: X.ABw, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21192ABw implements C4Bx {

    /* renamed from: $t */
    public final int f764$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C21192ABw(int i, Object obj, Object obj2, Object obj3) {
        this.f764$t = i;
        this.A01 = obj;
        this.A02 = obj3;
        this.A00 = obj2;
    }

    @Override // p000X.C4Bx
    public void CY1(User user) {
        if (this.f764$t == 0) {
            C24750yX.A0G(user, 0);
            C112695Px c112695Px = (C112695Px) AbstractC165617oR.A0o(this.A01);
            EWJ ewj = (EWJ) this.A02;
            FbUserSession fbUserSession = ewj.A02;
            C24750yX.A0F(fbUserSession);
            SettableFuture settableFutureA04 = c112695Px.A04(fbUserSession, user, false);
            C273418w.A0J(ewj.A0H, new ED8(ewj, this.A00, 41), settableFutureA04);
            return;
        }
        C24750yX.A0G(user, 0);
        if (user.A02() != C2MA.NOT_BLOCKED) {
            C8JU c8ju = (C8JU) this.A02;
            UserKey userKey = (UserKey) this.A01;
            c8ju.A00 = userKey;
            Set set = c8ju.A0D;
            set.add(userKey);
            int size = set.size() - c8ju.A0E.size();
            if (size > 1) {
                AbstractC165637oT.A0n().A02(((C191188zH) AbstractC165627oS.A0m(c8ju.A07)).A01, new AGI(size - 1), "SAFETY_WARNING_ELIGIBLE_PARTICIPANT_ADDED_INCORRECT_USERKEY_COUNT", "CALL_UI");
            }
            C03G c03g = (C03G) this.A00;
            Object objA0x = c03g.element;
            if (objA0x == null) {
                objA0x = AnonymousClass001.A0x();
                c03g.element = objA0x;
            }
            if (objA0x == null) {
                throw AnonymousClass001.A0O();
            }
            ((Set) objA0x).add(userKey);
        }
    }

    @Override // p000X.C4Bx
    public void onFailure(Throwable th) {
        if (this.f764$t != 0) {
            AbstractC165647oU.A1H(th);
            return;
        }
        EWJ ewj = (EWJ) this.A02;
        ThreadKey threadKey = (ThreadKey) this.A00;
        HPC hpc = ewj.A04;
        if (hpc != null) {
            hpc.CIT(threadKey);
        }
    }
}
