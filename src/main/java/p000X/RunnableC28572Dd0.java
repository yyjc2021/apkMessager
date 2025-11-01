package p000X;

import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.Dd0, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28572Dd0 implements Runnable {
    public static final String __redex_internal_original_name = "AiBotImmersivePickerWithPreviewFragment$setupInitialImmersiveMode$1";
    public final /* synthetic */ C23341B4m A00;

    public RunnableC28572Dd0(C23341B4m c23341B4m) {
        this.A00 = c23341B4m;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C23341B4m c23341B4m = this.A00;
        RecyclerView recyclerView = c23341B4m.A05;
        C44C c44cA0l = recyclerView != null ? recyclerView.A0l(C23109AxG.A00(c23341B4m).A00) : null;
        if (c44cA0l instanceof ViewOnClickListenerC23216Az8) {
            ViewOnClickListenerC23216Az8 viewOnClickListenerC23216Az8 = (ViewOnClickListenerC23216Az8) c44cA0l;
            CZL czl = viewOnClickListenerC23216Az8.A08;
            if (czl != null) {
                czl.A01(false);
                CZL czl2 = viewOnClickListenerC23216Az8.A08;
                if (czl2 != null) {
                    czl2.A02(C23341B4m.A04(c23341B4m).A0E);
                }
            }
            C24750yX.A0O("embeddedThreadViewCreator");
            throw C0RU.createAndThrow();
        }
        AbstractC22357AkI.A0O(c23341B4m.A0Z).A0B(C0RG.A0C, null);
    }
}
