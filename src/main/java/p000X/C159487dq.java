package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.7dq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C159487dq implements InterfaceC22206Ahh {
    public FbUserSession A00;
    public AbstractC90674Kz A01;
    public String A02;

    @Override // p000X.InterfaceC22206Ahh
    public C1GB AJk(FbUserSession fbUserSession, C1GB c1gb, C41681s6 c41681s6) {
        C24750yX.A0G(c1gb, 2);
        return c1gb;
    }

    @Override // p000X.InterfaceC22206Ahh
    public C1GB AKh(FbUserSession fbUserSession, C1GB c1gb, C41681s6 c41681s6) {
        C18P.A1I(c41681s6, c1gb);
        AbstractC90674Kz abstractC90674Kz = this.A01;
        C24750yX.A0C(c41681s6.A0C);
        C136286aA c136286aA = (C136286aA) AbstractC93744aC.A0e(abstractC90674Kz, 65929);
        C26u c26uA00 = C26D.A00(c41681s6);
        c26uA00.A2P(new Ls0(c1gb, c136286aA, this.A02, C17700kr.A00));
        return c26uA00.A00;
    }

    @Override // p000X.InterfaceC22206Ahh
    public boolean ChK(Context context) {
        C24750yX.A0G(context, 0);
        ((C136286aA) AbstractC93744aC.A0e(this.A01, 65929)).A02(this.A02, C0RG.A00);
        return true;
    }

    @Override // p000X.InterfaceC22206Ahh
    public void CwD(View view) {
        C24750yX.A0G(view, 1);
        AbstractC90674Kz abstractC90674Kz = this.A01;
        C24750yX.A0C(view.getContext());
        ((C136286aA) AbstractC93744aC.A0e(abstractC90674Kz, 65929)).A01(view);
    }
}
