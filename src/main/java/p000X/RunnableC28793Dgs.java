package p000X;

import java.util.HashMap;

/* renamed from: X.Dgs, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28793Dgs implements Runnable {
    public static final String __redex_internal_original_name = "MSGBloksCaaNativeAccountFetchImplementation$evaluateAccountListCallback$1$1";
    public final /* synthetic */ C36624HaZ A00;
    public final /* synthetic */ InterfaceC44543KyP A01;
    public final /* synthetic */ HashMap A02;

    public RunnableC28793Dgs(C36624HaZ c36624HaZ, InterfaceC44543KyP interfaceC44543KyP, HashMap map) {
        this.A01 = interfaceC44543KyP;
        this.A02 = map;
        this.A00 = c36624HaZ;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC44543KyP interfaceC44543KyP = this.A01;
        C36443HSz c36443HSz = new C36443HSz();
        c36443HSz.A02(this.A02);
        AbstractC36680HbT.A00(this.A00, c36443HSz.A01(), interfaceC44543KyP);
    }
}
