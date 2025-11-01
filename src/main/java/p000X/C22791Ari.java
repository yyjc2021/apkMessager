package p000X;

import java.util.ArrayList;

/* renamed from: X.Ari, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22791Ari extends C1H4 {
    public final C5E8 A00;
    public final C1GB A01;

    public C22791Ari(C1GB c1gb, C5E8 c5e8) {
        this.A01 = c1gb;
        this.A00 = c5e8;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C29Y c29y = C29X.A02;
        C29X c29x = new C29X(new C29X(null, new C50192Ix(C0RG.A00, new ED7(29, c479229a, this))), new C50192Ix(C0RG.A01, new ED7(30, c479229a, this)));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4 = new C2H4(c41681s6, new ArrayList());
        c2h4.A00(this.A01);
        return C2H5.A0g(c41681s6, c2h4, c29x, null, null, null, null, null, false);
    }
}
