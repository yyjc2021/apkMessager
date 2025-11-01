package p000X;

import android.os.Build;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import dalvik.system.VMRuntime;

/* renamed from: X.4cs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C95154cs extends AbstractC23570vN {
    @Override // p000X.InterfaceC09380Kk
    public String getName() {
        return "GcOptimizerFixer";
    }

    @Override // p000X.InterfaceC09380Kk
    public void init() {
        if (AbstractC93734aB.A0T(this) != null) {
            AbstractC93744aC.A17(FbInjector.A00());
            if (C18N.A1X(C1CO.A08(), 36316787464023676L) && C17890lF.A00().A05()) {
                int i = Build.VERSION.SDK_INT;
                try {
                    VMRuntime.getRuntime().setTargetHeapUtilization((float) ((MobileConfigUnsafeContext) AbstractC93764aE.A0K()).AkJ(i <= 28 ? 37161212399256031L : 37161212394209758L));
                } catch (Throwable th) {
                    C18960nH.A0H("Fixie/GcOptimizerFixer", "Failed to setTargetHeapUtilization - aborting", th);
                }
            }
        }
    }
}
