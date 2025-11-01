package p000X;

import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes5.dex */
public final class AK9 implements InterfaceC22133AgJ {

    /* renamed from: $t */
    public final int f816$t;
    public final Object A00;

    @NeverInline
    public AK9(FbUserSession fbUserSession, int i) {
        this.f816$t = i;
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC22133AgJ
    public /* synthetic */ C1GB AlU(FbUserSession fbUserSession) {
        return null;
    }

    @Override // p000X.InterfaceC22133AgJ
    public /* bridge */ /* synthetic */ boolean BWl(Object obj) {
        int i = this.f816$t;
        C131016Ek c131016EkA11 = AbstractC165627oS.A11((InterfaceC21908AcS) obj);
        if (!c131016EkA11.A01.A00.A00(i != 0 ? 102 : 122)) {
            return false;
        }
        InterfaceC164647mX interfaceC164647mX = c131016EkA11.A00;
        if (AbstractC169577wC.A01(interfaceC164647mX)) {
            return false;
        }
        return (((AbstractC187088rA) interfaceC164647mX).A04 == C2ZY.A07 && C18N.A1X(C1CO.A03(), 72342015362211986L)) ? false : true;
    }
}
