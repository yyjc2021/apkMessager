package p000X;

import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class AK8 implements InterfaceC22133AgJ {
    public boolean A00 = true;
    public boolean A01 = false;

    @NeverInline
    public AK8() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC22133AgJ
    public /* synthetic */ C1GB AlU(FbUserSession fbUserSession) {
        return null;
    }

    @Override // p000X.InterfaceC22133AgJ
    public /* bridge */ /* synthetic */ boolean BWl(Object obj) {
        InterfaceC164647mX interfaceC164647mX = (InterfaceC164647mX) obj;
        C24750yX.A0G(interfaceC164647mX, 0);
        boolean z = this.A01;
        return !AbstractC169747wT.A00(interfaceC164647mX, z) && (!(interfaceC164647mX instanceof C5WZ) || ((C5WZ) interfaceC164647mX).A01.size() <= 1 || this.A00) && !((interfaceC164647mX instanceof C113955Wf) && (((AbstractC187088rA) interfaceC164647mX).B09(C68X.A00) == null || z));
    }
}
