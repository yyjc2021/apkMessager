package p000X;

import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.text.Layout;
import android.text.TextWatcher;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.stringformat.StringFormatUtil;
import java.util.Arrays;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IRD extends C1H4 {
    public static final long A05;
    public static final long A06;
    public static final Rect A07;
    public static final RectF A08;
    public static final long A09;
    public static final long A0A;
    public static final long A0E;
    public static final long A0F;
    public FbUserSession A00;
    public JKJ A01;
    public String A02;
    public String A03;
    public Function2 A04;
    public static final long A0D = AbstractC165637oT.A0A(16.0f);
    public static final long A0B = AbstractC165617oR.A06();
    public static final long A0C = AbstractC165617oR.A05();

    static {
        long jA0G = AbstractC165627oS.A0G();
        A0A = jA0G;
        long jA0F = AbstractC165627oS.A0F();
        A09 = jA0F;
        long jA0B = AbstractC165627oS.A0B();
        A05 = jA0B;
        A08 = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        A07 = new Rect(0, 0, 0, 0);
        A0E = jA0G;
        A0F = jA0B;
        A06 = jA0F;
    }

    private final AnonymousClass271 A05(TextWatcher textWatcher, InterfaceC881248q interfaceC881248q, String str, int i) {
        C29Y c29y = C29X.A02;
        float[] fArr = new float[8];
        Arrays.fill(fArr, 0, 8, AbstractC22356AkH.A02(interfaceC881248q, A05));
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(fArr, A08, null));
        shapeDrawable.setPadding(A07);
        shapeDrawable.mutate();
        shapeDrawable.getPaint().setColor(new C41601rw(AbstractC480329m.A00(interfaceC881248q), null).A00(EnumC41571rt.A2M));
        C29X c29xA0Y = AbstractC22362AkN.A0Y(AbstractC165637oT.A0L(AbstractC165637oT.A0T(null, C0RG.A00, shapeDrawable), AbstractC165607oQ.A0r(0, A0B), 0, A0C), AbstractC22353AkE.A0n(0, A0A), 0, A09);
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        String strA08 = AbstractC480029j.A08(c2h4A0V, i);
        long j = A0D;
        int iA00 = new C41601rw(AbstractC480329m.A00(c2h4A0V), null).A00(EnumC41571rt.A1X);
        int iA002 = new C41601rw(AbstractC480329m.A00(c2h4A0V), null).A00(EnumC41571rt.A1D);
        C29X c29xA0I = AbstractC22361AkM.A0I(null);
        Typeface typeface = Typeface.DEFAULT;
        C24750yX.A0D(typeface);
        C169057vI c169057vIA05 = C169037vG.A05(c2h4A0V.A00, 0);
        c169057vIA05.A2Y(str);
        c169057vIA05.A2X(strA08);
        c169057vIA05.A2T(ColorStateList.valueOf(iA00));
        c169057vIA05.A2S(ColorStateList.valueOf(iA002));
        int iA02 = AbstractC165617oR.A02(c2h4A0V, j);
        C169037vG c169037vG = c169057vIA05.A01;
        c169037vG.A09 = iA02;
        c169037vG.A0C = typeface;
        c169037vG.A08 = 1;
        c169037vG.A01 = 8388611;
        c169037vG.A0h = true;
        c169037vG.A0i = true;
        c169037vG.A06 = 3;
        c169057vIA05.A2R(Integer.MAX_VALUE);
        c169037vG.A04 = Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET;
        c169037vG.A07 = 0;
        c169037vG.A02 = 0;
        c169037vG.A0D = null;
        c169057vIA05.A2V(textWatcher);
        c169057vIA05.A1m(null);
        AbstractC49322Fi.A00(c169057vIA05, c29xA0I);
        c169057vIA05.A01.A0j = false;
        C169037vG c169037vGA2O = c169057vIA05.A2O();
        C24750yX.A0C(c169037vGA2O);
        return AbstractC165617oR.A0J(c169037vGA2O, c41681s6AgU, c2h4A0V, c29xA0Y);
    }

    private final C2IK A06(InterfaceC881248q interfaceC881248q, int i) {
        int iA00 = new C41601rw(AbstractC480329m.A00(interfaceC881248q), null).A00(EnumC41571rt.A1X);
        long jA0A = AbstractC165637oT.A0A(16.0f);
        long j = A0E;
        long j2 = A0F;
        Integer num = C0RG.A0C;
        String strA08 = AbstractC480029j.A08(interfaceC881248q, i);
        Typeface typefaceA01 = C43911wQ.A01(AbstractC480329m.A00(interfaceC881248q), num);
        C29Y c29y = C29X.A02;
        C29X c29xA0Y = AbstractC22362AkN.A0Y(C61682qx.A00(null, C0RG.A09, 0, j), AbstractC22353AkE.A0m(0, j2), 0, A06);
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0Y = AbstractC165637oT.A0Y(interfaceC881248q.AgU(), strA08, 0, iA00);
        AbstractC165627oS.A1M(c2imA0Y, interfaceC881248q.BAl(), 0, jA0A);
        AbstractC165647oU.A0s(typefaceA01, c2imA0Y, interfaceC881248q, jA04);
        c2imA0Y.A30(null);
        AbstractC165647oU.A18(c2imA0Y, false);
        AbstractC165637oT.A1H(c2imA0Y, interfaceC881248q, jA04);
        c2imA0Y.A2S();
        AbstractC165637oT.A1I(c2imA0Y, false);
        c2imA0Y.A2y(null);
        AbstractC49322Fi.A00(c2imA0Y, c29xA0Y);
        return c2imA0Y.A2N();
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, new C55321RfK(this, 13));
        int iA08 = C18N.A08(C1CO.A08(), 36601028396979874L);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        boolean zA1X = C18N.A1X(C1CO.A08(), 36319553420410250L);
        c2h4A0V.A00(A06(c2h4A0V, 2132026120));
        if (zA1X) {
            new C2H4(c2h4A0V.A00, AnonymousClass001.A0t());
            FbUserSession fbUserSession = this.A00;
            Function2 function2 = this.A04;
            C18P.A1I(fbUserSession, function2);
            IKU iku = new IKU();
            iku.A00 = fbUserSession;
            iku.A01 = function2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V.A00(iku);
        }
        c2h4A0V.A00(A05(new C48776Nao(this, c2jgA00, 0), c2h4A0V, this.A03, 2132026117));
        boolean zA1X2 = C18N.A1X(C1CO.A08(), 36319553420148104L);
        C29Y c29y = C29X.A02;
        C29X c29xA01 = C61692qy.A01(C61672qw.A00(null, C0RG.A01, 1.0f, 1), C0RG.A00, C28u.FLEX_END, 1);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        if (zA1X2) {
            EnumC39792Iuz enumC39792Iuz = EnumC39792Iuz.A05;
            String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%d/%d", c2jgA00.A00(), Integer.valueOf(iA08));
            C24750yX.A0C(strLocaleSafe);
            JW1 jw1 = new JW1(strLocaleSafe, null);
            EnumC41571rt enumC41571rt = EnumC41571rt.A20;
            HTO htoA03 = HTO.A03((HTO) I1I.A0C(HTO.A00.A0P(C28u.FLEX_START), AbstractC22352AkD.A0f(AbstractC165627oS.A0E()), AbstractC22352AkD.A0f(AbstractC165627oS.A0F())), null, AbstractC22355AkG.A0o());
            c2h4A0V2.A00(new C38564IQf(Layout.Alignment.ALIGN_NORMAL, EnumC41571rt.A1X, enumC41571rt, enumC41571rt, htoA03, jw1, null, enumC39792Iuz, EnumC39824IvV.A07, null, null, null, null, false));
        }
        AbstractC22353AkE.A1J(c41681s62, c2h4A0V2, c2h4A0V, c29xA01);
        c2h4A0V.A00(A06(c2h4A0V, 2132026118));
        return AbstractC165617oR.A0H(A05(new C42131JyC(this, 1), c2h4A0V, this.A02, 2132026119), c41681s6, c2h4A0V);
    }
}
