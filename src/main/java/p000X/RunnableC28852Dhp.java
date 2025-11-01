package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Dhp */
/* loaded from: classes6.dex */
public final class RunnableC28852Dhp implements Runnable {
    public static final String __redex_internal_original_name = "PymkGenerationStatusFetcher$fetchStatusQueryInBackground$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C27495Cw7 A02;
    public final /* synthetic */ C26895ClK A03;

    public RunnableC28852Dhp(Context context, FbUserSession fbUserSession, C27495Cw7 c27495Cw7, C26895ClK c26895ClK) {
        this.A02 = c27495Cw7;
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A03 = c26895ClK;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C27495Cw7 c27495Cw7 = this.A02;
        Context context = this.A00;
        FbUserSession fbUserSession = this.A01;
        C26895ClK c26895ClK = this.A03;
        boolean zA1Z = AbstractC22357AkI.A1Z(c26895ClK);
        C95214d3 c95214d3 = c27495Cw7.A00;
        if (c95214d3 == null) {
            c95214d3 = (C95214d3) AbstractC272018e.A07(context, 49455);
            c27495Cw7.A00 = c95214d3;
        }
        if (c95214d3 != null) {
            if (c95214d3.A0F("pymk_generation_status:")) {
                return;
            }
            C84793wt c84793wtA0F = C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(BCJ.class, null, "MsgrPeopleYouMayKnowGenerationStatus", null, "fbandroid", null, -90003542, 0, 3222825176L, 3222825176L, false, zA1Z));
            C95214d3 c95214d32 = c27495Cw7.A00;
            if (c95214d32 != null) {
                c95214d32.A09(fbUserSession, new C28014DIl(c27495Cw7, 13), new C28018DIp(c26895ClK, 13), c84793wtA0F, "pymk_generation_status:", C273418w.A0E(c27495Cw7.A01));
                return;
            }
        }
        C24750yX.A0O("graphServiceObserverHolder");
        throw C0RU.createAndThrow();
    }
}
