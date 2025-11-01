package p000X;

/* renamed from: X.0mU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC18580mU {
    public static final boolean A00(float f, float f2) {
        boolean zIsNaN = Float.isNaN(f);
        boolean zIsNaN2 = Float.isNaN(f2);
        return !zIsNaN ? !zIsNaN2 && Math.abs((double) (f2 - f)) < 9.999999747378752E-6d : zIsNaN2;
    }
}
