package p000X;

import java.io.File;

/* loaded from: classes10.dex */
public final class RT7 implements Runnable {
    public static final String __redex_internal_original_name = "ProcessingRecorderImpl$5";
    public final /* synthetic */ InterfaceC22086AfT A00;
    public final /* synthetic */ C53876Qhn A01;
    public final /* synthetic */ File A02;

    public RT7(InterfaceC22086AfT interfaceC22086AfT, C53876Qhn c53876Qhn, File file) {
        this.A01 = c53876Qhn;
        this.A02 = file;
        this.A00 = interfaceC22086AfT;
    }

    @Override // java.lang.Runnable
    public void run() {
        C52667PrK c52667PrK;
        A1H a1h;
        try {
            C53876Qhn c53876Qhn = this.A01;
            File file = this.A02;
            InterfaceC22086AfT interfaceC22086AfT = this.A00;
            if (c53876Qhn.A0G != C0RG.A01) {
                throw AnonymousClass001.A0P("Must call prepare() before calling start()");
            }
            c53876Qhn.A0G = C0RG.A0N;
            if (c53876Qhn.A06 == null) {
                InterfaceC22229Ai7 interfaceC22229Ai7 = c53876Qhn.A0D;
                String absolutePath = file.getAbsolutePath();
                c52667PrK = null;
                a1h = new A1H(null, c53876Qhn.A0F, interfaceC22229Ai7, new R77(), absolutePath);
            } else {
                InterfaceC22229Ai7 interfaceC22229Ai72 = c53876Qhn.A0D;
                String absolutePath2 = file.getAbsolutePath();
                c52667PrK = null;
                a1h = new A1H(c53876Qhn.A06, c53876Qhn.A0F, interfaceC22229Ai72, new R78(), absolutePath2);
            }
            c53876Qhn.A0H = new C209449xa(c52667PrK, a1h);
            c53876Qhn.A0F.DBd(new R5X(c53876Qhn, interfaceC22086AfT, 4), c53876Qhn.A01);
        } catch (Exception e) {
            this.A00.onError(e);
        }
    }
}
