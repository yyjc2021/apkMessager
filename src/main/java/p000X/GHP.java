package p000X;

import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.collect.ImmutableList;
import java.util.Set;

/* loaded from: classes7.dex */
public abstract class GHP {
    public static final C0M4 A02 = C271818c.A00(99243);
    public static final C0M4 A00 = C271818c.A00(68201);
    public static final C0M4 A01 = C271818c.A00(67655);

    /* JADX WARN: Multi-variable type inference failed */
    public static ImmutableList A00(ImmutableList immutableList, Set set, int i) {
        ThreadSummary threadSummary;
        ImmutableList immutableList2;
        if (C18N.A1W((FbSharedPreferences) ECJ.A0d(((C33942FyZ) A02.get()).A00), C18O.A0K(AbstractC33610FsU.A00, "sharing_disable_bcf_ns_deduping"))) {
            return immutableList;
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            HPQ hpq = (HPQ) it.next();
            if (i == 0) {
                break;
            }
            if (!set.contains(hpq.getId())) {
                builder.add((Object) hpq);
                boolean z = hpq instanceof GsO;
                if (z || (hpq instanceof GsP)) {
                    i--;
                }
                set.add(hpq.getId());
                if (z && (threadSummary = ((GsO) hpq).A02) != null) {
                    boolean zA08 = C2P5.A08(threadSummary);
                    if (((C31351Sk) A00.get()).A06() || zA08) {
                        if (threadSummary.A2L || zA08) {
                            if (threadSummary.A0i.A12() && (immutableList2 = threadSummary.A1B) != null) {
                                String str = ((ThreadParticipant) immutableList2.get(immutableList2.size() == 1 ? 0 : 1)).A05.A0G.f3830id;
                                if (str != null) {
                                    set.add(str);
                                }
                            }
                        }
                    }
                }
            }
        }
        return builder.build();
    }
}
