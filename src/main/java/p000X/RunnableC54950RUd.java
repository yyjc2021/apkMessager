package p000X;

/* renamed from: X.RUd, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54950RUd implements Runnable {
    public static final String __redex_internal_original_name = "LooperTrainingPigeonLogger$1";
    public final /* synthetic */ C52591Ppy A00;
    public final /* synthetic */ C52441PnR A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;

    public RunnableC54950RUd(C52591Ppy c52591Ppy, C52441PnR c52441PnR, String str, String str2) {
        this.A01 = c52441PnR;
        this.A00 = c52591Ppy;
        this.A02 = str;
        this.A03 = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        C62112rg c62112rgA0A = C18O.A0A(this.A01.A00, "looper_mobile_labels_for_logging");
        if (c62112rgA0A.isSampled()) {
            C52591Ppy c52591Ppy = this.A00;
            C51607OwD c51607OwD = new C51607OwD();
            c51607OwD.A06("timestamp", Long.valueOf(c52591Ppy.A01));
            c51607OwD.A04("weight", Double.valueOf(c52591Ppy.A00));
            c51607OwD.A09("bool_data", c52591Ppy.A02);
            c51607OwD.A09("float_data", null);
            c51607OwD.A09("int_data", null);
            c51607OwD.A09("string_data", null);
            c51607OwD.A06("priority", c52591Ppy.A03);
            c51607OwD.A08("cancel_fields", null);
            c62112rgA0A.A7f("loop_name", this.A02);
            c62112rgA0A.A7f(AbstractC93724aA.A00(1496), this.A03);
            c62112rgA0A.A7h(c51607OwD, "data");
            c62112rgA0A.A7f("model_id", null);
            c62112rgA0A.Beo();
        }
    }
}
