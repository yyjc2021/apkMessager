package p000X;

/* loaded from: classes9.dex */
public final class OAD implements Runnable {
    public static final String __redex_internal_original_name = "IABJSUnifiedJSBridge$postMessage$1";
    public final /* synthetic */ NLg A00;
    public final /* synthetic */ String A01;

    public OAD(NLg nLg, String str) {
        this.A00 = nLg;
        this.A01 = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        NLg.A00(this.A00, this.A01);
    }
}
