package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.74H, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C74H implements InterfaceC22133AgJ {
    public final boolean A00;

    public C74H(boolean z) {
        this.A00 = z;
    }

    @Override // p000X.InterfaceC22133AgJ
    public /* synthetic */ C1GB AlU(FbUserSession fbUserSession) {
        return null;
    }

    @Override // p000X.InterfaceC22133AgJ
    public /* bridge */ /* synthetic */ boolean BWl(Object obj) {
        InterfaceC164647mX interfaceC164647mX = (InterfaceC164647mX) obj;
        C24750yX.A0G(interfaceC164647mX, 0);
        if (AbstractC169747wT.A00(interfaceC164647mX, this.A00)) {
            return false;
        }
        if (interfaceC164647mX instanceof C113955Wf) {
            if (((AbstractC187088rA) interfaceC164647mX).B09(C68X.A00) == null) {
                return false;
            }
        } else if (AbstractC169737wS.A00(interfaceC164647mX)) {
            return false;
        }
        return true;
    }

    public C74H() {
        this(false);
    }
}
