package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DW1 implements InterfaceC163847l9 {
    public final /* synthetic */ C23361B5h A00;
    public final /* synthetic */ MigColorScheme A01;
    public final /* synthetic */ boolean A02;
    public final /* synthetic */ boolean A03;
    public final /* synthetic */ boolean A04;

    public DW1(C23361B5h c23361B5h, MigColorScheme migColorScheme, boolean z, boolean z2, boolean z3) {
        this.A01 = migColorScheme;
        this.A00 = c23361B5h;
        this.A04 = z;
        this.A02 = z2;
        this.A03 = z3;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private C24787BlQ A00(BTS bts) {
        MigColorScheme migColorScheme = this.A01;
        C23361B5h c23361B5h = this.A00;
        ThreadKey threadKey = c23361B5h.A02;
        String str = "threadKey";
        if (threadKey != null) {
            String strA0g = C18O.A0g(threadKey);
            if (!threadKey.A1L()) {
                boolean z = threadKey.A11();
                FbUserSession fbUserSession = c23361B5h.A00;
                if (fbUserSession != null) {
                    boolean z2 = this.A04;
                    boolean z3 = this.A02;
                    boolean z4 = this.A03;
                    InterfaceC44599KzJ interfaceC44599KzJ = c23361B5h.A01;
                    C29102DnB c29102DnB = new C29102DnB(c23361B5h, 18);
                    C24750yX.A0G(migColorScheme, 1);
                    C24787BlQ c24787BlQ = new C24787BlQ();
                    c24787BlQ.A03 = migColorScheme;
                    c24787BlQ.A04 = strA0g;
                    c24787BlQ.A09 = z;
                    c24787BlQ.A00 = fbUserSession;
                    c24787BlQ.A01 = bts;
                    c24787BlQ.A08 = z2;
                    c24787BlQ.A06 = z3;
                    c24787BlQ.A07 = z4;
                    c24787BlQ.A02 = interfaceC44599KzJ;
                    c24787BlQ.A05 = c29102DnB;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c24787BlQ;
                }
                str = "fbUserSession";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC163847l9
    public /* bridge */ /* synthetic */ C1GB Cpl(C41681s6 c41681s6, Object obj) {
        return A00((BTS) obj);
    }

    @Override // p000X.InterfaceC163847l9
    public C1GB Cq0(C41681s6 c41681s6) {
        return A00(null);
    }
}
