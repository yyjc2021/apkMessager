package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;

/* renamed from: X.DOi, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28158DOi implements HNC {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ InterfaceC30122E9i A02;
    public final /* synthetic */ DAU A03;

    public C28158DOi(Context context, FbUserSession fbUserSession, InterfaceC30122E9i interfaceC30122E9i, DAU dau) {
        this.A03 = dau;
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A02 = interfaceC30122E9i;
    }

    @Override // p000X.HNC
    public void Bwj(ImmutableList immutableList) {
        C24750yX.A0G(immutableList, 0);
        if (immutableList.isEmpty()) {
            return;
        }
        DAU dau = this.A03;
        Context context = this.A00;
        User user = (User) AbstractC93744aC.A0g(immutableList, 0);
        FbUserSession fbUserSession = this.A01;
        InterfaceC30122E9i interfaceC30122E9i = this.A02;
        C24750yX.A0G(user, 1);
        D9N.A01(context, fbUserSession, user, 1);
        C1CQ c1cq = C1CQ.OUTGOING_REQUEST;
        interfaceC30122E9i.C7A(c1cq);
        ((C26971CmZ) C273418w.A0D(dau.A00)).A00 = c1cq;
    }
}
