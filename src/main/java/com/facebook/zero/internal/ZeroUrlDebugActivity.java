package com.facebook.zero.internal;

import android.graphics.Color;
import android.os.Bundle;
import android.text.Spannable;
import android.text.style.ForegroundColorSpan;
import android.widget.TextView;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.base.Preconditions;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Iterator;
import p000X.AbstractC19000nL;
import p000X.AbstractC47520Mji;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0M4;
import p000X.C18N;
import p000X.C271818c;
import p000X.C61382qP;
import p000X.ECF;
import p000X.ECG;
import p000X.ViewOnClickListenerC48815NbS;

/* loaded from: classes9.dex */
public class ZeroUrlDebugActivity extends FbFragmentActivity {
    public C0M4 A00;
    public C0M4 A01;
    public final C0M4 A02 = C271818c.A00(16915);

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        int i;
        super.A31(bundle);
        this.A00 = AbstractC93744aC.A0F();
        this.A01 = ECF.A0U(this, 49494);
        setContentView(C01932._name_removed__res_0x7f1e0823);
        TextView textView = (TextView) A2e(R.id._name_removed__res_0x7f0b0345);
        TextView textView2 = (TextView) A2e(R.id._name_removed__res_0x7f0b1318);
        if (C18N.A1W((FbSharedPreferences) ECG.A0t(this.A00), C61382qP.A02)) {
            textView.setText("Disable HTTP Logs");
            i = 66;
        } else {
            textView.setText("Enable HTTP Logs");
            i = 67;
        }
        ViewOnClickListenerC48815NbS.A01(textView, this, i);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        C0M4 c0m4 = this.A02;
        Iterator it = ((C61382qP) c0m4.get()).A01.iterator();
        while (it.hasNext()) {
            sbA0k.append(AnonymousClass001.A0h(it));
            sbA0k.append("\n");
        }
        textView2.setText(sbA0k.toString(), TextView.BufferType.SPANNABLE);
        String string = sbA0k.toString();
        Spannable spannable = (Spannable) textView2.getText();
        Iterator it2 = ((C61382qP) c0m4.get()).A01.iterator();
        while (it2.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it2);
            try {
                URI uri = new URI(strA0h);
                String[] strArr = AbstractC47520Mji.A00;
                int i2 = 0;
                while (true) {
                    String str = strArr[i2];
                    String host = uri.getHost();
                    Preconditions.checkNotNull(host);
                    if (host.matches(str)) {
                        for (int iIndexOf = string.indexOf(strA0h); iIndexOf >= 0; iIndexOf = string.indexOf(strA0h, iIndexOf + 1)) {
                            spannable.setSpan(new ForegroundColorSpan(Color.argb(255, 87, 25, 159)), iIndexOf, strA0h.length() + iIndexOf, 33);
                        }
                    } else {
                        i2++;
                        if (i2 < 22) {
                        }
                    }
                }
            } catch (URISyntaxException e) {
                AbstractC19000nL.A04("ZeroDebugPricingUtil", "Failed to parse URL for zero rating check", e);
            }
        }
        textView2.setText(spannable);
    }
}
