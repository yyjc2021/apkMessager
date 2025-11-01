package p000X;

import java.util.HashMap;
import java.util.Map;

/* renamed from: X.4qz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C102794qz {
    public final InterfaceC163427kR A00;
    public final InterfaceC164087lY A01;
    public final Map A02 = new HashMap();
    public final InterfaceC161307gu A03;

    static {
        C101804pE.A00("DelayedWorkTracker");
    }

    public C102794qz(InterfaceC161307gu immediateScheduler, InterfaceC163427kR runnableScheduler, InterfaceC164087lY clock) {
        this.A01 = clock;
        this.A00 = runnableScheduler;
        this.A03 = immediateScheduler;
    }
}
