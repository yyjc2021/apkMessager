package p000X;

import android.content.Context;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.8W9 */
/* loaded from: classes5.dex */
public final class C8W9 {
    public final C1Ae A00;
    public final C273418w A01;

    public C8W9(C1Ae c1Ae) {
        this.A00 = c1Ae;
        this.A01 = C273318u.A03(c1Ae.A00.A00, 67388);
    }

    public final C127185yz A00(C181488gO c181488gO, boolean z) {
        EnumC179518cB enumC179518cBA00;
        this.A01.A00.get();
        if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36312513969722628L)) {
            return null;
        }
        if (z) {
            enumC179518cBA00 = EnumC179518cB.A03;
        } else {
            Integer num = c181488gO.A0F;
            enumC179518cBA00 = AbstractC179508cA.A00(C8ZE.A01(num), C8ZE.A00(num));
        }
        EnumC179498c9 enumC179498c9 = (!C2A7.A0H(c181488gO.A03) || z) ? EnumC179498c9.A03 : EnumC179498c9.A04;
        Context context = (Context) AbstractC272018e.A09(this.A00.A00.A00, 66026);
        C24750yX.A0G(context, 1);
        C179528cC c179528cC = (C179528cC) C28231Dh.A01(context, 68319);
        boolean z2 = c181488gO.A0a;
        C24750yX.A0G(enumC179518cBA00, 1);
        C1290065y c1290065yA00 = c179528cC.A00(enumC179518cBA00, enumC179498c9, z2, true, true, true, true);
        float f = c1290065yA00.A02;
        float f2 = c1290065yA00.A03;
        float f3 = c1290065yA00.A01;
        float f4 = c1290065yA00.A00;
        C127185yz c127185yz = new C127185yz();
        c127185yz.A01(f, f2, f3, f4);
        return c127185yz;
    }
}
