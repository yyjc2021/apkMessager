package p000X;

/* renamed from: X.Ojn, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC51086Ojn implements Runnable {
    public static final String __redex_internal_original_name = "FbHeroPlayer$FbHeroPlayerListener$onDownstreamFormatChanged$1";
    public final /* synthetic */ C51063OjQ A00;
    public final /* synthetic */ String A01;

    public RunnableC51086Ojn(C51063OjQ c51063OjQ, String str) {
        this.A00 = c51063OjQ;
        this.A01 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        String str2;
        C02M.A05("FbHeroPlayer.mVideoPlayerListener.onStreamFormatDescriptionChanged", 1565527332);
        try {
            C51063OjQ c51063OjQ = this.A00;
            C188798v6 c188798v6 = c51063OjQ.A03;
            InterfaceC56019RuP interfaceC56019RuP = c51063OjQ.A0R;
            String str3 = this.A01;
            String str4 = "";
            if (c188798v6 == null) {
                str = "";
                str2 = "";
            } else {
                str = c188798v6.A07;
                str2 = c188798v6.A04;
                str4 = c188798v6.A06;
            }
            interfaceC56019RuP.CXO(str3, str, str2, str4);
            C02M.A00(-1845839403);
        } catch (Throwable th) {
            C02M.A00(-125505798);
            throw th;
        }
    }
}
