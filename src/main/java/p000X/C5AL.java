package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.5AL */
/* loaded from: classes4.dex */
public final class C5AL implements InterfaceC163577kg {
    @Override // p000X.InterfaceC163577kg
    public /* bridge */ /* synthetic */ C1GB AJh(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC163557ke interfaceC163557ke) {
        C5AM c5am = (C5AM) interfaceC163557ke;
        C25387Bvn c25387Bvn = new C25387Bvn();
        C154627Jz c154627Jz = new C154627Jz(c25387Bvn, c41681s6, 0, 0);
        String[] strArr = {"fbUserSession", "text"};
        c154627Jz.A03 = strArr;
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c154627Jz.A02 = bitSetA1D;
        c154627Jz.A01 = c25387Bvn;
        c154627Jz.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c25387Bvn.A00 = fbUserSession;
        bitSetA1D.set(0);
        c25387Bvn.A02 = c5am.A01;
        bitSetA1D.set(1);
        MigColorScheme migColorScheme = c5am.A00;
        if (migColorScheme != null) {
            c25387Bvn.A01 = migColorScheme;
        }
        AbstractC88894Cm.A00(bitSetA1D, strArr);
        c154627Jz.A0D();
        return c154627Jz.A01;
    }

    @Override // p000X.InterfaceC163577kg
    public Class BH9() {
        return C5AM.class;
    }
}
