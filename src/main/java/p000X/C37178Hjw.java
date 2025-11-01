package p000X;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fos.headers.transparency.HeaderTransparencyInterstitialActivity;
import com.facebook.messaging.model.messages.Message;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$color.C01872;
import com.facebook.payments.paymentmethods.model.PayPalBillingAgreement;

/* renamed from: X.Hjw */
/* loaded from: classes8.dex */
public final class C37178Hjw extends ClickableSpan {

    /* renamed from: $t */
    public final int f2202$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C37178Hjw(int i, Object obj, Object obj2, Object obj3) {
        this.f2202$t = i;
        this.A00 = obj3;
        this.A02 = obj2;
        this.A01 = obj;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        C48648NEk c48648NEk;
        boolean zA1X;
        int iA08;
        EnumC40074Izo enumC40074Izo;
        InterfaceC44299KuK interfaceC44299KuK;
        switch (this.f2202$t) {
            case 0:
                C40806JTh c40806JTh = (C40806JTh) this.A00;
                if (C18N.A1W(C18N.A0Q(c40806JTh.A01), JK7.A0A)) {
                    AbstractC10200Or.A0B((Context) this.A01, AbstractC93734aB.A0D(C0C4.A05("https://www.facebook.com/help/1137953062904148?ref=zero_header_transparency_banner")));
                    c48648NEk = (C48648NEk) c40806JTh.A02.get();
                    C0M4 c0m4 = c40806JTh.A05;
                    zA1X = AbstractC36440HSv.A1X(c0m4);
                    iA08 = AbstractC36440HSv.A08(c0m4);
                    enumC40074Izo = EnumC40074Izo.A06;
                } else {
                    Context context = (Context) this.A01;
                    AbstractC10200Or.A09(context, C18N.A0E(context, HeaderTransparencyInterstitialActivity.class));
                    c48648NEk = (C48648NEk) c40806JTh.A02.get();
                    C0M4 c0m42 = c40806JTh.A05;
                    zA1X = AbstractC36440HSv.A1X(c0m42);
                    iA08 = AbstractC36440HSv.A08(c0m42);
                    enumC40074Izo = EnumC40074Izo.A03;
                }
                c48648NEk.A01(enumC40074Izo, "fb4a_login_page", null, iA08, AbstractC36438HSt.A0L(((C41758Jn3) c40806JTh.A03.get()).A04), true, zA1X);
                return;
            case 1:
                AbstractC10200Or.A0B((Context) this.A01, AbstractC93734aB.A0D(C0C4.A05(((URLSpan) this.A02).getURL())));
                return;
            case 2:
                interfaceC44299KuK = (InterfaceC44299KuK) this.A02;
                if (interfaceC44299KuK == null) {
                    return;
                }
                break;
            case 3:
                interfaceC44299KuK = (InterfaceC44299KuK) this.A02;
                break;
            case 4:
                IYN iyn = (IYN) this.A02;
                CallerContext callerContext = IYN.A0L;
                C6TN c6tn = iyn.A0D;
                if (c6tn != null) {
                    Message message = (Message) this.A01;
                    InterfaceC22325Ajm interfaceC22325Ajm = c6tn.A00.A02;
                    if (interfaceC22325Ajm != null) {
                        interfaceC22325Ajm.C9f(message);
                    }
                }
                C273418w c273418w = iyn.A0A;
                C06D.A02(c273418w);
                C208969wT c208969wT = (C208969wT) C273418w.A0D(c273418w);
                FbUserSession fbUserSession = (FbUserSession) this.A00;
                C181488gO c181488gO = iyn.A0F;
                C24750yX.A0F(c181488gO);
                Message message2 = c181488gO.A03;
                C24750yX.A0B(message2);
                c208969wT.A01(fbUserSession, message2);
                return;
            case 5:
                ((C49753Nxg) this.A00).A05.A03(AbstractC93734aB.A0C().setData(C0C4.A04(((PayPalBillingAgreement) this.A02).cibTermsUrl).buildUpon().build()));
                return;
            default:
                C41681s6 c41681s6 = (C41681s6) this.A00;
                C06I c06i = (C06I) this.A01;
                c06i.A05().A0B(c41681s6.A0C, AbstractC93734aB.A0D(AbstractC93734aB.A0F("https://www.facebook.com/help/622616883312812?ref=learn_more")));
                return;
        }
        interfaceC44299KuK.Bvi();
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        int iAwF;
        switch (this.f2202$t) {
            case 2:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                iAwF = ((MigColorScheme) this.A01).AwF();
                break;
            case 3:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                iAwF = ((MigColorScheme) this.A01).AwF();
                break;
            case 4:
                C24750yX.A0G(textPaint, 0);
                super.updateDrawState(textPaint);
                AbstractC39236Ik6 abstractC39236Ik6 = (AbstractC39236Ik6) this.A02;
                C24750yX.A0C(abstractC39236Ik6.getResources());
                CallerContext callerContext = IYN.A0L;
                InterfaceC187048r6 interfaceC187048r6 = abstractC39236Ik6.A00.A00;
                textPaint.setColor(interfaceC187048r6 != null ? interfaceC187048r6.BOV() : -16089857);
                textPaint.setUnderlineText(false);
                return;
            case 5:
                textPaint.setUnderlineText(false);
                textPaint.setFakeBoldText(true);
                iAwF = AbstractC22353AkE.A03(((View) this.A01).getContext(), EnumC41571rt.A0B);
                break;
            case 6:
                C24750yX.A0G(textPaint, 0);
                iAwF = AbstractC22353AkE.A03(((C41681s6) this.A00).A0C, EnumC41571rt.A0B);
                break;
            default:
                C40806JTh c40806JTh = (C40806JTh) this.A00;
                Context context = (Context) this.A01;
                C02P c02p = C02P.A0Q;
                C02P c02p2 = c40806JTh.A00;
                int i = C01872._name_removed__res_0x7f1801af;
                if (c02p == c02p2) {
                    i = C01872._name_removed__res_0x7f1801a5;
                }
                AbstractC36436HSr.A0w(context, textPaint, i);
                return;
        }
        textPaint.setColor(iAwF);
    }
}
