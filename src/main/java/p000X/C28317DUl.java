package p000X;

import android.content.Context;
import com.facebook.orca.R$dimen.C01882;
import com.instagram.common.p124ui.widget.reboundviewpager.ReboundViewPager;

/* renamed from: X.DUl */
/* loaded from: classes6.dex */
public final class C28317DUl implements InterfaceC90334Jk {
    public final /* synthetic */ C25270BtQ A00;

    public C28317DUl(C25270BtQ c25270BtQ) {
        this.A00 = c25270BtQ;
    }

    @Override // p000X.InterfaceC90334Jk
    public /* bridge */ /* synthetic */ Object A8C(Context context) {
        C24750yX.A0G(context, 0);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f1900b7) + context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190020);
        ReboundViewPager reboundViewPager = new ReboundViewPager(context, null);
        reboundViewPager.A07 = dimensionPixelSize;
        return reboundViewPager;
    }
}
