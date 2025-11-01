package p000X;

/* loaded from: classes9.dex */
public final class OEX implements Runnable {
    public static final String __redex_internal_original_name = "BrowserLiteWebViewClient$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ LVI A01;
    public final /* synthetic */ LVK A02;
    public final /* synthetic */ String A03;

    public OEX(LVI lvi, LVK lvk, String str, long j) {
        this.A01 = lvi;
        this.A02 = lvk;
        this.A03 = str;
        this.A00 = j;
    }

    @Override // java.lang.Runnable
    public void run() {
        LVK lvk = this.A02;
        String str = this.A03;
        long j = this.A00;
        if (lvk.A0R()) {
            return;
        }
        NBY.A01.A05("FB tracking %s requested", str);
        int iHashCode = str.hashCode();
        if (iHashCode == 3710) {
            if (str.equals("tr") && lvk.A09 == -1) {
                lvk.A09 = j;
                return;
            }
            return;
        }
        if (iHashCode == 98107086) {
            if (str.equals("ga_js") && lvk.A03 == -1) {
                lvk.A03 = j;
                return;
            }
            return;
        }
        if (iHashCode == 1017223877) {
            if (str.equals("ga_collect") && lvk.A02 == -1) {
                lvk.A02 = j;
                return;
            }
            return;
        }
        if (iHashCode == 1457680597 && str.equals("fbevents") && lvk.A01 == -1) {
            lvk.A01 = j;
        }
    }
}
