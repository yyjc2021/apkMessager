package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.Bmp, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24874Bmp extends C1H4 {
    public final NG9 A00;

    public C24874Bmp(NG9 ng9) {
        C24750yX.A0G(ng9, 1);
        this.A00 = ng9;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29134Dnh.A00);
        Function0 function0A00 = AbstractC76923hg.A00(c479229a, new C50367OOd(c2jgA00, 43));
        NG9 ng9 = this.A00;
        C29X c29xA0d = null;
        if (C18N.A1X(ng9.A0D.A00, 36311728009973576L)) {
            C29Y c29y = C29X.A02;
            c29xA0d = AbstractC165607oQ.A0d(AbstractC165607oQ.A0d(null, AbstractC165617oR.A0S(C0RG.A00, null)), AbstractC165607oQ.A0s(C0RG.A08, 0, AbstractC165617oR.A04()));
        }
        return new C38515IOi(ng9, c29xA0d, new C22368AkU(4, c2jgA00, c479229a, this, function0A00));
    }
}
