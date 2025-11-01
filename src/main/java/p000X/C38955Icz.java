package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.p2p.datamodel.P2pPaymentConfig;
import com.facebook.payments.p2p.datamodel.P2pPaymentData;
import com.facebook.user.model.User;
import com.facebook.user.tiles.UserTileView;
import com.facebook.widget.text.BetterTextView;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Icz, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38955Icz extends N3y {
    public C0M4 A00;
    public InterfaceC76673fl A01;
    public Context A02;
    public View A03;
    public ViewGroup A04;
    public BetterTextView A05;

    /* JADX WARN: Multi-variable type inference failed */
    private void A00(P2pPaymentData p2pPaymentData) {
        ImmutableList immutableList;
        ViewGroup viewGroup = this.A04;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
            int i = 0;
            while (true) {
                immutableList = p2pPaymentData.A06;
                if (i >= immutableList.size()) {
                    break;
                }
                User user = (User) immutableList.get(i);
                int i2 = C53472Zx.A0U;
                UserTileView userTileView = new UserTileView(this.A02, true, C53612aB.A0C, i2, null, false, 0.0f, 0, null);
                userTileView.A03(C53512a1.A02(user.A0n));
                int iA0J = AbstractC36435HSq.A0J(this.A02.getResources(), C01882._name_removed__res_0x7f190063);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iA0J, iA0J);
                if (i != immutableList.size() - 1) {
                    int iA0J2 = AbstractC36435HSq.A0J(this.A02.getResources(), C01882._name_removed__res_0x7f19000d);
                    layoutParams.setMargins(0, 0, iA0J2, 0);
                    layoutParams.setMarginEnd(iA0J2);
                }
                userTileView.setLayoutParams(layoutParams);
                this.A04.addView(userTileView);
                i++;
            }
            if (immutableList.size() != 1) {
                this.A05.setVisibility(8);
                return;
            }
            this.A05.setVisibility(0);
            this.A05.setText(((User) immutableList.get(0)).A0a.A00());
            this.A05.setTextColor(ECF.A0v(this.A00).B7P());
        }
    }

    @Override // p000X.N3y
    public View A0D(Context context, ViewGroup viewGroup) {
        return this.A03;
    }

    @Override // p000X.N3y
    public Integer A0F() {
        return C0RG.A00;
    }

    @Override // p000X.N3y
    public void A0G(Context context, Bundle bundle, FbUserSession fbUserSession, C62082rd c62082rd, MYY myy, P2pPaymentConfig p2pPaymentConfig, P2pPaymentData p2pPaymentData, N1Y n1y) {
        super.A00 = true;
        this.A02 = context;
        View viewA0C = ECF.A0C(LayoutInflater.from(context), null, C01932._name_removed__res_0x7f1e05e1);
        this.A03 = viewA0C;
        this.A04 = (ViewGroup) AbstractC07540Bh.A02(viewA0C, R.id._name_removed__res_0x7f0b180a);
        this.A05 = (BetterTextView) AbstractC07540Bh.A02(this.A03, R.id._name_removed__res_0x7f0b1803);
        AbstractC165617oR.A11(AbstractC07540Bh.A02(this.A03, R.id._name_removed__res_0x7f0b1221), ECF.A0v(this.A00).Aw9());
        A00(p2pPaymentData);
    }

    @Override // p000X.N3y
    public void A0H(P2pPaymentData p2pPaymentData) {
        AbstractC36437HSs.A1Q(this.A01);
        A00(p2pPaymentData);
    }
}
