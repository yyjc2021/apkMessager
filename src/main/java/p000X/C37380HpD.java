package p000X;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import androidx.appcompat.widget.AppCompatSeekBar;
import com.facebook.orca.R$drawable.C01903;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.HpD, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37380HpD extends AppCompatSeekBar {
    public static final int A00(Context context, int i) {
        return C09670Ly.A01(i * (C18O.A08(context).densityDpi / 160.0f));
    }

    private final void A01(Context context, LayerDrawable layerDrawable, int i) {
        if (layerDrawable.getNumberOfLayers() < 2) {
            C18960nH.A0E("ParametricSlider", "Thumb drawable must have at least 2 layers, if the drawable has changed, please update this section that applies thumb border width to thumb drawable");
            return;
        }
        Drawable drawable = layerDrawable.getDrawable(0);
        C24750yX.A0K(drawable, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        Drawable drawable2 = layerDrawable.getDrawable(1);
        C24750yX.A0K(drawable2, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        ((GradientDrawable) drawable).setThickness(A00(context, i));
        ((GradientDrawable) drawable2).setThickness(C09670Ly.A01((i - 0.2f) * (C18O.A08(context).densityDpi / 160.0f)));
    }

    public final void A02(JRD jrd, int i) {
        List list;
        setSplitTrack(false);
        Context context = getContext();
        setThumb(context.getDrawable(C01903.parametric_slider_thumb));
        jrd.A00 = getThumb();
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC42266K0x(this, jrd, i));
        JAU jau = jrd.A02;
        if (jau != null && (list = jau.A04) != null) {
            A03(list);
        }
        JAU jau2 = jrd.A02;
        if (jau2 != null) {
            int i2 = jau2.A01;
            if (Build.VERSION.SDK_INT >= 29) {
                Drawable thumb = getThumb();
                C24750yX.A0K(thumb, AbstractC165597oP.A00(210));
                A01(context, (LayerDrawable) thumb, i2);
            }
        }
    }

    public final void A03(List list) {
        setBackground(null);
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AnonymousClass001.A1J(arrayListA0t, Color.parseColor(AbstractC10760Rg.A0N(AnonymousClass001.A0h(it), '#')));
        }
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, AbstractC12100Xa.A18(arrayListA0t));
        gradientDrawable.setCornerRadius(100.0f);
        setProgressDrawable(gradientDrawable);
        setThumbOffset(A00(AbstractC93734aB.A0B(this), 10));
    }
}
