package p000X;

import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.Czq */
/* loaded from: classes6.dex */
public abstract class AbstractC27681Czq {
    public static final C5QV A00(String str) {
        C24750yX.A0G(str, 0);
        try {
            return C5QV.valueOf(AbstractC93754aD.A0t(str));
        } catch (IllegalArgumentException unused) {
            return C5QV.A1R;
        }
    }

    public static ListenableFuture A01(Message message, NavigationTrigger navigationTrigger, AnonymousClass473 anonymousClass473, String str) {
        return ((C5QQ) AbstractC29061Hl.A06(anonymousClass473, 49653)).A0O(A00(str), message, navigationTrigger, navigationTrigger.toString());
    }
}
