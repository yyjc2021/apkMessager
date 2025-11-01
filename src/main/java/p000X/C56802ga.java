package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;

/* renamed from: X.2ga, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C56802ga extends C1H4 {
    public final List A00;
    public final List A01;
    public final FbUserSession A02;
    public final MigColorScheme A03;

    public C56802ga(FbUserSession fbUserSession, MigColorScheme migColorScheme, List list, List list2) {
        this.A02 = fbUserSession;
        this.A03 = migColorScheme;
        this.A01 = list;
        this.A00 = list2;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Object objA00 = C2J4.A00(c479229a, new C61812rB(this, 41), new Object[]{this.A01, this.A00});
        C24750yX.A0C(objA00);
        return new C56822gc(this.A02, null, this.A03, (C56812gb) objA00, Float.valueOf(16.0f), Float.valueOf(2.0f), Float.valueOf(4.0f), null, 3, 0, false, false);
    }
}
