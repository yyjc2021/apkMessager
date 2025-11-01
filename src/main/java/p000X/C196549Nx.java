package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.orca.R$drawable.C01914;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Nx */
/* loaded from: classes5.dex */
public final class C196549Nx extends C1H4 {
    public static final CallerContext A00 = CallerContext.A0B("AvatarDetailLoading");

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2CD c2cdA04 = C2F8.A00(C01914.messenger_avatar_details_backgrounds_001).A04();
        C53E c53eA06 = C53C.A06(c479229a.A06);
        c53eA06.A2P(c2cdA04.A05);
        c53eA06.A2T(A00);
        C53G c53gA0E = AbstractC165607oQ.A0E();
        C194769Gq c194769Gq = new C194769Gq();
        c194769Gq.A01 = 3;
        c194769Gq.A00 = 10;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ((HTF) c53gA0E).A0A = c194769Gq;
        AbstractC165617oR.A18(c53eA06, c53gA0E);
        AbstractC165617oR.A1A(c53eA06);
        return AbstractC165617oR.A0E(c53eA06);
    }
}
