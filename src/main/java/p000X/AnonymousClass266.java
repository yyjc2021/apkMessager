package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.266 */
/* loaded from: classes2.dex */
public final class AnonymousClass266 {
    public C4EB A00;
    public final C273418w A01;
    public final Context A02;
    public final C1Ae A03;

    public AnonymousClass266(C1Ae c1Ae) {
        this.A03 = c1Ae;
        Context context = (Context) AbstractC272018e.A08(null, c1Ae.A00.A00, 66026);
        this.A02 = context;
        this.A01 = C27791Ba.A00(context, 65619);
    }

    public final void A00() {
        C4EB c4eb = this.A00;
        if (c4eb != null && c4eb.BaV()) {
            c4eb.DGl();
        }
        this.A00 = null;
    }

    public final void A01(FbUserSession fbUserSession, C44D c44d) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(c44d, 1);
        if (this.A00 != null) {
            A00();
        }
        C63632uO c63632uO = new C63632uO(c44d, 0);
        C1Dq c1Dq = new C1Dq((C4DX) ((C49Y) this.A01.A00.get()));
        c1Dq.A05(c63632uO, "com.facebook.orca.ACTION_USER_CONTROLS_HIDE_CONTACT_SUCCEEDED");
        C28301Dr c28301DrA02 = c1Dq.A02();
        this.A00 = c28301DrA02;
        c28301DrA02.Cm1();
    }
}
