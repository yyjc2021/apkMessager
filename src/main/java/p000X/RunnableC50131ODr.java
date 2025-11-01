package p000X;

import android.app.Activity;

/* renamed from: X.ODr, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50131ODr implements Runnable {
    public static final String __redex_internal_original_name = "PrivacyFlowLauncher$1";
    public final /* synthetic */ C97244gu A00;
    public final /* synthetic */ InterfaceC165307ni A01;
    public final /* synthetic */ String A02;

    public RunnableC50131ODr(C97244gu c97244gu, InterfaceC165307ni interfaceC165307ni, String str) {
        this.A00 = c97244gu;
        this.A01 = interfaceC165307ni;
        this.A02 = str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0035, code lost:
    
        if (r0.A00(r3, r2, r1) == false) goto L5;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        InterfaceC165307ni interfaceC165307ni;
        String str;
        C97244gu c97244gu = this.A00;
        Activity activityA0B = AbstractC93754aD.A0B(c97244gu.A03);
        boolean zA1X = C18N.A1X(AbstractC44812L6r.A0e(AbstractC93734aB.A0b()), 36315009345463634L);
        if (activityA0B != null) {
            if (zA1X) {
                C97284gy c97284gy = (C97284gy) c97244gu.A06.get();
                interfaceC165307ni = this.A01;
                str = this.A02;
            }
            ((LD1) C1C7.A04(AbstractC36438HSt.A0Z(activityA0B), 49566)).A02();
            return;
        }
        interfaceC165307ni = this.A01;
        str = this.A02;
        C97244gu.A01(c97244gu, interfaceC165307ni, str);
    }
}
