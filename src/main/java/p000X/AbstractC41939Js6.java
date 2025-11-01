package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import android.util.TypedValue;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.Js6 */
/* loaded from: classes8.dex */
public abstract class AbstractC41939Js6 {
    public static int A00(Resources resources, InterfaceC881248q interfaceC881248q, EnumC40030Iyu enumC40030Iyu, int i) {
        return C09670Ly.A01(TypedValue.applyDimension(i, AbstractC42038JuL.A02(interfaceC881248q, enumC40030Iyu), resources.getDisplayMetrics()));
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00df A[PHI: r9
      0x00df: PHI (r9v2 X.JZS) = (r9v0 X.JZS), (r9v3 X.JZS) binds: [B:85:0x00dc, B:95:0x0137] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final SpannableStringBuilder A01(InterfaceC881248q interfaceC881248q, EnumC40028Iys enumC40028Iys, CharSequence charSequence, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11) {
        float f;
        JZS jzs;
        C40350JAt c40350JAt;
        EnumC40030Iyu enumC40030Iyu;
        J9M j9m;
        Map mapA0E;
        boolean zA0Q = C24750yX.A0Q(0, interfaceC881248q, charSequence);
        C24750yX.A0G(enumC40028Iys, 2);
        float f2 = AbstractC41986JtH.A01(interfaceC881248q, enumC40028Iys).A00;
        Resources resourcesA09 = AbstractC165607oQ.A09(interfaceC881248q.AgU());
        float f3 = f2 * resourcesA09.getDisplayMetrics().scaledDensity;
        C4J2 c4j2 = AbstractC41986JtH.A01(interfaceC881248q, enumC40028Iys).A02;
        if (c4j2 instanceof C49932Hw) {
            f = ((C49932Hw) c4j2).A00 * resourcesA09.getDisplayMetrics().scaledDensity;
        } else {
            if (!(c4j2 instanceof C36996Hgl)) {
                throw C18N.A16();
            }
            f = ((C36996Hgl) c4j2).A00 * f3;
        }
        int i2 = (int) f;
        Integer numValueOf = Integer.valueOf(i2);
        Context contextA08 = AbstractC22356AkH.A08(interfaceC881248q);
        int iA03 = AbstractC42038JuL.A03(interfaceC881248q, EnumC40033Iyx.A2Q, null);
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A2w;
        int iA032 = AbstractC42038JuL.A03(interfaceC881248q, enumC40033Iyx, null);
        int iA033 = AbstractC42038JuL.A03(interfaceC881248q, enumC40033Iyx, null);
        if (numValueOf == null || !z) {
            jzs = null;
            if (numValueOf == null) {
                c40350JAt = null;
            }
            enumC40030Iyu = EnumC40030Iyu.A0o;
            if (AbstractC42038JuL.A02(interfaceC881248q, enumC40030Iyu) == 0.0f || AbstractC42038JuL.A02(interfaceC881248q, EnumC40030Iyu.A0l) != 0.0f) {
                float fA02 = AbstractC42038JuL.A02(interfaceC881248q, enumC40030Iyu);
                Resources resources = contextA08.getResources();
                int iA01 = C09670Ly.A01(TypedValue.applyDimension(zA0Q ? 1 : 0, fA02, resources.getDisplayMetrics()));
                int iA00 = A00(resources, interfaceC881248q, EnumC40030Iyu.A0l, zA0Q ? 1 : 0);
                j9m = new J9M();
                j9m.A01 = iA01;
                j9m.A00 = iA00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            } else {
                j9m = null;
            }
            C41957JsS c41957JsS = new C41957JsS(contextA08, c40350JAt, jzs, j9m, iA03, iA032, iA033, z2, z3, z4, false, z5, false, z10);
            SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A(charSequence);
            C41957JsS.A01(spannableStringBuilderA0A, c41957JsS);
            return spannableStringBuilderA0A;
        }
        int i3 = z11 ? i2 / 2 : 0;
        if (z9) {
            EnumC39889IwY enumC39889IwY = EnumC39889IwY.A02;
            float fA022 = AbstractC42038JuL.A02(interfaceC881248q, EnumC40030Iyu.A0d);
            Resources resources2 = contextA08.getResources();
            C03R c03rA03 = A03(enumC39889IwY, C09670Ly.A01(TypedValue.applyDimension(zA0Q ? 1 : 0, fA022, resources2.getDisplayMetrics())), A00(resources2, interfaceC881248q, EnumC40030Iyu.A0c, zA0Q ? 1 : 0));
            C03R c03rA032 = A03(EnumC39889IwY.A03, A00(resources2, interfaceC881248q, EnumC40030Iyu.A0f, zA0Q ? 1 : 0), A00(resources2, interfaceC881248q, EnumC40030Iyu.A0e, zA0Q ? 1 : 0));
            EnumC39889IwY enumC39889IwY2 = EnumC39889IwY.A04;
            EnumC40030Iyu enumC40030Iyu2 = EnumC40030Iyu.A0h;
            int iA002 = A00(resources2, interfaceC881248q, enumC40030Iyu2, zA0Q ? 1 : 0);
            EnumC40030Iyu enumC40030Iyu3 = EnumC40030Iyu.A0g;
            C03R[] c03rArr = {c03rA03, c03rA032, A03(enumC39889IwY2, iA002, A00(resources2, interfaceC881248q, enumC40030Iyu3, zA0Q ? 1 : 0)), A03(EnumC39889IwY.A05, A00(resources2, interfaceC881248q, enumC40030Iyu2, zA0Q ? 1 : 0), A00(resources2, interfaceC881248q, enumC40030Iyu3, zA0Q ? 1 : 0))};
            mapA0E = new C06A(4);
            int i4 = 0;
            do {
                C03R c03r = c03rArr[i4];
                mapA0E.put(c03r.first, c03r.second);
                i4++;
            } while (i4 < 4);
        } else {
            mapA0E = C05A.A0E();
        }
        Map mapA10 = AbstractC42038JuL.A0E(interfaceC881248q, EnumC40025Iyp.A0L) ? AbstractC165637oT.A10(EnumC39889IwY.A05, A02(interfaceC881248q, EnumC40028Iys.A0W), C18N.A17(EnumC39889IwY.A02, A02(interfaceC881248q, EnumC40028Iys.A0Q)), C18N.A17(EnumC39889IwY.A03, A02(interfaceC881248q, EnumC40028Iys.A0S)), C18N.A17(EnumC39889IwY.A04, A02(interfaceC881248q, EnumC40028Iys.A0U))) : JZS.A05;
        jzs = new JZS();
        jzs.A02 = i3;
        jzs.A01 = i3;
        jzs.A00 = i;
        jzs.A03 = mapA0E;
        jzs.A04 = mapA10;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (z6 || z7) {
            boolean zA0E = AbstractC42038JuL.A0E(interfaceC881248q, EnumC40025Iyp.A0M);
            int i5 = AbstractC42038JuL.A0E(interfaceC881248q, EnumC40025Iyp.A0K) ? i2 : -1;
            float f4 = AbstractC41986JtH.A01(interfaceC881248q, enumC40028Iys).A00;
            Resources resources3 = contextA08.getResources();
            float fApplyDimension = TypedValue.applyDimension(2, f4, resources3.getDisplayMetrics());
            EnumC40025Iyp enumC40025Iyp = EnumC40025Iyp.A0J;
            int iA003 = AbstractC42038JuL.A0E(interfaceC881248q, enumC40025Iyp) ? A00(resources3, interfaceC881248q, EnumC40030Iyu.A0n, zA0Q ? 1 : 0) : 0;
            int iA004 = AbstractC42038JuL.A0E(interfaceC881248q, enumC40025Iyp) ? A00(resources3, interfaceC881248q, EnumC40030Iyu.A0k, zA0Q ? 1 : 0) : 0;
            EnumC40025Iyp enumC40025Iyp2 = EnumC40025Iyp.A0N;
            Float fValueOf = AbstractC42038JuL.A0E(interfaceC881248q, enumC40025Iyp2) ? Float.valueOf(AbstractC42038JuL.A01(interfaceC881248q, EnumC40029Iyt.A0X)) : null;
            Float fValueOf2 = AbstractC42038JuL.A0E(interfaceC881248q, enumC40025Iyp2) ? Float.valueOf(AbstractC42038JuL.A02(interfaceC881248q, EnumC40030Iyu.A0m)) : null;
            c40350JAt = new C40350JAt();
            c40350JAt.A09 = z6;
            c40350JAt.A07 = z7;
            c40350JAt.A06 = zA0E;
            c40350JAt.A02 = i5;
            c40350JAt.A00 = fApplyDimension;
            c40350JAt.A08 = z8;
            c40350JAt.A03 = iA003;
            c40350JAt.A01 = iA004;
            c40350JAt.A04 = fValueOf;
            c40350JAt.A05 = fValueOf2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        enumC40030Iyu = EnumC40030Iyu.A0o;
        if (AbstractC42038JuL.A02(interfaceC881248q, enumC40030Iyu) == 0.0f) {
            float fA023 = AbstractC42038JuL.A02(interfaceC881248q, enumC40030Iyu);
            Resources resources4 = contextA08.getResources();
            int iA012 = C09670Ly.A01(TypedValue.applyDimension(zA0Q ? 1 : 0, fA023, resources4.getDisplayMetrics()));
            int iA005 = A00(resources4, interfaceC881248q, EnumC40030Iyu.A0l, zA0Q ? 1 : 0);
            j9m = new J9M();
            j9m.A01 = iA012;
            j9m.A00 = iA005;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        C41957JsS c41957JsS2 = new C41957JsS(contextA08, c40350JAt, jzs, j9m, iA03, iA032, iA033, z2, z3, z4, false, z5, false, z10);
        SpannableStringBuilder spannableStringBuilderA0A2 = AbstractC165607oQ.A0A(charSequence);
        C41957JsS.A01(spannableStringBuilderA0A2, c41957JsS2);
        return spannableStringBuilderA0A2;
    }

    public static final JZ1 A02(InterfaceC881248q interfaceC881248q, EnumC40028Iys enumC40028Iys) {
        float fApplyDimension;
        C24750yX.A0I(interfaceC881248q, enumC40028Iys);
        C2I2 c2i2A01 = AbstractC41986JtH.A01(interfaceC881248q, enumC40028Iys);
        C4J2 c4j2 = c2i2A01.A02;
        if (c4j2 instanceof C49932Hw) {
            fApplyDimension = TypedValue.applyDimension(2, ((C49932Hw) c4j2).A00, AbstractC22358AkJ.A0J(interfaceC881248q.AgU()));
        } else {
            if (!(c4j2 instanceof C36996Hgl)) {
                throw C18N.A16();
            }
            fApplyDimension = ((C36996Hgl) c4j2).A00 * c2i2A01.A00;
        }
        int iA01 = C09670Ly.A01(fApplyDimension);
        int iA00 = JC1.A00(c2i2A01.A03);
        return new JZ1(Integer.valueOf(iA01), c2i2A01.A00, iA00);
    }

    public static C03R A03(Object obj, int i, int i2) {
        J9L j9l = new J9L();
        j9l.A01 = i;
        j9l.A00 = i2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C03R(obj, j9l);
    }
}
