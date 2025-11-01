package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes7.dex */
public final class GKR {
    public HNN A00;
    public C2B8 A01;
    public ListenableFuture A02;
    public String A03;
    public final FbUserSession A04;
    public final C273418w A05 = ECF.A0X();
    public final C273418w A06;
    public final C273418w A07;
    public final Context A08;

    public GKR(FbUserSession fbUserSession, Context context) {
        this.A04 = fbUserSession;
        this.A08 = context;
        this.A06 = C273318u.A01(context, 99373);
        this.A07 = AbstractC29061Hl.A00(context, fbUserSession, 99375);
    }

    public static final void A00(GKR gkr, ImmutableList immutableList, boolean z) {
        HNN hnn = gkr.A00;
        if (hnn != null) {
            hnn.CHS(immutableList, gkr.A03, z);
        }
    }

    public final void A01(ImmutableList immutableList, String str, boolean z, boolean z2) {
        ListenableFuture listenableFutureA0o;
        this.A03 = str;
        C2B8 c2b8 = C2B8.A0M;
        C2B8 c2b82 = this.A01;
        if (c2b8 == c2b82 || C2B8.A0N == c2b82 || C2B8.A04 == c2b82) {
            C0M4 c0m4 = this.A06.A00;
            GLR glr = (GLR) c0m4.get();
            FbUserSession fbUserSession = this.A04;
            if (glr.A01(fbUserSession) && GLR.A00(fbUserSession, (GLR) c0m4.get()) && C18N.A1X(C1CO.A08(), 36313948487884768L)) {
                if (!z2) {
                    A00(this, C18N.A0c(), false);
                    GQG gqg = (GQG) C273418w.A0D(this.A07);
                    GLR glr2 = (GLR) C273418w.A0D(gqg.A02);
                    FbUserSession fbUserSession2 = gqg.A00;
                    if (GLR.A00(fbUserSession2, glr2) && C18N.A1X(C1CO.A08(), 36313948488343525L) && GQG.A02(gqg) && ((GLR) C273418w.A0D(gqg.A02)).A04(fbUserSession2)) {
                        listenableFutureA0o = GQG.A00(gqg, immutableList, null, null);
                    }
                    this.A02 = listenableFutureA0o;
                    C273418w.A0J(this.A05, new C35958H8w(6, this, immutableList, z), listenableFutureA0o);
                    return;
                }
                C273418w.A0G(this.A07);
                listenableFutureA0o = ECH.A0o();
                C24750yX.A0C(listenableFutureA0o);
                this.A02 = listenableFutureA0o;
                C273418w.A0J(this.A05, new C35958H8w(6, this, immutableList, z), listenableFutureA0o);
                return;
            }
        }
        A00(this, immutableList, z);
    }
}
