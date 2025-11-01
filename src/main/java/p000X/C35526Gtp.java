package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.Gtp, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35526Gtp implements E8D {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C32816Fcc A01;

    public C35526Gtp(FbUserSession fbUserSession, C32816Fcc c32816Fcc) {
        this.A01 = c32816Fcc;
        this.A00 = fbUserSession;
    }

    @Override // p000X.E8D
    public final void CEf() {
        AbstractC272018e.A05(101076);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        C1DO c1do = C1DO.A09;
        ((MobileConfigUnsafeContext) interfaceC90164IoA08).AcD(c1do, 36322435343207294L);
        AbstractC272018e.A05(101075);
        ((MobileConfigUnsafeContext) C1CO.A08()).AcD(c1do, 36322435343272831L);
    }
}
