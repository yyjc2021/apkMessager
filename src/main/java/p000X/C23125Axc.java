package p000X;

import androidx.lifecycle.ViewModel;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Axc, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23125Axc extends ViewModel {
    public FbUserSession A00;
    public C26925Clo A01;
    public C27354CtI A02;
    public C0WC A03;
    public C0WC A04;
    public C0WF A05;
    public C0WF A06;

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        C27354CtI c27354CtI = this.A02;
        FbUserSession fbUserSession = this.A00;
        C24750yX.A0G(fbUserSession, 0);
        C25742CBg c25742CBg = c27354CtI.A01;
        if (c25742CBg != null) {
            c25742CBg.DGk();
        }
        C25741CBf c25741CBf = c27354CtI.A00;
        if (c25741CBf != null) {
            c25741CBf.DGk();
        }
        C26152CUh c26152CUh = (C26152CUh) C1C7.A05(fbUserSession, 82669);
        C25743CBh c25743CBh = c26152CUh.A03;
        if (c25743CBh != null) {
            c25743CBh.DGk();
        }
        c26152CUh.A04 = false;
        c27354CtI.A03 = false;
        C07260Aa.A00(c27354CtI.A07).remove(this.A01);
    }
}
