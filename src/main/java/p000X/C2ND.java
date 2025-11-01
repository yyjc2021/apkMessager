package p000X;

import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.model.threads.ThreadsCollection;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.PriorityQueue;

/* renamed from: X.2ND, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C2ND {
    public static final Comparator A00 = new C2NE();
    public static final Comparator A01 = C2NF.A00;

    /* JADX WARN: Multi-variable type inference failed */
    public static final ThreadsCollection A00(Collection collection) {
        ImmutableList immutableListA01;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C0SN c0sn = new C0SN(collection.size());
        Iterator it = collection.iterator();
        boolean z = false;
        int size = 0;
        while (it.hasNext()) {
            ThreadsCollection threadsCollection = (ThreadsCollection) it.next();
            ImmutableList immutableList = threadsCollection.A01;
            arrayListA0t.add(immutableList);
            size += immutableList.size();
            if (!threadsCollection.A02 && !immutableList.isEmpty()) {
                c0sn.add(((ThreadSummary) immutableList.get(immutableList.size() - 1)).A0i);
            }
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        if (arrayListA0t.isEmpty()) {
            immutableListA01 = C1C4.A01(builder);
        } else {
            PriorityQueue priorityQueue = new PriorityQueue(arrayListA0t.size(), A01);
            Iterator it2 = arrayListA0t.iterator();
            ThreadKey threadKey = null;
            immutableListA01 = null;
            while (it2.hasNext()) {
                ImmutableList immutableList2 = (ImmutableList) it2.next();
                if (!immutableList2.isEmpty()) {
                    priorityQueue.offer(AbstractC29311Iu.A02(immutableList2.iterator()));
                    immutableListA01 = immutableList2;
                }
            }
            if (priorityQueue.size() != 1 || immutableListA01 == null) {
                while (!priorityQueue.isEmpty() && !c0sn.contains(threadKey)) {
                    Object objPoll = priorityQueue.poll();
                    if (objPoll == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    C74073aW c74073aW = (C74073aW) objPoll;
                    Object next = c74073aW.next();
                    if (next == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    ThreadSummary threadSummary = (ThreadSummary) next;
                    builder.add((Object) threadSummary);
                    threadKey = threadSummary.A0i;
                    if (c74073aW.hasNext()) {
                        priorityQueue.offer(c74073aW);
                    }
                }
                immutableListA01 = C1C4.A01(builder);
            }
        }
        if (immutableListA01.size() == size) {
            z = true;
            if (!collection.isEmpty()) {
                Iterator it3 = collection.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    if (!((ThreadsCollection) it3.next()).A02) {
                        z = false;
                        break;
                    }
                }
            }
        }
        Parcelable.Creator creator = ThreadsCollection.CREATOR;
        return new ThreadsCollection(A01(immutableListA01), z);
    }

    public static final ImmutableList A01(List list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ThreadSummary threadSummary = (ThreadSummary) it.next();
            ThreadKey threadKeyA0N = threadSummary.A0i;
            C24750yX.A0C(threadKeyA0N);
            if (!ThreadKey.A0q(threadKeyA0N)) {
                if (ThreadKey.A0k(threadKeyA0N)) {
                    threadKeyA0N = ThreadKey.A0N(threadKeyA0N.A02, threadKeyA0N.A05);
                } else {
                    linkedHashMap.put(threadKeyA0N, threadSummary);
                }
            }
            linkedHashMap.put(threadKeyA0N, threadSummary);
        }
        ImmutableList immutableListCopyOf = ImmutableList.copyOf(linkedHashMap.values());
        C24750yX.A0C(immutableListCopyOf);
        return immutableListCopyOf;
    }
}
