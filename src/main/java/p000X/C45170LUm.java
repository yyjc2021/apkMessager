package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.LUm, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45170LUm extends MMR {
    public final C47901MqB A00;
    public final C273418w A01 = AbstractC165607oQ.A0K();
    public final InterfaceC90164Io A02;
    public final FbUserSession A03;
    public final InterfaceC90234Iy A04;

    public C45170LUm() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC93754aD.A0l(65552);
        this.A04 = interfaceC90234Iy;
        FbUserSession fbUserSession = C19p.A07;
        this.A03 = C1BN.A06(interfaceC90234Iy);
        this.A02 = C1CO.A08();
        InterfaceC12540aG interfaceC12540aGA0K = AbstractC93754aD.A0K();
        C48125MuD c48125MuD = C48125MuD.A05;
        String str = (c48125MuD == null || (str = c48125MuD.A02) == null) ? "" : str;
        C24750yX.A0G(interfaceC12540aGA0K, 1);
        C47901MqB c47901MqB = new C47901MqB();
        c47901MqB.A00 = interfaceC12540aGA0K;
        c47901MqB.A01 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c47901MqB;
    }
}
