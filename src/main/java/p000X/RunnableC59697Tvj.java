package p000X;

import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Tvj, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59697Tvj implements Runnable {
    public static final String __redex_internal_original_name = "ClientSubscriptionManager$3";
    public final /* synthetic */ C57161ShR A00;
    public final /* synthetic */ ImmutableList A01;
    public final /* synthetic */ ImmutableList A02;

    public RunnableC59697Tvj(C57161ShR c57161ShR, ImmutableList immutableList, ImmutableList immutableList2) {
        this.A00 = c57161ShR;
        this.A01 = immutableList;
        this.A02 = immutableList2;
    }

    @Override // java.lang.Runnable
    public void run() {
        C57161ShR c57161ShR = this.A00;
        ImmutableList immutableList = this.A01;
        ImmutableList immutableList2 = this.A02;
        List list = c57161ShR.A03;
        list.addAll(immutableList);
        Iterator<E> it = immutableList2.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (!list.remove(next)) {
                C18960nH.A0O("multiuser.ClientSubscriptionManager", C18M.A00(876), next);
            }
        }
        c57161ShR.A01.A00.A0E.A0N(immutableList, immutableList2, true);
    }
}
