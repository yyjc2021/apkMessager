package p000X;

import android.view.View;
import android.view.ViewGroup;

/* renamed from: X.DFx, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27949DFx implements InterfaceC11400Ue {
    public static final C27949DFx A00 = new C27949DFx();

    @Override // p000X.InterfaceC11400Ue
    public final C0A1 BpV(View view, C0A1 c0a1) {
        C24750yX.A0I(view, c0a1);
        C0PO c0poA0C = AbstractC22363AkO.A0C(c0a1, 7);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            throw AnonymousClass001.A0R(AbstractC93724aA.A00(0));
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = c0poA0C.A03;
        marginLayoutParams.bottomMargin = c0poA0C.A00;
        view.setLayoutParams(marginLayoutParams);
        return c0a1;
    }
}
