package p000X;

import android.view.View;
import android.view.ViewGroup;
import com.facebook.payments.p2p.messenger.core.prefs.transactions.ProductMessengerPayHistoryItemView;
import com.facebook.payments.p2p.messenger.core.prefs.transactions.UserMessengerPayHistoryItemView;
import com.facebook.payments.p2p.model.PaymentTransaction;
import com.google.common.base.Preconditions;

/* renamed from: X.Nvg, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49722Nvg implements OUI {
    public C49719Nvd A00;
    public OUI A01;
    public C49720Nve A02;
    public C49721Nvf A03;

    /* JADX WARN: Removed duplicated region for block: B:6:0x000a  */
    @Override // p000X.OUI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public OUH BNu(View view, ViewGroup viewGroup, Object obj) {
        boolean z;
        boolean z2 = obj instanceof PaymentTransaction;
        if (!z2) {
            z = obj instanceof InterfaceC50614ObU;
        }
        Preconditions.checkArgument(z);
        OUI oui = (!z2 || ((PaymentTransaction) obj).A03 == null) ? obj instanceof InterfaceC50614ObU ? this.A03 : this.A02 : this.A00;
        this.A01 = oui;
        OUH ouhBNu = oui.BNu(view, viewGroup, obj);
        Preconditions.checkArgument((ouhBNu instanceof UserMessengerPayHistoryItemView) || (ouhBNu instanceof ProductMessengerPayHistoryItemView));
        return ouhBNu;
    }
}
