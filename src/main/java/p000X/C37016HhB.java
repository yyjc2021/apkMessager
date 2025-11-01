package p000X;

import android.animation.ValueAnimator;
import android.util.TypedValue;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.HhB, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37016HhB extends ValueAnimator {
    public Aw1 A00;
    public Aw1 A01;
    public C118825ig A02;
    public HTZ A03;
    public HTZ A04;
    public Integer A05;
    public Integer A06;

    /* JADX WARN: Removed duplicated region for block: B:14:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final HTZ A00(C37016HhB c37016HhB, HTZ htz, float f, float f2) throws C39712Ith, NumberFormatException {
        HTZ htz2;
        HTZ htz3;
        HTZ htzA07;
        int i;
        J7B j7b;
        int i2;
        HTZ htzB0l;
        Float fValueOf;
        C118825ig c118825ig = c37016HhB.A02;
        Object htz4 = null;
        if (c118825ig == null || (htz2 = c37016HhB.A04) == null || (htz3 = c37016HhB.A03) == null) {
            return null;
        }
        if (htz2.A05 == htz3.A05 && ((i = htz.A05) == 13320 || i == 13335)) {
            float animatedFraction = c37016HhB.getAnimatedFraction();
            if (i == 13320) {
                j7b = new J7B();
                j7b.A00 = htz;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                i2 = 38;
                if (htz == htz2) {
                    htz4 = new HTZ(13314);
                } else {
                    HTZ htzB0l2 = htz2.B0l(38);
                    if (htzB0l2 != null && (htzB0l = htz3.B0l(38)) != null) {
                        J7B j7b2 = new J7B();
                        j7b2.A00 = htzB0l;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        Iterator it = C42009Jti.A02.iterator();
                        while (it.hasNext()) {
                            int iA08 = C18P.A08(it);
                            j7b2.A00(iA08, C42009Jti.A02(htzB0l2, htzB0l, animatedFraction, iA08 != 57 ? iA08 != 58 ? Math.min(f, f2) : f : f2, iA08));
                        }
                        Iterator it2 = C42009Jti.A01.iterator();
                        while (it2.hasNext()) {
                            int iA082 = C18P.A08(it2);
                            j7b2.A00(iA082, C42009Jti.A00(C42009Jti.A00, c118825ig, htzB0l2, htzB0l, animatedFraction, f, f2, iA082));
                        }
                        Iterator it3 = C42009Jti.A04.iterator();
                        while (it3.hasNext()) {
                            int iA083 = C18P.A08(it3);
                            j7b2.A00(iA083, C42009Jti.A01(c118825ig, htzB0l2, htzB0l, animatedFraction, iA083));
                        }
                        Iterator it4 = C42009Jti.A03.iterator();
                        while (it4.hasNext()) {
                            int iA084 = C18P.A08(it4);
                            j7b2.A00(iA084, C42009Jti.A03(htzB0l2, htzB0l, animatedFraction, iA084));
                        }
                        htz4 = j7b2.A01;
                    }
                }
            } else {
                if (i != 13335) {
                    throw AbstractC22362AkN.A0v(i);
                }
                j7b = new J7B();
                j7b.A00 = htz;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                Float fA01 = A01(htz2);
                if (fA01 != null) {
                    float fFloatValue = fA01.floatValue();
                    Float fA012 = A01(htz3);
                    if (fA012 != null) {
                        float fFloatValue2 = fA012.floatValue();
                        if (fFloatValue != fFloatValue2 && (fValueOf = Float.valueOf((fFloatValue + (animatedFraction * (fFloatValue2 - fFloatValue))) / f2)) != null) {
                            j7b.A00(45, fValueOf.toString());
                            i2 = 53;
                            htz4 = "px";
                        }
                    }
                }
                htzA07 = j7b.A01;
                if (htzA07 != htz) {
                    throw AnonymousClass001.A0P("Mutating model isn't allowed, make a copy instead");
                }
                if (htzA07 == null) {
                }
            }
            j7b.A00(i2, htz4);
            htzA07 = j7b.A01;
            if (htzA07 != htz) {
            }
        } else {
            htzA07 = htz.A07();
        }
        Integer num = c37016HhB.A05;
        int iIntValue = num.intValue();
        float animatedFraction2 = 1.0f;
        if (iIntValue != 0) {
            if (iIntValue != 1) {
                throw C18N.A16();
            }
            animatedFraction2 = htz == htz2 ? 1.0f - c37016HhB.getAnimatedFraction() : c37016HhB.getAnimatedFraction();
        } else if (htz == htz2) {
            animatedFraction2 = 0.0f;
        }
        C41988JtJ c41988JtJ = C41988JtJ.A00;
        C24750yX.A0F(htzA07);
        boolean z = num == C0RG.A01;
        C24750yX.A0G(htzA07, 0);
        List<HTZ> listA0J = htzA07.A0J();
        if (listA0J.isEmpty() || !z) {
            C41988JtJ.A01(htzA07, animatedFraction2);
            return htzA07;
        }
        ArrayList arrayListA1R = AnonymousClass177.A1R(listA0J);
        for (HTZ htz5 : listA0J) {
            arrayListA1R.add(AbstractC36696Hbj.A00(htzA07.A01, new C36909HfJ(htzA07.A02, htz5), htz5));
        }
        Iterator it5 = arrayListA1R.iterator();
        while (it5.hasNext()) {
            C41988JtJ.A00(c41988JtJ, AbstractC22358AkJ.A0s(it5), C18N.A10(), animatedFraction2);
        }
        htzA07.A06.put(HY0.A00().A03.A1B(htzA07), arrayListA1R);
        return htzA07;
    }

    public static final Float A01(HTZ htz) throws C39712Ith, NumberFormatException {
        float fApplyDimension;
        String string = htz.getString(45);
        if (string == null) {
            return null;
        }
        String string2 = htz.getString(53);
        if (string2 != null) {
            float f = Float.parseFloat(AbstractC22352AkD.A0y("[^0-9.]").A01(string, ""));
            int iA07 = AbstractC22737Aql.A07(string2);
            if (iA07 == 0) {
                return Float.valueOf(f);
            }
            fApplyDimension = iA07 != 1 ? TypedValue.applyDimension(2, f, C18O.A08(HY0.A00().A00)) : AbstractC22737Aql.A00(f);
        } else {
            fApplyDimension = TypedValue.applyDimension(2, AbstractC22737Aql.A03(string), C18O.A08(HY0.A00().A00));
        }
        return Float.valueOf(fApplyDimension);
    }
}
