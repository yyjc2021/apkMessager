package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.TypedValue;
import com.facebook.common.callercontext.ContextChain;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hdi */
/* loaded from: classes8.dex */
public final class C36814Hdi {
    public static final C36814Hdi A00 = new C36814Hdi();

    /* JADX WARN: Removed duplicated region for block: B:19:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C36850HeL A00(C118825ig c118825ig, HTZ htz, HTZ htz2, HTZ htz3, int i, int i2, boolean z) {
        boolean z2;
        int i3 = htz3.A05;
        if (i3 == 16891 || i3 == 16917) {
            z2 = true;
        } else {
            z2 = false;
            if (i3 == 22918) {
            }
        }
        return new C36850HeL(new C36849HeK(c118825ig, htz2, htz, htz3, i3, i, i2, z, z2), i, i2, z2);
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C22841AsZ A01(C118825ig c118825ig, HTZ htz, List list) {
        Integer numValueOf;
        float fAp7;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        StringBuilder sb = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            HTZ htz2 = (HTZ) it.next();
            int length = spannableStringBuilder.length();
            boolean z = htz2.B0l(59) != null;
            HTZ htzB0l = htz2.B0l(41);
            String string = htz2.getString(38);
            if (string == null) {
                string = "";
            }
            if (z) {
                string = "\u00a0";
            } else if (htzB0l != null && (string = JGC.A00(htzB0l)) == null) {
                C24750yX.A0F(string);
            }
            spannableStringBuilder.append((CharSequence) string);
            int length2 = spannableStringBuilder.length();
            if (z) {
                Float fA01 = AbstractC36540HXt.A01(htz2, 62);
                Float fA012 = AbstractC36540HXt.A01(htz2, 61);
                HTZ htzB0l2 = htz2.B0l(59);
                String string2 = htz2.getString(68);
                HTZ htzB0l3 = htz2.B0l(69);
                if (htz2.getString(42) == null) {
                    boolean z2 = htz2.A0E() != null;
                    if (A07(spannableStringBuilder, c118825ig, htzB0l2, htzB0l3, fA01, fA012, string2, length, length2, z2)) {
                        A05(spannableStringBuilder, c118825ig, htz2.getString(42), length, length2);
                        String strA0E = htz2.A0E();
                        if (strA0E != null) {
                            C24750yX.A0C(c118825ig.A00);
                            HY0.A00();
                            spannableStringBuilder.setSpan(new S2H(AbstractC41133Jci.A00(strA0E, 0), strA0E), length, length2, 0);
                        }
                    }
                }
            } else {
                HTZ htzB0l4 = htz2.B0l(44);
                String string3 = htz2.getString(40);
                if (htzB0l4 != null) {
                    numValueOf = Integer.valueOf(AbstractC36660Hb9.A00(c118825ig, htzB0l4, 0));
                } else {
                    if (string3 != null) {
                        try {
                            numValueOf = Integer.valueOf(AbstractC22737Aql.A04(string3));
                        } catch (C39712Ith e) {
                            AbstractC36971HgL.A00(c118825ig, "TextNodeUtils:TextSpan:color-parsing", "Error parsing TextSpan color", e);
                        }
                    }
                    A05(spannableStringBuilder, c118825ig, htz2.getString(42), length, length2);
                    A06(spannableStringBuilder, c118825ig, htz2.getString(35), htz2.getString(43), length, length2);
                    if (htz2.getBoolean(45, false)) {
                        spannableStringBuilder.setSpan(new StrikethroughSpan(), length, length2, 0);
                    }
                    if (htz2.getBoolean(52, false)) {
                        spannableStringBuilder.setSpan(new UnderlineSpan(), length, length2, 0);
                    }
                    fAp7 = htz2.Ap7(56, 0.0f);
                    float fAp72 = htz2.Ap7(54, 0.0f);
                    float fAp73 = htz2.Ap7(55, 0.0f);
                    HTZ htzB0l5 = htz2.B0l(53);
                    if (fAp7 > 0.0f) {
                        spannableStringBuilder.setSpan(new C37167Hjl(fAp7, fAp72, fAp73, htzB0l5 != null ? AbstractC36660Hb9.A00(c118825ig, htzB0l5, 0) : 0), length, length2, 0);
                    }
                    A04(spannableStringBuilder, htz2.Ap7(49, Float.MIN_VALUE), length, length2);
                }
                if (numValueOf != null) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(numValueOf.intValue()), length, length2, 0);
                }
                A05(spannableStringBuilder, c118825ig, htz2.getString(42), length, length2);
                A06(spannableStringBuilder, c118825ig, htz2.getString(35), htz2.getString(43), length, length2);
                if (htz2.getBoolean(45, false)) {
                }
                if (htz2.getBoolean(52, false)) {
                }
                fAp7 = htz2.Ap7(56, 0.0f);
                float fAp722 = htz2.Ap7(54, 0.0f);
                float fAp732 = htz2.Ap7(55, 0.0f);
                HTZ htzB0l52 = htz2.B0l(53);
                if (fAp7 > 0.0f) {
                }
                A04(spannableStringBuilder, htz2.Ap7(49, Float.MIN_VALUE), length, length2);
            }
            String string4 = htz2.getString(66);
            String string5 = htz2.getString(67);
            InterfaceC44543KyP interfaceC44543KyPAnO = htz2.AnO(36);
            if (interfaceC44543KyPAnO != null) {
                spannableStringBuilder.setSpan(new C36949Hfz(c118825ig, htz, htz2, interfaceC44543KyPAnO, string4, string5, false), length, length2, 0);
            }
            InterfaceC44543KyP interfaceC44543KyPAnO2 = htz2.AnO(57);
            if (interfaceC44543KyPAnO2 != null) {
                spannableStringBuilder.setSpan(new C36949Hfz(c118825ig, htz, htz2, interfaceC44543KyPAnO2, string4, string5, true), length, length2, 0);
            }
            String string6 = htz2.getString(66);
            if (string6 == null || string6.length() == 0) {
                sb.append((CharSequence) string);
            } else {
                sb.append(string6);
            }
        }
        String string7 = sb.toString();
        C24750yX.A0C(string7);
        return new C22841AsZ(spannableStringBuilder, string7, C17700kr.A00);
    }

    public static final C22841AsZ A02(C118825ig c118825ig, HTZ htz, List list, boolean z) {
        C24750yX.A0G(list, 0);
        C24750yX.A0G(c118825ig, 1);
        C36814Hdi c36814Hdi = A00;
        if (!z) {
            return A01(c118825ig, htz, list);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        StringBuilder sb = new StringBuilder();
        ArrayList arrayListA03 = c36814Hdi.A03(spannableStringBuilder, c118825ig, htz, sb, list);
        ArrayList arrayList = new ArrayList();
        Iterator it = arrayListA03.iterator();
        while (it.hasNext()) {
            C36850HeL c36850HeL = (C36850HeL) it.next();
            if (c36850HeL.A03) {
                arrayList.add(c36850HeL);
            } else {
                c36850HeL.A02.A02(null, spannableStringBuilder, c36850HeL, -1, -1);
            }
        }
        String string = sb.toString();
        C24750yX.A0C(string);
        return new C22841AsZ(spannableStringBuilder, string, arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.String] */
    private final ArrayList A03(SpannableStringBuilder spannableStringBuilder, C118825ig c118825ig, HTZ htz, StringBuilder sb, List list) {
        boolean z;
        HTZ htzB0l;
        String string;
        ArrayList arrayList;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            HTZ htz2 = (HTZ) it.next();
            int i = htz2.A05;
            if (i == 16887) {
                arrayList = new ArrayList();
                StringBuilder sb2 = new StringBuilder();
                ?? string2 = htz2.getString(35);
                List listAwH = htz2.AwH(36);
                C24750yX.A0C(listAwH);
                int length = spannableStringBuilder.length();
                ArrayList arrayListA03 = A03(spannableStringBuilder, c118825ig, htz, sb2, listAwH);
                int length2 = spannableStringBuilder.length();
                List listAwH2 = htz2.AwH(38);
                C24750yX.A0C(listAwH2);
                Iterator it2 = listAwH2.iterator();
                while (it2.hasNext()) {
                    arrayList.add(A00(c118825ig, htz, htz2, (HTZ) it2.next(), length, length2, false));
                }
                arrayList.addAll(arrayListA03);
                if (string2 != 0) {
                    sb2 = string2;
                }
                sb.append((CharSequence) sb2);
            } else {
                if (i == 16898) {
                    z = true;
                    htzB0l = null;
                } else {
                    z = false;
                    htzB0l = htz2.B0l(40);
                }
                if (z) {
                    string = "\u00a0";
                } else {
                    string = htz2.getString(38);
                    if (string == null) {
                        string = "";
                    }
                    if (htzB0l != null && (string = JGC.A00(htzB0l)) == null) {
                        C24750yX.A0F(string);
                    }
                }
                int length3 = spannableStringBuilder.length();
                spannableStringBuilder.append((CharSequence) string);
                int length4 = spannableStringBuilder.length();
                String string3 = htz2.getString(z ? 44 : 35);
                if (string3 != null && string3.length() != 0) {
                    string = string3;
                }
                List listAwH3 = htz2.AwH(z ? 43 : 36);
                C24750yX.A0C(listAwH3);
                sb.append((CharSequence) string);
                arrayList = new ArrayList();
                if (z) {
                    arrayList.add(A00(c118825ig, htz, htz2, htz2, length3, length4, true));
                }
                Iterator it3 = listAwH3.iterator();
                while (it3.hasNext()) {
                    arrayList.add(A00(c118825ig, htz, htz2, (HTZ) it3.next(), length3, length4, false));
                }
            }
            arrayList2.addAll(arrayList);
        }
        return arrayList2;
    }

    public static final void A04(Spannable spannable, float f, int i, int i2) {
        if (f != Float.MIN_VALUE) {
            Context context = HY0.A00().A00;
            C24750yX.A0C(context);
            spannable.setSpan(new C36829Hdy(f, C18O.A08(context).scaledDensity), i, i2, 0);
        }
    }

    public static final void A05(Spannable spannable, C118825ig c118825ig, String str, int i, int i2) {
        if (str != null) {
            try {
                spannable.setSpan(new AbsoluteSizeSpan((int) TypedValue.applyDimension(2, AbstractC22737Aql.A03(str), c118825ig.A00.getResources().getDisplayMetrics())), i, i2, 0);
            } catch (C39712Ith e) {
                AbstractC36971HgL.A00(c118825ig, "TextNodeUtils:TextSpan:size-parsing", "Error parsing TextSpan size", e);
            }
        }
    }

    public static final void A06(Spannable spannable, C118825ig c118825ig, String str, String str2, int i, int i2) {
        Typeface typefaceA01;
        if (str != null) {
            C24750yX.A0C(c118825ig.A00);
            HY0.A00();
            typefaceA01 = AbstractC41133Jci.A00(str, 0);
        } else {
            typefaceA01 = null;
        }
        if (str2 != null) {
            try {
                C24750yX.A0C(c118825ig.A00);
                typefaceA01 = AbstractC36664HbD.A01(typefaceA01, str == null ? null : HY0.A00().A04.A01(str), str2);
            } catch (C39712Ith e) {
                AbstractC36971HgL.A00(c118825ig, "TextNodeUtils:TextSpan:text-style-parsing", "Error parsing TextSpan textStyle", e);
            }
        }
        if (typefaceA01 != null) {
            spannable.setSpan(new TypefaceSpan(typefaceA01), i, i2, 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0106 A[PHI: r0
      0x0106: PHI (r0v38 int) = (r0v36 int), (r0v41 int) binds: [B:92:0x0102, B:66:0x0053] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A07(Spannable spannable, C118825ig c118825ig, HTZ htz, HTZ htz2, Float f, Float f2, String str, int i, int i2, boolean z) {
        Rect rectA0Y;
        int iHashCode;
        int i3;
        if (f == null || f2 == null || htz == null) {
            AbstractC36971HgL.A02("TextNodeUtils:ImageSpan:invalid-attributes", "Invalid image span attributes specified.");
        } else if (!C24750yX.A0R(f2, 0.0f) && !C24750yX.A0R(f, 0.0f)) {
            if (htz2 != null) {
                int iA00 = (int) AbstractC36540HXt.A00(htz2, 0.0f, 42);
                int iA002 = (int) AbstractC36540HXt.A00(htz2, 0.0f, 40);
                int iA003 = (int) AbstractC36540HXt.A00(htz2, 0.0f, 41);
                int iA004 = (int) AbstractC36540HXt.A00(htz2, 0.0f, 35);
                int iA005 = (int) AbstractC36540HXt.A00(htz2, 0.0f, 36);
                int iA006 = (int) AbstractC36540HXt.A00(htz2, 0.0f, 38);
                Context context = c118825ig.A00;
                C24750yX.A0C(context);
                if (AbstractC36983HgX.A00(context)) {
                    i3 = iA003;
                    if (iA003 == 0) {
                        i3 = iA005;
                    }
                    if (iA00 == 0) {
                        iA00 = iA006;
                    }
                    rectA0Y = AbstractC36435HSq.A0Z(i3, iA002, iA00, iA004);
                } else {
                    i3 = iA00;
                    if (iA00 == 0) {
                        i3 = iA005;
                    }
                    iA00 = iA003;
                    if (iA003 == 0) {
                    }
                    rectA0Y = AbstractC36435HSq.A0Z(i3, iA002, iA00, iA004);
                }
            } else {
                rectA0Y = AbstractC36435HSq.A0Y();
            }
            if (c118825ig.A02.Abr().AsY() != null) {
                float fFloatValue = f.floatValue();
                float fFloatValue2 = f2.floatValue();
                int i4 = 1;
                if (str != null && (iHashCode = str.hashCode()) != -1720785339) {
                    if (iHashCode != -1383228885) {
                        if (iHashCode == -1364013995 && str.equals("center")) {
                            i4 = 2;
                        }
                    } else if (str.equals("bottom")) {
                        i4 = 0;
                    }
                }
                ContextChain contextChain = B6Y.A02;
                C7n7 c7n7 = (C7n7) C1075053c.A01().AK9("textspan");
                C24750yX.A0G(c7n7, 6);
                Resources resourcesA0F = C18N.A0F(c118825ig.A00);
                Drawable drawable = (Drawable) c7n7;
                C24750yX.A0G(drawable, 1);
                C39264Ikt c39264Ikt = new C39264Ikt(rectA0Y, drawable, i4);
                c39264Ikt.A00 = i4;
                c39264Ikt.A01 = z ? 1 : 0;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                B6Y b6y = new B6Y();
                ((C37190Hk8) b6y).A00 = resourcesA0F;
                b6y.A03 = c7n7;
                b6y.A04 = c39264Ikt;
                ((C37190Hk8) b6y).A01 = null;
                drawable.setCallback(b6y);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                b6y.A00 = c118825ig;
                b6y.A01 = htz;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                int i5 = (int) fFloatValue;
                int i6 = (int) fFloatValue2;
                if (i2 <= spannable.length()) {
                    C7n7 c7n72 = b6y.A03;
                    C24750yX.A0K(c7n72, "null cannot be cast to non-null type android.graphics.drawable.Drawable");
                    ((Drawable) c7n72).setBounds(0, 0, i5, i6);
                    b6y.A02 = null;
                    spannable.setSpan(b6y, i, i2, 33);
                }
                return true;
            }
        }
        return false;
    }
}
