package p000X;

import java.util.Iterator;
import java.util.concurrent.ExecutorService;

/* renamed from: X.F9h, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32282F9h extends AbstractRunnableC187588s7 {
    public static final String __redex_internal_original_name = "AsyncNotificationClient$51";
    public final /* synthetic */ C52532Vl A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C32282F9h(C0M4 c0m4, C52532Vl c52532Vl, ExecutorService executorService) {
        super(c0m4, "clearPageAdminIncomingCallNotification", executorService);
        this.A00 = c52532Vl;
    }

    @Override // p000X.AbstractRunnableC187588s7
    public void A00() {
        Iterator itA16 = ECI.A16(ECG.A0f(this.A00));
        while (itA16.hasNext()) {
            ((HRF) itA16.next()).AFm();
        }
    }
}
