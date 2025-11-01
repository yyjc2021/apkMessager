package p000X;

/* renamed from: X.KCn */
/* loaded from: classes8.dex */
public final class C42567KCn implements InterfaceC44286Ku7 {
    public C41860Jqg A00;
    public final /* synthetic */ C37623Htw A01;

    public C42567KCn(C37623Htw c37623Htw) {
        this.A01 = c37623Htw;
    }

    @Override // p000X.InterfaceC44286Ku7
    public void Bu2(C41860Jqg c41860Jqg) {
        C41860Jqg c41860Jqg2;
        if (c41860Jqg.A07) {
            C41860Jqg c41860Jqg3 = this.A00;
            if (c41860Jqg3 == null) {
                this.A00 = c41860Jqg;
            } else if (!c41860Jqg3.equals(c41860Jqg)) {
                C41860Jqg c41860Jqg4 = this.A00;
                C24750yX.A0K(c41860Jqg4, "null cannot be cast to non-null type com.facebook.messaging.montage.composer.doodle.ColorViewModel");
                c41860Jqg4.A07 = false;
                C41860Jqg.A00(c41860Jqg4);
                C41860Jqg c41860Jqg5 = this.A00;
                C24750yX.A0K(c41860Jqg5, "null cannot be cast to non-null type com.facebook.messaging.montage.composer.doodle.ColorViewModel");
                int i = c41860Jqg5.A01;
                this.A00 = c41860Jqg;
                c41860Jqg.A01 = i;
                C41860Jqg.A00(c41860Jqg);
            }
            C40853JVf c40853JVf = this.A01.A03;
            if (c40853JVf == null || (c41860Jqg2 = this.A00) == null) {
                return;
            }
            boolean z = c41860Jqg2.A06;
            c40853JVf.A00(z ? 0 : c41860Jqg2.A00, c41860Jqg2.A01, z);
        }
    }
}
