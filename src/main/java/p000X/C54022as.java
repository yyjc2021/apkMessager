package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.privacy.acs.falco.FalcoACSProvider;
import com.facebook.proxygen.TraceFieldType;
import dalvik.annotation.optimization.NeverInline;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.2as */
/* loaded from: classes2.dex */
public final class C54022as {
    public final C273418w A01 = C273518x.A00(16518);
    public final C273418w A00 = C273518x.A00(131160);
    public final Map A02 = new LinkedHashMap();

    @NeverInline
    public static final void A00(EnumC54032at enumC54032at, ThreadSummary threadSummary, C54022as c54022as, int i) {
        A01(enumC54032at, threadSummary, c54022as, 1, i);
        c54022as.A02.put(threadSummary.A0i, null);
    }

    public static final void A01(EnumC54032at enumC54032at, ThreadSummary threadSummary, C54022as c54022as, int i, int i2) {
        C62112rg c62112rgA00 = C1NF.A00((C1NF) ((InterfaceC12540aG) c54022as.A01.A00.get()), C1OD.A02, "messenger_thread_tag_events");
        if (c62112rgA00.isSampled()) {
            c62112rgA00.A69(TraceFieldType.AdhocEventName, Integer.valueOf(i));
            c62112rgA00.A6X("raw_client_time", Long.valueOf(((InterfaceC17960lN) c54022as.A00.A00.get()).now()));
            c62112rgA00.A5q(enumC54032at, FalcoACSProvider.TAG);
            ThreadKey threadKey = threadSummary.A0i;
            c62112rgA00.A5q(AbstractC77253iK.A00(threadKey), "thread_type");
            c62112rgA00.A7f("thread_id", String.valueOf(threadSummary.A1Y));
            if (i2 != Integer.MIN_VALUE) {
                C62112rg.A07(c62112rgA00, "removal_reason", i2);
            } else {
                c62112rgA00.A7f("removal_reason", null);
            }
            c62112rgA00.A6X("group_size", Long.valueOf(threadSummary.A1B.size()));
            c62112rgA00.A5N("is_e2ee", Boolean.valueOf(threadKey.A15()));
            c62112rgA00.A6Z("extra", null);
            c62112rgA00.Beo();
        }
    }
}
