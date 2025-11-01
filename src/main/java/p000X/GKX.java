package p000X;

import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes7.dex */
public final class GKX {
    public static final FO6 A0E = FO6.LANDING_STATE;
    public Handler A00;
    public InterfaceC76223ei A01;
    public C34053G2c A02;
    public final long A03;
    public final C273418w A0C;
    public final boolean A0D;
    public final C273418w A0B = C273318u.A00(99318);
    public final C273418w A0A = AbstractC22354AkF.A0J();
    public final C273418w A04 = C273518x.A00(99316);
    public final C273418w A08 = C273518x.A00(99348);
    public final C273418w A07 = C273518x.A00(99347);
    public final C273418w A05 = AbstractC165607oQ.A0O();
    public final C273418w A06 = C273518x.A00(16458);
    public final C273418w A09 = AbstractC22354AkF.A0A();

    public GKX() {
        C273418w c273418wA0L = ECG.A0L();
        this.A0C = c273418wA0L;
        C273418w.A0G(c273418wA0L);
        C1BN.A09();
        this.A0D = C18N.A1X(C1CO.A08(), 36315932762909136L);
        this.A03 = ((GLI) C273418w.A0D(this.A0B)).A00();
    }

    public final void A00(FbUserSession fbUserSession, G6C g6c, C34053G2c c34053G2c) {
        C24750yX.A0I(fbUserSession, g6c);
        this.A02 = c34053G2c;
        C273418w.A0E(this.A09).execute(new HFR(fbUserSession, AbstractC29061Hl.A02(fbUserSession, 66145), g6c, c34053G2c, this, new HEH(fbUserSession, c34053G2c, this), C18N.A1X(C273418w.A09(this.A0C), 36321507630794388L) ? "issue_ranking_score" : "issue_bcf_real_time_ranking_scores"));
    }
}
