package p000X;

import com.facebook.messaging.customthreads.threadsettings.picker.customtheme.fragment.GeneratedThemeCreationFragment;
import com.facebook.resources.p103ui.FbLinearLayout;

/* renamed from: X.Dfc, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28715Dfc implements Runnable {
    public static final String __redex_internal_original_name = "GeneratedThemeCreationFragment$hideInitialStateView$1";
    public final /* synthetic */ GeneratedThemeCreationFragment A00;
    public final /* synthetic */ FbLinearLayout A01;

    public RunnableC28715Dfc(GeneratedThemeCreationFragment generatedThemeCreationFragment, FbLinearLayout fbLinearLayout) {
        this.A01 = fbLinearLayout;
        this.A00 = generatedThemeCreationFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.setVisibility(8);
        InterfaceC78153k7 interfaceC78153k7 = this.A00.A08;
        if (interfaceC78153k7 != null) {
            interfaceC78153k7.Bki(C0RG.A01);
        }
    }
}
