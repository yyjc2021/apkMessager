package p000X;

import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.59A */
/* loaded from: classes4.dex */
public final class C59A implements InterfaceC163577kg {
    @Override // p000X.InterfaceC163577kg
    public /* bridge */ /* synthetic */ C1GB AJh(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC163557ke interfaceC163557ke) {
        C59B c59b = (C59B) interfaceC163557ke;
        C24750yX.A0I(fbUserSession, c41681s6);
        C24750yX.A0G(c59b, 2);
        C271918d c271918d = new C271918d(C41681s6.A00(c41681s6), 66203);
        CharSequence charSequence = c59b.A01;
        MigColorScheme migColorScheme = (MigColorScheme) c271918d.get();
        LiveData liveData = c59b.A00;
        C18O.A1L(charSequence, 2, migColorScheme);
        C154697Kg c154697Kg = new C154697Kg();
        c154697Kg.A01 = fbUserSession;
        c154697Kg.A03 = charSequence;
        c154697Kg.A02 = migColorScheme;
        c154697Kg.A00 = liveData;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c154697Kg;
    }

    @Override // p000X.InterfaceC163577kg
    public Class BH9() {
        return C59B.class;
    }
}
