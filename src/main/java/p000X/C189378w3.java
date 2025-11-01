package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.8w3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C189378w3 extends C1H4 {
    public final int A00;
    public final int A01;
    public final int A02;
    public final C6BA A03;
    public final C199659cB A04;
    public final InterfaceC22044Aeg A05;
    public final InterfaceC22180Ah9 A06;
    public final InterfaceC22045Aeh A07;
    public final InterfaceC21904AcO A08;
    public final InterfaceC90084Ig A09;
    public final EnumC189228vn A0A;
    public final InterfaceC22189AhI A0B;
    public final C1727985d A0C;
    public final InterfaceC22192AhL A0D;
    public final Long A0E;
    public final String A0F;
    public final List A0G;
    public final List A0H;
    public final Map A0I;
    public final Function1 A0J;
    public final Function2 A0K;
    public final Function2 A0L;
    public final C08Q A0M;
    public final boolean A0N;
    public final boolean A0O;
    public final FbUserSession A0P;
    public final String A0Q;

    public C189378w3(FbUserSession fbUserSession, C6BA c6ba, C199659cB c199659cB, InterfaceC22044Aeg interfaceC22044Aeg, InterfaceC22180Ah9 interfaceC22180Ah9, InterfaceC22045Aeh interfaceC22045Aeh, InterfaceC21904AcO interfaceC21904AcO, InterfaceC90084Ig interfaceC90084Ig, EnumC189228vn enumC189228vn, InterfaceC22189AhI interfaceC22189AhI, C1727985d c1727985d, InterfaceC22192AhL interfaceC22192AhL, Long l, String str, String str2, List list, List list2, Map map, Function1 function1, Function2 function2, Function2 function22, C08Q c08q, int i, int i2, int i3, boolean z, boolean z2) {
        C18P.A1I(fbUserSession, str);
        C24750yX.A0G(enumC189228vn, 5);
        AbstractC93744aC.A1L(function2, 8, function1);
        C24750yX.A0G(map, 11);
        AbstractC165617oR.A1X(interfaceC21904AcO, 13, interfaceC22044Aeg);
        this.A0P = fbUserSession;
        this.A0F = str;
        this.A0Q = str2;
        this.A0G = list;
        this.A0A = enumC189228vn;
        this.A01 = i;
        this.A00 = i2;
        this.A0L = function2;
        this.A0O = z;
        this.A0J = function1;
        this.A0I = map;
        this.A08 = interfaceC21904AcO;
        this.A09 = interfaceC90084Ig;
        this.A05 = interfaceC22044Aeg;
        this.A0B = interfaceC22189AhI;
        this.A0K = function22;
        this.A0M = c08q;
        this.A03 = c6ba;
        this.A0H = list2;
        this.A04 = c199659cB;
        this.A02 = i3;
        this.A06 = interfaceC22180Ah9;
        this.A07 = interfaceC22045Aeh;
        this.A0C = c1727985d;
        this.A0D = interfaceC22192AhL;
        this.A0N = z2;
        this.A0E = l;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0147  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        boolean z;
        C1GB c189418w7;
        AnonymousClass271 anonymousClass271A0q;
        AnonymousClass271 anonymousClass271A0J;
        C24750yX.A0G(c479229a, 0);
        List list = this.A0G;
        int size = list.size();
        C41681s6 c41681s6 = c479229a.A06;
        Context context = c41681s6.A0C;
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19009c) + resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190039);
        Resources resources2 = context.getResources();
        int i = size - 1;
        int dimensionPixelSize2 = ((resources2.getDimensionPixelSize(C01882._name_removed__res_0x7f19009c) * size) - (i * resources2.getDimensionPixelSize(C01882._name_removed__res_0x7f190014))) + this.A02;
        C2JG c2jgA00 = C2JB.A00(c479229a, C189388w4.A00);
        EnumC189228vn enumC189228vn = this.A0A;
        int i2 = this.A01;
        Integer numValueOf = Integer.valueOf(i2);
        int i3 = this.A00;
        Integer numValueOf2 = Integer.valueOf(i3);
        boolean z2 = this.A0O;
        Boolean boolValueOf = Boolean.valueOf(z2);
        Function1 function1 = this.A0J;
        InterfaceC21904AcO interfaceC21904AcO = this.A08;
        InterfaceC90084Ig interfaceC90084Ig = this.A09;
        InterfaceC22044Aeg interfaceC22044Aeg = this.A05;
        InterfaceC22189AhI interfaceC22189AhI = this.A0B;
        Function2 function2 = this.A0K;
        C08Q c08q = this.A0M;
        Object objA00 = C187728sQ.A00(c479229a, this, new Object[]{enumC189228vn, numValueOf, numValueOf2, boolValueOf, function1, false, interfaceC21904AcO, interfaceC90084Ig, interfaceC22044Aeg, interfaceC22189AhI, function2, c08q}, 23);
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        Integer num2 = C0RG.A0C;
        C29X c29xA00 = C61682qx.A00(C61682qx.A00(null, num, 0, dimensionPixelSize | 9221401712017801216L), num2, 0, dimensionPixelSize2 | 9221401712017801216L);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        int i4 = 0;
        for (Object obj : AbstractC12100Xa.A0k(list)) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            Photo photo = (Photo) obj;
            FbUserSession fbUserSession = this.A0P;
            boolean z3 = i4 != i;
            String str = this.A0Q;
            C41681s6 c41681s62 = c2h4A0V.A00;
            Context context2 = c41681s62.A0C;
            Resources resources3 = context2.getResources();
            int dimensionPixelSize3 = resources3.getDimensionPixelSize(C01882._name_removed__res_0x7f19009c);
            int iA05 = i4 % 2 != ((enumC189228vn == EnumC189228vn.A03 ? 1 : 0) ^ 1) ? AbstractC165627oS.A05(context2) : 0;
            int dimensionPixelSize4 = (dimensionPixelSize3 - context2.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190014)) * i4;
            float dimensionPixelSize5 = resources3.getDimensionPixelSize(C01882._name_removed__res_0x7f19000a);
            InterfaceC44357KvK interfaceC44357KvK = (InterfaceC44357KvK) this.A0I.get(photo);
            C199659cB c199659cB = this.A04;
            if (c199659cB == null || this.A03 == null) {
                z = false;
            } else {
                z = true;
                if (this.A0H == null) {
                }
            }
            long jA00 = -1;
            if (photo != null && this.A07 != null) {
                jA00 = C66I.A00(AbstractC93734aB.A0G(photo.A0G));
            }
            C2GD c2gd = C2GD.ABSOLUTE;
            Integer num3 = C0RG.A0Y;
            C29X c29xA002 = C61682qx.A00(C61682qx.A00(C61682qx.A00(C61692qy.A01(null, num3, c2gd, 1), num3, 1, iA05 | 9221401712017801216L), C0RG.A0j, 1, dimensionPixelSize4 | 9221401712017801216L), num2, 0, (r0 + dimensionPixelSize3) | 9221401712017801216L);
            long j = dimensionPixelSize3 | 9221401712017801216L;
            C29X c29xA003 = C61692qy.A01(C61692qy.A01(C61682qx.A00(c29xA002, num, 0, j), C0RG.A04, C187128rE.A00(this, photo, 30), 2), C0RG.A02, new C189408w6(c2jgA00, this, jA00, z), 2).A00(photo != null ? C61692qy.A01(null, C0RG.A0D, photo, 2) : null);
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            if (!z) {
                c189418w7 = new C189418w7(fbUserSession, interfaceC22044Aeg, this.A06, interfaceC21904AcO, photo, interfaceC90084Ig, enumC189228vn, interfaceC22189AhI, this.A0C, this.A0D, Long.valueOf(jA00), this.A0E, this.A0F, str, function1, function2, new C22461Am1(c2jgA00, 48), c08q, i2, i3, i4, z2, this.A0N);
            } else {
                if (c199659cB == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C6BA c6ba = this.A03;
                if (c6ba == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                List list2 = this.A0H;
                if (list2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                if (list2.size() != list.size()) {
                    throw C18N.A0k();
                }
                C44101wk c44101wk = new C44101wk(c2h4A0V2.A00);
                C24750yX.A0G(objA00, 1);
                c189418w7 = AbstractC169227va.A00(c44101wk, c6ba, (InterfaceC21908AcS) AbstractC12100Xa.A0k(list2).get(i4), new C140626hx(c199659cB.A00, AMV.A03, new C187238rR(objA00, 9)).A07(), C17700kr.A00, i4);
            }
            c2h4A0V2.A00(c189418w7);
            if (z3) {
                C29X c29xA004 = C61682qx.A00(C61682qx.A00(null, num, 0, j), num2, 0, j);
                C62O c62o = new C62O(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{Color.argb(20, 0, 0, 0), Color.argb(0, 0, 0, 0)});
                c62o.setCornerRadius(dimensionPixelSize5);
                anonymousClass271A0q = C2H5.A0q(c2h4A0V2.A00, AbstractC165637oT.A0N(c29xA004, AbstractC165607oQ.A0t(num, c62o, 2), num3, c2gd, 1));
            } else {
                anonymousClass271A0q = null;
            }
            c2h4A0V2.A00(anonymousClass271A0q);
            if (interfaceC44357KvK != null) {
                C41681s6 c41681s63 = c2h4A0V2.A00;
                int dimensionPixelSize6 = AbstractC165607oQ.A09(c41681s63).getDimensionPixelSize(C01882._name_removed__res_0x7f19009c);
                if (interfaceC44357KvK instanceof C5RI) {
                    C5RI c5ri = (C5RI) interfaceC44357KvK;
                    float f = c5ri.A00 / c5ri.A02;
                    C29X c29xA005 = C61682qx.A00(C61692qy.A01(null, num3, c2gd, 1), num2, 1, (dimensionPixelSize6 / 2) | 9221401712017801216L);
                    Integer num4 = C0RG.A0N;
                    C29X c29xA006 = C61682qx.A00(c29xA005, num4, 1, 9221401712017801216L | (dimensionPixelSize6 / 2));
                    C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
                    long jDoubleToRawLongBits = Double.doubleToRawLongBits(-26.0d);
                    C29X c29xA007 = C61682qx.A00(C61682qx.A00(null, num2, 1, jDoubleToRawLongBits), num4, 1, jDoubleToRawLongBits);
                    C2GO c2goA00 = C2GL.A00(c2h4A0V3.A00);
                    c2goA00.A2P(new AnonymousClass867(f));
                    AbstractC49322Fi.A00(c2goA00, c29xA007);
                    anonymousClass271A0J = AbstractC165617oR.A0J(c2goA00.A2N(), c41681s63, c2h4A0V3, c29xA006);
                } else {
                    anonymousClass271A0J = null;
                }
            } else {
                anonymousClass271A0J = null;
            }
            AbstractC165627oS.A1H(anonymousClass271A0J, c41681s62, c2h4A0V2, c2h4A0V, c29xA003);
            i4 = i5;
        }
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA00);
    }
}
