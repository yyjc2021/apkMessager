package p000X;

import com.facebook.messaging.model.threads.ThreadSummary;
import java.util.Comparator;

/* renamed from: X.2NE */
/* loaded from: classes2.dex */
public final class C2NE implements Comparator {
    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        ThreadSummary threadSummary = (ThreadSummary) obj;
        ThreadSummary threadSummary2 = (ThreadSummary) obj2;
        boolean zA0V = C24750yX.A0V(threadSummary, threadSummary2);
        long j = threadSummary.A0N;
        long j2 = threadSummary2.A0N;
        if (j > j2) {
            return -1;
        }
        if (j2 > j) {
            return zA0V ? 1 : 0;
        }
        String string = threadSummary.A0i.toString();
        if (string == null) {
            string = "";
        }
        String string2 = threadSummary2.A0i.toString();
        return string.compareTo(string2 != null ? string2 : "");
    }
}
