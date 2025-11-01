package p000X;

import java.util.List;

/* renamed from: X.RVv, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54988RVv implements Runnable {
    public static final String __redex_internal_original_name = "GrootPlayerLogger$logRepresentationEnded$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ C50993OiD A03;
    public final /* synthetic */ C6PD A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ List A06;

    public RunnableC54988RVv(C50993OiD c50993OiD, C6PD c6pd, String str, List list, int i, long j, long j2) {
        this.A03 = c50993OiD;
        this.A00 = i;
        this.A04 = c6pd;
        this.A05 = str;
        this.A02 = j;
        this.A01 = j2;
        this.A06 = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A03.A02.Bh2(this.A04, this.A05, this.A00, this.A02, this.A01);
    }
}
