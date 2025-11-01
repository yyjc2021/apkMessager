package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Ne */
/* loaded from: classes5.dex */
public final class C196359Ne extends C1H4 {
    public final boolean A00;
    public final boolean A01;
    public final boolean A02;
    public final FbUserSession A03;
    public final MigColorScheme A04;
    public final Function1 A05;
    public final Function2 A06;
    public final boolean A07;
    public final boolean A08;

    public C196359Ne(FbUserSession fbUserSession, MigColorScheme migColorScheme, Function1 function1, Function2 function2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        C24750yX.A0G(fbUserSession, 1);
        this.A03 = fbUserSession;
        this.A04 = migColorScheme;
        this.A00 = z;
        this.A08 = z2;
        this.A02 = z3;
        this.A01 = z4;
        this.A07 = z5;
        this.A06 = function2;
        this.A05 = function1;
    }

    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v2 */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        Object objA05;
        ?? r6;
        Object[] objArr;
        int i;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, new C22782ArZ(this, 15));
        C2JG c2jgA002 = C2JB.A00(c479229a, new C22782ArZ(this, 14));
        if (this.A07) {
            objA05 = AbstractC272018e.A05(82911);
            r6 = 1;
            objArr = new Object[]{objA05};
            i = 23;
        } else {
            objA05 = AbstractC272018e.A05(83012);
            r6 = 1;
            objArr = new Object[]{objA05};
            i = 25;
        }
        C2JI.A00(c479229a, new C29676DwV(i, c2jgA00, objA05), objArr);
        if (AbstractC165627oS.A1Y(c2jgA00) && AbstractC165627oS.A1Y(c2jgA002)) {
            C41681s6 c41681s6 = c479229a.A06;
            C178898b0 c178898b0A05 = C178888az.A05(c41681s6);
            c178898b0A05.A01.A00 = AbstractC165607oQ.A09(c41681s6).getDimensionPixelSize(C01882._name_removed__res_0x7f19004c);
            c178898b0A05.A0L();
            c178898b0A05.A0D();
            C178888az c178888az = c178898b0A05.A01;
            C24750yX.A0C(c178888az);
            return c178888az;
        }
        C29Y c29y = C29X.A02;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A01, "android.widget.Button", 0));
        long jA0F = AbstractC165627oS.A0F();
        Integer num = C0RG.A0B;
        C29X c29xA00 = C61682qx.A00(c29xA0d, num, 0, jA0F);
        C41681s6 c41681s62 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
        if (!AbstractC165627oS.A1Y(c2jgA00)) {
            MigColorScheme migColorScheme = this.A04;
            AbstractC165607oQ.A1O(c2h4A0V.A00);
            EnumC78663l7 enumC78663l7 = EnumC78663l7.A13;
            Integer num2 = C0RG.A00;
            Drawable drawableA00 = C86N.A00(enumC78663l7, num2, num2);
            boolean z = this.A08;
            if (z) {
                jA0F = AbstractC165627oS.A0C();
            }
            C29X c29xA002 = C61682qx.A00(null, num, 0, jA0F);
            Function2 function2 = this.A06;
            C24750yX.A0G(migColorScheme, r6);
            C24750yX.A0G(function2, 5);
            C9LD c9ld = new C9LD();
            c9ld.A02 = migColorScheme;
            c9ld.A04 = r6;
            c9ld.A00 = drawableA00;
            c9ld.A01 = c29xA002;
            c9ld.A03 = function2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V.A00(c9ld);
            Drawable drawableA002 = C86N.A00(EnumC78663l7.A0s, num2, num2);
            C29X c29xA0O = AbstractC165637oT.A0O(null, num, z ? 14 : 4, 0);
            C9LD c9ld2 = new C9LD();
            c9ld2.A02 = migColorScheme;
            c9ld2.A04 = false;
            c9ld2.A00 = drawableA002;
            c9ld2.A01 = c29xA0O;
            c9ld2.A03 = function2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V.A00(c9ld2);
        }
        if (!AbstractC165627oS.A1Y(c2jgA002)) {
            MigColorScheme migColorScheme2 = this.A04;
            Function1 function1 = this.A05;
            C18O.A1L(migColorScheme2, r6, function1);
            C195419Jo c195419Jo = new C195419Jo();
            c195419Jo.A00 = migColorScheme2;
            c195419Jo.A01 = function1;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V.A00(c195419Jo);
        }
        return C2H5.A0W(c41681s62, c2h4A0V, c29xA00);
    }
}
