package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;

/* renamed from: X.9SA */
/* loaded from: classes5.dex */
public final class C9SA extends C94B {
    public final MigColorScheme A00;

    public C9SA() {
        super(C18N.A0D());
        this.A00 = LightColorScheme.A00();
    }

    @Override // p000X.C94B
    public C1GB A04(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC187048r6 interfaceC187048r6, InterfaceC22305AjS interfaceC22305AjS, C181488gO c181488gO, InterfaceC187018r0 interfaceC187018r0) {
        C24750yX.A0G(fbUserSession, 0);
        C18Q.A0W(c181488gO, interfaceC22305AjS, c41681s6);
        return A02(fbUserSession, c41681s6, interfaceC187048r6, interfaceC22305AjS, c181488gO, null, interfaceC187018r0);
    }
}
