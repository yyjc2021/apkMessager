package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;

/* loaded from: classes7.dex */
public final class GQG {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public String A04;
    public String A05;
    public ListenableFuture A06;

    public static final C2AH A00(GQG gqg, ImmutableList immutableList, List list, List list2) {
        ListenableFuture listenableFuture = gqg.A06;
        if (listenableFuture == null) {
            throw AnonymousClass001.A0O();
        }
        return ECJ.A0Z(gqg.A01, new H7B(1, immutableList, list2, gqg, list), listenableFuture);
    }

    public static final void A01(FO1 fo1, GQG gqg, ImmutableList immutableList) {
        gqg.A06 = ECG.A0k(ECH.A0p(gqg.A01), new HGI(7, immutableList, gqg, fo1));
    }

    public static final boolean A02(GQG gqg) {
        return GLR.A00(gqg.A00, (GLR) C273418w.A0D(gqg.A02)) && C18N.A1X(C1CO.A08(), 36313948487884768L) && gqg.A06 != null;
    }

    public final void A03(ImmutableList immutableList) {
        C24750yX.A0G(immutableList, 0);
        GLR glr = (GLR) C273418w.A0D(this.A02);
        FbUserSession fbUserSession = this.A00;
        if (glr.A01(fbUserSession) && GLR.A00(fbUserSession, (GLR) C273418w.A0D(this.A02)) && C18N.A1X(C1CO.A08(), 36313948488343525L) && ((GLR) C273418w.A0D(this.A02)).A04(fbUserSession)) {
            A01(FO1.OMNIPICKER_PLUS_BUTTON, this, immutableList);
        }
    }
}
