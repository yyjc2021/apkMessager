package p000X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import redex.C$StoreFenceHelper;

/* renamed from: X.4np, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C101114np {
    public final C1CI A03;
    public final C101094nn A04;
    public final C101084nm A05;
    public final C0SJ A02 = new C0SJ(0);
    public final C0SJ A01 = new C0SJ(0);
    public final C0SN A00 = new C0SN(0);

    public C101114np(C1CI c1ci, C101094nn c101094nn, C101084nm c101084nm) {
        this.A04 = c101094nn;
        this.A05 = c101084nm;
        this.A03 = c1ci;
    }

    public C7Pq A00(ThreadKey threadKey) {
        this.A04.A01();
        if (threadKey == null) {
            C18960nH.A0G("ThreadSummariesCache", "ensuring null threadId ThreadLocalState");
        }
        C0SJ c0sj = this.A01;
        C7Pq c7Pq = (C7Pq) c0sj.get(threadKey);
        if (c7Pq != null) {
            return c7Pq;
        }
        C7Pq c7Pq2 = new C7Pq();
        c7Pq2.A00 = threadKey;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c0sj.put(threadKey, c7Pq2);
        return c7Pq2;
    }

    public ThreadSummary A01(ThreadKey threadKey) {
        this.A04.A01();
        LiveData liveData = (LiveData) this.A02.get(threadKey);
        if (liveData != null) {
            return (ThreadSummary) liveData.getValue();
        }
        return null;
    }

    public void A02(ThreadSummary threadSummary, String str) {
        C101094nn c101094nn = this.A04;
        c101094nn.A01();
        C0SJ c0sj = this.A02;
        ThreadKey threadKey = threadSummary.A0i;
        LiveData liveData = (LiveData) c0sj.get(threadKey);
        if (liveData == null) {
            c0sj.put(threadKey, new MutableLiveData(threadSummary));
        } else if (this.A03.A0A()) {
            liveData.setValue(threadSummary);
        } else {
            liveData.postValue(threadSummary);
        }
        c101094nn.A01();
        this.A00.remove(threadKey);
        C101084nm c101084nm = this.A05;
        synchronized (c101084nm) {
            if (AbstractC93764aE.A1F() && C101084nm.A06(threadKey) && AbstractC93764aE.A1E()) {
                C101084nm.A04(C101084nm.A02(null, c101084nm, threadKey, AbstractC10760Rg.A0Z("updateThreadInCache-", str), C2P5.A07(threadSummary), true), c101084nm);
            }
        }
    }
}
