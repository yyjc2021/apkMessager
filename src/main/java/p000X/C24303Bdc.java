package p000X;

import android.text.Html;
import android.text.Spanned;
import android.view.View;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bdc */
/* loaded from: classes6.dex */
public final class C24303Bdc extends C1H4 {
    public View.OnClickListener A00;
    public MigColorScheme A01;
    public InterfaceC36401HRb A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        AbstractC165637oT.A12(c41681s6.A0C);
        C29Y c29y = C29X.A02;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22362AkN.A0m(this.A01));
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93934aX c93934aXA0X = AbstractC22355AkG.A0X(c41681s62, false);
        c93934aXA0X.A2Q();
        c93934aXA0X.A2T(this.A01);
        AbstractC22361AkM.A1I(c2h4A0V, c93934aXA0X, this.A02, false);
        Spanned spannedFromHtml = Html.fromHtml("Thank you for dogfooding GenAI Stickers in Messenger Android! The text prompts you send to GenAI Stickers, the four AI generated stickers created in response to the text prompt, and the AI generated sticker you ultimately send in Messenger Android may be stored and retained by the Generative AI team, and used to further train the Sticker Generator and as otherwise specified in our Data Policy. Do not include personal information (for example, name, address, email, or phone number) in your text prompts.<br><br>The text prompts you send to GenAI Stickers, the four AI generated stickers created in response to the text prompt, and the AI generated sticker you ultimately send in Messenger Android will be retained for 2 years.<br><br>Do not share any AI generated stickers outside of this dogfooding experience, including on any of your personal accounts. Remember that you should not share outputs from the tool externally. Do not use GenAI Stickers if you are located within the EU or in Japan.<br><br>Your use of GenAI Stickers in Messenger Android is completely voluntary. If you choose to interact with GenAI Stickers, you may find some AI generated stickers surprising, inaccurate, or offensive. Please report any troubling content so we can continue to improve the technology. For more information about your privacy rights, please see the employee <a href=\"https://www.internalfb.com/intern/people/portal/facebook-inc/company-policies/privacy-policies\">Privacy Policies</a>.");
        BW5 bw5 = new BW5(new BT7(new ViewOnClickListenerC27913DEm(this, 9), null, "OK", null), CAZ.A00(COA.A09, null), spannedFromHtml, null, "[Employee only] AI Stickers", null, true, true);
        BZ5 bz5A05 = C25451Bwp.A05(c41681s62);
        bz5A05.A2P(this.A01);
        bz5A05.A01.A01 = bw5;
        C25451Bwp c25451BwpA2N = bz5A05.A2N();
        C24750yX.A0C(c25451BwpA2N);
        return AbstractC165607oQ.A0Y(c25451BwpA2N, c41681s6, c2h4A0V, c29xA0d);
    }
}
