package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.6o2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C143956o2 implements InterfaceC90574Ko {
    public final FbUserSession A00;
    public final EnumC28021Bz A01;

    public C143956o2(FbUserSession fbUserSession, EnumC28021Bz enumC28021Bz) {
        this.A00 = fbUserSession;
        this.A01 = enumC28021Bz;
    }

    @Override // p000X.InterfaceC90574Ko
    public boolean isEnabled() {
        C271918d c271918d = new C271918d(68485);
        if (this.A01 == EnumC28021Bz.A1o) {
            return false;
        }
        c271918d.get();
        if (((int) ((MobileConfigUnsafeContext) C1CO.A08()).AxU(C1DO.A07, 36597923137261823L)) == 1) {
            return !C273418w.A0B(((C64I) C272118f.A01(68484)).A00).BRj(C64I.A01);
        }
        return false;
    }
}
