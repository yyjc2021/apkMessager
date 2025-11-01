package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes5.dex */
public final class AK7 implements InterfaceC22133AgJ {

    /* renamed from: $t */
    public final int f815$t;

    public AK7(int i) {
        this.f815$t = i;
    }

    @Override // p000X.InterfaceC22133AgJ
    public /* synthetic */ C1GB AlU(FbUserSession fbUserSession) {
        return null;
    }

    @Override // p000X.InterfaceC22133AgJ
    public /* bridge */ /* synthetic */ boolean BWl(Object obj) {
        switch (this.f815$t) {
            case 0:
                return AbstractC165627oS.A11((InterfaceC21908AcS) obj).A01.A00.A00(122);
            case 1:
                return true;
            case 2:
                InterfaceC164647mX interfaceC164647mX = AbstractC165627oS.A11((InterfaceC21908AcS) obj).A00;
                if (AbstractC169577wC.A01(interfaceC164647mX)) {
                    return false;
                }
                C9IU c9iu = (C9IU) interfaceC164647mX.B09(AM3.A00);
                return (c9iu != null ? c9iu.A00 : null) == EnumC182658ij.A02;
            default:
                return false;
        }
    }
}
