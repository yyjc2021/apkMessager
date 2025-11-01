package p000X;

import android.view.View;
import android.view.ViewGroup;
import com.facebook.messaging.neue.nux.NeueNuxActivity;

/* renamed from: X.NcU, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48873NcU implements InterfaceC11400Ue {

    /* renamed from: $t */
    public final int f2854$t;

    public C48873NcU(int i) {
        this.f2854$t = i;
    }

    @Override // p000X.InterfaceC11400Ue
    public final C0A1 BpV(View view, C0A1 c0a1) {
        switch (this.f2854$t) {
            case 0:
                NeueNuxActivity.A1B(view, c0a1);
                return c0a1;
            case 1:
                C24750yX.A0I(view, c0a1);
                C0PO c0poA0C = c0a1.A00.A0C(7);
                C24750yX.A0C(c0poA0C);
                int i = c0poA0C.A03;
                int i2 = c0poA0C.A00;
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams == null) {
                    throw AnonymousClass001.A0R(AbstractC93724aA.A00(0));
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.topMargin = i;
                marginLayoutParams.bottomMargin = i2;
                view.setLayoutParams(marginLayoutParams);
                return C0A1.A01;
            default:
                return null;
        }
    }
}
