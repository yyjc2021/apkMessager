package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.8QS */
/* loaded from: classes5.dex */
public final class C8QS {
    public final C273418w A00;
    public final FbUserSession A01;
    public final InterfaceC90234Iy A02;
    public final C1Ae A03;

    public C8QS(C1Ae c1Ae) {
        this.A03 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A09(interfaceC76673fl, 65552);
        this.A02 = interfaceC90234Iy;
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        this.A01 = fbUserSessionA06;
        this.A00 = AbstractC29061Hl.A01(interfaceC76673fl, fbUserSessionA06, 66451);
    }
}
