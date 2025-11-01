package p000X;

/* loaded from: classes9.dex */
public final class OFD implements Runnable {
    public static final String __redex_internal_original_name = "LogsManager$dumpLogs$2";
    public final /* synthetic */ NP0 A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;

    public OFD(NP0 np0, String str, String str2, String str3) {
        this.A00 = np0;
        this.A01 = str;
        this.A02 = str2;
        this.A03 = str3;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        NP0.A02(this.A00, this.A01, this.A02, this.A03);
    }
}
