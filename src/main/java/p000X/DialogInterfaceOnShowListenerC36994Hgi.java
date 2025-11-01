package p000X;

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import androidx.fragment.app.Fragment;
import com.facebook.orca.R;
import com.facebook.payments.checkout.errors.dialog.PaymentsErrorActionDialog;
import com.facebook.payments.checkout.errors.model.CallToAction;
import com.facebook.payments.logging.PaymentsFlowStep;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Hgi */
/* loaded from: classes8.dex */
public final class DialogInterfaceOnShowListenerC36994Hgi implements DialogInterface.OnShowListener {

    /* renamed from: $t */
    public final int f2191$t;
    public final Object A00;

    public DialogInterfaceOnShowListenerC36994Hgi(Object obj, int i) {
        this.f2191$t = i;
        this.A00 = obj;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        Window window;
        switch (this.f2191$t) {
            case 0:
                if (dialogInterface != null && (window = ((Dialog) dialogInterface).getWindow()) != null) {
                    AbstractC37057Hhq abstractC37057Hhq = (AbstractC37057Hhq) this.A00;
                    window.setBackgroundDrawable(abstractC37057Hhq);
                    ValueAnimator valueAnimator = new ValueAnimator();
                    valueAnimator.addUpdateListener(((AbstractC36990Hge) abstractC37057Hhq).animatorListener);
                    valueAnimator.setRepeatCount(0);
                    valueAnimator.setDuration(200L);
                    float[] fArrA1Y = AbstractC36435HSq.A1Y();
                    // fill-array-data instruction
                    fArrA1Y[0] = 0.0f;
                    fArrA1Y[1] = 1.0f;
                    valueAnimator.setFloatValues(fArrA1Y);
                    AbstractC36437HSs.A1B(valueAnimator);
                    C0ID.A00(valueAnimator);
                    break;
                }
                break;
            case 1:
                AbstractC49542Gf.A03(((DialogC37896Hzm) this.A00).A0A);
                break;
            case 2:
                Function1 function1 = (Function1) this.A00;
                C24750yX.A0F(dialogInterface);
                function1.invoke(dialogInterface);
                break;
            case 3:
                PaymentsErrorActionDialog paymentsErrorActionDialog = (PaymentsErrorActionDialog) this.A00;
                paymentsErrorActionDialog.A05.A07(paymentsErrorActionDialog.A06, paymentsErrorActionDialog.A03.A08, "error_flow_step");
                paymentsErrorActionDialog.A05.A02(null, PaymentsFlowStep.A2X, paymentsErrorActionDialog.A06, paymentsErrorActionDialog.A03.A01());
                Button button = paymentsErrorActionDialog.A02.A00.A0J;
                CallToAction callToActionA00 = paymentsErrorActionDialog.A03.A00();
                Context context = paymentsErrorActionDialog.A00;
                EnumC41571rt enumC41571rt = EnumC41571rt.A01;
                C41611rx c41611rx = C41601rw.A02;
                AbstractC36436HSr.A10(context, button, enumC41571rt, c41611rx);
                button.setOnClickListener(new K08(15, button, callToActionA00, paymentsErrorActionDialog));
                CallToAction callToAction = paymentsErrorActionDialog.A03.A02;
                Button button2 = paymentsErrorActionDialog.A02.A00.A0H;
                AbstractC36436HSr.A10(paymentsErrorActionDialog.A00, button2, enumC41571rt, c41611rx);
                button2.setOnClickListener(new K08(16, button2, callToAction, paymentsErrorActionDialog));
                break;
            case 4:
                if (dialogInterface != null) {
                    C41642Jky c41642Jky = ((DialogC37024HhJ) ((InterfaceC44087Kqs) dialogInterface)).A00;
                    Button button3 = c41642Jky.A0H;
                    Button button4 = c41642Jky.A0J;
                    if (button4 != null && button3 != null) {
                        Context context2 = (Context) this.A00;
                        EnumC41571rt enumC41571rt2 = EnumC41571rt.A01;
                        C41611rx c41611rx2 = C41601rw.A02;
                        AbstractC36436HSr.A10(context2, button4, enumC41571rt2, c41611rx2);
                        AbstractC36436HSr.A10(context2, button3, EnumC41571rt.A1u, c41611rx2);
                        break;
                    }
                }
                break;
            case 5:
                C24750yX.A0K(dialogInterface, AbstractC22351AkC.A00(17));
                View viewFindViewById = ((Dialog) dialogInterface).findViewById(R.id._name_removed__res_0x7f0b0697);
                if (viewFindViewById != null) {
                    C95914eP.A04();
                    ((Fragment) this.A00).requireContext();
                    viewFindViewById.setBackgroundColor(0);
                    break;
                }
                break;
        }
    }
}
