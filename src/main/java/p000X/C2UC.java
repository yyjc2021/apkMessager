package p000X;

import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.send.PendingSendQueueKey;
import com.google.common.base.Objects;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* renamed from: X.2UC, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2UC {
    public int A00;
    public long A01;
    public long A02;
    public C0Js A03;
    public PendingSendQueueKey A04;
    public String A05;
    public LinkedList A06;
    public volatile long A07;
    public volatile boolean A08;

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r2v0 X.2UC) */
    public static synchronized void A00(C2UC c2uc) {
        synchronized (c2uc) {
            c2uc.A05 = null;
            c2uc.A00 = 0;
            c2uc.A02 = -1L;
        }
    }

    public synchronized long A01() {
        return this.A02;
    }

    public synchronized List A02() {
        return Collections.unmodifiableList(this.A06);
    }

    public synchronized boolean A03() {
        return this.A06.isEmpty();
    }

    public synchronized boolean A04(String str) {
        Iterator it = this.A06.iterator();
        while (it.hasNext()) {
            if (Objects.equal(((Message) it.next()).A1q, str)) {
                it.remove();
                return true;
            }
        }
        return false;
    }
}
