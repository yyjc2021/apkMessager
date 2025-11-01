package p000X;

import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.EzR */
/* loaded from: classes7.dex */
public final class C32127EzR extends AbstractC32131EzV {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C119495kE A03;
    public final String A04;

    public C32127EzR(FbUserSession fbUserSession, C119495kE c119495kE, String str, String str2) {
        C24750yX.A0G(fbUserSession, 1);
        ((EUE) this).A00 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        super.A01 = str2;
        ((AbstractC32131EzV) this).A00 = c119495kE;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = fbUserSession;
        this.A04 = str;
        this.A03 = c119495kE;
        this.A01 = AbstractC93734aB.A0d();
        this.A02 = ECG.A0L();
    }

    @Override // p000X.AbstractC32131EzV
    public void A07(AbstractC21115A8x abstractC21115A8x) {
        C24750yX.A0G(abstractC21115A8x, 0);
        C273418w.A0G(this.A02);
        if (C31351Sk.A04(this.A00)) {
            super.A07(abstractC21115A8x);
        }
        this.A03.AXT(new C34585Gbw(abstractC21115A8x, this));
    }

    @Override // p000X.EGB
    @NeverInline
    /* renamed from: A08 */
    public void A06(AbstractC21115A8x abstractC21115A8x) {
        C24750yX.A0G(abstractC21115A8x, 0);
        C273418w.A0G(this.A02);
        if (C31351Sk.A04(this.A00)) {
            super.A06(abstractC21115A8x);
        }
    }
}
