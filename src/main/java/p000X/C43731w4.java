package p000X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.1w4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C43731w4 implements InterfaceC88534Aq {
    public final /* synthetic */ RecyclerView A00;

    public C43731w4(RecyclerView recyclerView) {
        this.A00 = recyclerView;
    }

    @Override // p000X.InterfaceC88534Aq
    public void CBd(View view) {
        C44C c44cA08 = RecyclerView.A08(view);
        if (c44cA08 != null) {
            RecyclerView recyclerView = this.A00;
            int i = c44cA08.A06;
            if (recyclerView.A04 > 0) {
                c44cA08.A03 = i;
                recyclerView.A17.add(c44cA08);
            } else {
                c44cA08.A0I.setImportantForAccessibility(i);
            }
            c44cA08.A06 = 0;
        }
    }
}
