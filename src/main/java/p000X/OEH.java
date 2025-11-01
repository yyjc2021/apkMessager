package p000X;

/* loaded from: classes9.dex */
public final class OEH implements Runnable {
    public static final String __redex_internal_original_name = "LogsManager$clearLogs$2";
    public final /* synthetic */ NP0 A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ String A02;

    public OEH(NP0 np0, String str, String str2) {
        this.A00 = np0;
        this.A01 = str;
        this.A02 = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NP0.A00(this.A00, this.A01, this.A02).delete();
    }
}
