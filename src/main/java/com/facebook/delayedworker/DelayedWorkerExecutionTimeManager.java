package com.facebook.delayedworker;

import p000X.AbstractC93744aC;
import p000X.C0M4;
import p000X.C18N;
import p000X.C28051Cd;

/* loaded from: classes4.dex */
public final class DelayedWorkerExecutionTimeManager {
    public static final C28051Cd A01;
    public static final C28051Cd A02;
    public static final C28051Cd A03;
    public final C0M4 A00 = AbstractC93744aC.A0F();

    static {
        C28051Cd c28051Cd = new C28051Cd("delayed_worker/");
        A03 = c28051Cd;
        A02 = C18N.A0S(c28051Cd, "exec_time/");
        A01 = C18N.A0S(c28051Cd, "_didCleanUp");
    }
}
