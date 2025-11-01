package p000X;

/* renamed from: X.HXt */
/* loaded from: classes8.dex */
public abstract class AbstractC36540HXt {
    public static final float A00(HTZ htz, float f, int i) {
        String string = htz.getString(i);
        if (string == null) {
            return f;
        }
        try {
            f = AbstractC22737Aql.A02(string);
            return f;
        } catch (C39712Ith unused) {
            AbstractC36971HgL.A02("BloksModelUtils", AbstractC10760Rg.A0Z("Error parsing pixel value ", string));
            return f;
        }
    }

    public static final Float A01(HTZ htz, int i) {
        String string = htz.getString(i);
        Float fValueOf = null;
        if (string == null) {
            return null;
        }
        try {
            fValueOf = Float.valueOf(AbstractC22737Aql.A02(string));
            return fValueOf;
        } catch (C39712Ith unused) {
            AbstractC36971HgL.A02("BloksModelUtils", AbstractC10760Rg.A0Z("Error parsing pixel value ", string));
            return fValueOf;
        }
    }

    public static final boolean A02(HTZ htz) {
        C24750yX.A0G(htz, 0);
        return (htz.A05 != 16851 && HTZ.A01(htz, 135) == null && HTZ.A01(htz, 153) == null) ? false : true;
    }
}
