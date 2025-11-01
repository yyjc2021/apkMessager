package p000X;

import com.facebook.fury.context.ReqContext;
import redex.C$StoreFenceHelper;

/* renamed from: X.0vf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C23670vf {
    public int A00 = 0;
    public int A01;
    public long A02;
    public long A03;
    public ReqContext A04;
    public String A05;
    public Throwable A06;

    public C23670vf(ReqContext reqContext, Throwable th, int i, long j) {
        this.A03 = j;
        this.A01 = i;
        this.A04 = reqContext;
        this.A06 = th;
        Thread threadCurrentThread = Thread.currentThread();
        this.A05 = threadCurrentThread.getName();
        this.A02 = threadCurrentThread.getId();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
