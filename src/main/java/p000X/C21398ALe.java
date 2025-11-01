package p000X;

import com.facebook.xapp.messaging.composer.sticker.event.UpdateFavoriteTab;

/* renamed from: X.ALe */
/* loaded from: classes5.dex */
public final class C21398ALe implements OV3 {

    /* renamed from: $t */
    public final int f821$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C21398ALe(int i, Object obj, Object obj2, Object obj3) {
        this.f821$t = i;
        this.A02 = obj2;
        this.A00 = obj;
        this.A01 = obj3;
    }

    @Override // p000X.OV3
    public final void CGb(boolean z) {
        C4H5 c4h5;
        InterfaceC164647mX interfaceC164647mX;
        C9ZB c9zb;
        if (this.f821$t != 0) {
            if (!z) {
                return;
            }
            AI6 ai6 = (AI6) this.A02;
            ai6.A03.A03(ai6.A00, ai6.A02, ((C41681s6) this.A00).A0P(2132033520));
            ai6.A01.A02();
            c4h5 = ai6.A04;
            c4h5.ARf(new UpdateFavoriteTab());
            interfaceC164647mX = ((C131016Ek) ((InterfaceC21908AcS) this.A01)).A00;
            c9zb = C9ZB.A0h;
        } else {
            if (!z) {
                return;
            }
            AI8 ai8 = (AI8) this.A02;
            ai8.A04.A03(ai8.A00, ai8.A03, ((C41681s6) this.A00).A0P(2132033519));
            ai8.A02.A01();
            c4h5 = ai8.A05;
            c4h5.ARf(new UpdateFavoriteTab());
            interfaceC164647mX = ((C131016Ek) ((InterfaceC21908AcS) this.A01)).A00;
            c9zb = C9ZB.A0T;
        }
        AbstractC165607oQ.A1U(c9zb, c4h5, interfaceC164647mX);
    }
}
