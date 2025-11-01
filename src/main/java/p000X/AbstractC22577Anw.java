package p000X;

import android.view.animation.PathInterpolator;

/* renamed from: X.Anw, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC22577Anw {
    public static final PathInterpolator A00(Integer num) {
        Integer num2;
        switch (num.intValue()) {
            case 0:
                num2 = C0RG.A0u;
                break;
            case 1:
                num2 = C0RG.A15;
                break;
            case 2:
                num2 = C0RG.A01;
                break;
            case 3:
                num2 = C0RG.A0C;
                break;
            case 4:
                num2 = C0RG.A0N;
                break;
            case 5:
                num2 = C0RG.A0Y;
                break;
            case 6:
                num2 = C0RG.A00;
                break;
            case 7:
                num2 = C0RG.A0j;
                break;
            default:
                throw C18N.A16();
        }
        C24750yX.A0G(num2, 0);
        Integer numA00 = C41041qo.A00();
        C24750yX.A0G(numA00, 0);
        C22576Anv c22576AnvA8N = C41051qp.A00(numA00).A8N(num2);
        return new PathInterpolator(c22576AnvA8N.A00, c22576AnvA8N.A01, c22576AnvA8N.A02, 1.0f);
    }
}
