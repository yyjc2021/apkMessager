package p000X;

import android.view.View;

/* renamed from: X.DfQ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28703DfQ implements Runnable {
    public static final String __redex_internal_original_name = "CommunityProfilePreviewPictureFragment$closeFragment$1$1";
    public final /* synthetic */ C23347B4s A00;
    public final /* synthetic */ boolean A01;

    public RunnableC28703DfQ(C23347B4s c23347B4s, boolean z) {
        this.A00 = c23347B4s;
        this.A01 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.A00.mView;
        if (view != null) {
            boolean z = this.A01;
            InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
            if (interfaceC875145mA00.Baj()) {
                interfaceC875145mA00.Coh(C23347B4s.__redex_internal_original_name);
                if (z) {
                    interfaceC875145mA00.Coh(C18M.A00(147));
                    interfaceC875145mA00.Coh(B4F.__redex_internal_original_name);
                }
            }
        }
    }
}
