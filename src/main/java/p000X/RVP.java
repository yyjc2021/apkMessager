package p000X;

import com.facebook.videolite.transcoder.base.composition.MediaEffect;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RVP implements Runnable {
    public static final String __redex_internal_original_name = "ARFrameLiteRenderer$addEffect$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ MediaEffect A01;
    public final /* synthetic */ RBR A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;

    public RVP(MediaEffect mediaEffect, RBR rbr, String str, String str2, int i) {
        this.A01 = mediaEffect;
        this.A02 = rbr;
        this.A03 = str;
        this.A04 = str2;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaEffect mediaEffect = this.A01;
        if (mediaEffect instanceof P6O) {
            InterfaceC56156Rwv interfaceC56156Rwv = ((P6O) mediaEffect).A01;
            if (interfaceC56156Rwv instanceof InterfaceC55803Rpx) {
                C24750yX.A0K(interfaceC56156Rwv, "null cannot be cast to non-null type com.facebook.onecamera.components.mediapipeline.mediagraph.interfaces.MediaGraphForLayout");
                if (((InterfaceC55803Rpx) interfaceC56156Rwv).BYi()) {
                    return;
                }
            }
        }
        InterfaceC56156Rwv interfaceC56156Rwv2 = ((C51665OxI) this.A02.A0A).A07.A00;
        if (interfaceC56156Rwv2 instanceof InterfaceC56155Rwu) {
            InterfaceC56155Rwu interfaceC56155Rwu = (InterfaceC56155Rwu) interfaceC56156Rwv2;
            String str = this.A03;
            String str2 = this.A04;
            interfaceC56155Rwu.A5j(mediaEffect, str, str2);
            C52551PpK c52551PpK = new C52551PpK();
            c52551PpK.A00 = str;
            c52551PpK.A01 = str2;
            c52551PpK.A02 = AbstractC93734aB.A1C(interfaceC56155Rwu);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (mediaEffect instanceof P6W) {
                return;
            }
            mediaEffect.A02.add(c52551PpK);
        }
    }
}
