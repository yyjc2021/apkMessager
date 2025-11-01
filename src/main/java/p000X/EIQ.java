package p000X;

import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class EIQ implements Runnable {
    public static final String __redex_internal_original_name = "MontageViewerDataManager$maybeUpdateMontage$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ EnumC30319EIa A01;
    public final /* synthetic */ C30291EGv A02;
    public final /* synthetic */ ImmutableList A03;
    public final /* synthetic */ boolean A04;

    public EIQ(EnumC30319EIa enumC30319EIa, C30291EGv c30291EGv, ImmutableList immutableList, long j, boolean z) {
        this.A02 = c30291EGv;
        this.A00 = j;
        this.A03 = immutableList;
        this.A01 = enumC30319EIa;
        this.A04 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C30291EGv c30291EGv = this.A02;
        long j = this.A00;
        c30291EGv.A0C(this.A01, this.A03, j, this.A04);
    }
}
