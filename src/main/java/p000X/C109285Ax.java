package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.5Ax */
/* loaded from: classes4.dex */
public final class C109285Ax implements InterfaceC163587kh {
    @Override // p000X.InterfaceC163587kh
    public /* bridge */ /* synthetic */ C1GB AKi(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC162277iT interfaceC162277iT) {
        C109295Ay c109295Ay = (C109295Ay) interfaceC162277iT;
        Integer num = c109295Ay.A01;
        MigColorScheme migColorScheme = c109295Ay.A00;
        String str = c109295Ay.A02;
        if (num == null) {
            num = null;
        }
        C24750yX.A0G(migColorScheme, 1);
        C154687Kf c154687Kf = new C154687Kf();
        c154687Kf.A00 = migColorScheme;
        c154687Kf.A01 = num;
        c154687Kf.A02 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c154687Kf;
    }

    @Override // p000X.InterfaceC163587kh
    public Class BH9() {
        return C109295Ay.class;
    }
}
