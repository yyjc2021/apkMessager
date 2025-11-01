package p000X;

import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.orca.notify.MessagesNotificationManager;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Gk6, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35074Gk6 implements InterfaceC36287HMn {

    /* renamed from: $t */
    public final int f1852$t;
    public final Object A00;
    public final Object A01;

    public C35074Gk6(Object obj, Object obj2, int i) {
        this.f1852$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // p000X.InterfaceC36287HMn
    public final void CQJ(ThreadSummary threadSummary) {
        switch (this.f1852$t) {
            case 0:
                if (threadSummary != null) {
                    ((C30299EHe) AbstractC93744aC.A0f(((C32844FdC) this.A01).A00, 66697)).A02(new C35065Gjw(this.A00, 5), threadSummary);
                    break;
                } else {
                    ((HP5) this.A00).C4R();
                    break;
                }
            case 1:
                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                if (threadSummary != null) {
                    builderA0x.add((Object) threadSummary);
                    ((AbstractC62992t9) this.A00).set(((C32971FgN) C273418w.A0D(((C34630Gcg) this.A01).A01)).A01(FOT.A0N, EL0.A0Q, builderA0x.build(), null, null, "", "memories"));
                    break;
                }
                break;
            default:
                if (threadSummary != null && ECF.A1b(threadSummary)) {
                    MessagesNotificationManager messagesNotificationManager = (MessagesNotificationManager) this.A00;
                    C28051Cd c28051Cd = MessagesNotificationManager.A0P;
                    ((C4DC) messagesNotificationManager.A0G.get()).A00(((Message) this.A01).A1f);
                    break;
                }
                break;
        }
    }
}
