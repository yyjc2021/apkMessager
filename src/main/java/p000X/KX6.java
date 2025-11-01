package p000X;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.widget.SeekBar;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KX6 implements Runnable {
    public static final String __redex_internal_original_name = "SeekBarBasePlugin$updateProgressDrawableWithScrubberDots$1";
    public final /* synthetic */ SeekBar A00;
    public final /* synthetic */ AbstractC39178Ihz A01;
    public final /* synthetic */ float[] A02;

    public KX6(SeekBar seekBar, AbstractC39178Ihz abstractC39178Ihz, float[] fArr) {
        this.A00 = seekBar;
        this.A01 = abstractC39178Ihz;
        this.A02 = fArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SeekBar seekBar = this.A00;
        Drawable progressDrawable = seekBar.getProgressDrawable();
        if (progressDrawable instanceof LayerDrawable) {
            LayerDrawable layerDrawable = (LayerDrawable) progressDrawable;
            Rect rectCopyBounds = layerDrawable.copyBounds();
            C24750yX.A0C(rectCopyBounds);
            AbstractC39178Ihz abstractC39178Ihz = this.A01;
            C273418w.A0G(abstractC39178Ihz.A0H);
            float[] fArr = this.A02;
            Context context = abstractC39178Ihz.getContext();
            C273418w.A0G(abstractC39178Ihz.A0I);
            int iA03 = AbstractC22353AkE.A03(context, EnumC41571rt.A2T);
            int i = abstractC39178Ihz.A03;
            C24750yX.A0G(fArr, 1);
            int numberOfLayers = layerDrawable.getNumberOfLayers();
            ArrayList arrayListA0u = AnonymousClass001.A0u(numberOfLayers + 1);
            C37062Hhv c37062Hhv = null;
            for (int i2 = 0; i2 < numberOfLayers; i2++) {
                if (layerDrawable.getId(i2) != -1) {
                    Drawable drawable = layerDrawable.getDrawable(i2);
                    C24750yX.A0C(drawable);
                    arrayListA0u.add(drawable);
                    if (layerDrawable.getId(i2) == 16908301) {
                        ColorDrawable colorDrawableA06 = AbstractC22352AkD.A06(iA03);
                        c37062Hhv = new C37062Hhv();
                        c37062Hhv.A01 = colorDrawableA06;
                        c37062Hhv.A00 = 6;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c37062Hhv.A00 = i;
                        c37062Hhv.A02 = fArr;
                        c37062Hhv.invalidateSelf();
                        arrayListA0u.add(c37062Hhv);
                    }
                }
            }
            LayerDrawable layerDrawable2 = new LayerDrawable((Drawable[]) arrayListA0u.toArray(new Drawable[0]));
            int numberOfLayers2 = layerDrawable2.getNumberOfLayers() - 1;
            for (int i3 = 0; i3 < numberOfLayers2; i3++) {
                layerDrawable2.setId(i3, layerDrawable.getId(i3));
            }
            if (c37062Hhv != null && fArr.length != 0) {
                int[] iArrA1Z = AbstractC36435HSq.A1Z();
                // fill-array-data instruction
                iArrA1Z[0] = 0;
                iArrA1Z[1] = 255;
                ObjectAnimator duration = ObjectAnimator.ofInt(c37062Hhv, "alpha", iArrA1Z).setDuration(JCN.A00(C0RG.A0N));
                C24750yX.A0C(duration);
                C0ID.A00(duration);
            }
            seekBar.setProgressDrawable(layerDrawable2);
            layerDrawable2.setBounds(rectCopyBounds);
        }
    }
}
