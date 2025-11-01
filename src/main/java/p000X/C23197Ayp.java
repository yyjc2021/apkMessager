package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.Ayp */
/* loaded from: classes6.dex */
public final class C23197Ayp extends C4CK {

    /* renamed from: $t */
    public final int f1047$t;
    public final int A00;
    public final Object A01;

    public C23197Ayp(int i, int i2, Object obj) {
        this.f1047$t = i2;
        this.A01 = obj;
        this.A00 = i;
    }

    @Override // p000X.C4CK
    public void A03(Rect rect, int i) {
        Context context;
        int iA04;
        int iA042;
        if (this.f1047$t != 0) {
            rect.set(0, 0, 0, 0);
            return;
        }
        C24750yX.A0G(rect, 0);
        if (i == 0) {
            rect.left = 0;
            rect.right = 0;
            rect.bottom = AbstractC81593qX.A04(C18N.A0F((Context) this.A01), 6.0f);
            rect.top = 0;
            return;
        }
        int i2 = this.A00;
        int i3 = (i - 1) % i2;
        float f = 12.0f;
        if (i3 == 0) {
            context = (Context) this.A01;
            rect.left = AbstractC81593qX.A04(C18N.A0F(context), 12.0f);
            iA042 = AbstractC81593qX.A04(C18N.A0F(context), 4.0f);
        } else {
            int i4 = i2 - 1;
            context = (Context) this.A01;
            Resources resources = context.getResources();
            if (i3 == i4) {
                C24750yX.A0C(resources);
                iA04 = AbstractC81593qX.A04(resources, 4.0f);
            } else {
                C24750yX.A0C(resources);
                f = 8.0f;
                iA04 = AbstractC81593qX.A04(resources, 8.0f);
            }
            rect.left = iA04;
            iA042 = AbstractC81593qX.A04(C18N.A0F(context), f);
        }
        rect.right = iA042;
        rect.top = AbstractC81593qX.A04(C18N.A0F(context), 6.0f);
        rect.bottom = AbstractC81593qX.A04(C18N.A0F(context), 6.0f);
    }

    @Override // p000X.C4CK
    public void A06(Rect rect, View view, C43651vw c43651vw, RecyclerView recyclerView) {
        if (1 - this.f1047$t != 0) {
            super.A06(rect, view, c43651vw, recyclerView);
        } else {
            int i = this.A00;
            rect.set(i, i, i, i);
        }
    }
}
