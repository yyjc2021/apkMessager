package p000X;

import com.facebook.cameracore.mediapipeline.services.uicontrol.OnPickerItemSelectedListener;

/* loaded from: classes10.dex */
public final class RQM implements Runnable {
    public static final String __redex_internal_original_name = "UIControlServiceCommonDelegate$8";
    public final /* synthetic */ OnPickerItemSelectedListener A00;
    public final /* synthetic */ R3V A01;

    public RQM(OnPickerItemSelectedListener onPickerItemSelectedListener, R3V r3v) {
        this.A01 = r3v;
        this.A00 = onPickerItemSelectedListener;
    }

    @Override // java.lang.Runnable
    public void run() {
        R3V r3v = this.A01;
        r3v.A01.CK2(this.A00, r3v.A05);
    }
}
