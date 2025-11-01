package p000X;

import android.content.res.ColorStateList;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import java.util.List;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.BmH, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24840BmH extends C1H4 {
    public float A00;
    public int A01;
    public ColorStateList A02;
    public ColorStateList A03;
    public FbUserSession A04;
    public C57162hE A05;
    public InterfaceC22548AnS A06;
    public InterfaceC30135E9v A07;
    public Boolean A08;
    public List A09;
    public Function2 A0A;
    public Function2 A0B;
    public boolean A0C;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        int iA00 = AbstractC22359AkK.A00(c479229a, C29675DwU.A00(c479229a, 46), new Object[0]);
        int iA002 = AbstractC22359AkK.A00(c479229a, new C187438rn(8, c479229a, this), new Object[0]);
        C120855mo c120855moA00 = AbstractC120835mm.A00(c479229a);
        boolean z = this.A0C;
        C2JI.A00(c479229a, C29675DwU.A00(c120855moA00, 45), AbstractC93744aC.A1a(z));
        C29Y c29y = C29X.A02;
        C28u c28u = C28u.CENTER;
        Integer num = C0RG.A00;
        C29X c29xA0J = AbstractC22362AkN.A0J(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, c28u, 1)), C8t6.A00(C0RG.A0Y), 0);
        C23198Ayq c23198AyqA00 = Ca6.A00(c479229a, AbstractC22352AkD.A0f(C8t6.A02(num)), null, null, null);
        DJY djy = new DJY(this, 1);
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s6 = c479229a.A06;
        AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z2 = anonymousClass050.A0Y;
        AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s6);
        FbUserSession fbUserSession = this.A04;
        InterfaceC22548AnS interfaceC22548AnS = this.A06;
        InterfaceC30135E9v interfaceC30135E9v = this.A07;
        C57162hE c57162hE = this.A05;
        Function2 function2 = this.A0B;
        ColorStateList colorStateList = this.A02;
        ColorStateList colorStateList2 = this.A03;
        int dimension = (int) AbstractC165607oQ.A09(anonymousClass655A0Y.A00).getDimension(C01882._name_removed__res_0x7f190091);
        int i = this.A01;
        Boolean bool = this.A08;
        C24750yX.A0H(fbUserSession, 1, interfaceC22548AnS);
        AbstractC165617oR.A1X(c57162hE, 14, function2);
        C24855BmW c24855BmW = new C24855BmW();
        c24855BmW.A08 = fbUserSession;
        c24855BmW.A0A = interfaceC22548AnS;
        c24855BmW.A0F = z;
        c24855BmW.A0B = interfaceC30135E9v;
        c24855BmW.A02 = i;
        c24855BmW.A06 = colorStateList;
        c24855BmW.A0D = "";
        c24855BmW.A07 = colorStateList2;
        c24855BmW.A00 = iA002;
        c24855BmW.A01 = iA00;
        c24855BmW.A04 = C01892.fb_ic_magnifying_glass_outline_16;
        c24855BmW.A05 = -7829368;
        c24855BmW.A03 = dimension;
        c24855BmW.A09 = c57162hE;
        c24855BmW.A0E = function2;
        c24855BmW.A0C = bool;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AnonymousClass655.A00(c24855BmW, anonymousClass655A0Y, null, false);
        List list = this.A09;
        if (list != null && !list.isEmpty()) {
            AnonymousClass655.A02(anonymousClass655A0Y, list, C29944E2l.A00, new C22461Am1(this, 31));
        }
        return new C120995n2(c4fk, c23198AyqA00, null, null, null, c29xA0J, djy, AnonymousClass657.A07(c41681s6, c77983jn, AbstractC165617oR.A02(c479229a, jA04), z2), anonymousClass655A0Y.A01, c120855moA00, null, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false);
    }
}
