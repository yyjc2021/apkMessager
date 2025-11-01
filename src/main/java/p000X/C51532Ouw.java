package p000X;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.Ouw, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51532Ouw extends C4O8 {

    /* renamed from: $t */
    public final int f3101$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C51532Ouw(Context context, Object obj, int i) {
        super(context);
        this.f3101$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C4O8, p000X.C4O7
    public void A05(View view, AnonymousClass672 anonymousClass672) {
        AbstractC36968HgI abstractC36968HgI;
        RecyclerView recyclerView;
        switch (this.f3101$t) {
            case 0:
                abstractC36968HgI = (AbstractC36968HgI) this.A00;
                recyclerView = abstractC36968HgI.A00;
                break;
            case 1:
                abstractC36968HgI = (AbstractC36968HgI) this.A00;
                recyclerView = abstractC36968HgI.A00;
                if (recyclerView == null) {
                    return;
                }
                break;
            default:
                super.A05(view, anonymousClass672);
                return;
        }
        int[] iArrA08 = abstractC36968HgI.A08(view, recyclerView.A0K);
        int iA0G = AbstractC50863Ofy.A0G(iArrA08);
        int i = iArrA08[1];
        int iCeil = (int) Math.ceil(A09(Math.max(Math.abs(iA0G), Math.abs(i))) / 0.3356d);
        if (iCeil > 0) {
            anonymousClass672.A00(((C4O8) this).A06, iA0G, i, iCeil);
        }
    }

    @Override // p000X.C4O8
    public float A06(DisplayMetrics displayMetrics) {
        float f;
        int i = this.f3101$t;
        float f2 = displayMetrics.densityDpi;
        switch (i) {
            case 0:
            case 1:
            case 3:
                f = 100.0f;
                break;
            case 2:
            default:
                f = 25.0f;
                break;
        }
        return f / f2;
    }

    @Override // p000X.C4O8
    public int A08() {
        if (2 - this.f3101$t != 0) {
            return super.A08();
        }
        return -1;
    }

    @Override // p000X.C4O8
    public int A09(int i) {
        return this.f3101$t != 0 ? super.A09(i) : Math.min(100, super.A09(i));
    }

    @Override // p000X.C4O8
    public int A0C(View view, int i) {
        if (2 - this.f3101$t != 0) {
            return super.A0C(view, i);
        }
        C24750yX.A0G(view, 0);
        return (super.A0C(view, i) + (((View) this.A00).getHeight() / 2)) - (view.getHeight() / 2);
    }
}
