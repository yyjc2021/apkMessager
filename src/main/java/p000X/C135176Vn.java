package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import java.lang.ref.WeakReference;

/* renamed from: X.6Vn */
/* loaded from: classes4.dex */
public final class C135176Vn extends EDI {
    public ThreadSummary A00;
    public User A01;
    public WeakReference A02;
    public final Context A03;
    public final C135186Vo A04 = new C135186Vo(this);

    public C135176Vn(Context context) {
        this.A03 = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A06(FbUserSession fbUserSession) {
        boolean zA00;
        if (super.A00 == null || this.A01 == null) {
            return;
        }
        if (!A07(fbUserSession)) {
            Object objA04 = super.A00;
            if (objA04 == null) {
                objA04 = A04();
            }
            ((C135686Xt) objA04).A06.A03();
            return;
        }
        MigColorScheme migColorScheme = (MigColorScheme) AbstractC272018e.A07(this.A03, 66203);
        C135686Xt c135686Xt = (C135686Xt) A04();
        String strA00 = this.A01.A0a.A00();
        if (this.A01 == null || fbUserSession == null) {
            zA00 = false;
        } else {
            C1CL.A02(fbUserSession);
            if (C1CL.A02(fbUserSession).mIsPageContext) {
                zA00 = AbstractC33212Flo.A00(this.A00, this.A01);
            }
        }
        c135686Xt.A00(migColorScheme, strA00, zA00);
    }

    public boolean A07(FbUserSession fbUserSession) {
        if (this.A01 != null && fbUserSession != null) {
            C1CL.A02(fbUserSession);
            if (C1CL.A02(fbUserSession).mIsPageContext) {
                if (AbstractC33212Flo.A00(this.A00, this.A01)) {
                    return true;
                }
            }
        }
        AbstractC272018e.A05(49370);
        return (this.A01 == null || !C137956dC.A00(fbUserSession, this.A00) || this.A01.A02() == C2MA.NOT_BLOCKED) ? false : true;
    }
}
