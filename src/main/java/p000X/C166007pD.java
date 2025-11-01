package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;

/* renamed from: X.7pD */
/* loaded from: classes5.dex */
public final class C166007pD implements InterfaceC163087js {
    @Override // p000X.InterfaceC163087js
    /* renamed from: A00 */
    public boolean BZW(AbstractC187088rA abstractC187088rA) {
        C24750yX.A0G(abstractC187088rA, 0);
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        if (abstractC187088rA.B09(C1298869n.A00) != null) {
            return (abstractC187088rA instanceof C5W2) || (abstractC187088rA instanceof C113955Wf) || ((abstractC187088rA instanceof C130856Dp) && C18N.A1X(C1CO.A08(), 36324011596207208L));
        }
        return false;
    }
}
