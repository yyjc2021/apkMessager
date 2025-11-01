package p000X;

/* renamed from: X.Rb7, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55148Rb7 implements InterfaceC55781RpH {
    public final /* synthetic */ QZ1 A00;

    public C55148Rb7(QZ1 qz1) {
        this.A00 = qz1;
    }

    @Override // p000X.InterfaceC55781RpH
    public void C09() {
        final QZ1 qz1 = this.A00;
        qz1.A05.post(new Runnable() { // from class: X.RP6
            public static final String __redex_internal_original_name = "SurfaceTextureHelper$$ExternalSyntheticLambda3";

            @Override // java.lang.Runnable
            public final void run() {
                QZ1 qz12 = qz1;
                qz12.A0E = false;
                if (qz12.A0D) {
                    QZ1.A00(qz12);
                } else {
                    QZ1.A01(qz12);
                }
            }
        });
    }
}
