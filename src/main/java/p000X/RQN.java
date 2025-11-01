package p000X;

import com.facebook.cameracore.mediapipeline.services.uicontrol.PickerConfiguration;

/* loaded from: classes10.dex */
public final class RQN implements Runnable {
    public static final String __redex_internal_original_name = "UIControlServiceCommonDelegate$9";
    public final /* synthetic */ PickerConfiguration A00;
    public final /* synthetic */ R3V A01;

    public RQN(PickerConfiguration pickerConfiguration, R3V r3v) {
        this.A01 = r3v;
        this.A00 = pickerConfiguration;
    }

    @Override // java.lang.Runnable
    public void run() {
        R3V r3v = this.A01;
        r3v.A01.CJx(this.A00, r3v.A05);
    }
}
