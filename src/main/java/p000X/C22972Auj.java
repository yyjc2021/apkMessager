package p000X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Collections;
import java.util.List;

/* renamed from: X.Auj, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22972Auj extends C4CK {
    public final C118825ig A00;
    public final HTZ A01;

    public C22972Auj(C118825ig c118825ig, HTZ htz) {
        this.A01 = htz;
        this.A00 = c118825ig;
    }

    @Override // p000X.C4CK
    public void A06(Rect rect, View view, C43651vw c43651vw, RecyclerView recyclerView) {
        List listUnmodifiableList;
        Rect rect2;
        AbstractC93764aE.A13(rect, view, recyclerView);
        int iA04 = RecyclerView.A04(view);
        List list = ((C22873At5) AbstractC22353AkE.A0s(this.A01, this.A00)).A0A;
        if (list == null || (listUnmodifiableList = Collections.unmodifiableList(list)) == null || (rect2 = (Rect) AbstractC12100Xa.A0a(listUnmodifiableList, iA04)) == null) {
            return;
        }
        rect.set(rect2);
    }
}
