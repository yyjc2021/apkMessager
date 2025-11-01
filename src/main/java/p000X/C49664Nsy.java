package p000X;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nsy, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49664Nsy implements InterfaceC60123U9b {
    public final C273418w A00 = C273518x.A00(131546);
    public final C273418w A01 = C273518x.A00(132556);

    @Override // p000X.InterfaceC60123U9b
    public MSZ B46() {
        C48144Mud c48144Mud = (C48144Mud) C273418w.A0D(this.A00);
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
        C24750yX.A0G(c48144Mud, 1);
        MSZ msz = new MSZ();
        msz.A00 = c48144Mud;
        msz.A02 = scheduledThreadPoolExecutor;
        msz.A01 = new ConcurrentHashMap();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return msz;
    }

    @Override // p000X.InterfaceC60123U9b
    public InterfaceC50421ORx BOk() {
        return (Nt1) C273418w.A0D(this.A01);
    }
}
