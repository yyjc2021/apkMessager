package p000X;

import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.functions.Function2;

/* renamed from: X.ItU */
/* loaded from: classes8.dex */
public final class C39702ItU extends MYU {
    public final FbUserSession A00;
    public final String A01;
    public final InterfaceC90234Iy A02;
    public final Function2 A03;

    public C39702ItU() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC93754aD.A0l(65552);
        this.A02 = interfaceC90234Iy;
        FbUserSession fbUserSession = C19p.A07;
        this.A00 = C1BN.A06(interfaceC90234Iy);
        this.A01 = C18O.A0k(C1CO.A08(), 36889521349986137L);
        this.A03 = new C36488HVg(this, 22);
    }

    @Override // p000X.MYU
    public Function2 A01() {
        return this.A03;
    }
}
