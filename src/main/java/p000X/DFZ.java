package p000X;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.view.Choreographer;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.facebook.resources.compat.RedexResourcesCompat;
import com.mapbox.mapboxsdk.constants.MapboxConstants;

/* loaded from: classes6.dex */
public final class DFZ implements View.OnTouchListener {
    public Integer A00;
    public final View A01;
    public final C09Z A02;
    public final Context A03;
    public final GestureDetector A04;
    public final C175438Gx A05;

    public DFZ(Context context, View view, C09Z c09z) {
        boolean zA1a = AbstractC22357AkI.A1a(view);
        this.A03 = context;
        this.A02 = c09z;
        this.A01 = view;
        this.A00 = C0RG.A0N;
        C175438Gx c175438GxA00 = new C175428Gw(new C175418Gv(Choreographer.getInstance())).A00();
        c175438GxA00.A06 = zA1a;
        this.A05 = c175438GxA00;
        c175438GxA00.A05(new CEK(this, 0));
        this.A04 = new GestureDetector(context, new C23041Avu(AbstractC93764aE.A08(context), this));
    }

    private final int A00() {
        FragmentActivity activity = this.A02.getActivity();
        if (activity == null) {
            return 0;
        }
        Resources resources = activity.getResources();
        int identifier = RedexResourcesCompat.getIdentifier(resources, C18M.A00(101), "dimen", "android");
        return (identifier > 0 ? resources.getDimensionPixelSize(identifier) : MapboxConstants.ANIMATION_DURATION_SHORT) + this.A01.getHeight();
    }

    public static final void A01(DFZ dfz, double d) {
        double dA00;
        float translationY = dfz.A01.getTranslationY();
        C175438Gx c175438Gx = dfz.A05;
        c175438Gx.A01(translationY);
        if (dfz.A00 == C0RG.A00) {
            c175438Gx.A05(new CEK(dfz, 1));
            c175438Gx.A03(d);
            dA00 = dfz.A00();
        } else {
            c175438Gx.A03(d);
            dA00 = 0.0d;
        }
        c175438Gx.A02(dA00);
    }

    public static final void A02(DFZ dfz, float f) {
        Window window;
        Dialog dialog = dfz.A02.mDialog;
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        float fA00 = dfz.A00();
        window.setDimAmount(((fA00 - f) / fA00) * 0.5f);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 1);
        if (!this.A04.onTouchEvent(motionEvent)) {
            if (motionEvent.getAction() != 1 || this.A00 == C0RG.A0N) {
                return false;
            }
            AbstractC93754aD.A14(this.A03);
            A01(this, this.A00 == C0RG.A0C ? -2000.0d : 2000.0d);
        }
        return true;
    }
}
