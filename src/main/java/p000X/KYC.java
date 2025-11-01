package p000X;

import android.view.View;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes8.dex */
public final class KYC implements Runnable {
    public static final String __redex_internal_original_name = "BloksViewpointVisibilityExtensionBinder$bind$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ View A01;
    public final /* synthetic */ C36779Hd9 A02;
    public final /* synthetic */ C118825ig A03;
    public final /* synthetic */ C1071251k A04;

    @NeverInline
    public KYC(View view, C36779Hd9 c36779Hd9, C118825ig c118825ig, C1071251k c1071251k, int i) {
        this.A04 = c1071251k;
        this.A01 = view;
        this.A02 = c36779Hd9;
        this.A03 = c118825ig;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A04.A04(this.A01, C36779Hd9.A00(this.A02, this.A03, this.A00));
    }
}
