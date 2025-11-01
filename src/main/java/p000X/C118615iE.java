package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.5iE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C118615iE {
    public final int A00;
    public final Object A01;

    public C118615iE(ThreadSummary threadSummary, int i) {
        C24750yX.A0G(threadSummary, 1);
        this.A00 = i;
        ThreadKey threadKey = threadSummary.A0i;
        C24750yX.A0C(threadKey);
        this.A01 = threadKey;
    }
}
