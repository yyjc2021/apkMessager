package p000X;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes10.dex */
public final class PaE extends OGO {
    public static final String __redex_internal_original_name = "MonitoredThreadPool$rejectedExecution$1";
    public final /* synthetic */ StringBuilder A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaE(StringBuilder sb) {
        super(1862274429, 3, false, false);
        this.A00 = sb;
    }

    @Override // java.lang.Runnable
    public void run() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        Map<Thread, StackTraceElement[]> allStackTraces = Thread.getAllStackTraces();
        C24750yX.A0F(allStackTraces);
        Iterator itA12 = AnonymousClass001.A12(allStackTraces);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            Thread thread = (Thread) entryA13.getKey();
            Object[] objArr = (Object[]) entryA13.getValue();
            String name = thread.getName();
            C24750yX.A0C(name);
            if (C24750yX.A0W("IgExecutorV2 #", 1, name)) {
                if (sbA0k.length() > 0) {
                    sbA0k.append("\n");
                }
                sbA0k.append(thread.getName());
                sbA0k.append("\n");
                C09U c09uA00 = C09T.A00(objArr);
                while (c09uA00.hasNext()) {
                    AnonymousClass001.A1H(sbA0k, c09uA00.next());
                    sbA0k.append("\n");
                }
            }
        }
        C24750yX.A0C(sbA0k.toString());
    }
}
