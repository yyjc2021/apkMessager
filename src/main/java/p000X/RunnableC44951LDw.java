package p000X;

import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.meta.foa.cds.bottomsheet.MsgCdsBottomSheetFragment;

/* renamed from: X.LDw, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC44951LDw implements Runnable {
    public static final String __redex_internal_original_name = "MsgCdsBottomSheetFragment$onStart$1";
    public final /* synthetic */ MsgCdsBottomSheetFragment A00;

    public RunnableC44951LDw(MsgCdsBottomSheetFragment msgCdsBottomSheetFragment) {
        this.A00 = msgCdsBottomSheetFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Window window;
        MsgCdsBottomSheetFragment msgCdsBottomSheetFragment = this.A00;
        FragmentActivity activity = msgCdsBottomSheetFragment.getActivity();
        if (activity == null || (window = activity.getWindow()) == null) {
            return;
        }
        Integer num = msgCdsBottomSheetFragment.A05;
        if ((num == C0RG.A00 || num == C0RG.A0C) && MsgCdsBottomSheetFragment.A0A(msgCdsBottomSheetFragment)) {
            msgCdsBottomSheetFragment.A04 = Integer.valueOf(window.getDecorView().getSystemUiVisibility());
            msgCdsBottomSheetFragment.A03 = Integer.valueOf(window.getStatusBarColor());
            C273418w.A0G(msgCdsBottomSheetFragment.A0A);
            LightColorScheme.A00().BHB();
            AbstractC43371vR.A00(window, 9488);
            C43411vV.A02(window, 0);
        }
    }
}
