package p000X;

import android.content.Context;
import android.graphics.Typeface;

/* renamed from: X.JtD */
/* loaded from: classes8.dex */
public abstract class AbstractC41982JtD {
    public static final int A00(C41922Jrn c41922Jrn, EnumC40022Iym enumC40022Iym) {
        EnumC39850Ivv enumC39850IvvA02 = A02(enumC40022Iym);
        C24750yX.A0G(enumC39850IvvA02, 0);
        int iIntValue = C41989JtK.A01(enumC39850IvvA02, c41922Jrn.A01).A03.intValue();
        if (iIntValue == 0) {
            return 400;
        }
        if (iIntValue != 1) {
            return iIntValue != 2 ? 700 : 600;
        }
        return 500;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Typeface A01(Context context, C41922Jrn c41922Jrn, EnumC40022Iym enumC40022Iym) {
        Typeface typefaceA02;
        EnumC99894lW enumC99894lW;
        C24750yX.A0I(context, c41922Jrn);
        EnumC39850Ivv enumC39850IvvA02 = A02(enumC40022Iym);
        C24750yX.A0G(enumC39850IvvA02, 0);
        switch (((EnumC40076Izq) C41989JtK.A01(enumC39850IvvA02, c41922Jrn.A01).A04).ordinal()) {
            case 0:
                return C43911wQ.A01(context, A04(c41922Jrn, enumC40022Iym));
            case 1:
                typefaceA02 = ((C99994lh) C272118f.A01(115072)).A02(EnumC99894lW.A09, A00(c41922Jrn, enumC40022Iym));
                if (typefaceA02 != null) {
                    return typefaceA02;
                }
                return C43911wQ.A01(context, A04(c41922Jrn, enumC40022Iym));
            case 2:
                enumC99894lW = EnumC99894lW.A0G;
                typefaceA02 = ((C99994lh) C272118f.A01(115072)).A02(enumC99894lW, A00(c41922Jrn, enumC40022Iym));
                if (typefaceA02 != null) {
                }
                return C43911wQ.A01(context, A04(c41922Jrn, enumC40022Iym));
            case 3:
                enumC99894lW = EnumC99894lW.A0H;
                typefaceA02 = ((C99994lh) C272118f.A01(115072)).A02(enumC99894lW, A00(c41922Jrn, enumC40022Iym));
                if (typefaceA02 != null) {
                }
                return C43911wQ.A01(context, A04(c41922Jrn, enumC40022Iym));
            case 4:
                enumC99894lW = EnumC99894lW.A0K;
                typefaceA02 = ((C99994lh) C272118f.A01(115072)).A02(enumC99894lW, A00(c41922Jrn, enumC40022Iym));
                if (typefaceA02 != null) {
                }
                return C43911wQ.A01(context, A04(c41922Jrn, enumC40022Iym));
            case 5:
                enumC99894lW = EnumC99894lW.A0J;
                typefaceA02 = ((C99994lh) C272118f.A01(115072)).A02(enumC99894lW, A00(c41922Jrn, enumC40022Iym));
                if (typefaceA02 != null) {
                }
                return C43911wQ.A01(context, A04(c41922Jrn, enumC40022Iym));
            case 6:
                enumC99894lW = EnumC99894lW.A0I;
                typefaceA02 = ((C99994lh) C272118f.A01(115072)).A02(enumC99894lW, A00(c41922Jrn, enumC40022Iym));
                if (typefaceA02 != null) {
                }
                return C43911wQ.A01(context, A04(c41922Jrn, enumC40022Iym));
            default:
                throw C18N.A16();
        }
    }

    public static final EnumC39850Ivv A02(EnumC40022Iym enumC40022Iym) {
        switch (enumC40022Iym.ordinal()) {
            case 0:
                return EnumC39850Ivv.A0D;
            case 1:
                return EnumC39850Ivv.A0E;
            case 2:
                return EnumC39850Ivv.A0F;
            case 3:
                return EnumC39850Ivv.A0I;
            case 4:
                return EnumC39850Ivv.A0L;
            case 5:
                return EnumC39850Ivv.A0G;
            case 6:
                return EnumC39850Ivv.A0J;
            case 7:
                return EnumC39850Ivv.A0H;
            case 8:
                return EnumC39850Ivv.A0K;
            case 9:
                return EnumC39850Ivv.A02;
            case 10:
                return EnumC39850Ivv.A03;
            case 11:
                return EnumC39850Ivv.A04;
            case 12:
                return EnumC39850Ivv.A05;
            case 13:
                return EnumC39850Ivv.A06;
            case 14:
                return EnumC39850Ivv.A07;
            case 15:
                return EnumC39850Ivv.A08;
            case 16:
                return EnumC39850Ivv.A09;
            case 17:
                return EnumC39850Ivv.A0A;
            case 18:
                return EnumC39850Ivv.A0B;
            case 19:
                return EnumC39850Ivv.A0C;
            case 20:
                return EnumC39850Ivv.A0M;
            case 21:
                return EnumC39850Ivv.A0N;
            case 22:
                return EnumC39850Ivv.A0O;
            case 23:
                return EnumC39850Ivv.A0Q;
            case 24:
                return EnumC39850Ivv.A0P;
            case 25:
                return EnumC39850Ivv.A0R;
            default:
                throw C18N.A16();
        }
    }

    public static final EnumC40022Iym A03(EnumC39850Ivv enumC39850Ivv) {
        switch (enumC39850Ivv.ordinal()) {
            case 0:
                return EnumC40022Iym.A02;
            case 1:
                return EnumC40022Iym.A03;
            case 2:
                return EnumC40022Iym.A04;
            case 3:
                return EnumC40022Iym.A05;
            case 4:
                return EnumC40022Iym.A06;
            case 5:
                return EnumC40022Iym.A07;
            case 6:
                return EnumC40022Iym.A08;
            case 7:
                return EnumC40022Iym.A09;
            case 8:
                return EnumC40022Iym.A0A;
            case 9:
                return EnumC40022Iym.A0B;
            case 10:
                return EnumC40022Iym.A0C;
            case 11:
                return EnumC40022Iym.A0D;
            case 12:
                return EnumC40022Iym.A0E;
            case 13:
                return EnumC40022Iym.A0F;
            case 14:
                return EnumC40022Iym.A0G;
            case 15:
                return EnumC40022Iym.A0H;
            case 16:
                return EnumC40022Iym.A0I;
            case 17:
                return EnumC40022Iym.A0J;
            case 18:
                return EnumC40022Iym.A0K;
            case 19:
                return EnumC40022Iym.A0L;
            case 20:
                return EnumC40022Iym.A0M;
            case 21:
                return EnumC40022Iym.A0N;
            case 22:
                return EnumC40022Iym.A0O;
            case 23:
                return EnumC40022Iym.A0P;
            case 24:
                return EnumC40022Iym.A0Q;
            case 25:
                return EnumC40022Iym.A0R;
            default:
                throw C18N.A16();
        }
    }

    public static final Integer A04(C41922Jrn c41922Jrn, EnumC40022Iym enumC40022Iym) {
        EnumC39850Ivv enumC39850IvvA02 = A02(enumC40022Iym);
        C24750yX.A0G(enumC39850IvvA02, 0);
        int iIntValue = C41989JtK.A01(enumC39850IvvA02, c41922Jrn.A01).A03.intValue();
        return iIntValue != 0 ? (iIntValue == 1 || iIntValue == 2) ? C0RG.A0C : C0RG.A0N : C0RG.A01;
    }
}
