package p000X;

import android.view.View;

/* renamed from: X.DfL */
/* loaded from: classes6.dex */
public final class RunnableC28698DfL implements Runnable {
    public static final String __redex_internal_original_name = "PreviewPhotoProfilePictureFragment$closeFragment$1";
    public final /* synthetic */ B50 A00;
    public final /* synthetic */ boolean A01;

    public RunnableC28698DfL(B50 b50, boolean z) {
        this.A00 = b50;
        this.A01 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.A00.mView;
        if (view != null) {
            boolean z = this.A01;
            InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
            if (interfaceC875145mA00.Baj()) {
                interfaceC875145mA00.Coh(B50.__redex_internal_original_name);
                if (z) {
                    interfaceC875145mA00.Coh(C18M.A00(308));
                    interfaceC875145mA00.Coh(B4F.__redex_internal_original_name);
                }
            }
        }
    }
}
