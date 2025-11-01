package p000X;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
public final class K2T implements InterfaceC11400Ue {

    /* renamed from: $t */
    public final int f2344$t;
    public final Object A00;
    public final Object A01;

    public K2T(Object obj, Object obj2, int i) {
        this.f2344$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // p000X.InterfaceC11400Ue
    public final C0A1 BpV(View view, C0A1 c0a1) {
        WeakReference weakReference;
        View viewA0h;
        if (this.f2344$t == 0) {
            C24750yX.A0G(c0a1, 1);
            C24750yX.A0C(AbstractC36435HSq.A0o(c0a1, 8));
            AbstractC22355AkG.A1P((C2JG) this.A00, C18O.A1T((r0.A00 > 16.0f ? 1 : (r0.A00 == 16.0f ? 0 : -1))));
            AbstractC22352AkD.A1R(this.A01);
            return c0a1;
        }
        InterfaceC44149Krt interfaceC44149Krt = (InterfaceC44149Krt) this.A01;
        C40194J4i c40194J4i = (C40194J4i) this.A00;
        int i = c40194J4i.A02;
        int i2 = c40194J4i.A01;
        int i3 = c40194J4i.A00;
        C36867Hec c36867Hec = (C36867Hec) interfaceC44149Krt;
        BottomSheetBehavior bottomSheetBehavior = c36867Hec.A00;
        C08290Eo c08290Eo = c0a1.A00;
        bottomSheetBehavior.A0A = c08290Eo.A0B().A03;
        boolean zA1R = AbstractC93754aD.A1R(view.getLayoutDirection());
        int paddingBottom = view.getPaddingBottom();
        int paddingLeft = view.getPaddingLeft();
        int paddingRight = view.getPaddingRight();
        boolean z = bottomSheetBehavior.A0S;
        if (z) {
            int i4 = c08290Eo.A0B().A00;
            bottomSheetBehavior.A09 = i4;
            paddingBottom = i3 + i4;
        }
        if (bottomSheetBehavior.A0T) {
            int i5 = i;
            if (zA1R) {
                i5 = i2;
            }
            paddingLeft = i5 + c08290Eo.A0B().A01;
        }
        if (bottomSheetBehavior.A0U) {
            if (zA1R) {
                i2 = i;
            }
            paddingRight = i2 + c08290Eo.A0B().A02;
        }
        view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
        boolean z2 = c36867Hec.A01;
        if (z2) {
            bottomSheetBehavior.A07 = c08290Eo.A01().A00;
        }
        if ((z || z2) && (weakReference = bottomSheetBehavior.A0M) != null) {
            BottomSheetBehavior.A06(bottomSheetBehavior);
            if (bottomSheetBehavior.A0G == 4 && (viewA0h = AbstractC36435HSq.A0h(weakReference)) != null) {
                viewA0h.requestLayout();
            }
        }
        return c0a1;
    }
}
