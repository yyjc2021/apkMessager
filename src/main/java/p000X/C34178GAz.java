package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.GAz, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34178GAz {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C33773FvU A02;
    public final /* synthetic */ C34678GdW A03;
    public final /* synthetic */ ThreadSummary A04;
    public final /* synthetic */ boolean A05;

    public C34178GAz(Context context, FbUserSession fbUserSession, C33773FvU c33773FvU, C34678GdW c34678GdW, ThreadSummary threadSummary, boolean z) {
        this.A00 = context;
        this.A03 = c34678GdW;
        this.A04 = threadSummary;
        this.A01 = fbUserSession;
        this.A05 = z;
        this.A02 = c33773FvU;
    }

    public void A00() {
        Context context = this.A00;
        C34678GdW c34678GdW = this.A03;
        C34191GBt c34191GBt = (C34191GBt) C273418w.A0D(c34678GdW.A07);
        ThreadSummary threadSummary = this.A04;
        C34820Gfu c34820Gfu = new C34820Gfu(context, C18N.A0t(c34191GBt.A00, 2132019851));
        c34820Gfu.ABM();
        AbstractC272018e.A05(147475);
        FbUserSession fbUserSession = this.A01;
        if (C18N.A1X(ECG.A0d(148153), 36319965737467755L)) {
            ((C140206hE) AbstractC272018e.A05(66870)).A01(EDK.A01(this.A02, c34820Gfu, 20), threadSummary.A0i.A04, this.A05);
            return;
        }
        ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
        boolean z = this.A05;
        String strA0g = C18O.A0g(threadKeyA0b);
        String str = ((FbUserSessionImpl) fbUserSession).A00;
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, strA0g, "thread_fbid");
        C06T.A00(c06tA0Q, str, "actor_id");
        GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, z ? "APPROVALS" : "OPEN", "mode");
        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
        C273418w.A0J(c34678GdW.A08, ED8.A00(c34820Gfu, this.A02, 22), ECI.A0p(C1O9.A02(fbUserSession), C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(C30984EfB.class, "ChangeGroupApprovalModeSetting", null, "input", "fbandroid", 243816297, 192, 3112355405L, 3112355405L, false, true)), 303646520704038L));
    }
}
