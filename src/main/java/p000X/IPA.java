package p000X;

import androidx.lifecycle.ViewModelKt;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IPA extends C1H4 {
    public AnonymousClass473 A00;
    public C41916Jrg A01;
    public AbstractC37452Hqt A02;
    public String A03;

    public IPA(AnonymousClass473 anonymousClass473, C41916Jrg c41916Jrg, AbstractC37452Hqt abstractC37452Hqt, String str) {
        AbstractC22363AkO.A1U(anonymousClass473, str, abstractC37452Hqt, c41916Jrg);
        this.A00 = anonymousClass473;
        this.A03 = str;
        this.A02 = abstractC37452Hqt;
        this.A01 = c41916Jrg;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x007c  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        boolean z;
        IL2 il2;
        KNV knv;
        C24750yX.A0G(c479229a, 0);
        KAA kaaA01 = AbstractC41084Jbt.A01(c479229a, "android.permission.CAMERA", AbstractC76923hg.A01(c479229a, C43989Kok.A01(this, 39)));
        C2JG c2jgA00 = C2JB.A00(c479229a, C43618KiO.A00);
        AbstractC37452Hqt abstractC37452Hqt = this.A02;
        InterfaceC44177KsL interfaceC44177KsL = (InterfaceC44177KsL) AbstractC51082Nu.A00(c479229a, abstractC37452Hqt.A05());
        boolean z2 = interfaceC44177KsL instanceof KNV;
        KNV knv2 = null;
        if (!z2 || (knv = (KNV) interfaceC44177KsL) == null) {
            z = false;
            if (z2) {
            }
            Boolean bool = (Boolean) c2jgA00.A00();
            boolean zBooleanValue = bool.booleanValue();
            Boolean boolValueOf = Boolean.valueOf(z);
            int i = kaaA01.A00;
            JYT jyt = new JYT();
            jyt.A00 = i;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C2JI.A00(c479229a, new C43390Kec(2, c2jgA00, this, kaaA01, z, zBooleanValue), new Object[]{boolValueOf, jyt, bool});
            boolean zA1P = AnonymousClass001.A1P(i, 0);
            C2JI.A00(c479229a, C43764Kkm.A00(kaaA01, knv2, this, 19), AbstractC36436HSr.A1b(knv2, zA1P));
            if (knv2 != null) {
                return AbstractC22352AkD.A0P();
            }
            if (zA1P) {
                AnonymousClass473 anonymousClass473 = this.A00;
                C4D0 viewModelScope = ViewModelKt.getViewModelScope(abstractC37452Hqt);
                C41916Jrg c41916Jrg = this.A01;
                C43989Kok c43989KokA01 = C43989Kok.A01(this, 38);
                C29Y c29y = C29X.A02;
                C18O.A1M(anonymousClass473, 1, c41916Jrg);
                C24750yX.A0G(c29y, 6);
                IRF irf = new IRF();
                irf.A01 = anonymousClass473;
                irf.A03 = knv2;
                irf.A05 = viewModelScope;
                irf.A02 = c41916Jrg;
                irf.A04 = c43989KokA01;
                irf.A00 = c29y;
                il2 = irf;
            } else {
                String str = this.A03;
                C29Y c29y2 = C29X.A02;
                C24750yX.A0G(str, 1);
                IL2 il22 = new IL2();
                il22.A01 = str;
                il22.A00 = c29y2;
                il2 = il22;
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return il2;
        }
        z = knv.A03;
        knv2 = (KNV) interfaceC44177KsL;
        Boolean bool2 = (Boolean) c2jgA00.A00();
        boolean zBooleanValue2 = bool2.booleanValue();
        Boolean boolValueOf2 = Boolean.valueOf(z);
        int i2 = kaaA01.A00;
        JYT jyt2 = new JYT();
        jyt2.A00 = i2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C2JI.A00(c479229a, new C43390Kec(2, c2jgA00, this, kaaA01, z, zBooleanValue2), new Object[]{boolValueOf2, jyt2, bool2});
        boolean zA1P2 = AnonymousClass001.A1P(i2, 0);
        C2JI.A00(c479229a, C43764Kkm.A00(kaaA01, knv2, this, 19), AbstractC36436HSr.A1b(knv2, zA1P2));
        if (knv2 != null) {
        }
    }
}
