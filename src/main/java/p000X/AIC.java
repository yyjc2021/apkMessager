package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes5.dex */
public final class AIC implements InterfaceC22128AgE {
    public final FbUserSession A00;
    public final ThreadKey A01;

    public AIC(FbUserSession fbUserSession, ThreadKey threadKey) {
        this.A01 = threadKey;
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC22128AgE
    public InterfaceC22127AgD AwO() {
        return new AIA(this, 6);
    }

    @Override // p000X.InterfaceC22128AgE
    public boolean BWk(ThreadKey threadKey, InterfaceC164647mX interfaceC164647mX) {
        String str;
        C24750yX.A0G(interfaceC164647mX, 1);
        C9IU c9iu = (C9IU) interfaceC164647mX.B09(AM3.A00);
        if ((c9iu != null ? c9iu.A00 : null) != EnumC182658ij.A03 && AbstractC165607oQ.A1Z(interfaceC164647mX)) {
            if (!(interfaceC164647mX instanceof C5W2)) {
                if ((interfaceC164647mX instanceof C5WZ) || (interfaceC164647mX instanceof C113955Wf)) {
                    try {
                        String str2 = C18N.A0D().getPackageManager().getPackageInfo("com.facebook.katana", 0).versionName;
                        if (str2 != null && (str = C18N.A1b(new C03L("\\.").A04(str2, 2), 0)[0]) != null) {
                            if (Integer.parseInt(str) <= 533 || !C18N.A1X(C1CO.A08(), 36318990789262185L)) {
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
            }
            return true;
        }
        return false;
    }
}
