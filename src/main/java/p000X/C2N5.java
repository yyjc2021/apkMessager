package p000X;

import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;

/* renamed from: X.2N5 */
/* loaded from: classes2.dex */
public final class C2N5 {
    public final ThreadSummary A00;
    public final ImmutableList A01;
    public final ImmutableMap A02;

    public C2N5(ThreadSummary threadSummary) {
        this.A00 = threadSummary;
        this.A01 = ImmutableList.m410of();
        this.A02 = RegularImmutableMap.A03;
    }

    public C2N5(ThreadSummary threadSummary, ImmutableList immutableList, ImmutableMap immutableMap) {
        this.A00 = threadSummary;
        this.A01 = immutableList;
        this.A02 = immutableMap;
    }
}
