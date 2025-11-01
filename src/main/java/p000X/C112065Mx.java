package p000X;

import android.graphics.PointF;
import android.view.animation.Interpolator;

/* renamed from: X.5Mx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C112065Mx {
    public float A00;
    public float A01;
    public int A02;
    public int A03;
    public PointF A04;
    public PointF A05;
    public Float A06;
    public Object A07;
    public float A08;
    public float A09;
    public final float A0A;
    public final Interpolator A0B;
    public final Interpolator A0C;
    public final Interpolator A0D;
    public final Object A0E;
    public final C111875Me A0F;

    public C112065Mx(Object obj) {
        this.A01 = -3987645.8f;
        this.A00 = -3987645.8f;
        this.A03 = 784923401;
        this.A02 = 784923401;
        this.A09 = Float.MIN_VALUE;
        this.A08 = Float.MIN_VALUE;
        this.A04 = null;
        this.A05 = null;
        this.A0F = null;
        this.A0E = obj;
        this.A07 = obj;
        this.A0B = null;
        this.A0C = null;
        this.A0D = null;
        this.A0A = Float.MIN_VALUE;
        this.A06 = Float.valueOf(Float.MAX_VALUE);
    }

    public float A00() {
        C111875Me c111875Me = this.A0F;
        if (c111875Me != null) {
            float f = this.A08;
            if (f != Float.MIN_VALUE) {
                return f;
            }
            Float f2 = this.A06;
            fA01 = f2 != null ? A01() + ((f2.floatValue() - this.A0A) / (c111875Me.A00 - c111875Me.A03)) : 1.0f;
            this.A08 = fA01;
        }
        return fA01;
    }

    public float A01() {
        C111875Me c111875Me = this.A0F;
        if (c111875Me == null) {
            return 0.0f;
        }
        float f = this.A09;
        if (f != Float.MIN_VALUE) {
            return f;
        }
        float f2 = this.A0A;
        float f3 = c111875Me.A03;
        float f4 = (f2 - f3) / (c111875Me.A00 - f3);
        this.A09 = f4;
        return f4;
    }

    public boolean A02() {
        return this.A0B == null && this.A0C == null && this.A0D == null;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Keyframe{startValue=");
        sbA0k.append(this.A0E);
        sbA0k.append(", endValue=");
        sbA0k.append(this.A07);
        sbA0k.append(", startFrame=");
        sbA0k.append(this.A0A);
        sbA0k.append(", endFrame=");
        sbA0k.append(this.A06);
        sbA0k.append(", interpolator=");
        sbA0k.append(this.A0B);
        return AnonymousClass001.A0f(sbA0k);
    }

    public C112065Mx(Object obj, Object obj2) {
        this.A01 = -3987645.8f;
        this.A00 = -3987645.8f;
        this.A03 = 784923401;
        this.A02 = 784923401;
        this.A09 = Float.MIN_VALUE;
        this.A08 = Float.MIN_VALUE;
        this.A04 = null;
        this.A05 = null;
        this.A0F = null;
        this.A0E = obj;
        this.A07 = obj2;
        this.A0B = null;
        this.A0C = null;
        this.A0D = null;
        this.A0A = Float.MIN_VALUE;
        this.A06 = Float.valueOf(Float.MAX_VALUE);
    }

    public C112065Mx(Interpolator interpolator, Interpolator interpolator2, Interpolator interpolator3, C111875Me c111875Me, Float f, Object obj, Object obj2, float f2) {
        this.A01 = -3987645.8f;
        this.A00 = -3987645.8f;
        this.A03 = 784923401;
        this.A02 = 784923401;
        this.A09 = Float.MIN_VALUE;
        this.A08 = Float.MIN_VALUE;
        this.A04 = null;
        this.A05 = null;
        this.A0F = c111875Me;
        this.A0E = obj;
        this.A07 = obj2;
        this.A0B = interpolator;
        this.A0C = interpolator2;
        this.A0D = interpolator3;
        this.A0A = f2;
        this.A06 = f;
    }

    public C112065Mx(Interpolator interpolator, C111875Me c111875Me, Float f, Object obj, Object obj2, float f2) {
        this.A01 = -3987645.8f;
        this.A00 = -3987645.8f;
        this.A03 = 784923401;
        this.A02 = 784923401;
        this.A09 = Float.MIN_VALUE;
        this.A08 = Float.MIN_VALUE;
        this.A04 = null;
        this.A05 = null;
        this.A0F = c111875Me;
        this.A0E = obj;
        this.A07 = obj2;
        this.A0B = interpolator;
        this.A0C = null;
        this.A0D = null;
        this.A0A = f2;
        this.A06 = f;
    }

    public C112065Mx(Interpolator interpolator, Interpolator interpolator2, C111875Me c111875Me, Object obj, Object obj2, float f) {
        this.A01 = -3987645.8f;
        this.A00 = -3987645.8f;
        this.A03 = 784923401;
        this.A02 = 784923401;
        this.A09 = Float.MIN_VALUE;
        this.A08 = Float.MIN_VALUE;
        this.A04 = null;
        this.A05 = null;
        this.A0F = c111875Me;
        this.A0E = obj;
        this.A07 = obj2;
        this.A0B = null;
        this.A0C = interpolator;
        this.A0D = interpolator2;
        this.A0A = f;
        this.A06 = null;
    }
}
