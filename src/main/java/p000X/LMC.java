package p000X;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.informationidentify.model.PIIQuestion;
import com.facebook.widget.FbImageView;
import com.facebook.widget.text.BetterEditTextView;
import com.facebook.widget.text.BetterTextView;
import com.google.android.material.textfield.TextInputLayout;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes9.dex */
public final class LMC extends C44C {
    public Context A00;
    public Context A01;
    public FbUserSession A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C48342Mzd A06;
    public PIIQuestion A07;
    public FbImageView A08;
    public BetterEditTextView A09;
    public BetterEditTextView A0A;
    public BetterEditTextView A0B;
    public BetterEditTextView A0C;
    public BetterEditTextView A0D;
    public BetterTextView A0E;
    public BetterTextView A0F;
    public TextInputLayout A0G;
    public TextInputLayout A0H;
    public TextInputLayout A0I;
    public TextInputLayout A0J;
    public TextInputLayout A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;

    public HashMap A0A() {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("type", "payment_card");
        mapA0w.put("name", AbstractC22356AkH.A0p(this.A0C));
        mapA0w.put("number", AbstractC22356AkH.A0p(this.A0A));
        mapA0w.put("expiration", AbstractC22356AkH.A0p(this.A0B));
        mapA0w.put("cvv", AbstractC22356AkH.A0p(this.A09));
        mapA0w.put("zipcode", AbstractC22356AkH.A0p(this.A0D));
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
                    case -1034364087:
                        if (!strA0j.equals("number")) {
                            break;
                        } else {
                            this.A0A.A04();
                            textInputLayout = this.A0H;
                            textInputLayout.A0Y(strA0i);
                            break;
                        }
                    case -837465425:
                        if (!strA0j.equals("expiration")) {
                            break;
                        } else {
                            this.A0B.A04();
                            textInputLayout = this.A0I;
                            textInputLayout.A0Y(strA0i);
                            break;
                        }
                    case -281146226:
                        if (!strA0j.equals("zipcode")) {
                            break;
                        } else {
                            this.A0D.A04();
                            textInputLayout = this.A0K;
                            textInputLayout.A0Y(strA0i);
                            break;
                        }
                    case 98915:
                        if (!strA0j.equals("cvv")) {
                            break;
                        } else {
                            this.A09.A04();
                            textInputLayout = this.A0G;
                            textInputLayout.A0Y(strA0i);
                            break;
                        }
                    case 3373707:
                        if (!strA0j.equals("name")) {
                            break;
                        } else {
                            this.A0C.A04();
                            textInputLayout = this.A0J;
                            textInputLayout.A0Y(strA0i);
                            break;
                        }
                }
            }
        }
    }

    public boolean A0C(boolean z) {
        boolean z2;
        if (TextUtils.isEmpty(AbstractC22356AkH.A0p(this.A0C))) {
            if (z) {
                this.A0J.A0Y("required");
            }
            z2 = false;
        } else {
            z2 = true;
        }
        if (TextUtils.isEmpty(AbstractC22356AkH.A0p(this.A0A))) {
            if (z) {
                this.A0H.A0Y("required");
            }
            z2 = false;
        }
        if (z && TextUtils.isEmpty(AbstractC22356AkH.A0p(this.A09))) {
            this.A0G.A0Y(null);
        }
        if (!TextUtils.isEmpty(AbstractC22356AkH.A0p(this.A0B))) {
            if (z) {
            }
            return !z2 ? false : false;
        }
        if (!z) {
            return false;
        }
        this.A0I.A0Y("required");
        z2 = false;
        if (TextUtils.isEmpty(AbstractC22356AkH.A0p(this.A0D))) {
            this.A0K.A0Y(null);
        }
        return !z2 ? false : false;
    }
}
