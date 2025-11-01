package p000X;

import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.rtc.tab.viewdata.calllogs.api.CallLog;
import java.util.function.Predicate;

/* loaded from: classes7.dex */
public final class HGX implements Predicate {

    /* renamed from: $t */
    public final int f2068$t;
    public final long A00;

    public HGX(long j, int i) {
        this.f2068$t = i;
        this.A00 = j;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return (this.f2068$t != 0 ? ((CallLog) obj).A00 : ((ThreadSummary) obj).A0N) >= this.A00;
    }
}
