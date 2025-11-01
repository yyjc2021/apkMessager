package p000X;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.payments.invoice.creation.p087v2.model.InvoiceData;
import com.facebook.payments.p2p.datamodel.P2pPaymentConfig;
import com.facebook.payments.p2p.datamodel.P2pPaymentData;
import com.facebook.widget.text.BetterTextView;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.Icv, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38951Icv extends N3y {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C38050I5r A04;
    public InvoiceData A05;
    public C39216IjM A06;

    @Override // p000X.N3y
    public View A0D(Context context, ViewGroup viewGroup) {
        C24750yX.A0G(context, 0);
        if (this.A06 == null) {
            throw AnonymousClass001.A0O();
        }
        C38050I5r c38050I5r = this.A04;
        if (c38050I5r == null || !c38050I5r.getBooleanValue(-2109392274)) {
            C39216IjM c39216IjM = this.A06;
            C24750yX.A0F(c39216IjM);
            c39216IjM.setVisibility(8);
        } else {
            AbstractC93754aD.A13(context);
            C39216IjM c39216IjM2 = this.A06;
            C24750yX.A0F(c39216IjM2);
            C38050I5r c38050I5r2 = this.A04;
            C24750yX.A0F(c38050I5r2);
            String strA0t = c38050I5r2.A0t(-227758988);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) context.getString(2132031233));
            if (strA0t != null && strA0t.length() != 0) {
                spannableStringBuilder.append((CharSequence) " ");
                SpannableString spannableStringValueOf = SpannableString.valueOf(context.getString(2132023200));
                AbstractC36440HSv.A0v(spannableStringValueOf, new C23029Avi(new KF3(context, this, strA0t, 0), AbstractC165627oS.A0o(this.A01).B7S(), true));
                spannableStringBuilder.append((CharSequence) spannableStringValueOf);
            }
            BetterTextView betterTextView = c39216IjM2.A00;
            betterTextView.setText(spannableStringBuilder);
            betterTextView.setMovementMethod(new LinkMovementMethod());
            C39216IjM c39216IjM3 = this.A06;
            C24750yX.A0F(c39216IjM3);
            c39216IjM3.setVisibility(0);
        }
        return this.A06;
    }

    @Override // p000X.N3y
    public ListenableFuture A0E(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        if (this.A05 == null) {
            throw AnonymousClass001.A0O();
        }
        C273418w.A0G(this.A02);
        InvoiceData invoiceData = this.A05;
        C24750yX.A0F(invoiceData);
        return C2AA.A01(new KJ7(this, 3), C41107JcG.A00(fbUserSession, invoiceData.A0A));
    }

    @Override // p000X.N3y
    public Integer A0F() {
        return C0RG.A00;
    }

    @Override // p000X.N3y
    public void A0G(Context context, Bundle bundle, FbUserSession fbUserSession, C62082rd c62082rd, MYY myy, P2pPaymentConfig p2pPaymentConfig, P2pPaymentData p2pPaymentData, N1Y n1y) {
        C24750yX.A0G(context, 0);
        AbstractC22363AkO.A1U(fbUserSession, c62082rd, p2pPaymentData, p2pPaymentConfig);
        C18O.A1P(n1y, 5, myy);
        super.A00 = true;
        this.A06 = new C39216IjM(context);
        this.A05 = p2pPaymentData.A02;
    }
}
