package p000X;

import android.graphics.drawable.GradientDrawable;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.DWe, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28361DWe implements InterfaceC30152EAm {
    public final /* synthetic */ C23341B4m A00;

    public C28361DWe(C23341B4m c23341B4m) {
        this.A00 = c23341B4m;
    }

    @Override // p000X.InterfaceC30152EAm
    public void Bs2() {
    }

    @Override // p000X.InterfaceC30152EAm
    public void Bs3() {
    }

    @Override // p000X.InterfaceC30152EAm
    public void CAy() {
        C23341B4m c23341B4m = this.A00;
        int i = C23109AxG.A00(c23341B4m).A00;
        RecyclerView recyclerView = c23341B4m.A05;
        C44C c44cA0l = recyclerView != null ? recyclerView.A0l(i) : null;
        if (c44cA0l instanceof ViewOnClickListenerC23216Az8) {
            ViewOnClickListenerC23216Az8 viewOnClickListenerC23216Az8 = (ViewOnClickListenerC23216Az8) c44cA0l;
            GradientDrawable gradientDrawableA00 = ViewOnClickListenerC23216Az8.A00(viewOnClickListenerC23216Az8);
            if (viewOnClickListenerC23216Az8.A00 != null) {
                ViewOnClickListenerC23216Az8.A01(gradientDrawableA00, viewOnClickListenerC23216Az8);
            }
        }
    }

    @Override // p000X.InterfaceC30152EAm
    public void CB3() {
        C23341B4m c23341B4m = this.A00;
        int i = C23109AxG.A00(c23341B4m).A00;
        RecyclerView recyclerView = c23341B4m.A05;
        C44C c44cA0l = recyclerView != null ? recyclerView.A0l(i) : null;
        if (c44cA0l instanceof ViewOnClickListenerC23216Az8) {
            ViewOnClickListenerC23216Az8 viewOnClickListenerC23216Az8 = (ViewOnClickListenerC23216Az8) c44cA0l;
            int iA03 = AbstractC43351vP.A03(0.9f);
            int iA032 = AbstractC43351vP.A03(0.7f);
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{iA03, iA032, iA032, iA032, iA032, iA032, iA03});
            if (viewOnClickListenerC23216Az8.A00 != null) {
                ViewOnClickListenerC23216Az8.A01(gradientDrawable, viewOnClickListenerC23216Az8);
            }
        }
    }

    @Override // p000X.InterfaceC30152EAm
    public void CTQ() {
    }
}
