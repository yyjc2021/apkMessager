package p000X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.Ayn */
/* loaded from: classes6.dex */
public final class C23195Ayn extends C4CK {
    public final Context A00;
    public final InterfaceC30161EAv A01;

    public C23195Ayn(Context context, InterfaceC30161EAv interfaceC30161EAv) {
        this.A00 = context;
        this.A01 = interfaceC30161EAv;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0080  */
    @Override // p000X.C4CK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A05(Canvas canvas, C43651vw c43651vw, RecyclerView recyclerView) {
        int i;
        boolean z;
        boolean zA0V = C24750yX.A0V(canvas, recyclerView);
        C24750yX.A0G(c43651vw, 2);
        DisplayMetrics displayMetricsA08 = C18O.A08(this.A00);
        C24750yX.A0C(displayMetricsA08);
        int i2 = displayMetricsA08.heightPixels;
        recyclerView.getWindowVisibleDisplayFrame(new Rect());
        boolean zA1T = C18O.A1T(((i2 - r0.bottom) > (i2 * 0.15d) ? 1 : ((i2 - r0.bottom) == (i2 * 0.15d) ? 0 : -1)));
        recyclerView.getChildCount();
        int i3 = 0;
        if (zA1T) {
            int childCount = recyclerView.getChildCount();
            while (i3 < childCount) {
                recyclerView.getChildAt(i3).setAlpha(1.0f);
                i3++;
            }
            return;
        }
        AbstractC882949k abstractC882949k = recyclerView.A0K;
        C24750yX.A0K(abstractC882949k, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        int iA1r = ((LinearLayoutManager) abstractC882949k).A1r();
        int height = recyclerView.getHeight();
        if (iA1r != 0) {
            z = true;
            if (iA1r == zA0V) {
                i = height / 2;
            } else if (iA1r != 2) {
                i = height / 6;
            } else {
                i = height / 3;
            }
            z = false;
        }
        InterfaceC30161EAv interfaceC30161EAv = this.A01;
        if (interfaceC30161EAv != null) {
            interfaceC30161EAv.CS3(iA1r);
        }
        int childCount2 = recyclerView.getChildCount();
        while (i3 < childCount2) {
            View childAt = recyclerView.getChildAt(i3);
            float fA01 = childAt.getBottom() > i ? AbstractC066207a.A01((r1 - i) / (height - i), 0.0f, 1.0f) : 0.0f;
            if (z) {
                childAt.setAlpha(1.0f);
            } else {
                childAt.setAlpha(fA01);
            }
            i3++;
        }
    }
}
