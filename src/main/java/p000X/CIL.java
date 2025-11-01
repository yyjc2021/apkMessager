package p000X;

import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.functions.Function2;

/* loaded from: classes6.dex */
public final class CIL extends MYU {
    public final FbUserSession A00;
    public final String A01;
    public final boolean A02;
    public final boolean A03;
    public final boolean A04;
    public final boolean A05;
    public final InterfaceC90234Iy A06;
    public final Function2 A07;

    public CIL(String str) {
        C24750yX.A0G(str, 1);
        this.A01 = str;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC93754aD.A0l(65552);
        this.A06 = interfaceC90234Iy;
        FbUserSession fbUserSession = C19p.A07;
        this.A00 = C1BN.A06(interfaceC90234Iy);
        this.A05 = C18N.A1X(C1CO.A03(), 72340619498428027L);
        this.A02 = C18N.A1X(C1CO.A08(), 36324617187514112L);
        this.A04 = C18N.A1X(C1CO.A08(), 36324617187710723L);
        this.A03 = C18N.A1X(C1CO.A08(), 36324617187907334L);
        this.A07 = new C22446Alm(this, 38);
    }

    @Override // p000X.MYU
    public Function2 A01() {
        return this.A07;
    }
}
