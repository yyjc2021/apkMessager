package p000X;

import android.content.Context;
import java.util.LinkedHashSet;

/* renamed from: X.Dgt */
/* loaded from: classes6.dex */
public final class RunnableC28794Dgt implements Runnable {
    public static final String __redex_internal_original_name = "EventCreationDateTimeInput$updateDatePicker$1";
    public final /* synthetic */ InterfaceC881248q A00;
    public final /* synthetic */ C25138Br5 A01;
    public final /* synthetic */ C37434Hqa A02;

    public RunnableC28794Dgt(InterfaceC881248q interfaceC881248q, C25138Br5 c25138Br5, C37434Hqa c37434Hqa) {
        this.A02 = c37434Hqa;
        this.A00 = interfaceC881248q;
        this.A01 = c25138Br5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C37434Hqa c37434Hqa = this.A02;
        if (c37434Hqa != null) {
            InterfaceC881248q interfaceC881248q = this.A00;
            C25138Br5 c25138Br5 = this.A01;
            LinkedHashSet linkedHashSet = c37434Hqa.A0E;
            linkedHashSet.clear();
            final C29969E3k c29969E3k = new C29969E3k(1, interfaceC881248q, c25138Br5);
            linkedHashSet.add(new InterfaceC44363KvR() { // from class: X.Dbx
                @Override // p000X.InterfaceC44363KvR
                public final /* synthetic */ void CLK(Object obj) {
                    c29969E3k.invoke(obj);
                }
            });
            Context contextA08 = AbstractC22356AkH.A08(interfaceC881248q);
            AbstractC41933Jrz.A03(contextA08, c37434Hqa);
            AbstractC41933Jrz.A02(contextA08, c37434Hqa);
        }
    }
}
