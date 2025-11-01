package p000X;

import androidx.fragment.app.FragmentActivity;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.DgV, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28770DgV implements Runnable {
    public static final String __redex_internal_original_name = "ConsentFlowContainerController$showDialog$2";
    public final /* synthetic */ C09Z A00;
    public final /* synthetic */ FragmentActivity A01;

    @NeverInline
    public RunnableC28770DgV(C09Z c09z, FragmentActivity fragmentActivity) {
        this.A00 = c09z;
        this.A01 = fragmentActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.A0x(this.A01.BH4(), "consent_dialog");
    }
}
