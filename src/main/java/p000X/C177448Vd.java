package p000X;

import android.content.res.TypedArray;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import java.util.ArrayList;
import java.util.BitSet;

/* renamed from: X.8Vd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C177448Vd extends C1H4 {
    public final HPX A00;
    public final C182448iI A01;
    public final FbUserSession A02;
    public final InterfaceC187048r6 A03;

    public C177448Vd(FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, HPX hpx, C182448iI c182448iI) {
        C24750yX.A0G(c182448iI, 2);
        this.A02 = fbUserSession;
        this.A01 = c182448iI;
        this.A03 = interfaceC187048r6;
        this.A00 = hpx;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        int iOrdinal = this.A01.A02.ordinal();
        if (iOrdinal == 3) {
            C29Y c29y = C29X.A02;
            C29X c29x = new C29X(null, new C61682qx(C0RG.A0C, 0, Double.doubleToRawLongBits(50.0d)));
            C41681s6 c41681s6 = c479229a.A06;
            return C2H5.A0g(c41681s6, new C2H4(c41681s6, new ArrayList()), c29x, null, null, null, null, null, false);
        }
        if (iOrdinal == 5) {
            C183968l8 c183968l8 = new C183968l8(c479229a.A06, new C183958l7());
            C183958l7 c183958l7 = c183968l8.A01;
            C41731sB c41731sB = ((AbstractC88894Cm) c183968l8).A02;
            c183958l7.A00 = c41731sB.A05(C01882._name_removed__res_0x7f190015);
            BitSet bitSet = c183968l8.A02;
            bitSet.set(0);
            c183958l7.A01 = c41731sB.A04(R.attr._name_removed__res_0x7f04092d);
            bitSet.set(1);
            return c183968l8.A2N();
        }
        if (iOrdinal != 4) {
            throw new IllegalArgumentException();
        }
        C29Y c29y2 = C29X.A02;
        C29X c29xA01 = C61692qy.A01(C61692qy.A01(null, C0RG.A00, AbstractC480029j.A06(c479229a, android.R.attr.selectableItemBackground), 2), C0RG.A1G, new ED7(13, c479229a, this), 2);
        TypedArray typedArrayObtainStyledAttributes = AbstractC480329m.A01(c479229a).A01.obtainStyledAttributes(new int[]{R.attr._name_removed__res_0x7f04092d});
        C24750yX.A0C(typedArrayObtainStyledAttributes);
        try {
            int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0);
            typedArrayObtainStyledAttributes.recycle();
            C29X c29xA00 = C61682qx.A00(c29xA01, C0RG.A0C, 0, AbstractC165617oR.A07(dimensionPixelOffset));
            long jA05 = AbstractC165617oR.A05();
            C29X c29xA002 = C61682qx.A00(C61682qx.A00(c29xA00, C0RG.A04, 0, jA05), C0RG.A05, 0, jA05);
            C41681s6 c41681s62 = c479229a.A06;
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
            C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V, 0);
            InterfaceC187048r6 interfaceC187048r6 = this.A03;
            InterfaceC187048r6.A00(interfaceC187048r6, c2heA0p);
            c2heA0p.A2t(false);
            c2heA0p.A2h(2132026010);
            AbstractC165617oR.A1R(c2heA0p, interfaceC187048r6.BOW());
            c2heA0p.A2b();
            c2heA0p.A2Q();
            AbstractC93744aC.A1H(c2h4A0V, c2heA0p);
            return C2H5.A0Z(c41681s62, c2h4A0V, c29xA002);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }
}
