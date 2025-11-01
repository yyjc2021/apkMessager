package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.Mzu, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48356Mzu {
    public final /* synthetic */ U8U A00;
    public final /* synthetic */ SOR A01;
    public final /* synthetic */ O1E A02;

    public C48356Mzu(U8U u8u, SOR sor, O1E o1e) {
        this.A02 = o1e;
        this.A00 = u8u;
        this.A01 = sor;
    }

    public void A00(Throwable th) {
        U8U u8u = this.A00;
        SOR sor = this.A01;
        String message = th.getMessage();
        C46465M2x c46465M2x = new C46465M2x(sor);
        c46465M2x.A02 = null;
        c46465M2x.A00 = 0;
        c46465M2x.A03 = false;
        c46465M2x.A01 = message;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        u8u.AOu(c46465M2x);
    }
}
