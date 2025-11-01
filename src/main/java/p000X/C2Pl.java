package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.2Pl */
/* loaded from: classes2.dex */
public final class C2Pl {
    public final boolean A00;
    public final boolean A01;
    public final boolean A02;
    public final InterfaceC90164Io A03;

    public C2Pl() {
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        this.A03 = interfaceC90164IoA08;
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
        this.A01 = mobileConfigUnsafeContext.Ac4(36322761762033006L);
        this.A00 = mobileConfigUnsafeContext.Ac4(36322761761508712L);
        this.A02 = mobileConfigUnsafeContext.Ac4(36322761761901932L);
    }

    public static final boolean A00(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        return ((MobileConfigUnsafeContext) C1CO.A03()).AcD(C1DO.A0A, 72340842837186514L);
    }

    public static final boolean A01(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        return ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341044699601354L);
    }
}
