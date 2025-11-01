package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Iterator;

/* loaded from: classes5.dex */
public final class AOR implements C4LW {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C0M4 A01;
    public final /* synthetic */ C0M4 A02;
    public final /* synthetic */ C0M4 A03;
    public final /* synthetic */ C0M4 A04;
    public final /* synthetic */ C197359Ri A05;
    public final /* synthetic */ String A06;

    public AOR(FbUserSession fbUserSession, C0M4 c0m4, C0M4 c0m42, C0M4 c0m43, C0M4 c0m44, C197359Ri c197359Ri, String str) {
        this.A05 = c197359Ri;
        this.A02 = c0m4;
        this.A03 = c0m42;
        this.A01 = c0m43;
        this.A00 = fbUserSession;
        this.A04 = c0m44;
        this.A06 = str;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        C24750yX.A0G(th, 0);
        C0M4 c0m4 = this.A03;
        Iterator it = ((C8QA) c0m4.get()).A0E.iterator();
        while (it.hasNext()) {
            ((AbstractC201719hh) it.next()).A01();
        }
        C197359Ri c197359Ri = this.A05;
        ((C8QA) c0m4.get()).A07 = false;
        FbUserSession fbUserSession = this.A00;
        C197359Ri.A00(fbUserSession, c197359Ri);
        c197359Ri.A0D.set(false);
        C78343kV.A03.A02("CoplayDrawerPluginPresenter", "Error in creating match ", th, new Object[0]);
        C27792D4l c27792D4lA02 = ((C22539AnJ) C273418w.A0D(c197359Ri.A03)).A02(CO6.A07, fbUserSession);
        c27792D4lA02.A03 = this.A06;
        c27792D4lA02.A05 = th;
        c27792D4lA02.A01();
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        HT4 ht4;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        C194739Gn c194739Gn;
        C194669Gg c194669GgA0w;
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
        C197359Ri c197359Ri = this.A05;
        c197359Ri.A0D.set(false);
        if (abstractC1519679d != null && (ht4 = (HT4) abstractC1519679d.A03) != null && (ht4A0J = C18N.A0J(ht4, C9F6.class, -536573575, 1019902234)) != null && (ht4A0J2 = C18N.A0J(ht4A0J, C9F5.class, 308920438, 1544677927)) != null && (c194739Gn = (C194739Gn) AbstractC165607oQ.A0H(ht4A0J2, C194739Gn.class, -977951403, 163174643)) != null && (c194669GgA0w = c194739Gn.A0w()) != null) {
            C273418w.A07(c197359Ri.A02).A06(new RunnableC21654AVa(this.A00, this.A01, this.A02, this.A03, this.A04, c194669GgA0w, (C194739Gn) AbstractC165607oQ.A0H(ht4A0J2, C194739Gn.class, -977951403, 163174643), c197359Ri));
        }
        ((C8II) this.A02.get()).A0J.clear();
        ((C8QA) this.A03.get()).A07 = false;
    }
}
