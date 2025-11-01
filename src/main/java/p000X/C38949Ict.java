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
import com.facebook.payments.p2m.invoicecreation.config.shared.P2mPaymentConfig;
import com.facebook.payments.p2p.datamodel.P2pPaymentConfig;
import com.facebook.payments.p2p.datamodel.P2pPaymentData;
import com.facebook.widget.text.BetterTextView;
import com.google.common.base.Preconditions;

/* renamed from: X.Ict, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38949Ict extends N3y {
    public C0M4 A00;
    public C0M4 A01;
    public InterfaceC76673fl A02;
    public C39216IjM A03;

    @Override // p000X.N3y
    public View A0D(Context context, ViewGroup viewGroup) {
        return this.A03;
    }

    @Override // p000X.N3y
    public Integer A0F() {
        return C0RG.A0C;
    }

    @Override // p000X.N3y
    public void A0G(Context context, Bundle bundle, FbUserSession fbUserSession, C62082rd c62082rd, MYY myy, P2pPaymentConfig p2pPaymentConfig, P2pPaymentData p2pPaymentData, N1Y n1y) {
        super.A00 = true;
        this.A03 = new C39216IjM(context);
        InvoiceData invoiceData = p2pPaymentData.A02;
        Preconditions.checkNotNull(invoiceData);
        P2mPaymentConfig p2mPaymentConfig = (P2mPaymentConfig) p2pPaymentConfig.A09;
        Preconditions.checkNotNull(p2mPaymentConfig);
        Preconditions.checkNotNull(invoiceData.A01);
        String str = invoiceData.A08;
        if (str.equals("BUYER_REQUEST") && p2mPaymentConfig.A03) {
            Preconditions.checkNotNull(this.A03);
            P2mPaymentConfig p2mPaymentConfig2 = (P2mPaymentConfig) p2pPaymentConfig.A09;
            Preconditions.checkNotNull(p2mPaymentConfig2);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (p2mPaymentConfig2.A03) {
                spannableStringBuilder.append((CharSequence) context.getString(p2mPaymentConfig2.A02 ? 2132030252 : 2132030253));
            }
            spannableStringBuilder.append((CharSequence) " ");
            SpannableString spannableStringValueOf = SpannableString.valueOf(context.getString(2132030255));
            AbstractC36440HSv.A0v(spannableStringValueOf, new C23029Avi(new DUD(context, this, 0), ECF.A0v(this.A00).B7S(), true));
            spannableStringBuilder.append((CharSequence) spannableStringValueOf);
            BetterTextView betterTextView = this.A03.A00;
            betterTextView.setText(spannableStringBuilder);
            betterTextView.setMovementMethod(new LinkMovementMethod());
            BetterTextView betterTextView2 = this.A03.A00;
            betterTextView2.setBackground(null);
            betterTextView2.setPadding(0, 0, 0, 0);
            betterTextView2.setGravity(1);
        } else {
            if (!str.equals("PAYMENT_REQUEST") || !p2mPaymentConfig.A04 || !C18N.A1X(C1CO.A08(), 36312767372531412L)) {
                this.A03.setVisibility(8);
                return;
            }
            Preconditions.checkNotNull(this.A03);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) context.getString(2132031667));
            spannableStringBuilder2.append((CharSequence) " ");
            String str2 = p2mPaymentConfig.A01;
            if (str2 != null && !str2.isEmpty()) {
                SpannableString spannableStringValueOf2 = SpannableString.valueOf(context.getString(2132023200));
                AbstractC36440HSv.A0v(spannableStringValueOf2, new C23029Avi(new KF3(this, context, str2, 1), ECF.A0v(this.A00).B7S(), true));
                spannableStringBuilder2.append((CharSequence) spannableStringValueOf2);
            }
            BetterTextView betterTextView3 = this.A03.A00;
            betterTextView3.setText(spannableStringBuilder2);
            betterTextView3.setMovementMethod(new LinkMovementMethod());
        }
        this.A03.setVisibility(0);
    }
}
