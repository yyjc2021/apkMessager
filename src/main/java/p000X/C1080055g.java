package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.55g */
/* loaded from: classes4.dex */
public final class C1080055g extends C48Q {
    public FbUserSession A00;
    public C0M4 A01;
    public C2AO A02;
    public C85413yO A03;

    /* JADX WARN: Removed duplicated region for block: B:72:0x0043  */
    @Override // p000X.C48Q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ C36801iO A02(Object obj) {
        boolean zA1T;
        boolean z;
        boolean z2;
        long j;
        C85413yO c85413yO = this.A03;
        synchronized (c85413yO) {
            zA1T = C18O.A1T((c85413yO.A00 > 0L ? 1 : (c85413yO.A00 == 0L ? 0 : -1)));
        }
        if (!zA1T) {
            return C48Q.A03;
        }
        if (!ECE.A00(23).equals(obj)) {
            synchronized (c85413yO) {
                z2 = c85413yO.A05;
            }
            if (!z2) {
                long jA0D = C18P.A0D(this.A01);
                C85413yO c85413yO2 = this.A03;
                synchronized (c85413yO2) {
                    j = c85413yO2.A00;
                }
                z = jA0D - j > ((long) C2AO.A00());
            }
        }
        return new C36801iO(z ? C0RG.A01 : C0RG.A0C, c85413yO.A04());
    }

    @Override // p000X.C48Q
    public /* bridge */ /* synthetic */ ListenableFuture A04(Object obj) {
        return this.A03.A05(this.A00, (String) obj);
    }
}
