package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Gtd, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35514Gtd implements InterfaceC36322HNx {
    public final /* synthetic */ long A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ GQE A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;

    public C35514Gtd(FbUserSession fbUserSession, GQE gqe, String str, String str2, long j) {
        this.A02 = gqe;
        this.A01 = fbUserSession;
        this.A03 = str;
        this.A04 = str2;
        this.A00 = j;
    }

    @Override // p000X.InterfaceC36322HNx
    public final void CIh(InterfaceC36411HRl interfaceC36411HRl) {
        C24750yX.A0G(interfaceC36411HRl, 0);
        GQE gqe = this.A02;
        GQE.A01(this.A01, gqe, this.A03, this.A04, interfaceC36411HRl.As9(), this.A00);
    }
}
