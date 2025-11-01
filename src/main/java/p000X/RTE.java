package p000X;

import com.facebook.cameracore.mediapipeline.services.uicontrol.RawEditableTextListener;

/* loaded from: classes10.dex */
public final class RTE implements Runnable {
    public static final String __redex_internal_original_name = "UIControlServiceCommonDelegate$2";
    public final /* synthetic */ RawEditableTextListener A00;
    public final /* synthetic */ R3V A01;
    public final /* synthetic */ String A02;

    public RTE(RawEditableTextListener rawEditableTextListener, R3V r3v, String str) {
        this.A01 = r3v;
        this.A02 = str;
        this.A00 = rawEditableTextListener;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A01.A02.C35(this.A02, this.A00);
    }
}
