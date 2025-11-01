package p000X;

import android.content.Context;
import android.widget.FrameLayout;

/* renamed from: X.Aw9, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23054Aw9 extends FrameLayout {
    public final /* synthetic */ CZL A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23054Aw9(Context context, CZL czl) {
        super(context);
        this.A00 = czl;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            CZL czl = this.A00;
            C273418w.A0G(czl.A06);
            if (C18N.A1X(C1CO.A0A(czl.A05), 36325471886334487L)) {
                setBackground(new C23016AvV(czl, 1));
            }
        }
    }
}
