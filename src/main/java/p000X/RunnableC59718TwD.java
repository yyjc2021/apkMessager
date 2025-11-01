package p000X;

/* renamed from: X.TwD */
/* loaded from: classes11.dex */
public final class RunnableC59718TwD implements Runnable {
    public static final String __redex_internal_original_name = "PapayaJobService$2$2";
    public final /* synthetic */ C59122Tia A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ boolean A02;
    public final /* synthetic */ boolean A03;

    public RunnableC59718TwD(C59122Tia c59122Tia, String str, boolean z, boolean z2) {
        this.A00 = c59122Tia;
        this.A03 = z;
        this.A02 = z2;
        this.A01 = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A00.A00.CWw(this.A01, this.A03, this.A02);
    }
}
