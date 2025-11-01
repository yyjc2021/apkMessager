package p000X;

/* renamed from: X.JmN */
/* loaded from: classes8.dex */
public final class C41717JmN {
    public String A00;
    public String A01;
    public boolean A02;
    public final /* synthetic */ C273418w A03;

    public C41717JmN(C273418w c273418w) {
        this.A03 = c273418w;
    }

    public final String A00() {
        String str = this.A01;
        if (str == null) {
            return null;
        }
        String str2 = this.A00;
        return str2 != null ? AbstractC10760Rg.A0b(str2, str, '_') : str;
    }

    public final void A01(String str, String str2) {
        String strA00 = A00();
        if (strA00 == null) {
            C273418w.A06(this.A03).DBR("instant_games_arcade", "Attempted to log without initializing logger");
            ((C40864JVq) AbstractC272018e.A05(115307)).A00("instant_games_arcade", "Attempted to log without initializing logger", null);
            return;
        }
        if (str.equals("scroll")) {
            if (this.A02) {
                return;
            } else {
                this.A02 = true;
            }
        } else if (str.equals(AbstractC22351AkC.A00(175))) {
            this.A02 = false;
        }
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1420));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f(AnonymousClass000.A00(81), strA00);
            c62112rgA0A.A7f("action", str);
            c62112rgA0A.A7f("surface", str2);
            c62112rgA0A.Beo();
        }
    }

    public C41717JmN() {
    }
}
