package p000X;

import android.content.res.Resources;
import android.net.Uri;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.payments.confirmation.HeroImageConfirmationRowView;

/* loaded from: classes9.dex */
public abstract class LMA extends C44C {
    public void A0A(FbUserSession fbUserSession, InterfaceC44120KrQ interfaceC44120KrQ) throws Resources.NotFoundException {
        Integer num;
        ViewGroup.LayoutParams layoutParams;
        int dimensionPixelSize;
        C49695Nuf c49695Nuf = (C49695Nuf) interfaceC44120KrQ;
        HeroImageConfirmationRowView heroImageConfirmationRowView = (HeroImageConfirmationRowView) this.A0I;
        String str = c49695Nuf.A01;
        if (str == null || str.isEmpty() || (num = c49695Nuf.A00) == null) {
            return;
        }
        FbDraweeView fbDraweeView = heroImageConfirmationRowView.A00;
        Uri uri = Uri.parse(str);
        CallerContext callerContext = HeroImageConfirmationRowView.A01;
        C24750yX.A0G(fbDraweeView, 0);
        FhY.A00(callerContext, fbDraweeView, C5LL.A01(uri, null));
        heroImageConfirmationRowView.A00.setVisibility(0);
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            heroImageConfirmationRowView.A00.A0B(InterfaceC84623wX.A01);
            return;
        }
        if (iIntValue == 1) {
            heroImageConfirmationRowView.A00.getLayoutParams().height = heroImageConfirmationRowView.getResources().getDimensionPixelSize(2132344848);
            layoutParams = heroImageConfirmationRowView.A00.getLayoutParams();
            dimensionPixelSize = (heroImageConfirmationRowView.A00.getResources().getDisplayMetrics().widthPixels * 6) / 7;
        } else {
            if (iIntValue != 2) {
                throw AbstractC44814L6t.A0s("Unsupported ", "EDGE_TO_EDGE");
            }
            ViewGroup.LayoutParams layoutParams2 = heroImageConfirmationRowView.A00.getLayoutParams();
            Resources resources = heroImageConfirmationRowView.getResources();
            layoutParams2.height = resources.getDimensionPixelSize(2132344848);
            layoutParams = heroImageConfirmationRowView.A00.getLayoutParams();
            dimensionPixelSize = resources.getDimensionPixelSize(2132344848);
        }
        layoutParams.width = dimensionPixelSize;
    }

    public void A0B(AbstractC48678NGv abstractC48678NGv) {
    }
}
