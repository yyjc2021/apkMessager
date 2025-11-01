package p000X;

/* renamed from: X.PwZ, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC52971PwZ {
    public static final Integer A00(float f, float f2, float f3, float f4) {
        double degrees = Math.toDegrees(Math.atan2(f2 - f4, f3 - f));
        return (degrees < 45.0d || degrees >= 135.0d) ? ((degrees < 135.0d || degrees > 180.0d) && (degrees < -180.0d || degrees >= -135.0d)) ? (degrees < -135.0d || degrees >= -45.0d) ? C0RG.A0N : C0RG.A01 : C0RG.A0C : C0RG.A00;
    }
}
