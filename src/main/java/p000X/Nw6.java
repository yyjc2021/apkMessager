package p000X;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.view.ContextThemeWrapper;
import androidx.appcompat.widget.Toolbar;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.p116ui.legacynavbar.LegacyNavigationBar;
import com.facebook.payments.p093ui.titlebar.model.PaymentsTitleBarStyle;
import com.facebook.payments.paymentmethods.cardform.CardFormActivity;
import com.facebook.widget.titlebar.TitleBarButtonSpec;
import com.google.common.collect.ImmutableList;

/* loaded from: classes9.dex */
public final class Nw6 implements InterfaceC50535OXi {
    public final /* synthetic */ CardFormActivity A00;

    public Nw6(CardFormActivity cardFormActivity) {
        this.A00 = cardFormActivity;
    }

    @Override // p000X.InterfaceC50535OXi
    public void Btl() {
    }

    @Override // p000X.InterfaceC50535OXi
    public void Btm(Intent intent) {
        CardFormActivity cardFormActivity = this.A00;
        if (intent != null) {
            AbstractC21730s9.A00(cardFormActivity, intent, -1);
        } else {
            cardFormActivity.setResult(-1);
        }
        cardFormActivity.finish();
    }

    @Override // p000X.InterfaceC50535OXi
    public void C6i(boolean z) {
        CardFormActivity cardFormActivity = this.A00;
        if (cardFormActivity.A03 != null) {
            JUQ juq = cardFormActivity.A07;
            juq.A00 = ECH.A00(z ? 1 : 0);
            juq.A08 = true;
            juq.A03 = C01932._name_removed__res_0x7f1e028e;
            juq.A02 = AbstractC22353AkE.A03(cardFormActivity, z ? EnumC41571rt.A1X : EnumC41571rt.A0e);
            LegacyNavigationBar legacyNavigationBar = cardFormActivity.A03;
            if (legacyNavigationBar != null) {
                legacyNavigationBar.Cwm(ImmutableList.m411of((Object) new TitleBarButtonSpec(juq)));
                return;
            }
            return;
        }
        C46908MVv c46908MVv = cardFormActivity.A01;
        cardFormActivity.A2g();
        if (c46908MVv.A06.AeC().cardFormStyleParams.paymentsDecoratorParams.paymentsTitleBarStyle != PaymentsTitleBarStyle.A05 || c46908MVv.A01 == null) {
            JUQ juq2 = c46908MVv.A09;
            juq2.A08 = z;
            InterfaceC50571OZg interfaceC50571OZg = c46908MVv.A08;
            if (interfaceC50571OZg != null) {
                InterfaceC50571OZg.A01(interfaceC50571OZg, juq2);
                return;
            }
            return;
        }
        JUQ juq3 = c46908MVv.A09;
        juq3.A00 = ECH.A00(z ? 1 : 0);
        juq3.A08 = true;
        juq3.A03 = C01932._name_removed__res_0x7f1e061e;
        Context context = c46908MVv.A00;
        juq3.A02 = z ? C0DE.A01(new ContextThemeWrapper(context, C01942._name_removed__res_0x7f1f0370), R.attr.textColorPrimary, context.getColor(C01872._name_removed__res_0x7f180001)) : context.getColor(C01872._name_removed__res_0x7f1800da);
        InterfaceC50571OZg interfaceC50571OZg2 = c46908MVv.A08;
        if (interfaceC50571OZg2 != null) {
            InterfaceC50571OZg.A01(interfaceC50571OZg2, juq3);
        }
        Toolbar toolbar = c46908MVv.A01;
        if (toolbar != null) {
            AbstractC165607oQ.A0B(toolbar, com.facebook.orca.R.id._name_removed__res_0x7f0b0f50).setText(c46908MVv.A0A);
        }
    }
}
