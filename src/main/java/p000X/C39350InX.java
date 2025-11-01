package p000X;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.AbsSeekBar;
import android.widget.SeekBar;

/* renamed from: X.InX, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39350InX extends AbstractC22836AsU {
    public C39350InX(C118825ig c118825ig, HTZ htz) {
        super(c118825ig, htz);
    }

    @Override // p000X.AbstractC22836AsU
    public /* bridge */ /* synthetic */ View A0O(Context context) {
        return new SeekBar(context);
    }

    @Override // p000X.AbstractC22836AsU
    public /* bridge */ /* synthetic */ Object A0Q(View view, C118825ig c118825ig, HTZ htz, Object obj) {
        GradientDrawable gradientDrawableA09;
        SeekBar seekBar = (SeekBar) view;
        C40240J6d c40240J6d = (C40240J6d) HYL.A06(htz, c118825ig);
        if (c40240J6d == null) {
            throw AnonymousClass001.A0T("SliderController is null even though a controller is defined");
        }
        c40240J6d.A0D = seekBar;
        seekBar.setIndeterminate(false);
        seekBar.setMin(0);
        seekBar.setEnabled(htz.getBoolean(50, true));
        seekBar.setMax(Integer.MAX_VALUE);
        seekBar.setProgress(c40240J6d.A02);
        if (htz.A0L(40)) {
            seekBar.setProgress((int) (htz.Ap7(40, 0.0f) * 2.1474836E9f));
        } else if (!c40240J6d.A0G) {
            seekBar.setProgress(c40240J6d.A00);
            c40240J6d.A0G = true;
        }
        InterfaceC44543KyP interfaceC44543KyPA0C = htz.A0C();
        InterfaceC44543KyP interfaceC44543KyPAnO = htz.AnO(42);
        InterfaceC44543KyP interfaceC44543KyPAnO2 = htz.AnO(41);
        if (c40240J6d.A09 == null) {
            c40240J6d.A09 = seekBar.getThumb();
            LayerDrawable layerDrawable = (LayerDrawable) seekBar.getProgressDrawable();
            if (layerDrawable == null) {
                throw AnonymousClass001.A0P("Track drawable is null");
            }
            c40240J6d.A0A = AbstractC41940Js7.A00(layerDrawable.findDrawableByLayerId(R.id.background));
            c40240J6d.A0B = AbstractC41940Js7.A00(layerDrawable.findDrawableByLayerId(R.id.progress));
            c40240J6d.A0C = AbstractC41940Js7.A00(layerDrawable.findDrawableByLayerId(R.id.secondaryProgress));
            Context context = c118825ig.A00;
            DisplayMetrics displayMetricsA08 = C18O.A08(context);
            Resources.Theme theme = context.getTheme();
            c40240J6d.A04 = AbstractC36435HSq.A0A(18.0f, displayMetricsA08.densityDpi / 160.0f);
            c40240J6d.A03 = AbstractC36439HSu.A04(theme, R.attr.colorControlActivated, -16776961);
            c40240J6d.A06 = AbstractC36435HSq.A0A(2.0f, displayMetricsA08.densityDpi / 160.0f);
            c40240J6d.A05 = AbstractC36439HSu.A04(theme, R.attr.colorControlActivated, -16776961);
            c40240J6d.A07 = AbstractC36439HSu.A04(theme, R.attr.colorControlNormal, -7829368);
            int i = c40240J6d.A04;
            int i2 = c40240J6d.A03;
            GradientDrawable gradientDrawableA092 = AbstractC22355AkG.A09(1);
            gradientDrawableA092.setSize(i, i);
            gradientDrawableA092.setColor(i2);
            seekBar.setThumb(gradientDrawableA092);
            seekBar.setThumbOffset(0);
            AbstractC41940Js7.A02(c40240J6d, c40240J6d.A06);
            int i3 = c40240J6d.A05;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            GradientDrawable gradientDrawable = c40240J6d.A0B;
            if (gradientDrawable != null) {
                AbstractC165617oR.A10(mode, gradientDrawable, i3);
            }
            int i4 = c40240J6d.A07;
            GradientDrawable gradientDrawable2 = c40240J6d.A0A;
            if (gradientDrawable2 != null) {
                AbstractC165617oR.A10(mode, gradientDrawable2, i4);
            }
        }
        HTZ htzB0l = htz.B0l(43);
        int iA00 = htzB0l != null ? AbstractC36660Hb9.A00(c118825ig, htzB0l, 0) : c40240J6d.A05;
        HTZ htzB0l2 = htz.B0l(48);
        int iA002 = htzB0l2 != null ? AbstractC36660Hb9.A00(c118825ig, htzB0l2, 0) : c40240J6d.A07;
        int iA003 = (int) AbstractC36540HXt.A00(htz, c40240J6d.A06, 46);
        if (iA003 != c40240J6d.A06) {
            AbstractC41940Js7.A02(c40240J6d, iA003);
        }
        if (iA00 != c40240J6d.A05) {
            PorterDuff.Mode mode2 = PorterDuff.Mode.SRC;
            GradientDrawable gradientDrawable3 = c40240J6d.A0B;
            if (gradientDrawable3 != null) {
                AbstractC165617oR.A10(mode2, gradientDrawable3, iA00);
            }
        }
        if (iA002 != c40240J6d.A07) {
            PorterDuff.Mode mode3 = PorterDuff.Mode.SRC;
            GradientDrawable gradientDrawable4 = c40240J6d.A0A;
            if (gradientDrawable4 != null) {
                AbstractC165617oR.A10(mode3, gradientDrawable4, iA002);
            }
        }
        int iA004 = (int) AbstractC36540HXt.A00(htz, c40240J6d.A04, 45);
        HTZ htzB0l3 = htz.B0l(44);
        int iA005 = htzB0l3 != null ? AbstractC36660Hb9.A00(c118825ig, htzB0l3, 0) : c40240J6d.A03;
        if (iA004 != c40240J6d.A01) {
            gradientDrawableA09 = AbstractC22355AkG.A09(1);
            gradientDrawableA09.setSize(iA004, iA004);
        } else {
            gradientDrawableA09 = (GradientDrawable) seekBar.getThumb();
        }
        gradientDrawableA09.setColor(iA005);
        seekBar.setThumb(gradientDrawableA09);
        seekBar.setThumbOffset(0);
        c40240J6d.A01 = iA004;
        seekBar.setSplitTrack(false);
        seekBar.setPadding(0, 0, 0, 0);
        seekBar.refreshDrawableState();
        if (interfaceC44543KyPA0C == null && interfaceC44543KyPAnO == null && interfaceC44543KyPAnO2 == null) {
            c40240J6d.A0F = null;
            c40240J6d.A0E = null;
            return null;
        }
        c40240J6d.A0F = htz;
        c40240J6d.A0E = c118825ig;
        seekBar.setOnSeekBarChangeListener(new C42272K1d(this, c40240J6d, c118825ig, htz, interfaceC44543KyPAnO, interfaceC44543KyPAnO2));
        return null;
    }

    @Override // p000X.AbstractC22836AsU
    public /* bridge */ /* synthetic */ void A0R(View view, C118825ig c118825ig, HTZ htz) {
        AbsSeekBar absSeekBar = (AbsSeekBar) view;
        C40240J6d c40240J6d = (C40240J6d) HYL.A06(htz, c118825ig);
        if (c40240J6d == null) {
            throw AnonymousClass001.A0T("SliderController is null even though a controller is defined");
        }
        absSeekBar.setThumb(c40240J6d.A09);
        c40240J6d.A0E = null;
        c40240J6d.A0F = null;
        c40240J6d.A08 = 0;
        c40240J6d.A04 = 0;
        c40240J6d.A01 = 0;
        c40240J6d.A03 = 0;
        c40240J6d.A06 = 0;
        c40240J6d.A05 = 0;
        c40240J6d.A07 = 0;
        c40240J6d.A09 = null;
        c40240J6d.A0A = null;
        c40240J6d.A0B = null;
        c40240J6d.A0C = null;
        c40240J6d.A0D = null;
    }

    @Override // p000X.AbstractC22836AsU
    public /* bridge */ /* synthetic */ void A0S(View view, C118825ig c118825ig, HTZ htz, Object obj) {
        SeekBar seekBar = (SeekBar) view;
        C40240J6d c40240J6d = (C40240J6d) HYL.A06(htz, c118825ig);
        if (c40240J6d == null) {
            throw AnonymousClass001.A0T("SliderController is null even though a controller is defined");
        }
        AbstractC41940Js7.A00.removeMessages(0, c40240J6d);
        seekBar.setOnSeekBarChangeListener(null);
        c40240J6d.A02 = seekBar.getProgress();
        c40240J6d.A0D = null;
        seekBar.setProgress(0);
        seekBar.setEnabled(true);
        GradientDrawable gradientDrawable = c40240J6d.A0A;
        if (gradientDrawable != null && c40240J6d.A0B != null && c40240J6d.A0C != null) {
            gradientDrawable.clearColorFilter();
            c40240J6d.A0B.clearColorFilter();
            c40240J6d.A0C.clearColorFilter();
        }
        AbstractC41940Js7.A02(c40240J6d, c40240J6d.A06);
        seekBar.setMin(0);
        seekBar.setMax(0);
    }

    @Override // p000X.C4E5
    public /* bridge */ /* synthetic */ Object AJp(Context context) {
        return new SeekBar(context);
    }
}
