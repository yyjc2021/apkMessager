package p000X;

/* loaded from: classes7.dex */
public final class H9i implements Runnable {
    public static final String __redex_internal_original_name = "CommunityMentionsQueryManager$storedProcedureChangedListener$1$1";
    public final /* synthetic */ GKZ A00;

    public H9i(GKZ gkz) {
        this.A00 = gkz;
    }

    @Override // java.lang.Runnable
    public final void run() throws NumberFormatException {
        GKZ gkz = this.A00;
        ECI.A1M(gkz.A02);
        C52742Wq c52742Wq = gkz.A01;
        String str = gkz.A0A;
        if (str == null) {
            throw AnonymousClass001.A0O();
        }
        long j = Long.parseLong(str);
        int i = GKZ.A0H.value;
        c52742Wq.A0E(ECr.A00(gkz, 17), AbstractC22357AkI.A0f(gkz.A05).A00("951388345621219"), i, j, false);
    }
}
