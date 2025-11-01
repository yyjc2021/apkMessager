package p000X;

/* renamed from: X.AQq, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21540AQq implements Runnable {
    public static final String __redex_internal_original_name = "MessengerWebrtcUiHandler$onCallModeratorApproved$1";
    public final /* synthetic */ C8BY A00;

    public RunnableC21540AQq(C8BY c8by) {
        this.A00 = c8by;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C78353kW c78353kW = C78343kV.A03;
        c78353kW.A05("MessengerWebrtcUiHandler", "onCallModeratorApproved", C18N.A1Z());
        C8JM c8jm = (C8JM) this.A00.A0c.get();
        C56332fO c56332fOA00 = C8JM.A00(c8jm, "approved_to_join");
        String strA02 = C8JM.A02(c8jm);
        if (c56332fOA00 != null) {
            c56332fOA00.A0C("links_link_url", strA02);
            c56332fOA00.Beo();
        }
        AbstractC165627oS.A1P(c78353kW, "approved_to_join", strA02);
    }
}
