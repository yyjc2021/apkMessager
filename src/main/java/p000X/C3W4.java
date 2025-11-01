package p000X;

import java.util.List;

/* renamed from: X.3W4, reason: invalid class name */
/* loaded from: classes2.dex */
public final /* synthetic */ class C3W4 implements Runnable {
    public static final String __redex_internal_original_name = "zzd";
    public /* synthetic */ long A00;
    public /* synthetic */ C72493Uu A01;
    public /* synthetic */ List A02;
    public /* synthetic */ List A03;
    public /* synthetic */ List A04;

    @Override // java.lang.Runnable
    public final void run() {
        C72493Uu c72493Uu = this.A01;
        List list = this.A03;
        List list2 = this.A04;
        long j = this.A00;
        if (c72493Uu.A0D.get()) {
            C72493Uu.A02(c72493Uu, null, null, null, null, null, 6, -6);
            return;
        }
        c72493Uu.A0A.addAll(list);
        c72493Uu.A0B.addAll(list2);
        Long lValueOf = Long.valueOf(j);
        C72493Uu.A02(c72493Uu, null, lValueOf, lValueOf, null, null, 5, 0);
    }
}
