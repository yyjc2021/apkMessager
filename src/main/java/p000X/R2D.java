package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import java.io.File;

/* loaded from: classes10.dex */
public final class R2D implements InterfaceC22086AfT {

    /* renamed from: $t */
    public final int f3162$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public R2D(int i, Object obj, Object obj2, Object obj3) {
        this.f3162$t = i;
        this.A00 = obj;
        this.A01 = obj2;
        this.A02 = obj3;
    }

    @Override // p000X.InterfaceC22086AfT
    public void onError(Throwable th) {
        ((InterfaceC22228Ai6) this.A02).BtX(this.f3162$t != 0 ? new C9TU(20000, AbstractC10760Rg.A1C("Failed to prepare during start: ", th)) : new C9TU(th));
    }

    @Override // p000X.InterfaceC22086AfT
    public void onSuccess() throws InterruptedException {
        int i = this.f3162$t;
        final R72 r72 = (R72) this.A00;
        if (i != 0) {
            R72.A05(r72, (InterfaceC22228Ai6) this.A02, (File) this.A01);
        } else {
            final C52667PrK c52667PrK = (C52667PrK) this.A01;
            final InterfaceC22228Ai6 interfaceC22228Ai6 = (InterfaceC22228Ai6) this.A02;
            R72.A08(r72, new Runnable() { // from class: X.RTC
                public static final String __redex_internal_original_name = "BoomerangRecorderCoordinatorImpl$$ExternalSyntheticLambda2";

                @Override // java.lang.Runnable
                public final void run() throws InterruptedException {
                    R72 r722 = r72;
                    C52667PrK c52667PrK2 = c52667PrK;
                    InterfaceC22228Ai6 interfaceC22228Ai62 = interfaceC22228Ai6;
                    File file = c52667PrK2.A02;
                    Integer num = r722.A08;
                    if (num == C0RG.A0Y) {
                        R72.A01(r722);
                        throw AnonymousClass001.A0P("Recording video has already started");
                    }
                    if (num == C0RG.A01) {
                        R72.A05(r722, interfaceC22228Ai62, file);
                        return;
                    }
                    C53771Qak c53771Qak = r722.A07;
                    if (c53771Qak != null) {
                        R72.A00(new R2D(1, r722, file, interfaceC22228Ai62), r722, c53771Qak, false);
                    } else {
                        R72.A01(r722);
                        Integer num2 = r722.A08;
                        throw C18O.A0W("Prepare has never been called before calling start. Current state: ", num2 != null ? AbstractC52934Pvw.A00(num2) : StrictModeDI.empty);
                    }
                }
            });
        }
    }
}
