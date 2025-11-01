package p000X;

import java.util.concurrent.ExecutorService;
import kotlin.jvm.functions.Function1;

/* renamed from: X.5uM */
/* loaded from: classes4.dex */
public final class C124915uM {
    public C273418w A00;
    public C273418w A01;
    public C273418w A02;
    public C124925uN A03;
    public C6FA A04;
    public DUF A05;
    public C0K4 A06;
    public C0WC A07;
    public C0WC A08;
    public C0WF A09;
    public C0WF A0A;

    public final C0WF A00() {
        C0WF c0wf;
        int i;
        C02M.A05("UnreadReelsSettingsRepository.observeUnreadReelsSettings", -773257176);
        try {
            if (this.A04 != null) {
                c0wf = this.A09;
                i = 675146815;
            } else {
                ((C113215Ss) this.A06.getValue()).A00().addResultCallback((ExecutorService) C273418w.A0D(this.A01), new C187358rd((Function1) new C22690Apq(this, 36), 18));
                c0wf = this.A09;
                i = 814253911;
            }
            C02M.A00(i);
            return c0wf;
        } catch (Throwable th) {
            C02M.A00(-936156123);
            throw th;
        }
    }
}
