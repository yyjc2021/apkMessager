package com.facebook.payments.p2p.messenger.core.prefs.transactions;

import android.content.Context;
import android.util.AttributeSet;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.currency.CurrencyAmount;
import com.facebook.widget.CustomLinearLayout;
import p000X.AbstractC29281Ij;
import p000X.AbstractC36439HSu;
import p000X.C183928l4;
import p000X.C272118f;
import p000X.C40792JSm;
import p000X.C48049Msj;
import p000X.ECF;
import p000X.EnumC46560MFn;
import p000X.HVJ;

/* loaded from: classes8.dex */
public class SimpleMessengerPayHistoryItemView extends CustomLinearLayout {
    public C40792JSm A00;
    public final C183928l4 A01;

    public SimpleMessengerPayHistoryItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A01 = (C183928l4) C272118f.A01(66545);
        A0E(C01932._name_removed__res_0x7f1e072c);
    }

    public void A0F(C40792JSm c40792JSm) {
        int i;
        this.A00 = c40792JSm;
        AbstractC36439HSu.A1A(this);
        HVJ hvj = (HVJ) findViewById(R.id._name_removed__res_0x7f0b0f3b);
        String str = this.A00.A02;
        if (str == null) {
            str = "";
        }
        hvj.A09(str);
        String strA00 = this.A01.A00(new CurrencyAmount(this.A00.A01.mCurrency, r0.mAmountWithOffset));
        if (this.A00.A03) {
            strA00 = StringFormatUtil.formatStrLocaleSafe("- %s", strA00);
        }
        ECF.A0D(this, R.id._name_removed__res_0x7f0b0102).setText(strA00);
        MessengerPayHistoryStatusTextView messengerPayHistoryStatusTextView = (MessengerPayHistoryStatusTextView) findViewById(R.id._name_removed__res_0x7f0b153d);
        C48049Msj c48049Msj = this.A00.A00;
        messengerPayHistoryStatusTextView.setTypeface(c48049Msj.A00);
        EnumC46560MFn enumC46560MFn = c48049Msj.A01;
        if (messengerPayHistoryStatusTextView.A00 != enumC46560MFn) {
            messengerPayHistoryStatusTextView.A00 = enumC46560MFn;
            messengerPayHistoryStatusTextView.refreshDrawableState();
        }
        String str2 = c48049Msj.A02;
        if (AbstractC29281Ij.A0A(str2)) {
            i = 8;
        } else {
            messengerPayHistoryStatusTextView.setText(str2);
            i = 0;
        }
        messengerPayHistoryStatusTextView.setVisibility(i);
    }

    public SimpleMessengerPayHistoryItemView(Context context) {
        this(context, null);
    }

    public SimpleMessengerPayHistoryItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
