package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.inbox.units.StaticUnitConfig;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* renamed from: X.2SH */
/* loaded from: classes2.dex */
public final class C2SH {
    public static final StaticUnitConfig A0D = new StaticUnitConfig(C0RG.A0Y, "128950834329188", AbstractC35771gZ.A00("128950834329188"), true);
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final List A0A;
    public final List A0B;
    public final ReadWriteLock A0C;

    public C2SH(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A06 = C273518x.A00(67888);
        this.A05 = C273318u.A00(68418);
        this.A03 = C273318u.A00(100523);
        this.A01 = C273518x.A00(67412);
        this.A08 = C273518x.A00(98436);
        this.A07 = AbstractC29061Hl.A02(fbUserSession, 67783);
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 83225);
        this.A09 = AbstractC29061Hl.A02(fbUserSession, 67461);
        this.A0A = new ArrayList();
        this.A0B = new ArrayList();
        this.A0C = new ReentrantReadWriteLock();
        this.A02 = C273518x.A00(68262);
    }
}
