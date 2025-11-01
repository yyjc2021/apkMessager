package p000X;

import android.content.res.Resources;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.informationidentify.model.PIIQuestion;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.widget.text.BetterEditTextView;
import com.facebook.widget.text.BetterTextView;
import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;
import com.google.android.material.textfield.TextInputLayout;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes9.dex */
public final class LMB extends C44C {
    public Resources A00;
    public FbUserSession A01;
    public C48342Mzd A02;
    public PIIQuestion A03;
    public C48174MvI A04;
    public MigColorScheme A05;
    public BetterEditTextView A06;
    public BetterEditTextView A07;
    public BetterEditTextView A08;
    public BetterEditTextView A09;
    public BetterEditTextView A0A;
    public BetterTextView A0B;
    public BetterTextView A0C;
    public TextInputLayout A0D;
    public TextInputLayout A0E;
    public TextInputLayout A0F;
    public TextInputLayout A0G;
    public TextInputLayout A0H;

    public HashMap A0A() {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("type", "address");
        mapA0w.put("line_1", AbstractC22356AkH.A0p(this.A08));
        mapA0w.put("line_2", AbstractC22356AkH.A0p(this.A07));
        mapA0w.put(ServerW3CShippingAddressConstants.CITY, AbstractC22356AkH.A0p(this.A06));
        mapA0w.put("state", AbstractC22356AkH.A0p(this.A09));
        mapA0w.put("zipcode", AbstractC22356AkH.A0p(this.A0A));
        return mapA0w;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public void A0B(HashMap map) {
        TextInputLayout textInputLayout;
        if (map != null) {
            Iterator itA10 = AnonymousClass001.A10(map);
            while (itA10.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                String strA0j = AnonymousClass001.A0j(entryA13);
                String strA0i = AnonymousClass001.A0i(entryA13);
                switch (strA0j.hashCode()) {
                    case -1102672218:
                        if (!strA0j.equals("line_1")) {
                            break;
                        } else {
                            this.A08.A04();
                            textInputLayout = this.A0E;
                            textInputLayout.A0Y(strA0i);
                            break;
                        }
                    case -1102672217:
                        if (!strA0j.equals("line_2")) {
                            break;
                        } else {
                            this.A07.A04();
                            textInputLayout = this.A0D;
                            textInputLayout.A0Y(strA0i);
                            break;
                        }
                    case -281146226:
                        if (!strA0j.equals("zipcode")) {
                            break;
                        } else {
                            this.A0A.A04();
                            textInputLayout = this.A0H;
                            textInputLayout.A0Y(strA0i);
                            break;
                        }
                    case 3053931:
                        if (!strA0j.equals(ServerW3CShippingAddressConstants.CITY)) {
                            break;
                        } else {
                            this.A06.A04();
                            textInputLayout = this.A0F;
                            textInputLayout.A0Y(strA0i);
                            break;
                        }
                    case 109757585:
                        if (!strA0j.equals("state")) {
                            break;
                        } else {
                            this.A09.A04();
                            textInputLayout = this.A0G;
                            textInputLayout.A0Y(strA0i);
                            break;
                        }
                }
            }
        }
    }

    public boolean A0C(boolean z) {
        boolean z2;
        String string = this.A00.getString(2132030507);
        if (TextUtils.isEmpty(AbstractC22356AkH.A0p(this.A08))) {
            if (z) {
                this.A0E.A0Y(string);
            }
            z2 = false;
        } else {
            z2 = true;
        }
        if (TextUtils.isEmpty(AbstractC22356AkH.A0p(this.A06))) {
            if (z) {
                this.A0F.A0Y(string);
            }
            z2 = false;
        }
        if (!TextUtils.isEmpty(AbstractC22356AkH.A0p(this.A0A))) {
            return z2;
        }
        if (z) {
            this.A0H.A0Y(string);
        }
        return false;
    }
}
