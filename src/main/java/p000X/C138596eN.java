package p000X;

import android.content.Context;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbTextView;

/* renamed from: X.6eN */
/* loaded from: classes4.dex */
public final class C138596eN extends AbstractC36482HUz {
    public boolean A00;
    public final FbTextView A01;

    public C138596eN(Context context) {
        super(context, null, 0);
        A0D(C01932._name_removed__res_0x7f1e0599);
        A0g(new C186198pb(this, 1), new C186198pb(this, 2));
        this.A01 = (FbTextView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1852);
    }

    public static final void A00(C138596eN c138596eN) {
        FbTextView fbTextView;
        L6Q l6q;
        C6IX c6ixB6L;
        int i = 8;
        if (c138596eN.A00 || (l6q = ((AbstractC36482HUz) c138596eN).A08) == null || (c6ixB6L = l6q.B6L()) == C6IX.A08 || c6ixB6L == C6IX.A03) {
            fbTextView = c138596eN.A01;
        } else {
            fbTextView = c138596eN.A01;
            i = 0;
        }
        fbTextView.setVisibility(i);
    }

    @Override // p000X.AbstractC36482HUz
    public String A0G() {
        return "ThreadViewVideoStatusView";
    }
}
