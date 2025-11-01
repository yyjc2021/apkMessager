package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Matrix;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.TypedValue;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.8cH */
/* loaded from: classes5.dex */
public final class C179578cH extends C1H4 {
    public static final CallerContext A04 = CallerContext.A0B("GenericAttributionComponentSpec");
    public FbUserSession A00;
    public InterfaceC21944Ad3 A01;
    public C9cU A02;
    public ThreadViewColorScheme A03;

    public static int A05(Integer num) {
        switch (num.intValue()) {
            case 1:
            case 2:
            case 8:
                return 2132029652;
            case 3:
            case 6:
                return 2132029655;
            case 4:
            case 5:
            default:
                return Integer.MIN_VALUE;
            case 7:
                return 2132029654;
            case 9:
                return 2132031040;
            case 10:
                return 2132029653;
            case 11:
                return 2132029656;
        }
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        C53C c53c;
        boolean z;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, new C22443Alj(this, 15));
        C2JG c2jgA002 = C2JB.A00(c479229a, new C22443Alj(c479229a, 13));
        C2JG c2jgA003 = C2JB.A00(c479229a, new C22443Alj(this, 14));
        C271918d c271918dA00 = C271918d.A00(67704);
        C9cU c9cU = this.A02;
        if (!C24750yX.areEqual(c9cU != null ? c9cU.A00.getIdentifier() : null, ((C9cU) c2jgA00.A00()) != null ? r6.A00.getIdentifier() : null)) {
            C187058r7 c187058r7 = new C187058r7();
            c187058r7.A00 = c2jgA00.A00();
            C187058r7 c187058r72 = new C187058r7();
            c187058r72.A00 = c2jgA003.A00();
            C9z2.A00(c187058r72, c187058r7, c9cU, (C199559bu) c2jgA002.A00());
            c2jgA003.A03(c187058r72.A00);
            c2jgA00.A03(c187058r7.A00);
        }
        C199559bu c199559bu = (C199559bu) c2jgA002.A00();
        C41681s6 c41681s6 = c479229a.A06;
        c199559bu.A00 = c41681s6;
        C9cU c9cU2 = (C9cU) c2jgA00.A00();
        C2H9 c2h9A2N = null;
        if (c9cU2 == null) {
            return null;
        }
        InterfaceC22234AiC interfaceC22234AiC = c9cU2.A00;
        boolean z2 = interfaceC22234AiC.AZs().A00;
        Integer numAdL = interfaceC22234AiC.AdL();
        boolean z3 = false;
        if (numAdL != null && !interfaceC22234AiC.AZs().A02 && A05(numAdL) != Integer.MIN_VALUE) {
            int iIntValue = numAdL.intValue();
            if (iIntValue != 7) {
                if (iIntValue == 6) {
                    z = interfaceC22234AiC.AZs().A04;
                }
                z3 = true;
            } else {
                z = interfaceC22234AiC.AZs().A03;
            }
            if (!z) {
                z3 = true;
            }
        }
        ThreadViewColorScheme threadViewColorSchemeA01 = this.A03;
        if (threadViewColorSchemeA01 == null) {
            threadViewColorSchemeA01 = ((C84443wC) C272118f.A01(68315)).A01();
        }
        int i = threadViewColorSchemeA01.A05;
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A01;
        C29X c29xA00 = C61672qw.A00(null, num, 1.0f, 1);
        C28u c28u = C28u.STRETCH;
        Integer num2 = C0RG.A00;
        C29X c29xA0Q = AbstractC165637oT.A0Q(C61692qy.A01(c29xA00, num2, c28u, 1), num2, i, 2);
        if (z3) {
            c29xA0Q = C61692qy.A01(c29xA0Q, C0RG.A1G, new C22667ApT(31, c479229a, this, c9cU2), 2);
        }
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        Uri uri = (Uri) c2jgA003.A00();
        if (z2 || uri == null) {
            c53c = null;
        } else {
            TypedValue typedValue = new TypedValue();
            C41681s6 c41681s62 = c2h4A0V.A00;
            Context context = c41681s62.A0C;
            context.getResources().getValue(C01882._name_removed__res_0x7f1900de, typedValue, true);
            Matrix matrix = C111655Li.A03;
            HVG hvg = new HVG(new ColorDrawable(0));
            hvg.A00 = i;
            hvg.invalidateSelf();
            hvg.CxJ(true);
            hvg.Cwh(AbstractC480329m.A00(c2h4A0V).getColor(C01872._name_removed__res_0x7f180036), typedValue.getFloat());
            C53E c53eA06 = C53C.A06(c41681s62);
            c53eA06.A2T(A04);
            c53eA06.A2P(uri);
            C53G c53gA0P = AbstractC165627oS.A0P();
            c53gA0P.A04(C01872._name_removed__res_0x7f1800de);
            c53gA0P.A06(hvg);
            AbstractC165617oR.A18(c53eA06, c53gA0P);
            c53eA06.A1J((int) TypedValue.applyDimension(2, 36.0f, C18O.A08(context)));
            c53eA06.A19((int) TypedValue.applyDimension(2, 34.0f, C18O.A08(context)));
            c53eA06.A21(AnonymousClass277.LEFT, C01882._name_removed__res_0x7f190047);
            c53eA06.A1t(AnonymousClass277.RIGHT, 7.0f);
            c53eA06.A0y(8.5f);
            c53eA06.A0x(9.5f);
            c53eA06.A0D();
            c53c = c53eA06.A00;
        }
        c2h4A0V.A00(c53c);
        C29X c29xA002 = C61672qw.A00(null, num, 1.0f, 1);
        C41681s6 c41681s63 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s63);
        C41681s6 c41681s64 = c2h4A0V2.A00;
        C2HE c2heA05 = C2H9.A05(c41681s64, 0);
        MigColorScheme migColorScheme = threadViewColorSchemeA01.A0E;
        c2heA05.A2p(migColorScheme);
        c2heA05.A2t(false);
        c2heA05.A2q(interfaceC22234AiC.getName());
        c2heA05.A19((int) TypedValue.applyDimension(2, 34.0f, C18O.A08(c41681s64.A0C)));
        c2heA05.A0x(1.0f);
        c2heA05.A21(AnonymousClass277.RIGHT, C01882._name_removed__res_0x7f190047);
        c2heA05.A21(AnonymousClass277.LEFT, z2 ? C01882._name_removed__res_0x7f190047 : 0);
        c2heA05.A2V();
        c2heA05.A2W();
        c2heA05.A2g(1);
        c2heA05.A2R();
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A03;
        c2heA05.A2m(enumC49722Gy);
        AbstractC93744aC.A1H(c2h4A0V2, c2heA05);
        c2h4A0V.A00(C2H5.A0d(c41681s63, c2h4A0V2, c29xA002));
        C5EU c5eu = (C5EU) c271918dA00.get();
        if (z3 && numAdL != null) {
            CharSequence transformation = c5eu.getTransformation(AbstractC480029j.A08(c2h4A0V, A05(numAdL)), null);
            RippleDrawable rippleDrawableA03 = AbstractC50172Iv.A03(0.0f, threadViewColorSchemeA01.A02, threadViewColorSchemeA01.A03);
            C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s63, migColorScheme, 0);
            c2heA0n.A2t(false);
            AbstractC165607oQ.A1M(c2heA0n);
            AbstractC165617oR.A1S(c2heA0n, new C22667ApT(30, c2h4A0V, this, c9cU2));
            c2heA0n.A2q(transformation);
            c2heA0n.A2m(enumC49722Gy);
            c2heA0n.A2U();
            c2heA0n.A0x(1.0f);
            c2heA0n.A21(AnonymousClass277.HORIZONTAL, C01882._name_removed__res_0x7f190047);
            c2heA0n.A2o(C29T.A05);
            c2heA0n.A0N();
            c2heA0n.A2g(1);
            c2heA0n.A0Z(0.0f);
            c2heA0n.A1Q(rippleDrawableA03);
            c2h9A2N = c2heA0n.A2N();
        }
        return AbstractC165607oQ.A0c(c2h9A2N, c41681s6, c2h4A0V, c29xA0Q);
    }
}
