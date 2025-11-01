package p000X;

import android.content.Context;
import com.facebook.common.lyra.LyraManager;

/* renamed from: X.0rd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C21430rd implements InterfaceC20950qp {
    @Override // p000X.InterfaceC20950qp
    public EnumC20980qs B1U() {
        return EnumC20980qs.A0Z;
    }

    @Override // p000X.InterfaceC20950qp
    public Integer BOa() {
        return C0RG.A0C;
    }

    @Override // p000X.InterfaceC20950qp
    public void BTN(C21070r1 c21070r1) {
        int i;
        AbstractC11170Te.A02("Lyra.init", 883386750);
        try {
            Context applicationContext = c21070r1.A08.getApplicationContext();
            if (LyraManager.initialized.compareAndSet(false, true)) {
                System.getProperty("fb.running_e2e");
                C0w9 c0w9 = new C0w9();
                c0w9.A00 = applicationContext;
                boolean z = AbstractC23830wA.A00(c0w9, "android_crash_lyra_hook_cxa_throw", 1) == 1;
                C0w9 c0w92 = new C0w9();
                c0w92.A00 = applicationContext;
                boolean z2 = AbstractC23830wA.A00(c0w92, "android_crash_lyra_enable_backtraces", 1) == 1;
                if (z) {
                    try {
                        if (!LyraManager.nativeInstallLyraHook(z2)) {
                            C18960nH.A0E("LyraManager", "Installing lyra hook failed.");
                        }
                    } catch (Exception e) {
                        C18960nH.A0H("LyraManager", "Exception thrown during installing Lyra hook", e);
                    }
                }
            }
            i = -1017651932;
        } finally {
            try {
                AbstractC11170Te.A00(i);
            } catch (Throwable th) {
            }
        }
        AbstractC11170Te.A00(i);
    }
}
