package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.ViewStub;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.text.BetterButton;
import com.facebook.widget.text.BetterTextView;
import com.google.common.base.Preconditions;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KFC implements InterfaceC44320Kuf {
    public Context A00;

    @Override // p000X.InterfaceC44320Kuf
    public InterfaceC44319Kue B4t(FbUserSession fbUserSession, ThreadSummary threadSummary, EnumC46592MHa enumC46592MHa) throws Resources.NotFoundException {
        String string;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        String string2;
        int iOrdinal = enumC46592MHa.ordinal();
        if (iOrdinal == 1) {
            string = this.A00.getResources().getString(2132019617);
            i = 2132019615;
            i2 = C01892.dollar;
            i3 = 2132019614;
            i4 = C01892.debit_card;
            i5 = 2132019616;
        } else {
            if (iOrdinal != 2) {
                if (iOrdinal != 0) {
                    throw AnonymousClass002.A05(enumC46592MHa, "Invalid PaymentAwarenessMode provided: ", AnonymousClass001.A0k());
                }
                Context context = this.A00;
                string = context.getResources().getString(2132029852);
                string2 = context.getResources().getString(2132029851);
                i = 2132029850;
                i2 = C01892.checkmark;
                i3 = 2132029848;
                i4 = C01892.fingerprint;
                i5 = 2132029849;
                i6 = C01892.debit_card;
                i7 = 2132029846;
                i8 = C01932._name_removed__res_0x7f1e05cd;
                C39225Ijr c39225Ijr = new C39225Ijr(this.A00, null, 0);
                c39225Ijr.A0E(C01932._name_removed__res_0x7f1e018c);
                c39225Ijr.A06 = AbstractC93764aE.A0P(c39225Ijr, R.id._name_removed__res_0x7f0b1707);
                c39225Ijr.A04 = AbstractC93764aE.A0P(c39225Ijr, R.id._name_removed__res_0x7f0b15d0);
                c39225Ijr.A02 = AbstractC93764aE.A0P(c39225Ijr, R.id._name_removed__res_0x7f0b0899);
                c39225Ijr.A03 = AbstractC93764aE.A0P(c39225Ijr, R.id._name_removed__res_0x7f0b13eb);
                c39225Ijr.A05 = AbstractC93764aE.A0P(c39225Ijr, R.id._name_removed__res_0x7f0b16cb);
                c39225Ijr.A01 = (BetterButton) AbstractC07540Bh.A02(c39225Ijr, R.id._name_removed__res_0x7f0b0057);
                c39225Ijr.A00 = (ViewStub) AbstractC07540Bh.A02(c39225Ijr, R.id._name_removed__res_0x7f0b08dd);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                Preconditions.checkArgument(!AbstractC29281Ij.A0A(string));
                c39225Ijr.A06.setText(string);
                c39225Ijr.A04.setText(string2);
                BetterTextView betterTextView = c39225Ijr.A02;
                betterTextView.setText(i);
                betterTextView.setCompoundDrawablesWithIntrinsicBounds(i2, 0, 0, 0);
                Context context2 = c39225Ijr.getContext();
                int color = context2.getColor(C01872._name_removed__res_0x7f180106);
                Resources resources = c39225Ijr.getResources();
                C45801zo.A00(resources, betterTextView.getCompoundDrawables()[0], color);
                BetterTextView betterTextView2 = c39225Ijr.A03;
                betterTextView2.setText(i3);
                betterTextView2.setCompoundDrawablesWithIntrinsicBounds(i4, 0, 0, 0);
                C45801zo.A00(resources, betterTextView2.getCompoundDrawables()[0], context2.getColor(C01872._name_removed__res_0x7f180106));
                BetterTextView betterTextView3 = c39225Ijr.A05;
                betterTextView3.setText(i5);
                betterTextView3.setCompoundDrawablesWithIntrinsicBounds(i6, 0, 0, 0);
                C45801zo.A00(resources, betterTextView3.getCompoundDrawables()[0], context2.getColor(C01872._name_removed__res_0x7f180106));
                c39225Ijr.A01.setText(i7);
                ViewStub viewStub = c39225Ijr.A00;
                Preconditions.checkNotNull(viewStub);
                viewStub.setLayoutResource(i8);
                C43961wV c43961wV = new C43961wV();
                c43961wV.A01 = viewStub;
                c43961wV.A04();
                return c39225Ijr;
            }
            string = this.A00.getResources().getString(2132019621);
            i = 2132019619;
            i2 = C01892.dollar;
            i3 = 2132019618;
            i4 = C01892.debit_card;
            i5 = 2132019620;
        }
        i6 = C01892.fingerprint;
        i7 = 2132029486;
        i8 = C01932._name_removed__res_0x7f1e05f4;
        string2 = null;
        C39225Ijr c39225Ijr2 = new C39225Ijr(this.A00, null, 0);
        c39225Ijr2.A0E(C01932._name_removed__res_0x7f1e018c);
        c39225Ijr2.A06 = AbstractC93764aE.A0P(c39225Ijr2, R.id._name_removed__res_0x7f0b1707);
        c39225Ijr2.A04 = AbstractC93764aE.A0P(c39225Ijr2, R.id._name_removed__res_0x7f0b15d0);
        c39225Ijr2.A02 = AbstractC93764aE.A0P(c39225Ijr2, R.id._name_removed__res_0x7f0b0899);
        c39225Ijr2.A03 = AbstractC93764aE.A0P(c39225Ijr2, R.id._name_removed__res_0x7f0b13eb);
        c39225Ijr2.A05 = AbstractC93764aE.A0P(c39225Ijr2, R.id._name_removed__res_0x7f0b16cb);
        c39225Ijr2.A01 = (BetterButton) AbstractC07540Bh.A02(c39225Ijr2, R.id._name_removed__res_0x7f0b0057);
        c39225Ijr2.A00 = (ViewStub) AbstractC07540Bh.A02(c39225Ijr2, R.id._name_removed__res_0x7f0b08dd);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Preconditions.checkArgument(!AbstractC29281Ij.A0A(string));
        c39225Ijr2.A06.setText(string);
        c39225Ijr2.A04.setText(string2);
        BetterTextView betterTextView4 = c39225Ijr2.A02;
        betterTextView4.setText(i);
        betterTextView4.setCompoundDrawablesWithIntrinsicBounds(i2, 0, 0, 0);
        Context context22 = c39225Ijr2.getContext();
        int color2 = context22.getColor(C01872._name_removed__res_0x7f180106);
        Resources resources2 = c39225Ijr2.getResources();
        C45801zo.A00(resources2, betterTextView4.getCompoundDrawables()[0], color2);
        BetterTextView betterTextView22 = c39225Ijr2.A03;
        betterTextView22.setText(i3);
        betterTextView22.setCompoundDrawablesWithIntrinsicBounds(i4, 0, 0, 0);
        C45801zo.A00(resources2, betterTextView22.getCompoundDrawables()[0], context22.getColor(C01872._name_removed__res_0x7f180106));
        BetterTextView betterTextView32 = c39225Ijr2.A05;
        betterTextView32.setText(i5);
        betterTextView32.setCompoundDrawablesWithIntrinsicBounds(i6, 0, 0, 0);
        C45801zo.A00(resources2, betterTextView32.getCompoundDrawables()[0], context22.getColor(C01872._name_removed__res_0x7f180106));
        c39225Ijr2.A01.setText(i7);
        ViewStub viewStub2 = c39225Ijr2.A00;
        Preconditions.checkNotNull(viewStub2);
        viewStub2.setLayoutResource(i8);
        C43961wV c43961wV2 = new C43961wV();
        c43961wV2.A01 = viewStub2;
        c43961wV2.A04();
        return c39225Ijr2;
    }
}
