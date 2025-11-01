package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.StateSet;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.facebook.fbui.widget.layout.ImageBlockLayout;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.p2p.general.input.SimplePaymentMethodSecurityInfo;
import com.facebook.payments.p2p.model.PartialPaymentCard;
import com.facebook.payments.p2p.model.PaymentCard;
import com.facebook.payments.p2p.util.P2pCardFormParams;
import com.facebook.payments.paymentmethods.cardform.CardFormParams;
import com.facebook.resources.p103ui.FbSwitch;
import com.facebook.resources.p103ui.FbTextView;
import com.google.common.base.Preconditions;

/* loaded from: classes9.dex */
public final class NwG implements InterfaceC50843OfD {
    public AbstractC48678NGv A00;
    public final Nw1 A01 = (Nw1) AbstractC272018e.A05(132140);

    /* JADX WARN: Removed duplicated region for block: B:57:0x010f  */
    @Override // p000X.InterfaceC50843OfD
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public OS4 ApK(ViewGroup viewGroup, CardFormParams cardFormParams) throws Resources.NotFoundException {
        boolean z;
        P2pCardFormParams p2pCardFormParams = (P2pCardFormParams) cardFormParams;
        PaymentCard paymentCard = (PaymentCard) p2pCardFormParams.A00.fbPaymentCard;
        boolean z2 = p2pCardFormParams.A06;
        Preconditions.checkNotNull(paymentCard);
        C45240LaU c45240LaU = new C45240LaU(viewGroup.getContext());
        Context context = c45240LaU.getContext();
        c45240LaU.A01 = AbstractC22352AkD.A0J(context, 66203);
        c45240LaU.A0E(C01932._name_removed__res_0x7f1e05de);
        c45240LaU.A02 = (SimplePaymentMethodSecurityInfo) AbstractC07540Bh.A02(c45240LaU, R.id._name_removed__res_0x7f0b10dc);
        c45240LaU.A00 = AbstractC07540Bh.A02(c45240LaU, R.id._name_removed__res_0x7f0b0d30);
        c45240LaU.A08 = AbstractC36436HSr.A0j(c45240LaU, R.id._name_removed__res_0x7f0b0d32);
        c45240LaU.A06 = (FbSwitch) AbstractC07540Bh.A02(c45240LaU, R.id._name_removed__res_0x7f0b0d31);
        c45240LaU.A09 = AbstractC36436HSr.A0j(c45240LaU, R.id._name_removed__res_0x7f0b1206);
        c45240LaU.A07 = AbstractC36436HSr.A0j(c45240LaU, R.id._name_removed__res_0x7f0b0685);
        ECG.A1B(c45240LaU.A09, ECF.A0v(c45240LaU.A01));
        AbstractC22355AkG.A16(c45240LaU.A08, ECF.A0v(c45240LaU.A01));
        c45240LaU.A06.setTrackTintList(AbstractC36438HSt.A0O(new int[][]{new int[]{android.R.attr.state_checked}, StateSet.WILD_CARD}, ECF.A0v(c45240LaU.A01).B7L(), ECF.A0v(c45240LaU.A01).Ak6()));
        C41962JsX.A02(c45240LaU.A00);
        C41962JsX.A01(c45240LaU.A09);
        C41962JsX.A02(c45240LaU.A07);
        c45240LaU.setOrientation(1);
        c45240LaU.A0I(context.getResources().getDrawable(C01872._name_removed__res_0x7f180000));
        c45240LaU.A0G(c45240LaU.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190095));
        c45240LaU.A0H(c45240LaU.A07.getVisibility() == 8 ? 0 : 6);
        c45240LaU.A03 = paymentCard;
        c45240LaU.A0A = z2;
        Nw1 nw1 = this.A01;
        if (nw1.D9J(p2pCardFormParams) || p2pCardFormParams.A09) {
            c45240LaU.A07.setVisibility(8);
            c45240LaU.A0H(c45240LaU.A07.getVisibility() == 8 ? 0 : 6);
        }
        if (!nw1.D9J(p2pCardFormParams)) {
            z = p2pCardFormParams.A09;
        }
        int i = 8;
        if (!z && !p2pCardFormParams.A08) {
            if (paymentCard instanceof PartialPaymentCard) {
                throw new IllegalAccessError("Cannot access category for locally constructed PaymentCard");
            }
            if (paymentCard.A03 == MHE.A02) {
                i = 0;
            }
        }
        c45240LaU.A06.setChecked(AnonymousClass001.A1N(i));
        c45240LaU.A06.setEnabled(i == 0);
        c45240LaU.A0H(c45240LaU.A07.getVisibility() == 8 ? 0 : 6);
        if (p2pCardFormParams.A07) {
            c45240LaU.A06.setEnabled(false);
        }
        c45240LaU.A04 = cardFormParams;
        c45240LaU.A05 = this.A00;
        ViewOnClickListenerC48815NbS.A01(c45240LaU.A07, c45240LaU, 29);
        return c45240LaU;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00a7  */
    @Override // p000X.InterfaceC50843OfD
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public OS4 ArL(ViewGroup viewGroup, CardFormParams cardFormParams) throws Resources.NotFoundException {
        boolean z;
        int color;
        Drawable drawable;
        P2pCardFormParams p2pCardFormParams = (P2pCardFormParams) cardFormParams;
        Context context = viewGroup.getContext();
        C46371Lyg c46371Lyg = new C46371Lyg(context);
        Context context2 = c46371Lyg.getContext();
        c46371Lyg.A03 = (J8T) AbstractC272018e.A07(context2, 115242);
        c46371Lyg.A02 = AbstractC36437HSs.A0i(context2);
        c46371Lyg.A0E(C01932._name_removed__res_0x7f1e05df);
        c46371Lyg.setOrientation(1);
        c46371Lyg.A05 = AbstractC36436HSr.A0j(c46371Lyg, R.id._name_removed__res_0x7f0b1207);
        c46371Lyg.A01 = (ImageBlockLayout) AbstractC07540Bh.A02(c46371Lyg, R.id._name_removed__res_0x7f0b070c);
        c46371Lyg.A00 = (ImageView) AbstractC07540Bh.A02(c46371Lyg, R.id._name_removed__res_0x7f0b070b);
        c46371Lyg.A04 = AbstractC36436HSr.A0j(c46371Lyg, R.id._name_removed__res_0x7f0b070d);
        ECG.A1B(c46371Lyg.A05, (MigColorScheme) ECG.A0t(c46371Lyg.A02));
        AbstractC93744aC.A17(context2);
        Resources resources = c46371Lyg.getResources();
        c46371Lyg.A00.setImageDrawable(C45801zo.A00(resources, resources.getDrawable(C01892.dpo_icon), context2.getColor(C01872._name_removed__res_0x7f180075)));
        J8T j8t = c46371Lyg.A03;
        Preconditions.checkNotNull(j8t);
        j8t.A00(c46371Lyg.A04, "[[contact_us_link]]", resources.getString(2132021820), "https://m.facebook.com/help/contact/223254857690713", 2132021821);
        C41962JsX.A01(c46371Lyg.A05);
        if (!this.A01.D9J(p2pCardFormParams)) {
            z = p2pCardFormParams.A09;
        }
        int i = 8;
        if (!z && p2pCardFormParams.A08) {
            i = 0;
        }
        c46371Lyg.A05.setVisibility(i);
        AbstractC44812L6r.A1G(context);
        if (p2pCardFormParams.A07) {
            c46371Lyg.A01.setVisibility(0);
            c46371Lyg.A05.setEnabled(false);
            FbTextView fbTextView = c46371Lyg.A05;
            color = context2.getColor(C01872._name_removed__res_0x7f1800da);
            drawable = fbTextView.getCompoundDrawables()[0];
        } else {
            c46371Lyg.A01.setVisibility(8);
            c46371Lyg.A05.setEnabled(true);
            FbTextView fbTextView2 = c46371Lyg.A05;
            color = context2.getColor(C01872._name_removed__res_0x7f180001);
            drawable = fbTextView2.getCompoundDrawables()[0];
        }
        C45801zo.A00(resources, drawable, color);
        c46371Lyg.A0F(this.A00);
        return c46371Lyg;
    }

    @Override // p000X.OUO
    public void D2e(AbstractC48678NGv abstractC48678NGv) {
        this.A00 = abstractC48678NGv;
    }
}
