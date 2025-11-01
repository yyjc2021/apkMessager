package p000X;

import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Az9, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23217Az9 extends RecyclerView {
    public C23182Aya A00;

    @Override // androidx.recyclerview.widget.RecyclerView
    public void A19(C4K7 c4k7) {
        super.A19(c4k7);
        this.A00 = c4k7 instanceof C23182Aya ? (C23182Aya) c4k7 : null;
    }

    public final void A1R(List list) {
        C23182Aya c23182Aya = this.A00;
        if (c23182Aya != null) {
            List list2 = c23182Aya.A03;
            C24750yX.A0G(list2, 1);
            C23174AyQ c23174AyQ = new C23174AyQ();
            c23174AyQ.A01 = list2;
            c23174AyQ.A00 = list;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C2QH c2qhA00 = C2QF.A00(c23174AyQ, true);
            list2.clear();
            list2.addAll(list);
            c2qhA00.A02(c23182Aya);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(520042186);
        super.onAttachedToWindow();
        A0w(0);
        C0DX.A0C(1887707690, iA06);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-1797847783);
        super.onDetachedFromWindow();
        setOnTouchListener(null);
        C0DX.A0C(18711366, iA06);
    }
}
