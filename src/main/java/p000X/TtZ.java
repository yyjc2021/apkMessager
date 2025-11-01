package p000X;

/* loaded from: classes11.dex */
public final class TtZ implements Runnable {
    public static final String __redex_internal_original_name = "UserMqttConnection$1";
    public final /* synthetic */ TMN A00;

    public TtZ(TMN tmn) {
        this.A00 = tmn;
    }

    @Override // java.lang.Runnable
    public void run() {
        TMN tmn = this.A00;
        if (tmn.A0Z) {
            return;
        }
        tmn.A0E.A0I(C0RG.A15);
    }
}
