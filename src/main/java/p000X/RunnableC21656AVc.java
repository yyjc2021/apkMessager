package p000X;

/* renamed from: X.AVc, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21656AVc implements Runnable {
    public static final String __redex_internal_original_name = "LegacyImageLogger$onImageVisibilityUpdated$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ C111815Ly A01;
    public final /* synthetic */ C111775Lu A02;
    public final /* synthetic */ Integer A03;
    public final /* synthetic */ Long A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;

    public RunnableC21656AVc(C111815Ly c111815Ly, C111775Lu c111775Lu, Integer num, Long l, String str, String str2, String str3, int i) {
        this.A02 = c111775Lu;
        this.A01 = c111815Ly;
        this.A00 = i;
        this.A03 = num;
        this.A05 = str;
        this.A07 = str2;
        this.A06 = str3;
        this.A04 = l;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C111775Lu c111775Lu = this.A02;
        C111815Ly c111815Ly = this.A01;
        int i = this.A00;
        C111775Lu.A02(c111815Ly, c111775Lu, this.A03, this.A04, this.A05, this.A07, this.A06, i);
    }
}
