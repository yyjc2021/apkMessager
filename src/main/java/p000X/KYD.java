package p000X;

import android.view.View;
import com.facebook.orca.R;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes8.dex */
public final class KYD implements Runnable {
    public static final String __redex_internal_original_name = "RenderLifecycleExtensionBinderUtils$bind$runnable$1";
    public final /* synthetic */ View A00;
    public final /* synthetic */ C118825ig A01;
    public final /* synthetic */ HTZ A02;
    public final /* synthetic */ HTZ A03;
    public final /* synthetic */ Runnable A04;

    @NeverInline
    public KYD(View view, C118825ig c118825ig, HTZ htz, HTZ htz2, Runnable runnable) {
        this.A00 = view;
        this.A02 = htz;
        this.A03 = htz2;
        this.A01 = c118825ig;
        this.A04 = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.setTag(R.id._name_removed__res_0x7f0b12e1, null);
        HTZ htz = this.A02;
        InterfaceC44543KyP interfaceC44543KyPA0B = this.A03.A0B();
        C36443HSz c36443HSzA0k = AbstractC22355AkG.A0k(htz);
        C118825ig c118825ig = this.A01;
        c36443HSzA0k.A03(c118825ig);
        AbstractC36766Hcw.A03(htz, c118825ig, c36443HSzA0k, interfaceC44543KyPA0B);
        Runnable runnable = this.A04;
        if (runnable != null) {
            runnable.run();
        }
    }
}
