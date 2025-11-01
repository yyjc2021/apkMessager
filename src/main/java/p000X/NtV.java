package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NtV implements OYN {
    public final FbUserSession A00;
    public final InterfaceC50838Of8 A01;
    public final NtX A02;
    public final C273418w A03;
    public final C46965MYk A04;
    public final QuickPerformanceLogger A05;

    public NtV(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        NtX ntX = new NtX();
        ntX.A00 = fbUserSession;
        ntX.A01 = C1CO.A03();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = ntX;
        Nt5 nt5 = new Nt5();
        nt5.A00 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = nt5;
        NtQ ntQ = new NtQ();
        ntQ.A00 = fbUserSession;
        NtS ntS = new NtS();
        ntS.A00 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ntQ.A01 = ntS;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C46965MYk c46965MYk = new C46965MYk();
        c46965MYk.A00 = ntQ;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A04 = c46965MYk;
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 83268);
        QuickPerformanceLogger qPLInstance = QuickPerformanceLoggerProvider.getQPLInstance();
        if (qPLInstance == null) {
            throw AnonymousClass001.A0O();
        }
        this.A05 = qPLInstance;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.OYN
    public C46107LqW ALQ(C5GU c5gu) {
        boolean z;
        C46107LqW c46107LqWA01;
        NtZ ntZ;
        NtX ntX = this.A02;
        if (C18N.A1X(ntX.A01, 72341070470715870L)) {
            c46107LqWA01 = Mf4.A00(this.A00, new C29978E3t(4, c5gu, this));
            if (c46107LqWA01.A02) {
                Object obj = c46107LqWA01.A00;
                if (obj == null) {
                    throw AnonymousClass001.A0O();
                }
                C46948MXp c46948MXp = (C46948MXp) obj;
                z = true;
                C24750yX.A0G(c46948MXp, 1);
                NtY ntY = new NtY();
                ntY.A00 = c46948MXp;
                ntZ = ntY;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return AbstractC44810L6p.A0P(ntZ, null, z);
            }
            return AbstractC44811L6q.A0H(c46107LqWA01, null, c46107LqWA01.A02);
        }
        FbUserSession fbUserSession = this.A00;
        z = true;
        C48267MyK c48267MyK = new C48267MyK();
        c48267MyK.A00 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c46107LqWA01 = c48267MyK.A01(ntX, this.A01, c5gu, new C48231Mwm());
        if (c46107LqWA01.A02) {
            Object obj2 = c46107LqWA01.A00;
            if (obj2 == null) {
                throw AnonymousClass001.A0O();
            }
            NN2 nn2 = (NN2) obj2;
            C24750yX.A0G(nn2, 1);
            NtZ ntZ2 = new NtZ();
            ntZ2.A00 = nn2;
            ntZ = ntZ2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return AbstractC44810L6p.A0P(ntZ, null, z);
        }
        return AbstractC44811L6q.A0H(c46107LqWA01, null, c46107LqWA01.A02);
    }

    @Override // p000X.OYN
    public C46965MYk Atw() {
        return this.A04;
    }

    @Override // p000X.OYN
    public CYC AvI() {
        return (CYC) C273418w.A0D(this.A03);
    }

    @Override // p000X.OYN
    public QuickPerformanceLogger B8J() {
        return this.A05;
    }

    @Override // p000X.OYN
    public /* bridge */ /* synthetic */ InterfaceC50836Of6 BMN() {
        return this.A02;
    }
}
