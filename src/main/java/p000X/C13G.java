package p000X;

/* renamed from: X.13G, reason: invalid class name */
/* loaded from: classes.dex */
public final class C13G implements Runnable {
    public static final String __redex_internal_original_name = "FbnsConnectionManager$CallbackHandler$7";
    public final /* synthetic */ C13H A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ Throwable A03;

    public C13G(C13H c13h, String str, String str2, Throwable th) {
        this.A00 = c13h;
        this.A01 = str;
        this.A02 = str2;
        this.A03 = th;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A00.A02.A0N.AS9(this.A01, this.A02, this.A03);
    }
}
