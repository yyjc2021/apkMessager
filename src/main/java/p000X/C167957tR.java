package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.7tR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C167957tR implements InterfaceC44631Kzp {
    public final FbUserSession A00;

    public C167957tR(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC44631Kzp
    public boolean BZY(InterfaceC21908AcS interfaceC21908AcS, int i) {
        C24750yX.A0G(interfaceC21908AcS, 0);
        C5WZ c5wz = (C5WZ) ((C131016Ek) interfaceC21908AcS).A00;
        C24750yX.A0G(c5wz, 1);
        C272118f.A01(68538);
        C4A5 c4a5A03 = C1CO.A03();
        C1DO c1do = C1DO.A0A;
        return C85Y.A00.A01(c5wz.A01, ((MobileConfigUnsafeContext) C1CO.A03()).AcD(c1do, 72339421202744607L)) >= ((int) ((MobileConfigUnsafeContext) c4a5A03).AxU(c1do, 72620896178798811L));
    }
}
