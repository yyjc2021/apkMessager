package p000X;

import androidx.recyclerview.widget.RecyclerView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$color.C01872;
import com.facebook.widget.CustomLinearLayout;

/* renamed from: X.IjH, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39211IjH extends CustomLinearLayout {
    public RecyclerView A00;
    public C37534HsT A01;

    public final void A0F(MigColorScheme migColorScheme) {
        String str;
        C24750yX.A0G(migColorScheme, 0);
        AbstractC165617oR.A11(this, migColorScheme.Ap2());
        C37534HsT c37534HsT = this.A01;
        if (c37534HsT == null) {
            str = "divider";
        } else {
            int iAw9 = migColorScheme.Aw9();
            if (iAw9 == 0) {
                iAw9 = c37534HsT.A01.getColor(C01872._name_removed__res_0x7f18004f);
            }
            c37534HsT.A02 = AbstractC22352AkD.A06(iAw9);
            RecyclerView recyclerView = this.A00;
            if (recyclerView != null) {
                C4K7 c4k7 = recyclerView.A0H;
                if (c4k7 != null) {
                    c4k7.A07();
                    return;
                }
                return;
            }
            str = "recyclerView";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
