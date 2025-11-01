package p000X;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.Ouv */
/* loaded from: classes10.dex */
public final class C51531Ouv extends C4O8 {
    public final /* synthetic */ RecyclerView A00;
    public final /* synthetic */ C51554OvM A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C51531Ouv(Context context, RecyclerView recyclerView, C51554OvM c51554OvM) {
        super(context);
        this.A01 = c51554OvM;
        this.A00 = recyclerView;
    }

    @Override // p000X.C4O8, p000X.C4O7
    public void A05(View view, AnonymousClass672 anonymousClass672) {
        C24750yX.A0H(view, 0, anonymousClass672);
        C51554OvM c51554OvM = this.A01;
        AbstractC882949k abstractC882949k = this.A00.A0K;
        if (abstractC882949k == null) {
            throw AnonymousClass001.A0O();
        }
        int[] iArrA08 = c51554OvM.A08(view, abstractC882949k);
        int i = iArrA08[0];
        int i2 = iArrA08[1];
        int iCeil = (int) Math.ceil(A09(Math.max(Math.abs(i), Math.abs(i2))) / 0.3356d);
        if (iCeil > 0) {
            anonymousClass672.A00(((C4O8) this).A06, i, i2, iCeil);
        }
    }

    @Override // p000X.C4O8
    public float A06(DisplayMetrics displayMetrics) {
        C24750yX.A0G(displayMetrics, 0);
        return 100.0f / displayMetrics.densityDpi;
    }

    @Override // p000X.C4O8
    public int A09(int i) {
        return Math.min(100, super.A09(i));
    }
}
