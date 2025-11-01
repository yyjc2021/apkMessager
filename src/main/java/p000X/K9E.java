package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
public final class K9E implements L0J {
    public static final String __redex_internal_original_name = "ZeroDialogImpl$ZeroDialogControllerListener";
    public FbUserSession A00;
    public InterfaceC44359KvM A01;
    public WeakReference A02;

    @Override // p000X.L0J
    public void Bt5() {
        this.A02.clear();
    }

    @Override // p000X.L0J
    public void BxF(Object obj) {
        InterfaceC44359KvM interfaceC44359KvM;
        ((AbstractC90794Lp) C272118f.A01(98397)).A09(C0RG.A0D);
        if (C18N.A1X(C1CO.A08(), 36310632789181480L)) {
            interfaceC44359KvM = this.A01;
        } else {
            interfaceC44359KvM = (InterfaceC44359KvM) this.A02.get();
            if (interfaceC44359KvM == null) {
                return;
            }
        }
        interfaceC44359KvM.BxG();
    }
}
