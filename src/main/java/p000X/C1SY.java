package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.1SY */
/* loaded from: classes2.dex */
public final class C1SY {
    public final boolean A00;
    public final boolean A01;
    public final boolean A02;
    public final boolean A03;
    public final boolean A04;
    public final boolean A05;

    public C1SY() {
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        Object objA01 = C272118f.A01(131141);
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
        this.A03 = mobileConfigUnsafeContext.Ac4(36313536171023636L);
        C02P c02p = C02P.A0D;
        boolean z = false;
        this.A04 = objA01 == c02p || mobileConfigUnsafeContext.Ac4(36313536171154710L) || (objA01 == C02P.A0Q && mobileConfigUnsafeContext.Ac4(36313536172137764L));
        this.A01 = mobileConfigUnsafeContext.Ac4(36313536171220247L);
        this.A02 = objA01 == c02p || mobileConfigUnsafeContext.Ac4(36313536171285784L) || (objA01 == C02P.A0Q && mobileConfigUnsafeContext.Ac4(36313536172203301L));
        this.A00 = mobileConfigUnsafeContext.Ac4(2342156545385176346L);
        if (objA01 == c02p || mobileConfigUnsafeContext.Ac4(36313536171416857L) || ((objA01 == C02P.A0V && mobileConfigUnsafeContext.Ac4(2342156545385372957L)) || (objA01 == C02P.A0Q && mobileConfigUnsafeContext.Ac4(36313536172072227L)))) {
            z = true;
        }
        this.A05 = z;
    }
}
