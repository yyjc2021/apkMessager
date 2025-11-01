package p000X;

import com.facebook.orca.notify.MessagesNotificationManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;

/* renamed from: X.F9j, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32284F9j extends AbstractRunnableC187588s7 {
    public static final String __redex_internal_original_name = "AsyncNotificationClient$47";
    public final /* synthetic */ C52532Vl A00;
    public final /* synthetic */ ArrayList A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C32284F9j(C0M4 c0m4, C52532Vl c52532Vl, ArrayList arrayList, ExecutorService executorService) {
        super(c0m4, "clearMultipleAccountsNewMessagesNotification", executorService);
        this.A00 = c52532Vl;
        this.A01 = arrayList;
    }

    @Override // p000X.AbstractRunnableC187588s7
    public void A00() {
        MessagesNotificationManager messagesNotificationManagerA0f = ECG.A0f(this.A00);
        ArrayList arrayList = this.A01;
        Iterator itA16 = ECI.A16(messagesNotificationManagerA0f);
        while (itA16.hasNext()) {
            ((HRF) itA16.next()).AFh(arrayList);
        }
    }
}
