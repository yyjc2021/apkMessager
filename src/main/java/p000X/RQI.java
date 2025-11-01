package p000X;

/* loaded from: classes10.dex */
public final class RQI implements Runnable {
    public static final String __redex_internal_original_name = "UIControlServiceCommonDelegate$11";
    public final /* synthetic */ int A00;
    public final /* synthetic */ R3V A01;

    public RQI(R3V r3v, int i) {
        this.A01 = r3v;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        R3V r3v = this.A01;
        r3v.A01.CK0(r3v.A05, this.A00);
    }
}
