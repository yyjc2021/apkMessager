package p000X;

import android.os.SystemClock;
import android.util.SparseArray;

/* renamed from: X.0Ih, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C09060Ih extends C0Kd {
    public final SparseArray A00 = new SparseArray();
    public final C09070Ii A01 = new C09070Ii();
    public final C09070Ii A02 = new C09070Ii();

    @Override // p000X.C0Kd
    public /* bridge */ /* synthetic */ AbstractC14600ds A03() {
        return new C09040If();
    }

    @Override // p000X.C0Kd
    public /* bridge */ /* synthetic */ boolean A04(AbstractC14600ds abstractC14600ds) {
        C09040If c09040If = (C09040If) abstractC14600ds;
        synchronized (this) {
            AbstractC14690e1.A00(c09040If);
            C09070Ii c09070Ii = this.A01;
            c09040If.bleScanCount = c09070Ii.A00;
            C09070Ii c09070Ii2 = this.A02;
            c09040If.bleOpportunisticScanCount = c09070Ii2.A00;
            c09040If.bleScanDurationMs = c09070Ii.A02 + (c09070Ii.A01 > 0 ? SystemClock.uptimeMillis() - c09070Ii.A03 : 0L);
            c09040If.bleOpportunisticScanDurationMs = c09070Ii2.A02 + (c09070Ii2.A01 > 0 ? SystemClock.uptimeMillis() - c09070Ii2.A03 : 0L);
        }
        return true;
    }
}
