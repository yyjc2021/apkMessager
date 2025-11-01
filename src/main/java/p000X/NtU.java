package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.QuickPerformanceLogger;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NtU implements OYN {
    public FbUserSession A00;
    public C273418w A01;
    public InterfaceC50838Of8 A02;
    public NtW A03;
    public C46965MYk A04;
    public QuickPerformanceLogger A05;

    @Override // p000X.OYN
    public C46107LqW ALQ(C5GU c5gu) {
        C46107LqW c46107LqWA00 = Mf4.A00(this.A00, new C29978E3t(2, c5gu, this));
        boolean z = c46107LqWA00.A02;
        if (!z) {
            return AbstractC44811L6q.A0H(c46107LqWA00, null, z);
        }
        Object obj = c46107LqWA00.A00;
        if (obj == null) {
            throw AnonymousClass001.A0O();
        }
        C46948MXp c46948MXp = (C46948MXp) obj;
        C24750yX.A0G(c46948MXp, 1);
        NtY ntY = new NtY();
        ntY.A00 = c46948MXp;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC44810L6p.A0P(ntY, null, true);
    }

    @Override // p000X.OYN
    public C46965MYk Atw() {
        return this.A04;
    }

    @Override // p000X.OYN
    public CYC AvI() {
        return (CYC) C273418w.A0D(this.A01);
    }

    @Override // p000X.OYN
    public QuickPerformanceLogger B8J() {
        return this.A05;
    }

    @Override // p000X.OYN
    public /* bridge */ /* synthetic */ InterfaceC50836Of6 BMN() {
        return this.A03;
    }
}
