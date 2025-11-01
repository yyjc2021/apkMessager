package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes7.dex */
public final class H03 implements InterfaceC36361HPm {
    public final /* synthetic */ long A00;
    public final /* synthetic */ FEf A01;
    public final /* synthetic */ String A02;

    public H03(FEf fEf, String str, long j) {
        this.A01 = fEf;
        this.A00 = j;
        this.A02 = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x003c  */
    @Override // p000X.InterfaceC36361HPm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C34038G1g ASe() throws NumberFormatException {
        boolean z;
        FEg fEg = this.A01.A05;
        long j = this.A00;
        String str = this.A02;
        H00 h00 = new H00(fEg);
        FbUserSession fbUserSessionA01 = C1BN.A01();
        int iIntValue = fEg.A02.intValue();
        C5R3 c5r3 = fEg.A01;
        GKF gkfA02 = fEg.A02(fbUserSessionA01, new FAr(c5r3.A01, (C0Js) c5r3.A02.get(), h00, c5r3, "/t_ps"), str, iIntValue, j);
        if (gkfA02.A04) {
            z = ((FYM) gkfA02.A03).A02 ? false : true;
        }
        return new C34038G1g(z, gkfA02);
    }

    @Override // p000X.InterfaceC36361HPm
    public void C4N(long j) {
    }
}
