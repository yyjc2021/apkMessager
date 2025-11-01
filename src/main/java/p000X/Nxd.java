package p000X;

import android.content.DialogInterface;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.URLSpan;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.payments.shipping.model.MailingAddress;
import com.facebook.payments.shipping.model.ShippingCommonParams;
import com.facebook.payments.shipping.model.ShippingParams;
import com.facebook.payments.shipping.model.SimpleMailingAddress;

/* loaded from: classes9.dex */
public final class Nxd implements InterfaceC50521OWp {
    public DialogInterface.OnClickListener A00;
    public DialogInterface.OnClickListener A01;
    public C0M4 A02;
    public C0M4 A03;
    public InterfaceC76673fl A04;
    public ShippingCommonParams A05;
    public LKB A06;
    public AbstractC48678NGv A07;

    @Override // p000X.InterfaceC50521OWp
    public OS4 ApL(ViewGroup viewGroup, FbUserSession fbUserSession, ShippingParams shippingParams) {
        this.A05 = (ShippingCommonParams) shippingParams;
        LKB lkb = new LKB(viewGroup.getContext());
        this.A06 = lkb;
        lkb.A04.setText(2132023653);
        this.A06.A03.setMovementMethod(new LinkMovementMethod());
        LKB lkb2 = this.A06;
        int i = NOo.A02() ? 2132026863 : 2132023651;
        C0DK c0dk = new C0DK(this.A06.getResources());
        c0dk.A05(new URLSpan("https://m.facebook.com/policy"), 17);
        c0dk.A02(2132021328);
        c0dk.A01();
        SpannableString spannableStringA00 = c0dk.A00();
        spannableStringA00.setSpan(new C44995LIq(this, 2), 0, spannableStringA00.length(), 17);
        C0DK c0dk2 = new C0DK(this.A06.getResources());
        c0dk2.A02(i);
        c0dk2.A07("[[payments_terms_token]]", spannableStringA00);
        lkb2.A03.setText(c0dk2.A00());
        this.A06.A01.A00.setText(2132023652);
        ShippingCommonParams shippingCommonParams = this.A05;
        MailingAddress mailingAddress = shippingCommonParams.mailingAddress;
        if (mailingAddress != null && ((SimpleMailingAddress) mailingAddress).mIsDefault && shippingCommonParams.numOfMailingAddresses >= 1) {
            this.A06.A02.setChecked(true);
            this.A06.A02.setEnabled(false);
        }
        this.A06.A02.setOnCheckedChangeListener(new C48846Nby(this, 2));
        if (this.A05.mailingAddress == null) {
            this.A06.A05();
        } else {
            ViewOnClickListenerC48816NbT.A00(this.A06, this, fbUserSession, 35);
        }
        return this.A06;
    }

    @Override // p000X.InterfaceC50521OWp
    public void D2e(AbstractC48678NGv abstractC48678NGv) {
        this.A07 = abstractC48678NGv;
    }
}
