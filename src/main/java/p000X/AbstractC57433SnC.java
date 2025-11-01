package p000X;

/* renamed from: X.SnC */
/* loaded from: classes11.dex */
public abstract class AbstractC57433SnC {
    public static final float A00(float f) {
        float fIntBitsToFloat = Float.intBitsToFloat(((int) ((AbstractC56224RyX.A0H(f) & 8589934591L) / 3)) + 709952852);
        float f2 = fIntBitsToFloat - ((fIntBitsToFloat - (f / (fIntBitsToFloat * fIntBitsToFloat))) * 0.33333334f);
        return f2 - ((f2 - (f / (f2 * f2))) * 0.33333334f);
    }
}
