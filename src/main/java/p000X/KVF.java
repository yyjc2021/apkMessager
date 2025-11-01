package p000X;

/* loaded from: classes8.dex */
public final class KVF implements Runnable {
    public static final String __redex_internal_original_name = "RemixNativeIntegrationOperation$2";
    public final /* synthetic */ JYO A00;
    public final /* synthetic */ HUO A01;

    public KVF(JYO jyo, HUO huo) {
        this.A01 = huo;
        this.A00 = jyo;
    }

    @Override // java.lang.Runnable
    public void run() {
        HUO huo = this.A01;
        huo.A02.DAc(huo.A00(true), this.A00, true);
        C18N.A0V(huo.A07).markerPoint(20774913, "Survey Builder Called");
    }
}
