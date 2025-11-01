package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.6oQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C144196oQ implements InterfaceC90574Ko {
    public final FbUserSession A00;

    public C144196oQ(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC90574Ko
    public boolean isEnabled() {
        AbstractC29061Hl.A06(this.A00, 69469);
        return ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341736189337170L) && ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341736190320218L);
    }
}
