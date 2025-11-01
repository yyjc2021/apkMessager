package p000X;

import android.graphics.PointF;
import android.view.animation.BaseInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import java.io.EOFException;

/* renamed from: X.5Mv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC112045Mv {
    public static final Interpolator A02 = new LinearInterpolator();
    public static C111905Mh A01 = C111905Mh.A01("t", MDp.__redex_internal_original_name, "e", MDq.__redex_internal_original_name, "i", "h", "to", "ti");
    public static C111905Mh A00 = C111905Mh.A00("x", "y");

    public static BaseInterpolator A00(PointF pointF, PointF pointF2) {
        float f = pointF.x;
        PointF pointF3 = C5NB.A00;
        pointF.x = Math.max(-1.0f, Math.min(1.0f, f));
        pointF.y = Math.max(-100.0f, Math.min(100.0f, pointF.y));
        float fMax = Math.max(-1.0f, Math.min(1.0f, pointF2.x));
        pointF2.x = fMax;
        float fMax2 = Math.max(-100.0f, Math.min(100.0f, pointF2.y));
        pointF2.y = fMax2;
        try {
            return new PathInterpolator(pointF.x, pointF.y, fMax, fMax2);
        } catch (IllegalArgumentException e) {
            return "The Path cannot loop back on itself.".equals(e.getMessage()) ? new PathInterpolator(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y) : new LinearInterpolator();
        }
    }

    public static C112065Mx A01(C111875Me c111875Me, InterfaceC161937hv interfaceC161937hv, C7BF c7bf, float f, boolean z, boolean z2) throws EOFException {
        PointF pointFA02;
        PointF pointFA022;
        Interpolator interpolatorA00;
        C112065Mx c112065Mx;
        Interpolator interpolatorA002;
        if (!z) {
            return new C112065Mx(interfaceC161937hv.CgR(c7bf, f));
        }
        if (z2) {
            c7bf.A0J();
            pointFA022 = null;
            boolean zA1P = false;
            PointF pointFA023 = null;
            PointF pointFA024 = null;
            PointF pointF = null;
            Object objCgR = null;
            PointF pointF2 = null;
            PointF pointF3 = null;
            PointF pointF4 = null;
            float fA0B = 0.0f;
            pointFA02 = null;
            Object objCgR2 = null;
            while (c7bf.A0Q()) {
                switch (c7bf.A0D(A01)) {
                    case 0:
                        fA0B = (float) c7bf.A0B();
                        continue;
                    case 1:
                        objCgR = interfaceC161937hv.CgR(c7bf, f);
                        continue;
                    case 2:
                        objCgR2 = interfaceC161937hv.CgR(c7bf, f);
                        continue;
                    case 3:
                        if (c7bf.A0E() == C0RG.A0C) {
                            c7bf.A0J();
                            float fA0B2 = 0.0f;
                            float fA0B3 = 0.0f;
                            float fA0B4 = 0.0f;
                            float fA0B5 = 0.0f;
                            while (c7bf.A0Q()) {
                                int iA0D = c7bf.A0D(A00);
                                if (iA0D == 0) {
                                    Integer numA0E = c7bf.A0E();
                                    Integer num = C0RG.A0u;
                                    if (numA0E == num) {
                                        fA0B4 = (float) c7bf.A0B();
                                        fA0B2 = fA0B4;
                                    } else {
                                        c7bf.A0I();
                                        fA0B2 = (float) c7bf.A0B();
                                        fA0B4 = c7bf.A0E() == num ? (float) c7bf.A0B() : fA0B2;
                                        c7bf.A0K();
                                    }
                                } else if (iA0D != 1) {
                                    c7bf.A0N();
                                } else {
                                    Integer numA0E2 = c7bf.A0E();
                                    Integer num2 = C0RG.A0u;
                                    if (numA0E2 == num2) {
                                        fA0B5 = (float) c7bf.A0B();
                                        fA0B3 = fA0B5;
                                    } else {
                                        c7bf.A0I();
                                        fA0B3 = (float) c7bf.A0B();
                                        fA0B5 = c7bf.A0E() == num2 ? (float) c7bf.A0B() : fA0B3;
                                        c7bf.A0K();
                                    }
                                }
                            }
                            pointF = new PointF(fA0B2, fA0B3);
                            pointF2 = new PointF(fA0B4, fA0B5);
                            break;
                        } else {
                            pointFA023 = AbstractC112055Mw.A02(c7bf, f);
                        }
                    case 4:
                        if (c7bf.A0E() == C0RG.A0C) {
                            c7bf.A0J();
                            float fA0B6 = 0.0f;
                            float fA0B7 = 0.0f;
                            float fA0B8 = 0.0f;
                            float fA0B9 = 0.0f;
                            while (c7bf.A0Q()) {
                                int iA0D2 = c7bf.A0D(A00);
                                if (iA0D2 == 0) {
                                    Integer numA0E3 = c7bf.A0E();
                                    Integer num3 = C0RG.A0u;
                                    if (numA0E3 == num3) {
                                        fA0B8 = (float) c7bf.A0B();
                                        fA0B6 = fA0B8;
                                    } else {
                                        c7bf.A0I();
                                        fA0B6 = (float) c7bf.A0B();
                                        fA0B8 = c7bf.A0E() == num3 ? (float) c7bf.A0B() : fA0B6;
                                        c7bf.A0K();
                                    }
                                } else if (iA0D2 != 1) {
                                    c7bf.A0N();
                                } else {
                                    Integer numA0E4 = c7bf.A0E();
                                    Integer num4 = C0RG.A0u;
                                    if (numA0E4 == num4) {
                                        fA0B9 = (float) c7bf.A0B();
                                        fA0B7 = fA0B9;
                                    } else {
                                        c7bf.A0I();
                                        fA0B7 = (float) c7bf.A0B();
                                        fA0B9 = c7bf.A0E() == num4 ? (float) c7bf.A0B() : fA0B7;
                                        c7bf.A0K();
                                    }
                                }
                            }
                            pointF3 = new PointF(fA0B6, fA0B7);
                            pointF4 = new PointF(fA0B8, fA0B9);
                            break;
                        } else {
                            pointFA024 = AbstractC112055Mw.A02(c7bf, f);
                        }
                    case 5:
                        zA1P = AnonymousClass001.A1P(c7bf.A0C(), 1);
                        continue;
                    case 6:
                        pointFA02 = AbstractC112055Mw.A02(c7bf, f);
                        continue;
                    case 7:
                        pointFA022 = AbstractC112055Mw.A02(c7bf, f);
                        continue;
                    default:
                        c7bf.A0N();
                        continue;
                }
                c7bf.A0L();
            }
            c7bf.A0L();
            if (zA1P) {
                interpolatorA002 = A02;
                objCgR2 = objCgR;
            } else if (pointFA023 != null && pointFA024 != null) {
                interpolatorA002 = A00(pointFA023, pointFA024);
            } else if (pointF == null || pointF2 == null || pointF3 == null || pointF4 == null) {
                interpolatorA002 = A02;
            } else {
                c112065Mx = new C112065Mx(A00(pointF, pointF3), A00(pointF2, pointF4), c111875Me, objCgR, objCgR2, fA0B);
            }
            c112065Mx = new C112065Mx(interpolatorA002, c111875Me, (Float) null, objCgR, objCgR2, fA0B);
        } else {
            c7bf.A0J();
            PointF pointFA025 = null;
            PointF pointFA026 = null;
            Object objCgR3 = null;
            Object objCgR4 = null;
            pointFA02 = null;
            pointFA022 = null;
            boolean zA1P2 = false;
            float fA0B10 = 0.0f;
            while (c7bf.A0Q()) {
                switch (c7bf.A0D(A01)) {
                    case 0:
                        fA0B10 = (float) c7bf.A0B();
                        break;
                    case 1:
                        objCgR4 = interfaceC161937hv.CgR(c7bf, f);
                        break;
                    case 2:
                        objCgR3 = interfaceC161937hv.CgR(c7bf, f);
                        break;
                    case 3:
                        pointFA025 = AbstractC112055Mw.A02(c7bf, 1.0f);
                        break;
                    case 4:
                        pointFA026 = AbstractC112055Mw.A02(c7bf, 1.0f);
                        break;
                    case 5:
                        zA1P2 = AnonymousClass001.A1P(c7bf.A0C(), 1);
                        break;
                    case 6:
                        pointFA02 = AbstractC112055Mw.A02(c7bf, f);
                        break;
                    case 7:
                        pointFA022 = AbstractC112055Mw.A02(c7bf, f);
                        break;
                    default:
                        c7bf.A0N();
                        break;
                }
            }
            c7bf.A0L();
            if (zA1P2) {
                interpolatorA00 = A02;
                objCgR3 = objCgR4;
            } else {
                interpolatorA00 = (pointFA025 == null || pointFA026 == null) ? A02 : A00(pointFA025, pointFA026);
            }
            c112065Mx = new C112065Mx(interpolatorA00, c111875Me, (Float) null, objCgR4, objCgR3, fA0B10);
        }
        c112065Mx.A04 = pointFA02;
        c112065Mx.A05 = pointFA022;
        return c112065Mx;
    }
}
