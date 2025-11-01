package p000X;

/* loaded from: classes8.dex */
public final class KVR implements Runnable {
    public static final String __redex_internal_original_name = "AvatarStickerSectionComponent$errorStatus$2$1";
    public final /* synthetic */ C41790Jnc A00;
    public final /* synthetic */ IO6 A01;

    public KVR(C41790Jnc c41790Jnc, IO6 io6) {
        this.A00 = c41790Jnc;
        this.A01 = io6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C41790Jnc c41790Jnc = this.A00;
        Integer num = C0RG.A01;
        IO6 io6 = this.A01;
        c41790Jnc.A03(num, num, null, io6.A07.A15());
        C41998JtT c41998JtT = io6.A09;
        if (c41998JtT.A0L) {
            C41998JtT.A02(c41998JtT);
        } else {
            C41998JtT.A00(c41998JtT).A02();
            C41998JtT.A00(c41998JtT).A04(c41998JtT.A00, c41998JtT.A0I);
        }
    }
}
