package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.5AR */
/* loaded from: classes4.dex */
public final class C5AR implements InterfaceC163577kg {
    @Override // p000X.InterfaceC163577kg
    public /* bridge */ /* synthetic */ C1GB AJh(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC163557ke interfaceC163557ke) {
        C5AS c5as = (C5AS) interfaceC163557ke;
        AbstractC93764aE.A13(fbUserSession, c41681s6, c5as);
        CharSequence charSequence = c5as.A02;
        MigColorScheme migColorScheme = c5as.A01;
        boolean z = c5as.A03;
        return new C25098BqR(null, C29V.A0B, c5as.A00, EnumC94054aj.A02, migColorScheme, charSequence, null, null, null, z);
    }

    @Override // p000X.InterfaceC163577kg
    public Class BH9() {
        return C5AS.class;
    }
}
