package p000X;

import java.util.HashMap;
import java.util.Map;

/* renamed from: X.4uq */
/* loaded from: classes4.dex */
public final class C104414uq extends C79S {
    public final C104384un A00;
    public final Map A01;

    public C104414uq(int i) {
        super(AbstractC104354uk.A07, i);
        this.A01 = new HashMap();
        C104384un c104384un = new C104384un();
        this.A00 = c104384un;
        c104384un.A03("peer://msg_notification_unread_count/clear_thread/{thread_id}", 0);
        c104384un.A03("peer://msg_notification_unread_count/thread/{thread_id}", 1);
    }
}
