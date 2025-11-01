package p000X;

/* renamed from: X.Tta */
/* loaded from: classes11.dex */
public final class RunnableC59595Tta implements Runnable {
    public static final String __redex_internal_original_name = "UserMqttConnection$2";
    public final /* synthetic */ TMN A00;

    public RunnableC59595Tta(TMN tmn) {
        this.A00 = tmn;
    }

    @Override // java.lang.Runnable
    public void run() {
        C0C8 c0c8;
        TMN tmn = this.A00;
        if (tmn.A0Z) {
            return;
        }
        SLN sln = tmn.A0E;
        C14F c14f = sln.A12;
        if (c14f != null) {
            c0c8 = c14f.A0d;
            if (c0c8 != null) {
            }
            sln.A0I(C0RG.A15);
        }
        c0c8 = C0C8.DISCONNECTED;
        if (c0c8 != C0C8.DISCONNECTED) {
            return;
        }
        sln.A0I(C0RG.A15);
    }
}
