package p000X;

/* renamed from: X.LDl */
/* loaded from: classes9.dex */
public final class RunnableC44941LDl implements Runnable {
    public static final String __redex_internal_original_name = "BloksSurfaceController$2";
    public final /* synthetic */ LD4 A00;
    public final /* synthetic */ LD4 A01;

    public RunnableC44941LDl(LD4 ld4, LD4 ld42) {
        this.A00 = ld4;
        this.A01 = ld42;
    }

    @Override // java.lang.Runnable
    public void run() {
        LD4 ld4 = this.A00;
        if (ld4.A03 || ld4.A04 || ld4.A02 != C0RG.A01 || ld4.Abs() == null) {
            return;
        }
        ld4.A04 = true;
        C36687Hba.A03.A06(this.A01);
    }
}
