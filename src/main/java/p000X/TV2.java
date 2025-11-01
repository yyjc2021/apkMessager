package p000X;

import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TV2 {
    public static final TV2 A00 = new TV2();

    public static final float A00(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return TNY.A00(edgeEffect);
        }
        return 0.0f;
    }

    public static final float A01(EdgeEffect edgeEffect, float f, float f2) {
        if (Build.VERSION.SDK_INT >= 31) {
            return TNY.A01(edgeEffect, f, f2);
        }
        edgeEffect.onPull(f, f2);
        return f;
    }

    public static final EdgeEffect A02(Context context) {
        if (Build.VERSION.SDK_INT >= 31) {
            return TNY.A02(context);
        }
        C56365S3j c56365S3j = new C56365S3j(context);
        c56365S3j.A01 = 1.0f * AbstractC57427Sn6.A00(context).A00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c56365S3j;
    }

    public static final void A03(EdgeEffect edgeEffect, float f) {
        if (!(edgeEffect instanceof C56365S3j)) {
            edgeEffect.onRelease();
            return;
        }
        C56365S3j c56365S3j = (C56365S3j) edgeEffect;
        float f2 = c56365S3j.A00 + f;
        c56365S3j.A00 = f2;
        if (Math.abs(f2) > c56365S3j.A01) {
            c56365S3j.onRelease();
        }
    }

    public static final void A04(EdgeEffect edgeEffect, int i) {
        if (Build.VERSION.SDK_INT >= 31 || edgeEffect.isFinished()) {
            edgeEffect.onAbsorb(i);
        }
    }

    public final float A05(EdgeEffect edgeEffect, InterfaceC60178UCi interfaceC60178UCi, float f, float f2) {
        float f3 = T9B.A02;
        double dAjX = interfaceC60178UCi.AjX() * 386.0878f * 160.0f * 0.84f;
        double d = T9B.A02 * dAjX;
        if (((float) (d * Math.exp((T9B.A01 / T9B.A00) * Math.log((Math.abs(f) * 0.35f) / d)))) > A00(edgeEffect) * f2) {
            return 0.0f;
        }
        A04(edgeEffect, C09670Ly.A01(f));
        return f;
    }
}
