package p000X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.Ayk, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23192Ayk extends C4CK {
    public final /* synthetic */ C31991Xn A00;

    public C23192Ayk(C31991Xn c31991Xn) {
        this.A00 = c31991Xn;
    }

    @Override // p000X.C4CK
    public void A06(Rect rect, View view, C43651vw c43651vw, RecyclerView recyclerView) {
        C24750yX.A0G(rect, 0);
        AbstractC93764aE.A0j(1, view, recyclerView, c43651vw);
        try {
            int iA04 = RecyclerView.A04(view);
            int iA00 = c43651vw.A00();
            if (iA04 == -1 || iA00 <= 0) {
                return;
            }
            if (iA04 != iA00 - 1 || iA00 <= 1) {
                rect.right = 0;
            } else {
                rect.right = AbstractC22624Aom.A00(C18N.A0B(C31991Xn.A01(this.A00), 72621484598493849L));
            }
        } catch (Exception unused) {
        }
    }
}
