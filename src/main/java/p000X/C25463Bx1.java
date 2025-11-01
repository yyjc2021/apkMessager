package p000X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bx1 */
/* loaded from: classes6.dex */
public final class C25463Bx1 extends AbstractC63432tz {
    public static final CallerContext A07 = CallerContext.A0B("EventsStickerOverlayStickerComponentSpec");

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public float A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.COLOR)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A06;

    public C25463Bx1() {
        super("EventsStickerOverlayStickerComponent");
        this.A00 = 1.0f;
    }

    public static final C2H9 A05(C41681s6 c41681s6, U9Q u9q, C29T c29t, MigColorScheme migColorScheme, String str, int i, boolean z) {
        if (str == null || str.length() == 0) {
            return null;
        }
        C2HE c2heA0f = AbstractC22353AkE.A0f(c41681s6, str, 0);
        c2heA0f.A2p(migColorScheme);
        c2heA0f.A2o(c29t);
        c2heA0f.A2g(i);
        c2heA0f.A01.A0X = false;
        c2heA0f.A2n(u9q);
        c2heA0f.A0r(z ? 0.0f : 4.0f);
        return c2heA0f.A2N();
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0M(C41681s6 c41681s6, int i, int i2) {
        AbstractC88894Cm abstractC88894CmA00;
        float f;
        Uri uriA04;
        FbUserSession fbUserSession = this.A02;
        int i3 = this.A01;
        String str = this.A03;
        String str2 = this.A06;
        String str3 = this.A05;
        String str4 = this.A04;
        float f2 = this.A00;
        int iA0A = AbstractC165627oS.A0A(c41681s6, fbUserSession, 0);
        Context context = c41681s6.A0C;
        MigColorScheme migColorSchemeA0Z = AbstractC93754aD.A0Z(context, 66205);
        MigColorScheme migColorSchemeA0Z2 = AbstractC93754aD.A0Z(context, 66204);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int iRound = Math.round(AbstractC81593qX.A02(12.0f) * f2);
        int iRound2 = Math.round(AbstractC81593qX.A02(5.0f) * f2);
        int i4 = iRound - iRound2;
        int iRound3 = Math.round(AbstractC81593qX.A01() * f2);
        int i5 = iRound * 2;
        int i6 = size - i5;
        int i7 = size2 - i5;
        int mode = View.MeasureSpec.getMode(i2);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A1J(size);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.ALL;
        c26uA01.A20(anonymousClass277, iRound);
        boolean zA1S = AbstractC93754aD.A1S((AbstractC43351vP.A00(i3) > AbstractC43351vP.A00(-6447715) ? 1 : (AbstractC43351vP.A00(i3) == AbstractC43351vP.A00(-6447715) ? 0 : -1)));
        if (mode == Integer.MIN_VALUE) {
            c26uA01.A1C(size2);
        } else if (mode == 1073741824) {
            c26uA01.A19(size2);
        } else if (mode == 0) {
            throw AnonymousClass001.A0P("Not sure how to handle this");
        }
        if (i6 <= 0 || i7 <= 0) {
            return null;
        }
        if (str == null || str.length() == 0) {
            abstractC88894CmA00 = AbstractC26455Cdm.A00(c41681s6, migColorSchemeA0Z, migColorSchemeA0Z2, str2, str3, str4, i6, zA1S);
            f = iRound3;
            abstractC88894CmA00.A1Q(new C64X(f, i3));
            abstractC88894CmA00.A0K();
        } else {
            int iA03 = C0CS.A03(C18N.A0F(context), 96.0f);
            int i8 = i7 - iA03;
            if (mode != 1073741824) {
                throw AnonymousClass001.A0P("Invalid cover photo size.");
            }
            int i9 = i8 + iA03;
            C53G c53gA0E = AbstractC165607oQ.A0E();
            f = iRound3;
            ((HTF) c53gA0E).A05 = C53U.A01(f, f, 0.0f, 0.0f);
            AbstractC22352AkD.A1F(c53gA0E);
            C53E c53eA06 = C53C.A06(c41681s6);
            try {
                uriA04 = C0C4.A04(str);
            } catch (SecurityException | UnsupportedOperationException unused) {
                uriA04 = null;
            }
            c53eA06.A2P(uriA04);
            AbstractC165617oR.A18(c53eA06, c53gA0E);
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{i3, AbstractC43351vP.A06(i3, (int) (255.0f * 0.0f)), 0, 0, 855638016, 1711276032});
            float[] fArr = new float[8];
            AbstractC22353AkE.A1W(fArr, f, 0, 1, 2);
            fArr[iA0A] = f;
            AbstractC22353AkE.A1W(fArr, 0.0f, 4, 5, 6);
            fArr[7] = 0.0f;
            HVG hvg = new HVG(gradientDrawable);
            hvg.D3o(fArr);
            hvg.A04(C0RG.A01);
            c53eA06.A1R(hvg);
            c53eA06.A2T(A07);
            c53eA06.A1J(i6);
            c53eA06.A19(i8);
            c26uA01.A2O(c53eA06);
            AbstractC88894Cm abstractC88894CmA01 = AbstractC474926y.A01(c41681s6, null);
            abstractC88894CmA01.A1J(i6);
            abstractC88894CmA01.A19(iA03);
            float[] fArr2 = new float[8];
            AbstractC22353AkE.A1W(fArr2, 0.0f, 0, 1, 2);
            fArr2[iA0A] = 0.0f;
            AbstractC22353AkE.A1W(fArr2, f, 4, 5, 6);
            fArr2[7] = f;
            abstractC88894CmA01.A1Q(new C64X(fArr2, i3));
            c26uA01.A2O(abstractC88894CmA01);
            abstractC88894CmA00 = AbstractC26455Cdm.A00(c41681s6, migColorSchemeA0Z, migColorSchemeA0Z2, str2, str3, str4, i6, zA1S);
            abstractC88894CmA00.A19(i9);
            abstractC88894CmA00.A0R();
            abstractC88894CmA00.A22(anonymousClass277, iRound);
        }
        c26uA01.A2O(abstractC88894CmA00);
        BWX bwxA05 = C25396Bvw.A05(c41681s6);
        C25396Bvw c25396Bvw = bwxA05.A01;
        c25396Bvw.A00 = f;
        c25396Bvw.A06 = 1275068416;
        c25396Bvw.A05 = iRound2;
        bwxA05.A0R();
        bwxA05.A22(AnonymousClass277.HORIZONTAL, i4 + 1);
        int i10 = iRound2 / 2;
        bwxA05.A22(AnonymousClass277.TOP, i4 + i10 + 1);
        bwxA05.A22(AnonymousClass277.BOTTOM, (i4 - i10) + 1);
        c26uA01.A2O(bwxA05);
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{0, this.A03, 0, false, this.A04, this.A05, this.A06, this.A02, Integer.valueOf(this.A01), Float.valueOf(this.A00)};
    }
}
