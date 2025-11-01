package p000X;

/* renamed from: X.5xk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C126645xk implements InterfaceC88784By {
    public C4KP A00;
    public InterfaceC88864Cj A01;
    public InterfaceC88784By A02;

    @Override // p000X.InterfaceC88784By
    public void CjS(final InterfaceC877346o interfaceC877346o, C4Hb c4Hb) {
        C46J c46j = (C46J) c4Hb;
        InterfaceC90394Jt interfaceC90394Jt = c46j.A05;
        C2CD c2cd = c46j.A07;
        Object obj = c46j.A08;
        C4ZN c4zn = c2cd.A0F;
        if (c4zn == null || c4zn.B6l() == null) {
            this.A02.CjS(interfaceC877346o, c4Hb);
            return;
        }
        interfaceC90394Jt.CMi(c4Hb, "PostprocessedBitmapMemoryCacheProducer");
        final InterfaceC90034Hy interfaceC90034HyB6k = this.A00.B6k(c2cd, obj);
        int i = c2cd.A00;
        C2D2 c2d2AW5 = (i & 1) == 0 ? this.A01.AW5(interfaceC90034HyB6k) : null;
        if (c2d2AW5 == null) {
            final boolean zA1O = AnonymousClass001.A1O(i & 2);
            final InterfaceC88864Cj interfaceC88864Cj = this.A01;
            C4L0 c4l0 = new C4L0(interfaceC90034HyB6k, interfaceC88864Cj, interfaceC877346o, zA1O) { // from class: X.5xl
                public final InterfaceC90034Hy A00;
                public final InterfaceC88864Cj A01;
                public final boolean A02;

                {
                    super(interfaceC877346o);
                    this.A00 = interfaceC90034HyB6k;
                    this.A01 = interfaceC88864Cj;
                    this.A02 = zA1O;
                }

                @Override // p000X.C4EF
                public /* bridge */ /* synthetic */ void A05(Object obj2, int i2) {
                    C2D2 c2d2 = (C2D2) obj2;
                    int i3 = i2 & 1;
                    if (c2d2 == null) {
                        if (i3 == 1) {
                            ((C4L0) this).A00.CHQ(null, i2);
                        }
                    } else if (i3 == 1) {
                        C2D2 c2d2ACv = this.A02 ? this.A01.ACv(c2d2, this.A00) : null;
                        try {
                            InterfaceC877346o interfaceC877346o2 = ((C4L0) this).A00;
                            interfaceC877346o2.CMz(1.0f);
                            if (c2d2ACv != null) {
                                c2d2 = c2d2ACv;
                            }
                            interfaceC877346o2.CHQ(c2d2, i2);
                        } finally {
                            C2D2.A04(c2d2ACv);
                        }
                    }
                }
            };
            interfaceC90394Jt.CMg(c4Hb, "PostprocessedBitmapMemoryCacheProducer", interfaceC90394Jt.Crj(c4Hb, "PostprocessedBitmapMemoryCacheProducer") ? C52792Wy.A00("cached_value_found", "false") : null);
            this.A02.CjS(c4l0, c4Hb);
            return;
        }
        interfaceC90394Jt.CMg(c4Hb, "PostprocessedBitmapMemoryCacheProducer", interfaceC90394Jt.Crj(c4Hb, "PostprocessedBitmapMemoryCacheProducer") ? C52792Wy.A00("cached_value_found", "true") : null);
        interfaceC90394Jt.Cbu(c4Hb, "PostprocessedBitmapMemoryCacheProducer", true);
        c4Hb.CkD("memory_bitmap", "postprocessed");
        interfaceC877346o.CMz(1.0f);
        interfaceC877346o.CHQ(c2d2AW5, 1);
        c2d2AW5.close();
    }
}
