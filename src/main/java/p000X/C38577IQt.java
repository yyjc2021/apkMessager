package p000X;

import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.IQt */
/* loaded from: classes8.dex */
public final class C38577IQt extends C1H4 {
    public static final long A05 = Double.doubleToRawLongBits(600.0d);
    public static final long A06 = AbstractC165627oS.A0G();
    public static final Integer A07 = C0RG.A00;
    public AnonymousClass473 A00;
    public AbstractC189058vW A01;
    public KOR A02;
    public C41780JnQ A03;
    public boolean A04;

    @NeverInline
    public C38577IQt(AnonymousClass473 anonymousClass473, AbstractC189058vW abstractC189058vW, KOR kor) {
        C18P.A1I(anonymousClass473, kor);
        this.A00 = anonymousClass473;
        this.A02 = kor;
        this.A03 = null;
        this.A01 = abstractC189058vW;
        this.A04 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        return new C81573qV(null, new C36488HVg(this, 4));
    }
}
