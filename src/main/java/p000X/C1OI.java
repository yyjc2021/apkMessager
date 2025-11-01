package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.ExecutorService;

/* renamed from: X.1OI */
/* loaded from: classes2.dex */
public final class C1OI extends AbstractC63092tJ {
    public Boolean A00;
    public boolean A02;
    public final C273418w A03 = C273518x.A00(65750);
    public final ExecutorService A04 = (ExecutorService) C272118f.A01(16421);
    public boolean A01 = true;

    public final void A0d(boolean z) {
        if (C24750yX.areEqual(this.A00, true)) {
            return;
        }
        A0Q("thread_list", 1, z ? System.currentTimeMillis() : 1L);
        if (z) {
            A0B(95);
        }
        A0X("is_server_fetch", z);
        this.A00 = Boolean.valueOf(z);
    }

    @NeverInline
    public final void A0e(boolean z, Integer num) {
        String str;
        C24750yX.A0G(num, 1);
        String str2 = z ? "load_more_state_before_fetch" : "load_more_state_after_fetch";
        switch (num.intValue()) {
            case 0:
                str = "no_more_data";
                break;
            case 1:
                str = "has_more_local";
                break;
            default:
                str = "has_more_remote";
                break;
        }
        A0V(str2, str);
    }
}
