package p000X;

import com.facebook.msys.mca.MailboxCallback;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* renamed from: X.2tN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public class C63132tN {
    public final LinkedHashMap A00 = new LinkedHashMap();
    public final Executor A01;
    public final boolean A02;

    public C63132tN(Executor executor, boolean z) {
        this.A01 = executor;
        this.A02 = z;
    }

    public void A00() {
    }

    public final synchronized void A01() {
        this.A00.clear();
        A00();
    }

    public final synchronized void A02(MailboxCallback mailboxCallback, InterfaceC89234Ec interfaceC89234Ec, Object obj, Executor executor, boolean z) {
        LinkedHashMap linkedHashMap = this.A00;
        boolean zContainsKey = linkedHashMap.containsKey(mailboxCallback);
        linkedHashMap.put(mailboxCallback, executor);
        if (!zContainsKey && z) {
            RunnableC51702Qt runnableC51702Qt = new RunnableC51702Qt(mailboxCallback, interfaceC89234Ec, obj);
            if (executor == null) {
                executor = this.A01;
            }
            executor.execute(runnableC51702Qt);
            if (this.A02) {
                linkedHashMap.remove(mailboxCallback);
                A00();
            }
        }
    }

    public synchronized void A03(InterfaceC89234Ec interfaceC89234Ec, Object obj) {
        LinkedHashMap linkedHashMap = this.A00;
        for (Map.Entry entry : linkedHashMap.size() > 1 ? new ArrayList(linkedHashMap.entrySet()) : linkedHashMap.entrySet()) {
            MailboxCallback mailboxCallback = (MailboxCallback) entry.getKey();
            if (mailboxCallback == null) {
                C1RM.A00(mailboxCallback);
                throw C0RU.createAndThrow();
            }
            Executor executor = (Executor) entry.getValue();
            RunnableC51702Qt runnableC51702Qt = new RunnableC51702Qt(mailboxCallback, interfaceC89234Ec, obj);
            if (executor == null) {
                executor = this.A01;
            }
            executor.execute(runnableC51702Qt);
        }
        if (this.A02) {
            A01();
        }
    }
}
