package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes7.dex */
public final class H01 implements InterfaceC36361HPm {
    public final /* synthetic */ long A00;
    public final /* synthetic */ C5RR A01;
    public final /* synthetic */ String A02;

    public H01(C5RR c5rr, String str, long j) {
        this.A01 = c5rr;
        this.A00 = j;
        this.A02 = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0047  */
    @Override // p000X.InterfaceC36361HPm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C34038G1g ASe() throws NumberFormatException {
        boolean z;
        Object obj;
        C5RD c5rd = (C5RD) this.A01.A08.get();
        long j = this.A00;
        String str = this.A02;
        C35731Gzz c35731Gzz = new C35731Gzz(c5rd);
        FbUserSession fbUserSession = c5rd.A01;
        int iA01 = AnonymousClass001.A01(AbstractC272018e.A05(100563));
        C5R3 c5r3 = c5rd.A06;
        GKF gkfA02 = c5rd.A02(fbUserSession, new FAr(c5r3.A01, (C0Js) c5r3.A02.get(), c35731Gzz, c5r3, "/t_ms"), str, iA01, j);
        if (!gkfA02.A04 || (obj = gkfA02.A03) == null) {
            z = true;
        } else {
            z = false;
            if (!((FYM) obj).A02) {
            }
        }
        return new C34038G1g(z, gkfA02);
    }

    @Override // p000X.InterfaceC36361HPm
    public void C4N(long j) {
        GC5 gc5 = this.A01.A0F;
        C2R7 c2r7A0H = ECF.A0H("sync_create_queue_error");
        c2r7A0H.A0D("backOffAmount", j);
        gc5.A00.A00(c2r7A0H, FLP.MESSAGES_QUEUE_TYPE);
    }
}
