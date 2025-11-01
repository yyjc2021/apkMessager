package p000X;

import androidx.fragment.app.FragmentActivity;
import kotlin.jvm.functions.Function2;

/* loaded from: classes9.dex */
public final class NKK {
    public static final NKK A00 = new NKK();

    public static final void A00(C09Z c09z, FragmentActivity fragmentActivity, Function2 function2, boolean z) {
        Object obj;
        String str;
        C24750yX.A0G(fragmentActivity, 1);
        C0X0 c0x0BH4 = fragmentActivity.BH4();
        C24750yX.A0C(c0x0BH4);
        if (fragmentActivity.isFinishing() || fragmentActivity.isDestroyed()) {
            obj = null;
            str = "Activity is finishing or destroyed, not launching CDS bottom sheet fragment.";
        } else {
            obj = null;
            if (!c0x0BH4.A0B) {
                try {
                    if (!c0x0BH4.A1S() || !z) {
                        C0A7 c0a7A0F = ECF.A0F(c0x0BH4);
                        c0a7A0F.A0X(null);
                        c09z.A0s(c0a7A0F, null);
                        return;
                    }
                    try {
                        c0x0BH4.A1T();
                        C0A7 c0a7A0F2 = ECF.A0F(c0x0BH4);
                        c0a7A0F2.A0X(null);
                        c0a7A0F2.A0R(c09z, null);
                        c0a7A0F2.A07();
                        return;
                    } catch (Exception e) {
                        C18960nH.A0H("CdsContainerLauncher", "Attempting to show CDS fragment while allowing state loss failed.", e);
                        return;
                    }
                } catch (IllegalStateException e2) {
                    function2.invoke(e2, "Failed to open bottom sheet.");
                    return;
                }
            }
            str = "Fragment manager is destroyed, not launching CDS bottom sheet fragment.";
        }
        function2.invoke(obj, str);
    }
}
