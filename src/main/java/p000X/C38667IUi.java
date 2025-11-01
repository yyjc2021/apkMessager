package p000X;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.ViewAnimator;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.currency.CurrencyAmount;
import com.facebook.payments.p093ui.DollarIconEditText;
import com.facebook.payments.p2p.messenger.core.thread.PaymentBubbleMediaView;
import com.facebook.payments.p2p.messenger.core.thread.PaymentBubbleThemeView;

/* renamed from: X.IUi */
/* loaded from: classes8.dex */
public final class C38667IUi extends AbstractC63432tz {
    public static final CallerContext A04 = CallerContext.A06(C38993IeA.class);

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1D3 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C40968JZx A03;

    public C38667IUi() {
        super("P2pPaymentBubbleV2MediaComponent");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0011  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0r(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C44301x5 c44301x5, C49852Hm c49852Hm, int i, int i2) {
        float f;
        C40968JZx c40968JZx = this.A03;
        if (c40968JZx.A03 == null && c40968JZx.A04 == null) {
            f = 1.7777778f;
            if (c40968JZx.A01 != null) {
            }
        } else {
            f = 1.0f;
        }
        AbstractC53732aN.A03(c44301x5, f, i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        PaymentBubbleMediaView paymentBubbleMediaView;
        View view = (View) obj;
        C40968JZx c40968JZx = this.A03;
        MigColorScheme migColorScheme = this.A02;
        C1D3 c1d3 = this.A01;
        ViewAnimator viewAnimator = (ViewAnimator) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b105e);
        AbstractC165617oR.A11(view, migColorScheme.CsG(new C2O6(migColorScheme.BHB(), -14408668)));
        I6E i6e = c40968JZx.A03;
        if (i6e != null) {
            viewAnimator.setDisplayedChild(0);
            ImageView imageView = (ImageView) AbstractC07540Bh.A02(viewAnimator, R.id._name_removed__res_0x7f0b10c4);
            imageView.setVisibility(0);
            if (i6e.A0R(I6D.class, 1485908799) != null && ECF.A0Q(i6e, I6D.class, 1485908799).A0n() != null) {
                AbstractC40456JEz.A00(C0C4.A04(ECF.A0Q(i6e, I6D.class, 1485908799).A0n()), imageView, CallerContext.A06(C38993IeA.class), 0.0f, 0.0f, 0, 0);
            }
        } else {
            C45908LmE c45908LmE = c40968JZx.A04;
            if (c45908LmE != null) {
                viewAnimator.setDisplayedChild(1);
                PaymentBubbleThemeView paymentBubbleThemeView = (PaymentBubbleThemeView) AbstractC07540Bh.A02(viewAnimator, R.id._name_removed__res_0x7f0b10c7);
                paymentBubbleThemeView.A0F(c45908LmE);
                paymentBubbleMediaView = paymentBubbleThemeView;
            } else {
                C58462jc c58462jc = c40968JZx.A01;
                if (c58462jc != null) {
                    viewAnimator.setDisplayedChild(2);
                    PaymentBubbleMediaView paymentBubbleMediaView2 = (PaymentBubbleMediaView) AbstractC07540Bh.A02(viewAnimator, R.id._name_removed__res_0x7f0b10c5);
                    paymentBubbleMediaView2.A0F(c58462jc);
                    paymentBubbleMediaView = paymentBubbleMediaView2;
                } else {
                    AbstractC07540Bh.A02(viewAnimator, R.id._name_removed__res_0x7f0b10c4).setVisibility(0);
                }
            }
            paymentBubbleMediaView.setVisibility(0);
        }
        DollarIconEditText dollarIconEditText = (DollarIconEditText) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b177c);
        AbstractC22355AkG.A16(dollarIconEditText, migColorScheme);
        CurrencyAmount currencyAmountA00 = c40968JZx.A00();
        dollarIconEditText.A04(currencyAmountA00.A00);
        dollarIconEditText.A03(currencyAmountA00.A03(C0RG.A0N, c1d3.A04()));
        TextView textViewA0l = AbstractC36435HSq.A0l(view, R.id._name_removed__res_0x7f0b0dbf);
        String str = c40968JZx.A0B;
        if (TextUtils.isEmpty(str)) {
            textViewA0l.setVisibility(8);
        } else {
            textViewA0l.setVisibility(0);
            AbstractC22355AkG.A16(textViewA0l, migColorScheme);
            textViewA0l.setText(str);
        }
        if (c40968JZx.A08.booleanValue()) {
            dollarIconEditText.setVisibility(8);
            textViewA0l.setVisibility(8);
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0v(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        View view = (View) obj;
        ((FbDraweeView) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b10c4)).A08(null, A04);
        ((PaymentBubbleThemeView) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b10c7)).A00.A08(null, PaymentBubbleThemeView.A01);
        ((PaymentBubbleMediaView) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b10c5)).A00.A08(null, PaymentBubbleMediaView.A01);
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x001c, code lost:
    
        if (r1.equals(r0) == false) goto L49;
     */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C38667IUi c38667IUi = (C38667IUi) c1gb;
                MigColorScheme migColorScheme = this.A02;
                MigColorScheme migColorScheme2 = c38667IUi.A02;
                if (migColorScheme == null) {
                    if (migColorScheme2 != null) {
                        return false;
                    }
                }
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c38667IUi.A00;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                C1D3 c1d3 = this.A01;
                C1D3 c1d32 = c38667IUi.A01;
                if (c1d3 != null) {
                    if (!c1d3.equals(c1d32)) {
                        return false;
                    }
                } else if (c1d32 != null) {
                    return false;
                }
                C40968JZx c40968JZx = this.A03;
                C40968JZx c40968JZx2 = c38667IUi.A03;
                if (c40968JZx != null) {
                    if (!c40968JZx.equals(c40968JZx2)) {
                        return false;
                    }
                } else if (c40968JZx2 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public EnumC472725y getMountType() {
        return EnumC472725y.VIEW;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        return LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e05dc, (ViewGroup) null);
    }
}
