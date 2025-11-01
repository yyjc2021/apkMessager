package p000X;

import com.facebook.videolite.transcoder.base.composition.MediaEffect;

/* loaded from: classes10.dex */
public final class RV2 implements Runnable {
    public static final String __redex_internal_original_name = "ARFrameLiteRenderer$removeEffect$1";
    public final /* synthetic */ MediaEffect A00;
    public final /* synthetic */ RBR A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;

    public RV2(MediaEffect mediaEffect, RBR rbr, String str, String str2) {
        this.A00 = mediaEffect;
        this.A01 = rbr;
        this.A02 = str;
        this.A03 = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaEffect mediaEffect = this.A00;
        if (mediaEffect instanceof P6O) {
            InterfaceC56156Rwv interfaceC56156Rwv = ((P6O) mediaEffect).A01;
            if (interfaceC56156Rwv instanceof InterfaceC55803Rpx) {
                C24750yX.A0K(interfaceC56156Rwv, "null cannot be cast to non-null type com.facebook.onecamera.components.mediapipeline.mediagraph.interfaces.MediaGraphForLayout");
                if (((InterfaceC55803Rpx) interfaceC56156Rwv).BYi()) {
                    return;
                }
            }
        }
        InterfaceC56156Rwv interfaceC56156Rwv2 = ((C51665OxI) this.A01.A0A).A07.A00;
        if (interfaceC56156Rwv2 instanceof InterfaceC56155Rwu) {
            ((InterfaceC56155Rwu) interfaceC56156Rwv2).CoX(mediaEffect, this.A02, this.A03);
        }
    }
}
