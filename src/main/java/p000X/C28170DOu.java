package p000X;

import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.functions.Function0;

/* renamed from: X.DOu, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28170DOu implements InterfaceC55863RrH {
    public int A00;
    public final /* synthetic */ Cx0 A01;

    public C28170DOu(Cx0 cx0) {
        this.A01 = cx0;
    }

    private final void A00(int i) {
        Cx0 cx0 = this.A01;
        View view = cx0.A01;
        if (view != null) {
            this.A00 = i;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                throw AnonymousClass001.A0R(AbstractC93724aA.A00(0));
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.bottomMargin = cx0.A00 + Math.max(i, 0);
            view.setLayoutParams(marginLayoutParams);
        }
    }

    @Override // p000X.InterfaceC55863RrH
    public void CB0(int i) {
        A00(i);
    }

    @Override // p000X.InterfaceC55863RrH
    public void CB8(boolean z, int i) {
        boolean z2 = false;
        if (!z && i == 0) {
            A00(0);
        }
        Cx0 cx0 = this.A01;
        if (i > 0 && z) {
            z2 = true;
        }
        cx0.A03 = z2;
        Function0 function0 = cx0.A02;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // p000X.InterfaceC55863RrH
    public void CLr(boolean z) {
    }
}
