package p000X;

import androidx.fragment.app.Fragment;
import com.facebook.quicklog.reliability.CancelReason;
import com.facebook.quicklog.reliability.UserFlowLogger;

/* renamed from: X.1df */
/* loaded from: classes2.dex */
public final class C34261df {
    public final C273418w A00 = C273518x.A00(66086);
    public final C273418w A01 = C273518x.A00(98539);

    public static final void A00(Fragment fragment) {
        if (fragment instanceof C34271dg) {
            C34271dg c34271dg = (C34271dg) fragment;
            if (c34271dg.getContext() != null) {
                C5TV c5tvA01 = c34271dg.A04;
                if (c5tvA01 == null) {
                    c5tvA01 = C34271dg.A01(c34271dg);
                }
                if (c5tvA01.A0Q() || C34271dg.A01(c34271dg).A0R()) {
                    C5TV c5tvA012 = c34271dg.A04;
                    if (c5tvA012 == null) {
                        c5tvA012 = C34271dg.A01(c34271dg);
                    }
                    C30229EEa c30229EEa = c34271dg.A06;
                    FN5 fn5A1Y = c30229EEa != null ? c30229EEa.A1Y() : null;
                    C30229EEa c30229EEa2 = c34271dg.A06;
                    c5tvA012.A0F(fn5A1Y, c30229EEa2 != null ? c30229EEa2.A1b() : null);
                    ((UserFlowLogger) c34271dg.A0J.get()).flowEndCancel(c34271dg.A00, CancelReason.USER_CANCELLED);
                }
            }
        }
    }
}
