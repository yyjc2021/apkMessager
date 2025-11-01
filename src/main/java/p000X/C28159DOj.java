package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;

/* renamed from: X.DOj, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28159DOj implements HNC {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C0X0 A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ InterfaceC30122E9i A03;
    public final /* synthetic */ DAU A04;

    public C28159DOj(Context context, C0X0 c0x0, FbUserSession fbUserSession, InterfaceC30122E9i interfaceC30122E9i, DAU dau) {
        this.A04 = dau;
        this.A02 = fbUserSession;
        this.A00 = context;
        this.A01 = c0x0;
        this.A03 = interfaceC30122E9i;
    }

    @Override // p000X.HNC
    public void Bwj(ImmutableList immutableList) {
        C24750yX.A0G(immutableList, 0);
        if (immutableList.isEmpty()) {
            return;
        }
        DAU dau = this.A04;
        FbUserSession fbUserSession = this.A02;
        Context context = this.A00;
        C0X0 c0x0 = this.A01;
        User user = (User) AbstractC93744aC.A0g(immutableList, 0);
        InterfaceC30122E9i interfaceC30122E9i = this.A03;
        D9N.A00(context, fbUserSession, user, AbstractC22357AkI.A1a(user) ? 1 : 0);
        C1CQ c1cq = C1CQ.CAN_REQUEST;
        interfaceC30122E9i.C7A(c1cq);
        c0x0.A1P(ECE.A00(665), new Bundle(0));
        ((C26971CmZ) C273418w.A0D(dau.A00)).A00 = c1cq;
    }
}
