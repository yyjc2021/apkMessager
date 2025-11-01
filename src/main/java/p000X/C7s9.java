package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.7s9, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C7s9 implements InterfaceC165467o1 {
    public static final C7s9 A0C;
    public final InterfaceC21901AcL A00 = EnumC149266xR.A0U;
    public final InterfaceC22037AeZ A01;
    public final InterfaceC22037AeZ A02;
    public final InterfaceC22037AeZ A03;
    public final InterfaceC22037AeZ A04;
    public final InterfaceC44631Kzp A05;
    public final InterfaceC22050Aem A06;
    public final InterfaceC22050Aem A07;
    public final InterfaceC22050Aem A08;
    public final InterfaceC22050Aem A09;
    public final boolean A0A;
    public final boolean A0B;

    static {
        C165947oy c165947oy = C165947oy.A01;
        A0C = new C7s9(new C1509370m(C01882._name_removed__res_0x7f190119), new C1509370m(2132344837), new C1509370m(C01882._name_removed__res_0x7f19001b), new C1509370m(C01882._name_removed__res_0x7f190091), null, c165947oy, c165947oy, c165947oy, c165947oy, false, false);
    }

    public C7s9(InterfaceC22037AeZ interfaceC22037AeZ, InterfaceC22037AeZ interfaceC22037AeZ2, InterfaceC22037AeZ interfaceC22037AeZ3, InterfaceC22037AeZ interfaceC22037AeZ4, InterfaceC44631Kzp interfaceC44631Kzp, InterfaceC22050Aem interfaceC22050Aem, InterfaceC22050Aem interfaceC22050Aem2, InterfaceC22050Aem interfaceC22050Aem3, InterfaceC22050Aem interfaceC22050Aem4, boolean z, boolean z2) {
        this.A05 = interfaceC44631Kzp == null ? C167297sA.A00 : interfaceC44631Kzp;
        this.A02 = interfaceC22037AeZ2;
        this.A01 = interfaceC22037AeZ;
        this.A04 = interfaceC22037AeZ4;
        this.A03 = interfaceC22037AeZ3;
        this.A07 = interfaceC22050Aem2;
        this.A06 = interfaceC22050Aem;
        this.A09 = interfaceC22050Aem4;
        this.A08 = interfaceC22050Aem3;
        this.A0B = z2;
        this.A0A = z;
    }

    @Override // p000X.InterfaceC165467o1
    public C1GB ANG(final C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        Resources resources;
        final int iCs9;
        C24750yX.A0G(c44101wk, 0);
        C24750yX.A0G(c6ba, 1);
        C24750yX.A0G(c1gb, 2);
        C24750yX.A0G(interfaceC21908AcS, 3);
        C24750yX.A0G(list, 5);
        if (!this.A05.BZY(interfaceC21908AcS, i)) {
            return c1gb;
        }
        final InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
        Context context = c44101wk.A0C;
        C24750yX.A0C(context);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        InterfaceC22050Aem interfaceC22050Aem = this.A07;
        C165947oy c165947oy = C165947oy.A01;
        if (C24750yX.areEqual(interfaceC22050Aem, c165947oy)) {
            InterfaceC22037AeZ interfaceC22037AeZ = this.A02;
            resources = context.getResources();
            C24750yX.A0C(resources);
            iCs9 = interfaceC22037AeZ.Cs9(resources);
        } else {
            resources = C18N.A0F(context);
            iCs9 = interfaceC22050Aem.CsF(resources, fbUserSessionA06, interfaceC164647mX, null, list, i);
        }
        InterfaceC22050Aem interfaceC22050Aem2 = this.A06;
        final int iCsF = !C24750yX.areEqual(interfaceC22050Aem2, c165947oy) ? interfaceC22050Aem2.CsF(resources, fbUserSessionA06, interfaceC164647mX, interfaceC21908AcS, list, i) : this.A01.Cs9(resources);
        InterfaceC22050Aem interfaceC22050Aem3 = this.A09;
        final int iCsF2 = !C24750yX.areEqual(interfaceC22050Aem3, c165947oy) ? interfaceC22050Aem3.CsF(resources, fbUserSessionA06, interfaceC164647mX, null, list, i) : this.A04.Cs9(resources);
        InterfaceC22050Aem interfaceC22050Aem4 = this.A08;
        final int iCsF3 = !C24750yX.areEqual(interfaceC22050Aem4, c165947oy) ? interfaceC22050Aem4.CsF(resources, fbUserSessionA06, interfaceC164647mX, null, list, i) : this.A03.Cs9(resources);
        final boolean z = this.A0B;
        final boolean z2 = this.A0A;
        return new C1H4(c1gb, interfaceC164647mX, iCs9, iCsF2, iCsF, iCsF3, z, z2) { // from class: X.7xQ
            public final int A00;
            public final int A01;
            public final int A02;
            public final int A03;
            public final C1GB A04;
            public final InterfaceC164647mX A05;
            public final boolean A06;
            public final boolean A07;

            {
                C24750yX.A0G(interfaceC164647mX, 2);
                this.A04 = c1gb;
                this.A05 = interfaceC164647mX;
                this.A00 = iCs9;
                this.A02 = iCsF2;
                this.A01 = iCsF;
                this.A03 = iCsF3;
                this.A07 = z;
                this.A06 = z2;
            }

            @Override // p000X.C1H4
            public C1GB render(C479229a c479229a) {
                C24750yX.A0G(c479229a, 0);
                int dimensionPixelSize = (!((C53532a3) C272118f.A01(65555)).A01() || this.A06) ? 0 : c479229a.A06.A0C.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190004);
                C03R[] c03rArr = {new C03R(C2Y9.A00(C53582a8.class), new C53582a8(195771409088126L))};
                EnumC49622Gn enumC49622Gn = (this.A06 || !((AbstractC187088rA) this.A05).A0F || this.A07) ? EnumC49622Gn.FLEX_START : EnumC49622Gn.FLEX_END;
                C29Y c29y = C29X.A02;
                boolean z3 = ((AbstractC187088rA) this.A05).A0F;
                C29X c29x = new C29X(new C29X(new C29X(null, new C61682qx(C0RG.A1G, 0, ((!z3 || this.A07) ? this.A03 : this.A01) | 9221401712017801216L)), new C61682qx(C0RG.A02, 0, 9221401712017801216L | (((!z3 || this.A07) ? this.A02 : this.A00) + dimensionPixelSize))), new C61672qw(C0RG.A01, 1.0f, 1));
                C41681s6 c41681s6 = c479229a.A06;
                C2H4 c2h4 = new C2H4(c41681s6, new ArrayList());
                c2h4.A00(this.A04);
                return new C2YA(C2H5.A0g(c41681s6, c2h4, c29x, null, null, null, enumC49622Gn, null, false), null, c03rArr);
            }
        };
    }

    @Override // p000X.InterfaceC163077jr
    public /* bridge */ /* synthetic */ Object AoT() {
        return this.A00;
    }
}
