package p000X;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Collections;
import java.util.List;

/* renamed from: X.Ayo, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23196Ayo extends C4CK {
    public final int A00;
    public final C22981Aus A01;
    public final C118825ig A02;
    public final HTZ A03;
    public final Rect[] A04;

    public C23196Ayo(C118825ig c118825ig, HTZ htz) {
        this.A03 = htz;
        this.A02 = c118825ig;
        C22980Aur c22980Aur = C22980Aur.A00;
        Context context = c118825ig.A00;
        C24750yX.A0C(context);
        C22981Aus c22981AusA05 = c22980Aur.A05(context, htz);
        this.A01 = c22981AusA05;
        int i = c22981AusA05.A01;
        this.A00 = i;
        this.A04 = AbstractC26219CZb.A00(i, i == 1 ? c22981AusA05.A00 : c22981AusA05.A03, c22981AusA05.A02, AbstractC36983HgX.A00(context));
    }

    @Override // p000X.C4CK
    public void A06(Rect rect, View view, C43651vw c43651vw, RecyclerView recyclerView) {
        C51541Ov7 c51541Ov7;
        List listUnmodifiableList;
        Rect rect2;
        boolean zA1a = AbstractC22361AkM.A1a(rect, view, recyclerView);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof C51541Ov7) || (c51541Ov7 = (C51541Ov7) layoutParams) == null) {
            return;
        }
        int iA04 = RecyclerView.A04(view);
        HTZ htz = this.A03;
        HTZ htzB0l = ((HTZ) AbstractC93744aC.A0g(htz.A0J(), iA04)).B0l(132);
        boolean z = false;
        if (htzB0l != null && htzB0l.A05 == 16482) {
            z = htzB0l.getBoolean(36, false);
        }
        c51541Ov7.A01 = z;
        List list = ((C22873At5) AbstractC22353AkE.A0s(htz, this.A02)).A0A;
        if (list != null && (listUnmodifiableList = Collections.unmodifiableList(list)) != null && (rect2 = (Rect) AbstractC12100Xa.A0a(listUnmodifiableList, iA04)) != null) {
            if (this.A00 == zA1a) {
                rect.top = rect2.top;
                rect.bottom = rect2.bottom;
            } else {
                rect.left = rect2.left;
                rect.right = rect2.right;
            }
        }
        Rect[] rectArr = this.A04;
        C54002QlP c54002QlP = c51541Ov7.A00;
        Rect rect3 = (Rect) AbstractC061004r.A04(rectArr, c54002QlP == null ? -1 : c54002QlP.A04);
        if (z || rect3 == null) {
            return;
        }
        if (this.A00 == zA1a) {
            rect.left = rect3.left;
            rect.right = rect3.right;
        } else {
            rect.top = rect3.top;
            rect.bottom = rect3.bottom;
        }
    }
}
