package p000X;

import android.view.View;
import android.view.ViewGroup;

/* renamed from: X.DFz */
/* loaded from: classes6.dex */
public final class C27951DFz implements InterfaceC11400Ue {
    public static final C27951DFz A00 = new C27951DFz();

    @Override // p000X.InterfaceC11400Ue
    public final C0A1 BpV(View view, C0A1 c0a1) {
        C24750yX.A0I(view, c0a1);
        C0PO c0poA0C = AbstractC22363AkO.A0C(c0a1, 7);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            throw AnonymousClass001.A0R(AbstractC93724aA.A00(0));
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.leftMargin = c0poA0C.A01;
        marginLayoutParams.topMargin = c0poA0C.A03;
        marginLayoutParams.bottomMargin = c0poA0C.A00;
        marginLayoutParams.rightMargin = c0poA0C.A02;
        view.setLayoutParams(marginLayoutParams);
        return C0A1.A01;
    }
}
