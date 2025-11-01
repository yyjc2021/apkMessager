package p000X;

import androidx.fragment.app.Fragment;

/* renamed from: X.DhT, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28830DhT implements Runnable {
    public static final String __redex_internal_original_name = "MigDatePickerInputSpec$onCreateLayout$1";
    public final /* synthetic */ C0X0 A00;
    public final /* synthetic */ C41681s6 A01;
    public final /* synthetic */ String A02;

    public RunnableC28830DhT(C0X0 c0x0, C41681s6 c41681s6, String str) {
        this.A00 = c0x0;
        this.A02 = str;
        this.A01 = c41681s6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C37434Hqa c37434Hqa;
        Fragment fragmentA0a = this.A00.A0a(this.A02);
        if (!(fragmentA0a instanceof C37434Hqa) || (c37434Hqa = (C37434Hqa) fragmentA0a) == null) {
            return;
        }
        C41681s6 c41681s6 = this.A01;
        c37434Hqa.A0E.add(new C28508Dby(c41681s6));
        AbstractC41933Jrz.A03(C41681s6.A00(c41681s6), c37434Hqa);
    }
}
