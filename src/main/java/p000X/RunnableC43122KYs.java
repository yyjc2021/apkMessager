package p000X;

/* renamed from: X.KYs, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43122KYs implements Runnable {
    public static final String __redex_internal_original_name = "MultimediaEditorView$OnMediaViewLayoutChangeListener$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ int A03;
    public final /* synthetic */ K0H A04;

    public RunnableC43122KYs(K0H k0h, int i, int i2, int i3, int i4) {
        this.A04 = k0h;
        this.A01 = i;
        this.A03 = i2;
        this.A02 = i3;
        this.A00 = i4;
    }

    @Override // java.lang.Runnable
    public void run() {
        C40849JVb c40849JVb = this.A04.A00.A0B;
        if (c40849JVb != null) {
            c40849JVb.A00(this.A01, this.A03, this.A02, this.A00);
        }
    }
}
