package p000X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.user.model.User;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gl2 */
/* loaded from: classes7.dex */
public final class C35128Gl2 implements InterfaceC36346HOx {
    public final C41665JlO A00 = (C41665JlO) AbstractC272018e.A05(101082);

    @Override // p000X.InterfaceC36346HOx
    public void AC4(View.OnClickListener onClickListener, G2B g2b, EPC epc) {
        String str;
        AnonymousClass066.A04(epc instanceof FG5);
        User user = g2b.A00;
        if (user != null && (str = g2b.A02) != null) {
            FG5 fg5 = (FG5) epc;
            List list = C44C.A0J;
            FrameLayout frameLayout = fg5.A00;
            frameLayout.removeAllViews();
            frameLayout.addView(this.A00.A01(frameLayout.getContext(), user, C01882._name_removed__res_0x7f19001a));
            frameLayout.setContentDescription(str);
            fg5.A01.setText(str);
        }
        epc.A00.setOnClickListener(onClickListener);
    }

    @Override // p000X.InterfaceC36346HOx
    public /* bridge */ /* synthetic */ EPC AME(ViewGroup viewGroup) {
        List list = C44C.A0J;
        View viewA0C = ECF.A0C(ECH.A06(viewGroup), viewGroup, C01932._name_removed__res_0x7f1e0470);
        FG5 fg5 = new FG5(viewA0C);
        fg5.A00 = (FrameLayout) AbstractC07540Bh.A02(viewA0C, R.id._name_removed__res_0x7f0b0990);
        fg5.A01 = (TextView) AbstractC07540Bh.A02(viewA0C, R.id._name_removed__res_0x7f0b098e);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return fg5;
    }
}
