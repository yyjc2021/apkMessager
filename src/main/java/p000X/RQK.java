package p000X;

import com.facebook.cameracore.mediapipeline.services.uicontrol.SliderConfiguration;

/* loaded from: classes10.dex */
public final class RQK implements Runnable {
    public static final String __redex_internal_original_name = "UIControlServiceCommonDelegate$5";
    public final /* synthetic */ SliderConfiguration A00;
    public final /* synthetic */ R3V A01;

    public RQK(SliderConfiguration sliderConfiguration, R3V r3v) {
        this.A01 = r3v;
        this.A00 = sliderConfiguration;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A01.A03.CUu(this.A00);
    }
}
