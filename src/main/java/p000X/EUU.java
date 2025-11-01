package p000X;

import com.facebook.auth.component.listener.interfaces.AuthenticationResult;
import com.facebook.auth.credentials.FacebookCredentials;
import com.facebook.auth.protocol.AuthenticationResultImpl;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes7.dex */
public final class EUU extends OGL {
    public static final String __redex_internal_original_name = "CollectiveAuthOperationListenerImpl$32";
    public final /* synthetic */ AuthenticationResult A00;
    public final /* synthetic */ N1A A01;
    public final /* synthetic */ C48087MtP A02;

    /* JADX WARN: Illegal instructions before constructor call */
    public EUU(AuthenticationResult authenticationResult, N1A n1a, C48087MtP c48087MtP, Class cls) {
        String strA00 = C18M.A00(1935);
        this.A01 = n1a;
        this.A00 = authenticationResult;
        this.A02 = c48087MtP;
        super(cls, "AdminedPagesDataStore", strA00);
    }

    @Override // p000X.OGL
    public void A01() {
        ListenableFuture listenableFuture;
        Object obj = this.A01.A06.get();
        C85413yO c85413yO = (C85413yO) obj;
        AuthenticationResult authenticationResult = this.A00;
        synchronized (obj) {
            FacebookCredentials facebookCredentials = ((AuthenticationResultImpl) authenticationResult).A00;
            String str = facebookCredentials.A00;
            if ((str == null && (str = facebookCredentials.A07) == null) || !str.equals(c85413yO.A04)) {
                c85413yO.A04 = str;
                C1BN.A0B();
                C85413yO.A02(null, c85413yO);
                C1080755n c1080755n = (C1080755n) c85413yO.A0B.get();
                c1080755n.A04();
                c1080755n.A03();
                c1080755n.A02 = false;
                C1080355j c1080355j = c85413yO.A03;
                if (c1080355j != null && (listenableFuture = c1080355j.A00) != null) {
                    listenableFuture.cancel(true);
                    c85413yO.A03 = null;
                }
                c85413yO.A05 = true;
                c85413yO.A06.Cus(AbstractC76793hO.A00(417));
            }
        }
    }
}
