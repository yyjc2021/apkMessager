package p000X;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.facebook.dsp.core.ColorData;
import com.facebook.media.attachment.Kaleidoscope;
import java.util.Arrays;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LDY extends FrameLayout {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public ViewPropertyAnimator A04;
    public FrameLayout A05;
    public ImageView A06;
    public C36830Hdz A07;
    public LJ1 A08;
    public NH1 A09;
    public boolean A0A;
    public float[] A0B;
    public Path A0C;
    public final float A0D;
    public final LDV A0E;
    public final ColorData A0F;
    public final ColorData A0G;
    public final MJA A0H;
    public final InterfaceC44388Kvr A0I;
    public final Function0 A0J;
    public final boolean A0K;
    public final float[] A0L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public LDY(Context context, LDV ldv, ColorData colorData, ColorData colorData2, NH1 nh1, InterfaceC44388Kvr interfaceC44388Kvr, Function0 function0, float[] fArr, float f, boolean z) {
        boolean z2;
        int iA00;
        super(context);
        C24750yX.A0G(colorData, 7);
        C24750yX.A0G(colorData2, 8);
        this.A0I = interfaceC44388Kvr;
        this.A0E = ldv;
        this.A09 = nh1;
        this.A0L = fArr;
        this.A0D = f;
        this.A0G = colorData;
        this.A0F = colorData2;
        this.A0K = z;
        this.A0J = function0;
        this.A0H = nh1.A0B;
        if (nh1.A0G.Aq3()) {
            A04(context, this);
        } else {
            A03(context, this);
        }
        NH1 nh12 = this.A09;
        if (z) {
            z2 = nh12.A0R ? false : true;
        }
        if (this.A0H == MJA.A06) {
            iA00 = C36830Hdz.A00(interfaceC44388Kvr.BWL(), false);
        } else {
            iA00 = AbstractC44812L6r.A00(this.A0F, interfaceC44388Kvr);
            if (z2) {
                float[] fArr2 = this.A0B;
                if (fArr2 == null) {
                    C24750yX.A0O("cornerRadii");
                    throw C0RU.createAndThrow();
                }
                C36830Hdz c36830Hdz = new C36830Hdz(context, fArr2, this.A0D, iA00);
                this.A07 = c36830Hdz;
                c36830Hdz.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                addView(this.A07);
            }
            NH1 nh13 = this.A09;
            ColorData colorData3 = nh13.A07;
            if (colorData3 != null) {
                iA00 = nh13.A0H.A00(context) ? colorData3.A00 : colorData3.A01;
            }
        }
        setBackground(A00(iA00));
        ImageView imageView = new ImageView(context);
        this.A06 = imageView;
        imageView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        ImageView imageView2 = this.A06;
        if (imageView2 != null) {
            imageView2.setScaleType(ImageView.ScaleType.FIT_XY);
        }
        ImageView imageView3 = this.A06;
        if (imageView3 != null) {
            imageView3.setVisibility(8);
        }
        addView(this.A06);
        ColorData colorData4 = nh12.A04;
        FrameLayout frameLayout = new FrameLayout(context);
        this.A05 = frameLayout;
        addView(frameLayout);
        if (colorData4 != null) {
            int iA002 = AbstractC44812L6r.A00(colorData4, interfaceC44388Kvr);
            this.A00 = iA002;
            FrameLayout frameLayout2 = this.A05;
            if (frameLayout2 != null) {
                frameLayout2.setForeground(new ColorDrawable(iA002));
            }
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
        marginLayoutParams.setMargins(0, this.A01, 0, 0);
        addView(ldv, marginLayoutParams);
        if (this.A0A) {
            A02(context, this);
        }
        int iA003 = AbstractC44812L6r.A00(this.A0G, this.A0I);
        this.A03 = iA003;
        this.A02 = Color.alpha(iA003);
        setForeground(null);
    }

    private final C36823Hdr A00(int i) {
        C36823Hdr c36823Hdr = new C36823Hdr();
        Paint paint = c36823Hdr.A01;
        if (i != paint.getColor()) {
            paint.setColor(i);
            c36823Hdr.invalidateSelf();
        }
        float[] fArr = this.A0B;
        if (fArr == null) {
            C24750yX.A0O("cornerRadii");
            throw C0RU.createAndThrow();
        }
        float f = fArr[0];
        float f2 = fArr[2];
        float f3 = fArr[4];
        float f4 = fArr[6];
        float[] fArr2 = c36823Hdr.A04;
        fArr2[0] = f;
        int i2 = 1;
        fArr2[1] = f;
        fArr2[2] = f2;
        fArr2[3] = f2;
        fArr2[4] = f3;
        fArr2[5] = f3;
        fArr2[6] = f4;
        fArr2[7] = f4;
        c36823Hdr.A00 = true;
        int length = fArr2.length;
        while (true) {
            if (i2 >= length) {
                break;
            }
            float f5 = fArr2[i2];
            if (Float.compare(f, f5) != 0) {
                c36823Hdr.A00 = false;
                Path path = c36823Hdr.A02;
                path.reset();
                path.addRoundRect(c36823Hdr.A03, fArr2, Path.Direction.CW);
                break;
            }
            i2++;
            f = f5;
        }
        c36823Hdr.invalidateSelf();
        return c36823Hdr;
    }

    private final void A01() {
        LJ1 lj1 = this.A08;
        if (lj1 != null) {
            lj1.setX((getWidth() / 2.0f) - (lj1.A02 / 2));
            lj1.setY(lj1.A01);
        }
    }

    public static final void A02(Context context, LDY ldy) {
        int i;
        InterfaceC44388Kvr interfaceC44388Kvr = ldy.A0I;
        NH1 nh1 = ldy.A09;
        Function0 function0 = ldy.A0J;
        C18P.A1I(interfaceC44388Kvr, nh1);
        Float f = nh1.A0J;
        float fFloatValue = ((f != null ? f.floatValue() : 0.0f) / AbstractC36438HSt.A05(context)) + 6.0f;
        boolean zBWL = interfaceC44388Kvr.BWL();
        Integer numValueOf = null;
        ColorData colorData = nh1.A06;
        if (zBWL) {
            if (colorData != null) {
                i = colorData.A00;
                numValueOf = Integer.valueOf(i);
            }
        } else if (colorData != null) {
            i = colorData.A01;
            numValueOf = Integer.valueOf(i);
        }
        LJ1 lj1 = new LJ1(context);
        lj1.A03 = interfaceC44388Kvr;
        lj1.A04 = numValueOf;
        lj1.A00 = 2.0f;
        lj1.A05 = function0;
        lj1.A02 = (int) AbstractC36836He5.A00(context, 36.0f);
        AbstractC36836He5.A00(context, 4.0f);
        lj1.A01 = (int) AbstractC36836He5.A00(context, fFloatValue);
        Integer num = lj1.A04;
        int iIntValue = num != null ? num.intValue() : AbstractC47119Mcf.A00(context, SXB.A0C, lj1.A03);
        C36823Hdr c36823Hdr = new C36823Hdr();
        Paint paint = c36823Hdr.A01;
        if (iIntValue != paint.getColor()) {
            paint.setColor(iIntValue);
            c36823Hdr.invalidateSelf();
        }
        Arrays.fill(c36823Hdr.A04, (int) AbstractC36836He5.A00(context, lj1.A00));
        c36823Hdr.A00 = true;
        c36823Hdr.invalidateSelf();
        lj1.setBackground(c36823Hdr);
        lj1.setClickable(true);
        lj1.setFocusable(true);
        AbstractC165607oQ.A1E(context, lj1, R.string.cancel);
        lj1.setImportantForAccessibility(1);
        lj1.setOnClickListener(new ViewOnClickListenerC48816NbT(context, lj1, 0));
        lj1.setOnKeyListener(new ViewOnKeyListenerC34512Gak(lj1, 0));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ldy.addView(lj1, new FrameLayout.LayoutParams((int) AbstractC36836He5.A00(context, 36.0f), (int) AbstractC36836He5.A00(context, 4.0f)));
        ldy.A08 = lj1;
        ldy.A01();
    }

    public static final void A03(Context context, LDY ldy) {
        ldy.A0B = ldy.A0L;
        NH1 nh1 = ldy.A09;
        ldy.A0A = !nh1.A03();
        MI1 mi1 = nh1.A08;
        float f = mi1.layoutTopMargin;
        float f2 = mi1.headerTopMargin;
        ldy.A01 = (int) AbstractC36836He5.A00(context, f);
        ldy.A0E.A00 = (int) AbstractC36836He5.A00(context, f2);
    }

    public static final void A04(Context context, LDY ldy) {
        ldy.A0B = AbstractC36863HeY.A00(0.0f);
        MI1 mi1 = ldy.A09.A08;
        float f = mi1.layoutTopMargin;
        float f2 = mi1.headerTopMargin;
        ldy.A01 = (int) AbstractC36836He5.A00(context, f);
        ldy.A0E.A00 = (int) AbstractC36836He5.A00(context, f2);
    }

    public static final void A05(LDY ldy) {
        int iA00;
        if (ldy.A0H == MJA.A06) {
            iA00 = C36830Hdz.A00(ldy.A0I.BWL(), false);
        } else {
            iA00 = AbstractC44812L6r.A00(ldy.A0F, ldy.A0I);
            if (ldy.A0K && !ldy.A09.A0R) {
                int iIndexOfChild = ldy.indexOfChild(ldy.A07);
                ldy.removeView(ldy.A07);
                C36830Hdz c36830Hdz = ldy.A07;
                int visibility = c36830Hdz != null ? c36830Hdz.getVisibility() : 0;
                Context context = ldy.getContext();
                float[] fArr = ldy.A0B;
                if (fArr == null) {
                    C24750yX.A0O("cornerRadii");
                    throw C0RU.createAndThrow();
                }
                ldy.A07 = new C36830Hdz(context, fArr, ldy.A0D, iA00);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                C36830Hdz c36830Hdz2 = ldy.A07;
                if (c36830Hdz2 != null) {
                    c36830Hdz2.setVisibility(visibility);
                }
                ldy.addView(ldy.A07, iIndexOfChild, layoutParams);
            }
            NH1 nh1 = ldy.A09;
            ColorData colorData = nh1.A07;
            if (colorData != null) {
                iA00 = nh1.A0H.A00(AbstractC93734aB.A0B(ldy)) ? colorData.A00 : colorData.A01;
            }
        }
        ldy.setBackground(ldy.A00(iA00));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        Path path = this.A0C;
        if (path != null) {
            canvas.clipPath(path);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int i3 = Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
        int size2 = View.MeasureSpec.getSize(i2);
        if (this.A09.A0G.BP5()) {
            i3 = Integer.MIN_VALUE;
        }
        super.onMeasure(iMakeMeasureSpec, View.MeasureSpec.makeMeasureSpec(size2, i3));
        LDV ldv = this.A0E;
        int measuredWidth = ldv.getMeasuredWidth();
        int measuredHeight = ldv.getMeasuredHeight() + this.A01;
        C36830Hdz c36830Hdz = this.A07;
        if (c36830Hdz != null) {
            c36830Hdz.A01(measuredWidth, measuredHeight);
        }
        setMeasuredDimension(measuredWidth, measuredHeight);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(1261076417);
        super.onSizeChanged(i, i2, i3, i4);
        if (this.A09.A08 != MI1.A05) {
            Path path = this.A0C;
            if (path == null) {
                path = new Path();
            }
            path.reset();
            RectF rectF = new RectF(0.0f, 0.0f, i, i2);
            float[] fArr = this.A0B;
            if (fArr == null) {
                C24750yX.A0O("cornerRadii");
                throw C0RU.createAndThrow();
            }
            path.addRoundRect(rectF, fArr, Path.Direction.CW);
            this.A0C = path;
        }
        if (this.A08 != null) {
            A01();
        }
        C0DX.A0C(1250406352, iA06);
    }
}
