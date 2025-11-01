package p000X;

import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.p093ui.PaymentsComponentViewGroup;

/* loaded from: classes9.dex */
public final class Nwq implements OUR {
    public final Nwt A00 = (Nwt) AbstractC272018e.A05(132234);

    @Override // p000X.OUR
    public View BNs(View view, ViewGroup viewGroup, FbUserSession fbUserSession, OUU ouu, AbstractC48678NGv abstractC48678NGv) {
        PaymentsComponentViewGroup paymentsComponentViewGroup;
        if (ouu.BBP().ordinal() != 11) {
            return this.A00.BNs(view, viewGroup, fbUserSession, ouu, abstractC48678NGv);
        }
        if (view == null) {
            C46382Lz4 c46382Lz4 = new C46382Lz4(viewGroup.getContext());
            c46382Lz4.setContentView(C01932._name_removed__res_0x7f1e072a);
            c46382Lz4.A00 = ECG.A08(c46382Lz4, R.id._name_removed__res_0x7f0b149f);
            paymentsComponentViewGroup = c46382Lz4;
        } else {
            paymentsComponentViewGroup = (PaymentsComponentViewGroup) view;
        }
        paymentsComponentViewGroup.A00 = abstractC48678NGv;
        throw AnonymousClass001.A0R("title");
    }
}
