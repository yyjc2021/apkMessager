package p000X;

import android.content.Context;
import android.os.Bundle;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* loaded from: classes9.dex */
public final class L89 extends C4N4 {
    public static final String __redex_internal_original_name = "ConditionalWorkerRunJobLogic";
    public Future A00;
    public final Context A01;
    public final C0M4 A02;
    public final C0M4 A03;
    public final C0M4 A04;

    @NeverInline
    public L89() {
        super(C18P.A0H());
        this.A04 = AbstractC44811L6q.A0D();
        this.A03 = C271818c.A00(49290);
        this.A02 = C271818c.A00(49209);
        this.A01 = C18P.A0H();
    }

    @Override // p000X.C4N4
    public boolean A03(int i) {
        Future future = this.A00;
        if (future == null) {
            return false;
        }
        future.cancel(true);
        return true;
    }

    @Override // p000X.C4N4
    public boolean A04(Bundle bundle, InterfaceC50450OTf interfaceC50450OTf, int i) {
        this.A00 = ((ExecutorService) this.A04.get()).submit(new L8A(interfaceC50450OTf, this));
        return true;
    }
}
