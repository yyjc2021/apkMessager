package p000X;

import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.media.viewer.photo.ZoomablePhotoMessageVitoView;
import com.facebook.widget.RoundedCornersFrameLayout;

/* renamed from: X.Ik9, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC39237Ik9 extends HTS {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public AnimatorSet A06;
    public View.OnTouchListener A07;
    public View A08;
    public View A09;
    public FrameLayout A0A;
    public ImageView A0B;
    public ImageView A0C;
    public ProgressBar A0D;
    public TextView A0E;
    public TextView A0F;
    public FbUserSession A0G;
    public C273418w A0H;
    public C273418w A0I;
    public InterfaceC22289Aj9 A0J;
    public AbstractC190188xX A0K;
    public C8J7 A0L;
    public JOU A0M;
    public RoundedCornersFrameLayout A0N;
    public boolean A0O;

    private final void A00() {
        View view = this.A08;
        int height = view.getHeight();
        int width = view.getWidth();
        float f = this.A04 / this.A03;
        int height2 = view.getHeight() - ((C8GR) this.A0J).A06;
        C8J7 c8j7 = this.A0L;
        int iA06 = (height2 - c8j7.A00) - c8j7.A06();
        int i = this.A02;
        int i2 = iA06 - (i * 2);
        float f2 = width;
        int i3 = (int) (f2 / f);
        if (i3 > i2 && i3 != 0) {
            float f3 = f2 * (i2 / i3);
            this.A00 = (height - ((int) (f3 / f))) / 2;
            i = (int) ((f2 - f3) / 2.0f);
        }
        this.A05 = i;
        A01(this, this.A0O ? this.A01 : 0);
    }

    public static final void A01(AbstractC39237Ik9 abstractC39237Ik9, int i) {
        C78333kU c78333kU;
        Throwable th;
        String str;
        String str2;
        int width;
        if (abstractC39237Ik9.A03 <= 0 || abstractC39237Ik9.A04 <= 0) {
            C78333kU.A00.A03("LmsMediaView", "mediaHeight or mediaWidth is 0, skipping setRoundedCornersFrameLayoutParams");
            return;
        }
        boolean z = abstractC39237Ik9.A0O;
        if (!z) {
            i = 0;
        }
        RoundedCornersFrameLayout roundedCornersFrameLayout = abstractC39237Ik9.A0N;
        roundedCornersFrameLayout.setCornerRadius(i);
        FrameLayout.LayoutParams layoutParamsA0J = AbstractC165627oS.A0J(roundedCornersFrameLayout);
        if (z) {
            layoutParamsA0J.gravity = 17;
            if (abstractC39237Ik9.A03 == 0 || abstractC39237Ik9.A04 == 0) {
                c78333kU = C78333kU.A00;
                th = null;
                str = "LmsMediaView";
                str2 = "mediaHeight or mediaWidth is 0, skipping adjustForMediaSize";
            } else {
                View view = abstractC39237Ik9.A08;
                if (view.getHeight() == 0 || view.getWidth() == 0) {
                    c78333kU = C78333kU.A00;
                    th = null;
                    str = "LmsMediaView";
                    str2 = "containerHeight or containerWidth is 0, skipping adjustForMediaSize";
                } else {
                    int height = view.getHeight();
                    width = view.getWidth();
                    float f = abstractC39237Ik9.A04 / abstractC39237Ik9.A03;
                    float f2 = width;
                    float f3 = f2 / height;
                    float f4 = f2 / f;
                    if (f > f3) {
                        int i2 = (int) f4;
                        abstractC39237Ik9.A00 = (height - i2) / 2;
                        ((ViewGroup.LayoutParams) layoutParamsA0J).height = i2;
                    } else {
                        width = (int) f4;
                        abstractC39237Ik9.A00 = abstractC39237Ik9.A05;
                        ((ViewGroup.LayoutParams) layoutParamsA0J).height = height;
                    }
                }
            }
            c78333kU.A04(str, str2, th);
            roundedCornersFrameLayout.setLayoutParams(layoutParamsA0J);
        }
        width = -1;
        ((ViewGroup.LayoutParams) layoutParamsA0J).height = -1;
        ((ViewGroup.LayoutParams) layoutParamsA0J).width = width;
        roundedCornersFrameLayout.setLayoutParams(layoutParamsA0J);
    }

    public static final void A02(AbstractC39237Ik9 abstractC39237Ik9, boolean z) {
        C38289IEz c38289IEz;
        float f = 0.0f;
        float fA03 = AbstractC36438HSt.A03(z ? 1 : 0);
        abstractC39237Ik9.A0B.setAlpha(fA03);
        abstractC39237Ik9.A0E.setAlpha(fA03);
        abstractC39237Ik9.A0F.setAlpha(fA03);
        abstractC39237Ik9.A0C.setAlpha(fA03);
        FrameLayout frameLayout = abstractC39237Ik9.A0A;
        if (z && (c38289IEz = ((C39003Ieb) abstractC39237Ik9).A04) != null && (c38289IEz.A03 != null || c38289IEz.A02 != null)) {
            f = 0.55f;
        }
        frameLayout.setAlpha(f);
    }

    public static final void A03(AbstractC39237Ik9 abstractC39237Ik9, boolean z) {
        if (z != abstractC39237Ik9.A0O) {
            abstractC39237Ik9.A0O = z;
            abstractC39237Ik9.A00();
            ZoomablePhotoMessageVitoView zoomablePhotoMessageVitoView = ((C39003Ieb) abstractC39237Ik9).A03;
            if (zoomablePhotoMessageVitoView == null) {
                C24750yX.A0O("imageView");
                throw C0RU.createAndThrow();
            }
            zoomablePhotoMessageVitoView.A01.A04.A06 = !z;
        }
    }

    public final void A04() {
        boolean z;
        int i;
        if (this.A0L.A07 != C0RG.A00) {
            z = true;
            i = 0;
            A03(this, false);
            A02(this, false);
            int i2 = (int) (this.A05 * 0.0f);
            setPadding(i2, i2, i2, i2);
        } else {
            z = false;
            A03(this, true);
            A02(this, true);
            int i3 = (int) (this.A05 * 1.0f);
            setPadding(i3, i3, i3, i3);
            i = this.A01;
        }
        A01(this, i);
        A00();
        if (!z) {
            setTranslationY(this.A00 < (((C8GR) this.A0J).A06 + this.A0L.A00) + this.A02 ? ((r1 - r2) / 2) - this.A05 : 0);
        }
        requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(2020916966);
        super.onAttachedToWindow();
        this.A0L.A08(this.A0K);
        A04();
        C0DX.A0C(-1079738218, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-24875048);
        super.onDetachedFromWindow();
        this.A0L.A09(this.A0K);
        C0DX.A0C(-969870448, iA06);
    }
}
