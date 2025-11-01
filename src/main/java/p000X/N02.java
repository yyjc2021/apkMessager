package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes9.dex */
public final class N02 {
    public static final C28061Ce A03;
    public static final C28061Ce A04;
    public static final C28061Ce A05;
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;

    static {
        C28061Ce c28061CeA06 = AbstractC28041Cc.A0B.A06("msgr_contextual_contact_import/");
        A05 = c28061CeA06;
        A03 = c28061CeA06.A06("high_intent_impression_count");
        A04 = c28061CeA06.A06("high_intent_impression_last_seen_time_ms");
    }

    public int A00() {
        return C18N.A05(C273418w.A0B(this.A02), AbstractC22356AkH.A0a(C28061Ce.A01, A03, this.A00));
    }
}
