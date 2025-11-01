package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.ALa, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21394ALa implements C2YB {
    public final MigColorScheme A00;

    @NeverInline
    public C21394ALa(MigColorScheme migColorScheme) {
        C24750yX.A0G(migColorScheme, 1);
        this.A00 = migColorScheme;
    }

    @Override // p000X.C2YB
    public /* bridge */ /* synthetic */ C1GB Cpm(C41681s6 c41681s6, Object obj, Object obj2) {
        C24750yX.A0G(c41681s6, 0);
        FbUserSession fbUserSessionA09 = AbstractC93764aE.A09(c41681s6);
        MigColorScheme migColorScheme = this.A00;
        C24750yX.A0G(fbUserSessionA09, 1);
        C9K2 c9k2 = new C9K2();
        c9k2.A00 = fbUserSessionA09;
        c9k2.A01 = migColorScheme;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9k2;
    }
}
