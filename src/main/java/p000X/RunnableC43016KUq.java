package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.photos.editing.layer.TextLayer;

/* renamed from: X.KUq, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43016KUq implements Runnable {
    public static final String __redex_internal_original_name = "MessengerLiteCameraController$ARControllerDelegate$onEnterTextEditMode$1";
    public final /* synthetic */ C41793Jng A00;
    public final /* synthetic */ String A01;

    public RunnableC43016KUq(C41793Jng c41793Jng, String str) {
        this.A00 = c41793Jng;
        this.A01 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C41976Jt4 c41976Jt4;
        JNE jne = this.A00.A0U;
        if (jne != null) {
            String str = this.A01;
            JND jnd = jne.A00.A01;
            if (jnd == null || (c41976Jt4 = ((AbstractC37789HxV) jnd.A00).A02) == null) {
                return;
            }
            C42349K4c c42349K4c = c41976Jt4.A00;
            CallerContext callerContext = C42349K4c.A1j;
            c42349K4c.A1L.D9g();
            C42041JuR c42041JuR = c42349K4c.A11;
            EnumC39851Ivw enumC39851Ivw = c42041JuR.A0s;
            EnumC39851Ivw enumC39851Ivw2 = EnumC39851Ivw.A0G;
            if (enumC39851Ivw == enumC39851Ivw2) {
                C42041JuR.A0H(c42041JuR, EnumC39851Ivw.A0I);
                return;
            }
            c42041JuR.A0s = enumC39851Ivw2;
            TextLayer textLayer = new TextLayer();
            textLayer.A0C(str);
            textLayer.A03(true);
            c42041JuR.A0n.A05(textLayer);
            c42041JuR.A0r = textLayer;
            C42041JuR.A0I(c42041JuR, enumC39851Ivw);
        }
    }
}
