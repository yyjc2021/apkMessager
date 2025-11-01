package p000X;

import com.facebook.messaging.communitymessaging.model.MessengerApprovalMode;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Dq1 */
/* loaded from: classes6.dex */
public final class C29276Dq1 extends C0RQ implements Function0 {
    public static final C29276Dq1 A00 = new C29276Dq1();

    public C29276Dq1() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        MessengerApprovalMode[] messengerApprovalModeArrValues = MessengerApprovalMode.values();
        LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(AbstractC22361AkM.A01(messengerApprovalModeArrValues.length));
        for (MessengerApprovalMode messengerApprovalMode : messengerApprovalModeArrValues) {
            C18N.A1M(messengerApprovalMode, linkedHashMapA0s, messengerApprovalMode.value);
        }
        return linkedHashMapA0s;
    }
}
