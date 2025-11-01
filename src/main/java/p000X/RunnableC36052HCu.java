package p000X;

import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* renamed from: X.HCu, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36052HCu implements Runnable {
    public static final String __redex_internal_original_name = "CreateGroupThreadManager$6";
    public final /* synthetic */ C34591Gc2 A00;
    public final /* synthetic */ LinkedHashMap A01;

    public RunnableC36052HCu(C34591Gc2 c34591Gc2, LinkedHashMap linkedHashMap) {
        this.A00 = c34591Gc2;
        this.A01 = linkedHashMap;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator itA11 = AnonymousClass001.A11(this.A01);
        while (itA11.hasNext()) {
            Message message = (Message) itA11.next();
            C34591Gc2 c34591Gc2 = this.A00;
            C5QQ c5qq = (C5QQ) c34591Gc2.A0G.get();
            NavigationTrigger navigationTriggerA05 = NavigationTrigger.A05(AbstractC165607oQ.A1A(message.A1B, "trigger"));
            c34591Gc2.A0B.get();
            c5qq.A0P(null, message, navigationTriggerA05, "optimistic_thread_kick_off", C35571gD.A00(c34591Gc2.A01));
        }
    }
}
