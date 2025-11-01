package p000X;

/* renamed from: X.Ic8, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38902Ic8 extends AbstractC41993JtO {
    public C273418w A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public L02 A04;

    public static final void A00(C56332fO c56332fO, EnumC40051IzR enumC40051IzR, C38902Ic8 c38902Ic8, String str, Throwable th) {
        C48215Mw4 c48215Mw4;
        if (C0JZ.A00(c56332fO)) {
            Boolean boolA0K = AnonymousClass001.A0K();
            c56332fO.A0A("client_enable_e2ee", boolA0K);
            c56332fO.A0C("custom_update_event", "message_send_failure");
            C40813JTo c40813JToA04 = AbstractC41993JtO.A04(c38902Ic8.A01);
            c56332fO.A0C("game_id", (c40813JToA04 == null || (c48215Mw4 = c40813JToA04.A05.A09) == null) ? null : c48215Mw4.A0f);
            c56332fO.A0A("is_e2ee", boolA0K);
            c56332fO.A0C("media_type", "IMAGE");
            C40813JTo c40813JToA042 = AbstractC41993JtO.A04(c38902Ic8.A01);
            c56332fO.A0C("session_id", c40813JToA042 != null ? c40813JToA042.A05.A0K : null);
            AbstractC36441HSw.A0T(enumC40051IzR, c56332fO, th);
        }
        NP2 np2 = (NP2) C273418w.A0D(c38902Ic8.A02);
        if (str == null && (str = th.getMessage()) == null) {
            str = "Unknown error";
        }
        np2.A0L("armadillo_custom_update_error", str, th);
    }
}
