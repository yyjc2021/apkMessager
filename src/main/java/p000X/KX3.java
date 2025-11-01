package p000X;

/* loaded from: classes8.dex */
public final class KX3 implements Runnable {
    public static final String __redex_internal_original_name = "LifecycleEventAdapter$1";
    public final /* synthetic */ C89744Gn A00;
    public final /* synthetic */ C142556le A01;
    public final /* synthetic */ String A02;

    public KX3(C89744Gn c89744Gn, C142556le c142556le, String str) {
        this.A01 = c142556le;
        this.A02 = str;
        this.A00 = c89744Gn;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A01.A00.put(this.A02, this.A00);
    }
}
