package p000X;

import com.facebook.common.callercontext.CallerContext;

/* loaded from: classes7.dex */
public final class HBI implements Runnable {
    public static final String __redex_internal_original_name = "ThreadViewVideoAttachmentView$maybeEndVideoCloseAnimationAndExit$viewRemovalRunnable$1";
    public final /* synthetic */ C138126dU A00;

    public HBI(C138126dU c138126dU) {
        this.A00 = c138126dU;
    }

    @Override // java.lang.Runnable
    public final void run() throws NumberFormatException {
        C138126dU c138126dU = this.A00;
        CallerContext callerContext = C138126dU.A1h;
        C39187IiC c39187IiC = c138126dU.A13;
        if (c39187IiC != null) {
            c39187IiC.setClickable(false);
        }
        AbstractC93754aD.A17(c138126dU.A09);
        ViewOnClickListenerC34501GaZ viewOnClickListenerC34501GaZ = c138126dU.A12;
        if (viewOnClickListenerC34501GaZ != null) {
            viewOnClickListenerC34501GaZ.A01();
        }
        C138126dU.A0L(c138126dU, false);
        c138126dU.A0Z(false);
        C113475Ty c113475Ty = c138126dU.A0v;
        if (c113475Ty == null) {
            C24750yX.A0O("fullScreenSpring");
            throw C0RU.createAndThrow();
        }
        c113475Ty.A07(0.0d);
    }
}
