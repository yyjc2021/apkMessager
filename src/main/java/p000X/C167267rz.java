package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.7rz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C167267rz implements InterfaceC44631Kzp {
    public final FbUserSession A00;

    public C167267rz(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC44631Kzp
    public boolean BZY(InterfaceC21908AcS interfaceC21908AcS, int i) {
        C24750yX.A0G(interfaceC21908AcS, 0);
        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
        if (((AbstractC187088rA) interfaceC164647mX).A0F) {
            return false;
        }
        boolean z = interfaceC164647mX instanceof C5WZ;
        return (z && AbstractC12100Xa.A0Z(((C5WZ) interfaceC164647mX).A01) != null && ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340525008754061L)) || (z && ((C5WZ) interfaceC164647mX).A01.size() > 1 && ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340525009278354L)) || ((interfaceC164647mX instanceof C113945We) && ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340525009474965L));
    }
}
