package p000X;

import com.facebook.cameracore.mediapipeline.services.uicontrol.OnAdjustableValueChangedListener;

/* loaded from: classes10.dex */
public final class RQJ implements Runnable {
    public static final String __redex_internal_original_name = "UIControlServiceCommonDelegate$4";
    public final /* synthetic */ OnAdjustableValueChangedListener A00;
    public final /* synthetic */ R3V A01;

    public RQJ(OnAdjustableValueChangedListener onAdjustableValueChangedListener, R3V r3v) {
        this.A01 = r3v;
        this.A00 = onAdjustableValueChangedListener;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A01.A03.C36(this.A00);
    }
}
