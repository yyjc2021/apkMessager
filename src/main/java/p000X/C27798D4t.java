package p000X;

/* renamed from: X.D4t */
/* loaded from: classes6.dex */
public final class C27798D4t {
    public static final C28061Ce A01;
    public static final C28061Ce A02;
    public static final C28061Ce A03;
    public final C273418w A00 = C18N.A0L();

    static {
        C28061Ce c28061Ce = AbstractC28041Cc.A0B;
        A02 = c28061Ce.A06("privacy_checkup/").A06("seen_state/");
        A03 = c28061Ce.A06("privacy_checkup/").A06("unread_badge/last_seen_time/");
        A01 = c28061Ce.A06("privacy_checkup/").A06("contact_info/last_clicked_time/");
    }

    public final void A00(String str) {
        AbstractC22359AkK.A1Q(C273418w.A0A(this.A00), C28061Ce.A01.A03(A02, str));
    }

    public final boolean A01(String str) {
        C28061Ce c28061CeA03 = C28061Ce.A01.A03(A02, str);
        C0M4 c0m4 = this.A00.A00;
        return C18N.A0R(c0m4).BRj(c28061CeA03) && C18N.A0R(c0m4).Ac7(c28061CeA03, false);
    }
}
