package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.service.model.EditUsernameResult;
import com.facebook.user.model.User;

/* renamed from: X.TwU, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59733TwU implements Runnable {
    public static final String __redex_internal_original_name = "EditUsernameSaver$saveUsername$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C57202Sik A02;
    public final /* synthetic */ C27466Cva A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;

    public RunnableC59733TwU(FbUserSession fbUserSession, C57202Sik c57202Sik, C27466Cva c27466Cva, String str, String str2, int i) {
        this.A02 = c57202Sik;
        this.A01 = fbUserSession;
        this.A05 = str;
        this.A03 = c27466Cva;
        this.A00 = i;
        this.A04 = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C57202Sik c57202Sik = this.A02;
        C58419TEl c58419TEl = (C58419TEl) C273418w.A0D(c57202Sik.A06);
        FbUserSession fbUserSession = this.A01;
        String str = this.A05;
        EditUsernameResult editUsernameResultA01 = c58419TEl.A01(fbUserSession, str);
        User user = (User) AbstractC93744aC.A0f(c57202Sik.A00, 66265);
        C1CP c1cp = new C1CP();
        c1cp.A02(user);
        String str2 = editUsernameResultA01.A00;
        c1cp.A1O = str2;
        ((C44T) C273418w.A0D(c57202Sik.A04)).Ctl(new User(c1cp));
        if (str2 != null && str2.length() != 0 && str2.equals(str)) {
            ((C48396N2n) C273418w.A0D(c57202Sik.A02)).A01(this.A00);
            this.A03.A00(str, this.A04);
        } else {
            c57202Sik.A07.A01(new C152387Av(2132032568));
            C25716C6n c25716C6n = this.A03.A00;
            c25716C6n.A0K = false;
            c25716C6n.A1d();
        }
    }
}
