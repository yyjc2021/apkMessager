package p000X;

import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* loaded from: classes5.dex */
public final class A7w implements View.OnClickListener {
    public final /* synthetic */ int A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C1722782t A02;
    public final /* synthetic */ C3J8 A03;
    public final /* synthetic */ ThreadSummary A04;

    public A7w(FbUserSession fbUserSession, C1722782t c1722782t, C3J8 c3j8, ThreadSummary threadSummary, int i) {
        this.A02 = c1722782t;
        this.A01 = fbUserSession;
        this.A04 = threadSummary;
        this.A00 = i;
        this.A03 = c3j8;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iA05 = C0DX.A05(-677531687);
        C1722782t c1722782t = this.A02;
        c1722782t.dismiss();
        C205709pN c205709pN = (C205709pN) C273418w.A0D(c1722782t.A04);
        ThreadKey threadKey = this.A04.A0i;
        C24750yX.A0C(threadKey);
        int i = this.A00;
        C48c c48cA0A = C273418w.A0A(c205709pN.A00);
        C28051Cd c28051Cd = C1DM.A5F;
        c48cA0A.Ck8(C18O.A0K(C1DM.A46.A06(Uri.encode(threadKey.toString())), C18M.A00(661)), i);
        c48cA0A.commit();
        C207949tw c207949tw = c1722782t.A01;
        if (c207949tw == null) {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A0B(-2096398171, iA05);
            throw illegalStateExceptionA0O;
        }
        C207949tw.A00(FOV.A03, c207949tw);
        this.A03.A00();
        C0DX.A0B(-537191112, iA05);
    }
}
