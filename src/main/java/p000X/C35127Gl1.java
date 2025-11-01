package p000X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.user.model.User;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gl1 */
/* loaded from: classes7.dex */
public final class C35127Gl1 implements InterfaceC36346HOx {
    public final C41665JlO A00 = (C41665JlO) AbstractC272018e.A05(101082);

    @Override // p000X.InterfaceC36346HOx
    public void AC4(View.OnClickListener onClickListener, G2B g2b, EPC epc) {
        String str;
        AnonymousClass066.A05(epc instanceof FG3);
        User user = g2b.A00;
        if (user != null && (str = g2b.A02) != null) {
            List list = C44C.A0J;
            FrameLayout frameLayout = ((FG3) epc).A00;
            frameLayout.removeAllViews();
            frameLayout.addView(this.A00.A01(frameLayout.getContext(), user, C01882._name_removed__res_0x7f190061));
            frameLayout.setContentDescription(str);
        }
        epc.A00.setOnClickListener(onClickListener);
    }

    @Override // p000X.InterfaceC36346HOx
    public EPC AME(ViewGroup viewGroup) {
        List list = C44C.A0J;
        View viewA0C = ECF.A0C(ECH.A06(viewGroup), viewGroup, C01932._name_removed__res_0x7f1e046f);
        FG3 fg3 = new FG3(viewA0C);
        fg3.A00 = (FrameLayout) AbstractC07540Bh.A02(viewA0C, R.id._name_removed__res_0x7f0b0990);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return fg3;
    }
}
