package p000X;

import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.598 */
/* loaded from: classes4.dex */
public final class AnonymousClass598 implements InterfaceC163577kg {
    @Override // p000X.InterfaceC163577kg
    public /* bridge */ /* synthetic */ C1GB AJh(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC163557ke interfaceC163557ke) {
        AnonymousClass599 anonymousClass599 = (AnonymousClass599) interfaceC163557ke;
        C24750yX.A0I(fbUserSession, c41681s6);
        C24750yX.A0G(anonymousClass599, 2);
        C271918d c271918d = new C271918d(C41681s6.A00(c41681s6), 66203);
        String str = anonymousClass599.A02;
        CharSequence charSequence = anonymousClass599.A01;
        MigColorScheme migColorScheme = (MigColorScheme) c271918d.get();
        LiveData liveData = anonymousClass599.A00;
        AbstractC93764aE.A0k(2, str, charSequence, migColorScheme);
        C154727Kj c154727Kj = new C154727Kj();
        c154727Kj.A01 = fbUserSession;
        c154727Kj.A04 = str;
        c154727Kj.A03 = charSequence;
        c154727Kj.A02 = migColorScheme;
        c154727Kj.A00 = liveData;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c154727Kj;
    }

    @Override // p000X.InterfaceC163577kg
    public Class BH9() {
        return AnonymousClass599.class;
    }
}
