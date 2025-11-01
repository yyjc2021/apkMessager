package p000X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.1zo */
/* loaded from: classes2.dex */
public final class C45801zo {
    public static final C0AF A01;
    public static final C17340kF A02;
    public static final C45811zp A03 = new C45811zp();
    public static final C4KD A04;
    public static final C17340kF A05;
    public final Resources A00;

    /* JADX WARN: Removed duplicated region for block: B:33:0x0036  */
    static {
        int iAxI;
        int i;
        C4KD c4kd;
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A03();
        if (mobileConfigUnsafeContext.Ac4(72339167806554332L)) {
            iAxI = (int) ((Runtime.getRuntime().freeMemory() / 1048576) * mobileConfigUnsafeContext.AxI(72620642783330340L));
            if (iAxI >= 1) {
                i = 2000;
                if (iAxI > i) {
                    iAxI = i;
                }
            }
            iAxI = 1;
        } else {
            iAxI = (int) mobileConfigUnsafeContext.AxI(72620642777432097L);
            if (iAxI >= 1) {
                i = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                if (iAxI > i) {
                }
            }
            iAxI = 1;
        }
        A05 = new C17340kF(iAxI);
        A02 = new C17340kF(iAxI);
        A01 = new C0AF(10);
        synchronized (C45821zq.A02) {
            c4kd = C45821zq.A01;
        }
        A04 = c4kd;
    }

    public C45801zo() {
        Resources resources = (FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02).getResources();
        C24750yX.A0C(resources);
        this.A00 = resources;
    }

    @NeverInline
    public static final Drawable A00(Resources resources, Drawable drawable, int i) {
        return A03.A03(resources, drawable, i);
    }

    public synchronized Drawable A01(int i, int i2) {
        Drawable drawable;
        drawable = null;
        if (i != 0) {
            try {
                Drawable drawableA02 = A02(i, i2);
                A04.A58(this.A00.getResourceEntryName(i), drawableA02);
                drawable = drawableA02;
            } catch (Resources.NotFoundException e) {
                AbstractC19000nL.A04("GlyphColorizer", "Resource not found when getting drawable", e);
            }
        }
        return drawable;
    }

    public final synchronized Drawable A02(int i, int i2) {
        Drawable drawableNewDrawable;
        if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72339167800656060L)) {
            Drawable drawable = this.A00.getDrawable(i);
            C24750yX.A0C(drawable);
            if (drawable instanceof AbstractC45871zv) {
                drawable = AbstractC125515vV.A00(drawable);
            }
            drawableNewDrawable = drawable.mutate();
            C24750yX.A0C(drawableNewDrawable);
            drawableNewDrawable.setColorFilter(C45811zp.A00(i2));
            drawableNewDrawable.getConstantState();
        } else {
            AnonymousClass065 anonymousClass065 = C45861zu.A02;
            C45861zu c45861zu = (C45861zu) anonymousClass065.A3k();
            if (c45861zu == null) {
                c45861zu = new C45861zu();
            }
            c45861zu.A01 = i;
            c45861zu.A00 = i2;
            C17340kF c17340kF = A05;
            Drawable.ConstantState constantState = (Drawable.ConstantState) c17340kF.A03(c45861zu);
            boolean z = true;
            if (constantState == null) {
                Drawable drawable2 = this.A00.getDrawable(i);
                C24750yX.A0C(drawable2);
                if (drawable2 instanceof AbstractC45871zv) {
                    drawable2 = AbstractC125515vV.A00(drawable2);
                }
                drawableNewDrawable = drawable2.mutate();
                drawableNewDrawable.setColorFilter(C45811zp.A00(i2));
                Drawable.ConstantState constantState2 = drawableNewDrawable.getConstantState();
                if (constantState2 != null) {
                    c17340kF.A05(c45861zu, constantState2);
                    z = false;
                }
            } else {
                drawableNewDrawable = constantState.newDrawable(this.A00);
            }
            if (z) {
                anonymousClass065.Cmm(c45861zu);
            }
        }
        return drawableNewDrawable;
    }
}
