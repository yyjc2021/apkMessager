package p000X;

import android.app.Dialog;
import android.preference.DialogPreference;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.locale.Country;
import com.facebook.messaging.accountswitch.addaccount.AddAccountDialogFragment;
import com.facebook.messaging.zombification.PhoneReconfirmationRequestCodeFragment;
import com.facebook.payments.p093ui.PaymentFormEditTextView;
import com.facebook.payments.p2p.util.P2pCardFormParams;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Nc3 */
/* loaded from: classes9.dex */
public final class C48849Nc3 implements TextView.OnEditorActionListener {

    /* renamed from: $t */
    public final int f2847$t;
    public final Object A00;

    public C48849Nc3(Object obj, int i) {
        this.f2847$t = i;
        this.A00 = obj;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        boolean z;
        NPb nPb;
        FbUserSession fbUserSession;
        String strA0p;
        String strA0p2;
        String strA0p3;
        String strA0p4;
        Country country;
        String strA0p5;
        String strA0p6;
        String strA0p7;
        String strA0p8;
        String str;
        switch (this.f2847$t) {
            case 0:
                DialogPreference dialogPreference = (DialogPreference) this.A00;
                Dialog dialog = dialogPreference.getDialog();
                dialogPreference.onClick(dialog, -1);
                if (dialog == null) {
                    return true;
                }
                dialog.dismiss();
                return true;
            case 1:
                if (i != 0 || keyEvent.getAction() != 0) {
                    return true;
                }
                LTP.A01((LTP) this.A00);
                return true;
            case 2:
                if (i != 2) {
                    return false;
                }
                AddAccountDialogFragment addAccountDialogFragment = (AddAccountDialogFragment) this.A00;
                boolean z2 = AddAccountDialogFragment.A0H;
                EditText editText = addAccountDialogFragment.A03;
                if (editText == null) {
                    str = "usernameInput";
                } else {
                    Editable text = editText.getText();
                    if (text != null && text.length() != 0) {
                        return false;
                    }
                    EditText editText2 = addAccountDialogFragment.A02;
                    if (editText2 != null) {
                        Editable text2 = editText2.getText();
                        if (text2 != null && text2.length() != 0) {
                            return false;
                        }
                        addAccountDialogFragment.A1T();
                        return true;
                    }
                    str = "passwordInput";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 3:
                z = false;
                if (i == 6) {
                    PhoneReconfirmationRequestCodeFragment phoneReconfirmationRequestCodeFragment = (PhoneReconfirmationRequestCodeFragment) this.A00;
                    View view = phoneReconfirmationRequestCodeFragment.mView;
                    if (view != null && view.getWindowToken() != null) {
                        phoneReconfirmationRequestCodeFragment.A00.hideSoftInputFromWindow(phoneReconfirmationRequestCodeFragment.mView.getWindowToken(), 0);
                    }
                    PhoneReconfirmationRequestCodeFragment.A01(phoneReconfirmationRequestCodeFragment);
                    return true;
                }
                return z;
            case 4:
            case 5:
            default:
                return false;
            case 6:
                if (i != 6) {
                    return false;
                }
                NvQ nvQ = (NvQ) this.A00;
                if (!nvQ.BVA()) {
                    return false;
                }
                LTA.A01(nvQ.A02.A00, true);
                return false;
            case 7:
                z = false;
                if (i == 6) {
                    LTH lth = (LTH) this.A00;
                    ImmutableList immutableList = LTH.A0t;
                    OS4 os4 = lth.A0R;
                    if (os4 instanceof OS1) {
                        C45240LaU c45240LaU = (C45240LaU) ((OS1) os4);
                        if ((c45240LaU.A04 instanceof P2pCardFormParams) && c45240LaU.A06.isChecked() && !((P2pCardFormParams) c45240LaU.A04).A08) {
                            z = true;
                        }
                    }
                    nPb = lth.A0F;
                    fbUserSession = lth.A09;
                    AnonymousClass066.A00(fbUserSession);
                    strA0p = AbstractC22356AkH.A0p(lth.A0L.A02);
                    strA0p2 = AbstractC22356AkH.A0p(lth.A0O.A02);
                    strA0p3 = AbstractC22356AkH.A0p(lth.A0P.A02);
                    strA0p4 = AbstractC22356AkH.A0p(lth.A0K.A02);
                    country = lth.A0A;
                    if (LTH.A07(lth)) {
                        PaymentFormEditTextView paymentFormEditTextView = lth.A0M;
                        paymentFormEditTextView.getClass();
                        strA0p5 = AbstractC22356AkH.A0p(paymentFormEditTextView.A02);
                    } else {
                        strA0p5 = null;
                    }
                    strA0p6 = null;
                    strA0p7 = null;
                    strA0p8 = null;
                    return nPb.A0B(fbUserSession, country, strA0p, strA0p2, strA0p3, strA0p4, strA0p6, strA0p7, strA0p8, strA0p5, z);
                }
                return z;
            case 8:
                if (i != 6) {
                    return false;
                }
                Ly5 ly5 = (Ly5) this.A00;
                ly5.A1i(null);
                nPb = ly5.A0F;
                fbUserSession = ly5.A01;
                AnonymousClass066.A00(fbUserSession);
                strA0p = AbstractC22356AkH.A0p(ly5.A0L.A02);
                strA0p2 = AbstractC22356AkH.A0p(ly5.A0O.A02);
                strA0p3 = AbstractC22356AkH.A0p(ly5.A0P.A02);
                strA0p4 = AbstractC22356AkH.A0p(ly5.A0K.A02);
                country = ly5.A0A;
                strA0p6 = AbstractC22356AkH.A0p(ly5.A04.A02);
                strA0p7 = AbstractC22356AkH.A0p(ly5.A02.A02);
                strA0p8 = AbstractC22356AkH.A0p(ly5.A03.A02);
                PaymentFormEditTextView paymentFormEditTextView2 = ly5.A0M;
                strA0p5 = paymentFormEditTextView2 != null ? AbstractC22356AkH.A0p(paymentFormEditTextView2.A02) : null;
                z = false;
                return nPb.A0B(fbUserSession, country, strA0p, strA0p2, strA0p3, strA0p4, strA0p6, strA0p7, strA0p8, strA0p5, z);
            case 9:
                if (i == 6) {
                    return ((LT1) this.A00).A1a();
                }
                return false;
        }
    }
}
