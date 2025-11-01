package p000X;

import android.content.Context;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.composer.media.ComposerMedia;
import com.facebook.inject.FbInjector;
import com.facebook.ipc.composer.config.ComposerConfiguration;
import com.facebook.ipc.inspiration.config.InspirationConfiguration;
import com.facebook.ipc.media.data.MediaData;
import com.facebook.orca.R;
import com.facebook.photos.creativeediting.model.rect.PersistableRect;

/* renamed from: X.QnI, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54058QnI {
    public boolean A00;
    public final C273418w A03;
    public final C0K4 A06;
    public final C0K4 A07;
    public final C273418w A08 = C273518x.A00(67302);
    public final C273418w A04 = C273318u.A00(148326);
    public final C273418w A05 = C273518x.A00(98548);
    public final DisplayMetrics A01 = new DisplayMetrics();
    public final DisplayMetrics A02 = new DisplayMetrics();

    public C54058QnI() {
        Integer num = C0RG.A0C;
        this.A06 = AnonymousClass016.A00(num, new C50366OOc(this, 42));
        this.A07 = AnonymousClass016.A00(num, new C50366OOc(this, 43));
        this.A03 = C273518x.A00(131089);
    }

    public static int A00(C0M4 c0m4) {
        return A02((C54058QnI) c0m4.get()).A07();
    }

    public static int A01(C54058QnI c54058QnI) {
        return A02(c54058QnI).A07();
    }

    public static final C84563wP A02(C54058QnI c54058QnI) {
        return (C84563wP) C273418w.A0D(c54058QnI.A08);
    }

    public static final void A03(View view, boolean z, boolean z2) {
        if (z2 && z) {
            float fA03 = AbstractC81593qX.A03(C18N.A0F(view.getContext()));
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            float[] fArr = new float[8];
            int i = 0;
            do {
                fArr[i] = fA03;
                i++;
            } while (i < 8);
            gradientDrawable.setCornerRadii(fArr);
            gradientDrawable.setColor(0);
            view.setBackground(gradientDrawable);
            view.setClipToOutline(true);
        }
    }

    public static final void A04(C54058QnI c54058QnI) {
        Context contextA00 = FbInjector.A00();
        C24750yX.A0F(contextA00);
        C24750yX.A0G(contextA00, 1);
        WindowManager windowManager = (WindowManager) C28231Dh.A01(contextA00, 131208);
        windowManager.getDefaultDisplay().getMetrics(c54058QnI.A01);
        windowManager.getDefaultDisplay().getRealMetrics(c54058QnI.A02);
        c54058QnI.A00 = true;
    }

    public static final boolean A05(ComposerConfiguration composerConfiguration) {
        InspirationConfiguration inspirationConfiguration;
        if (composerConfiguration == null || (inspirationConfiguration = composerConfiguration.A11) == null) {
            return false;
        }
        return inspirationConfiguration.A3l;
    }

    public final float A06() {
        return A01(this) / A08();
    }

    public final int A07() {
        return Math.max(0, (int) Math.ceil(AbstractC36435HSq.A01(A0A() - A08())));
    }

    public final int A08() {
        return Math.min((int) (A01(this) / 0.5625f), A0A());
    }

    public final int A09() {
        return (int) ((A0A() - A08()) * 0.4d);
    }

    public final int A0A() {
        int i = Build.VERSION.SDK_INT;
        C84563wP c84563wPA02 = A02(this);
        return i >= 35 ? c84563wPA02.A03() : c84563wPA02.A05();
    }

    public final int A0B() {
        return A01(this);
    }

    public final int A0C() {
        C0M4 c0m4 = this.A03.A00;
        if (C18N.A1X((C4A5) c0m4.get(), 72340430522029057L)) {
            return 0;
        }
        return C18N.A1X((C4A5) c0m4.get(), 72340430520194035L) ? 4 : 3;
    }

    public final C174378Ce A0D() {
        return new C174378Ce(A01(this), A08());
    }

    public final PersistableRect A0E(RectF rectF, ComposerMedia composerMedia) {
        int iWidth;
        int i;
        MediaData mediaDataA01 = composerMedia.A01();
        C24750yX.A0C(mediaDataA01);
        if (AbstractC54084QoI.A01(composerMedia) || mediaDataA01.orientation % 180 == 0) {
            iWidth = (int) (mediaDataA01.width * rectF.width());
            i = mediaDataA01.height;
        } else {
            iWidth = (int) (mediaDataA01.height * rectF.width());
            i = mediaDataA01.width;
        }
        int iHeight = (int) (i * rectF.height());
        C273418w.A0G(this.A04);
        return C53990QkW.A01(iWidth, iHeight, A01(this), A08(), false);
    }

    public final PersistableRect A0F(RectF rectF, ComposerMedia composerMedia) {
        PersistableRect persistableRectA0E = A0E(rectF, composerMedia);
        return new PersistableRect(persistableRectA0E.A00 / A08(), persistableRectA0E.A01 / A01(this), persistableRectA0E.A02 / A01(this), persistableRectA0E.A03 / A08());
    }

    public final void A0G(View view, FbUserSession fbUserSession, boolean z, boolean z2, boolean z3) {
        boolean z4;
        int iA0A;
        float f;
        float f2;
        C24750yX.A0G(fbUserSession, 0);
        A02(this).A09();
        if (AbstractC165607oQ.A01(A01(this) / A0A(), 0.5625f) > 0.001f) {
            if (!z) {
                if (A01(this) / A0A() < 0.5625f) {
                    View viewA02 = AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b0aff);
                    ViewGroup.LayoutParams layoutParams = viewA02.getLayoutParams();
                    if (layoutParams == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                    ((ViewGroup.LayoutParams) layoutParams2).height = A08();
                    if (z2) {
                        layoutParams2.gravity = 48;
                    }
                    viewA02.setLayoutParams(layoutParams2);
                    A03(viewA02, z2, z3);
                    view.invalidate();
                    return;
                }
                return;
            }
            View viewA022 = AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b1764);
            ViewGroup.LayoutParams layoutParams3 = viewA022.getLayoutParams();
            if (layoutParams3 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (layoutParams3 instanceof FrameLayout.LayoutParams) {
                ((FrameLayout.LayoutParams) layoutParams3).gravity = 17;
            }
            C0K4 c0k4 = this.A07;
            if (((DisplayMetrics) c0k4.getValue()).widthPixels > ((DisplayMetrics) c0k4.getValue()).heightPixels) {
                z4 = true;
                iA0A = ((DisplayMetrics) c0k4.getValue()).heightPixels;
            } else {
                z4 = false;
                iA0A = A0A();
            }
            float f3 = iA0A;
            float fA01 = z4 ? ((DisplayMetrics) c0k4.getValue()).widthPixels : A01(this);
            float f4 = 1.0f / 0.5625f;
            float f5 = fA01 / f3;
            if (z4) {
                if (f5 > f4) {
                    layoutParams3.height = (int) f3;
                    f2 = f3 * f4;
                    layoutParams3.width = (int) f2;
                } else {
                    layoutParams3.width = (int) fA01;
                    f = C18N.A1X(C1CO.A08(), 36319596369690076L) ? f3 * f4 : fA01 * 0.5625f;
                    layoutParams3.height = (int) f;
                }
            } else if (f5 > 0.5625f) {
                layoutParams3.height = (int) f3;
                f2 = f3 * 0.5625f;
                layoutParams3.width = (int) f2;
            } else {
                layoutParams3.width = (int) fA01;
                f = fA01 * f4;
                layoutParams3.height = (int) f;
            }
            viewA022.setLayoutParams(layoutParams3);
            A03(viewA022, z2, z3);
        }
    }

    public final boolean A0H(Context context) {
        C24750yX.A0G(context, 0);
        return ((long) AbstractC81593qX.A05(C18N.A0F(context), (float) A01(this))) <= 320;
    }

    public final boolean A0I(ComposerMedia composerMedia, ComposerConfiguration composerConfiguration) {
        if (!A05(composerConfiguration) || composerMedia == null) {
            return false;
        }
        if (!AbstractC54084QoI.A01(composerMedia)) {
            if (!AbstractC54084QoI.A03(composerMedia)) {
                return false;
            }
            C273418w.A0G(this.A05);
            if (!GLX.A01(false)) {
                return false;
            }
        }
        return true;
    }
}
