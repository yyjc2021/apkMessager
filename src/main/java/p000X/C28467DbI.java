package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.DbI, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28467DbI implements C2YB {
    public final FbUserSession A00;
    public final MigColorScheme A01;

    @NeverInline
    public C28467DbI(FbUserSession fbUserSession, MigColorScheme migColorScheme) {
        C24750yX.A0G(migColorScheme, 1);
        this.A01 = migColorScheme;
        this.A00 = fbUserSession;
    }

    @Override // p000X.C2YB
    public /* bridge */ /* synthetic */ C1GB Cpm(C41681s6 c41681s6, Object obj, Object obj2) {
        C2YG c2yg = (C2YG) obj;
        C24750yX.A0G(c2yg, 1);
        FbUserSession fbUserSession = this.A00;
        InterfaceC78183kB interfaceC78183kB = c2yg.A00;
        MigColorScheme migColorScheme = this.A01;
        String str = c2yg.A01;
        C24750yX.A0G(interfaceC78183kB, 2);
        C24347BeK c24347BeK = new C24347BeK();
        c24347BeK.A00 = fbUserSession;
        c24347BeK.A02 = interfaceC78183kB;
        c24347BeK.A01 = migColorScheme;
        c24347BeK.A03 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24347BeK;
    }
}
