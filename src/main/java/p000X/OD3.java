package p000X;

/* loaded from: classes9.dex */
public final class OD3 implements Runnable {
    public static final String __redex_internal_original_name = "FbIABJSScriptFetcher$fetchScriptTask$wrappedCallback$1$execute$1";
    public final /* synthetic */ OTA A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ boolean A02;

    public OD3(OTA ota, String str, boolean z) {
        this.A00 = ota;
        this.A01 = str;
        this.A02 = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A00.ASY(this.A01, this.A02);
    }
}
