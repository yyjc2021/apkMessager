package p000X;

/* loaded from: classes9.dex */
public final class OCD implements Runnable {
    public static final String __redex_internal_original_name = "QuicksilverServiceMessageHandler$onFlushPlayerDataAsync$1";
    public final /* synthetic */ LID A00;
    public final /* synthetic */ String A01;

    public OCD(LID lid, String str) {
        this.A00 = lid;
        this.A01 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.A0L.A0H(this.A01);
    }
}
