package p000X;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.text.Editable;
import android.text.NoCopySpan;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.TextView;
import com.facebook.addresstypeahead.simpleaddresstypeahead.AddressTypeAheadTextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.bugreporter.activity.bugreport.BugReportFragment;
import com.facebook.messaging.accountswitch.addaccount.AddAccountDialogFragment;
import com.facebook.messaging.zombification.PhoneReconfirmationLoginFragment;
import com.facebook.messaging.zombification.PhoneReconfirmationRequestCodeFragment;
import com.facebook.payments.auth.dynamicdescriptor.DynamicDescriptorMainActivity;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.payments.paymentmethods.model.FbPaymentCardType;
import com.facebook.payments.shipping.model.ShippingCommonParams;
import com.google.android.material.textfield.TextInputLayout;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import com.mapbox.mapboxsdk.C0424R;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;

/* renamed from: X.Naq */
/* loaded from: classes9.dex */
public final class C48778Naq implements NoCopySpan, TextWatcher {

    /* renamed from: $t */
    public final int f2822$t;
    public final Object A00;

    public C48778Naq(Object obj, int i) {
        this.f2822$t = i;
        this.A00 = obj;
    }

    public static void A00(TextView textView, Object obj, int i) {
        textView.addTextChangedListener(new C48778Naq(obj, i));
    }

    /* JADX WARN: Removed duplicated region for block: B:253:0x021b  */
    @Override // android.text.TextWatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void afterTextChanged(Editable editable) throws Resources.NotFoundException, NumberFormatException, ParseException {
        String string;
        NPb nPb;
        Integer num;
        LT1 lt1;
        LMB lmb;
        TextInputLayout textInputLayout;
        C48342Mzd c48342Mzd;
        String string2;
        boolean z;
        LMC lmc;
        TextInputLayout textInputLayout2;
        LMC lmc2;
        boolean z2;
        boolean z3;
        CharSequence charSequence;
        boolean z4;
        boolean z5;
        CharSequence charSequence2;
        int length;
        CharSequence charSequence3;
        switch (this.f2822$t) {
            case 0:
                BugReportFragment.A06((BugReportFragment) this.A00, editable.toString());
                break;
            case 3:
                lmb = (LMB) this.A00;
                List list = C44C.A0J;
                textInputLayout = lmb.A0E;
                textInputLayout.A0Y(null);
                c48342Mzd = lmb.A02;
                if (c48342Mzd == null) {
                    c48342Mzd.A00();
                    break;
                }
                break;
            case 4:
                lmb = (LMB) this.A00;
                List list2 = C44C.A0J;
                textInputLayout = lmb.A0D;
                textInputLayout.A0Y(null);
                c48342Mzd = lmb.A02;
                if (c48342Mzd == null) {
                }
                break;
            case 5:
                lmb = (LMB) this.A00;
                List list3 = C44C.A0J;
                textInputLayout = lmb.A0F;
                textInputLayout.A0Y(null);
                c48342Mzd = lmb.A02;
                if (c48342Mzd == null) {
                }
                break;
            case 6:
                lmb = (LMB) this.A00;
                List list4 = C44C.A0J;
                textInputLayout = lmb.A0G;
                textInputLayout.A0Y(null);
                c48342Mzd = lmb.A02;
                if (c48342Mzd == null) {
                }
                break;
            case 7:
                lmb = (LMB) this.A00;
                List list5 = C44C.A0J;
                textInputLayout = lmb.A0H;
                textInputLayout.A0Y(null);
                c48342Mzd = lmb.A02;
                if (c48342Mzd == null) {
                }
                break;
            case 8:
                LMD lmd = (LMD) this.A00;
                lmd.A0H = true;
                lmd.A0G.A0Y(null);
                c48342Mzd = lmd.A09;
                if (c48342Mzd == null) {
                }
                break;
            case 9:
                LMD lmd2 = (LMD) this.A00;
                List list6 = C44C.A0J;
                String strA0p = AbstractC22356AkH.A0p(lmd2.A0D);
                if (strA0p != null && strA0p.length() != 0) {
                    if (strA0p.matches("[0-9]+")) {
                        string2 = null;
                        z = true;
                    } else {
                        string2 = lmd2.A01.getString(2132030504);
                        z = false;
                    }
                    lmd2.A0A(z, string2);
                }
                c48342Mzd = lmd2.A09;
                if (c48342Mzd == null) {
                }
                break;
            case 10:
                lmc = (LMC) this.A00;
                List list7 = C44C.A0J;
                textInputLayout2 = lmc.A0J;
                textInputLayout2.A0Y(null);
                c48342Mzd = lmc.A06;
                if (c48342Mzd == null) {
                }
                break;
            case 11:
                lmc2 = (LMC) this.A00;
                List list8 = C44C.A0J;
                String strA0p2 = AbstractC22356AkH.A0p(lmc2.A0A);
                if (strA0p2 != null && strA0p2.length() != 0) {
                    try {
                        Double.parseDouble(strA0p2);
                        z2 = true;
                    } catch (NullPointerException | NumberFormatException e) {
                        AbstractC19000nL.A04("PIIPaymentCardViewHolder", "Failed to parse numeric string", e);
                        z2 = false;
                    }
                    TextInputLayout textInputLayout3 = lmc2.A0H;
                    if (z2) {
                        textInputLayout3.A0Y(null);
                        z3 = true;
                    } else {
                        C41918Jrj c41918Jrj = textInputLayout3.A1F;
                        if (!c41918Jrj.A0G || (charSequence = c41918Jrj.A0D) == null || !String.valueOf(charSequence).contentEquals(lmc2.A01.getString(2132030504))) {
                            textInputLayout3.A0Y(lmc2.A01.getString(2132030504));
                        }
                        z3 = false;
                    }
                    lmc2.A0M = z3;
                }
                c48342Mzd = lmc2.A06;
                if (c48342Mzd == null) {
                }
                break;
            case 12:
                lmc2 = (LMC) this.A00;
                List list9 = C44C.A0J;
                String strA0p3 = AbstractC22356AkH.A0p(lmc2.A09);
                if (strA0p3 != null && strA0p3.length() != 0) {
                    try {
                        Double.parseDouble(strA0p3);
                        z4 = true;
                    } catch (NullPointerException | NumberFormatException e2) {
                        AbstractC19000nL.A04("PIIPaymentCardViewHolder", "Failed to parse numeric string", e2);
                        z4 = false;
                    }
                    TextInputLayout textInputLayout4 = lmc2.A0G;
                    if (z4) {
                        textInputLayout4.A0Y(null);
                        z5 = true;
                    } else {
                        C41918Jrj c41918Jrj2 = textInputLayout4.A1F;
                        if (!c41918Jrj2.A0G || (charSequence2 = c41918Jrj2.A0D) == null || !String.valueOf(charSequence2).contentEquals(lmc2.A01.getString(2132030504))) {
                            textInputLayout4.A0Y(lmc2.A01.getString(2132030504));
                        }
                        z5 = false;
                    }
                    lmc2.A0L = z5;
                }
                c48342Mzd = lmc2.A06;
                if (c48342Mzd == null) {
                }
                break;
            case 13:
                lmc2 = (LMC) this.A00;
                List list10 = C44C.A0J;
                String strA0p4 = AbstractC22356AkH.A0p(lmc2.A0B);
                if (strA0p4 != null && (length = strA0p4.length()) != 0) {
                    String strReplace = strA0p4.replace("/", "");
                    if (strReplace.matches("[0-9]+")) {
                        int length2 = strReplace.length();
                        if (length2 == 3 && length == 3) {
                            editable.insert(2, "/");
                        }
                        if (length2 == 4 && length == 5 && strA0p4.codePointAt(2) == 47) {
                            try {
                                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MMyy", AbstractC165617oR.A0A(lmc2.A01).locale);
                                simpleDateFormat.setLenient(false);
                                simpleDateFormat.parse(strReplace);
                                lmc2.A0I.A0Y(null);
                                lmc2.A0N = true;
                            } catch (NumberFormatException | ParseException e3) {
                                AbstractC19000nL.A04("PIIPaymentCardViewHolder", "Failed to parse date format", e3);
                            }
                        } else {
                            TextInputLayout textInputLayout5 = lmc2.A0I;
                            C41918Jrj c41918Jrj3 = textInputLayout5.A1F;
                            if (!c41918Jrj3.A0G || (charSequence3 = c41918Jrj3.A0D) == null || !String.valueOf(charSequence3).contentEquals(lmc2.A01.getString(2132030500))) {
                                textInputLayout5.A0Y(lmc2.A01.getString(2132030500));
                            }
                        }
                        lmc2.A0N = false;
                    } else {
                        lmc2.A0I.A0Y(lmc2.A01.getString(2132030500));
                    }
                }
                c48342Mzd = lmc2.A06;
                if (c48342Mzd == null) {
                }
                break;
            case 14:
                lmc = (LMC) this.A00;
                List list11 = C44C.A0J;
                textInputLayout2 = lmc.A0K;
                textInputLayout2.A0Y(null);
                c48342Mzd = lmc.A06;
                if (c48342Mzd == null) {
                }
                break;
            case 20:
                LSr lSr = (LSr) this.A00;
                boolean zBYP = lSr.A03.BYP(C49760Nxo.A00(lSr));
                MenuItem menuItem = lSr.A00;
                if (!zBYP) {
                    menuItem.setEnabled(false);
                    lSr.A01.A1Y(editable.length() >= (lSr.A04 == FbPaymentCardType.A01 ? 4 : 3));
                    break;
                } else {
                    menuItem.setEnabled(true);
                    lSr.A01.A1Y(false);
                    break;
                }
            case 21:
                LTH lth = (LTH) this.A00;
                lth.A1d();
                lth.A1Z();
                string = editable.toString();
                lth.A0F.A08();
                nPb = lth.A0F;
                num = C0RG.A00;
                nPb.A0A(num, string);
                break;
            case 22:
                string = editable.toString();
                nPb = ((LTH) this.A00).A0F;
                num = C0RG.A01;
                nPb.A0A(num, string);
                break;
            case 23:
                String string3 = editable.toString();
                LTH lth2 = (LTH) this.A00;
                lth2.A0F.A0A(C0RG.A0C, string3);
                lth2.A1Z();
                break;
            case 24:
                string = editable.toString();
                nPb = ((LTH) this.A00).A0F;
                num = C0RG.A0N;
                nPb.A0A(num, string);
                break;
            case 25:
                string = editable.toString();
                nPb = ((LTH) this.A00).A0F;
                num = C0RG.A15;
                nPb.A0A(num, string);
                break;
            case 26:
                string = editable.toString();
                nPb = ((LTH) this.A00).A0F;
                num = C0RG.A0Y;
                nPb.A0A(num, string);
                break;
            case 27:
                string = editable.toString();
                nPb = ((LTH) this.A00).A0F;
                num = C0RG.A0j;
                nPb.A0A(num, string);
                break;
            case 28:
                string = editable.toString();
                nPb = ((LTH) this.A00).A0F;
                num = C0RG.A0u;
                nPb.A0A(num, string);
                break;
            case 30:
                ((LSu) this.A00).A1Y(false);
                break;
            case 31:
                lt1 = (LT1) this.A00;
                if (NOr.A01() && ((ShippingCommonParams) lt1.A0D).paymentItemType == PaymentItemType.A0W) {
                    AbstractC93754aD.A17(lt1.A0N);
                } else {
                    AddressTypeAheadTextView addressTypeAheadTextView = lt1.A00;
                    if (addressTypeAheadTextView != null) {
                        addressTypeAheadTextView.A0Y(null);
                        addressTypeAheadTextView.A0e(false);
                    }
                }
                LTG.A03(lt1.A0C.A00, lt1.A1Z());
                break;
            case 32:
                int length3 = editable.length();
                lt1 = (LT1) this.A00;
                if (length3 <= lt1.A0M.Ay2(lt1.A02)) {
                    lt1.A07.A1Y(false);
                }
                LTG.A03(lt1.A0C.A00, lt1.A1Z());
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                LIO lio = (LIO) this.A00;
                if (lio.A05) {
                    lio.A04.setVisibility(AbstractC36437HSs.A04(TextUtils.isEmpty(AbstractC22356AkH.A0p(lio.getEditText())) ? 1 : 0));
                    break;
                }
                break;
            case 34:
                LLr lLr = ((LLM) this.A00).A01;
                lLr.A09 = editable.toString();
                lLr.A04.postValue(null);
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                ((LLI) this.A00).A01.A03(editable.toString());
                break;
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0039  */
    @Override // android.text.TextWatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        Button button;
        DynamicDescriptorMainActivity dynamicDescriptorMainActivity;
        boolean z;
        switch (this.f2822$t) {
            case 0:
                BugReportFragment bugReportFragment = (BugReportFragment) this.A00;
                bugReportFragment.A03.A0X = charSequence.toString();
                BugReportFragment.A05(bugReportFragment);
                return;
            case 1:
                LJQ ljq = (LJQ) this.A00;
                C47923MqY c47923MqY = ljq.A05;
                if (c47923MqY != null) {
                    c47923MqY.A00 = charSequence.toString();
                }
                if (ljq.A07) {
                    return;
                }
                C89744Gn c89744Gn = ljq.A03;
                if (c89744Gn != null) {
                    String string = charSequence.toString();
                    C47744MnT c47744MnT = new C47744MnT();
                    c47744MnT.A00 = string;
                    c89744Gn.A00(c47744MnT);
                }
                C45239LaT c45239LaT = ljq.A04;
                if (c45239LaT != null) {
                    if (!ljq.A06) {
                        int i4 = TextUtils.isEmpty(charSequence) ? 4 : 0;
                        c45239LaT.setVisibility(i4);
                    }
                }
                if (i3 == 0) {
                    ColorStateList hintTextColors = ljq.getHintTextColors();
                    Preconditions.checkNotNull(hintTextColors);
                    ljq.setHintTextColor(hintTextColors.getDefaultColor());
                    return;
                }
                return;
            case 2:
                AddAccountDialogFragment.A06((AddAccountDialogFragment) this.A00);
                return;
            case 15:
                if (charSequence == null || charSequence.length() == 0) {
                    LT2.A02((LT2) this.A00);
                    return;
                } else {
                    LT2.A03((LT2) this.A00);
                    return;
                }
            case 16:
                button = ((PhoneReconfirmationLoginFragment) this.A00).A00;
                break;
            case 17:
                PhoneReconfirmationRequestCodeFragment phoneReconfirmationRequestCodeFragment = (PhoneReconfirmationRequestCodeFragment) this.A00;
                if (phoneReconfirmationRequestCodeFragment.A0E && !phoneReconfirmationRequestCodeFragment.A0F) {
                    phoneReconfirmationRequestCodeFragment.A0F = true;
                    NGg.A00(AbstractC44815L6u.A0A("phone_reconfirmation_number_modified_event"), phoneReconfirmationRequestCodeFragment.A07, "phone_reconfirmation_request_code_screen", ImmutableMap.m424of((Object) "modified_field", (Object) "phone_number"));
                }
                button = phoneReconfirmationRequestCodeFragment.A01;
                break;
            case 18:
                if (!TextUtils.isEmpty(charSequence)) {
                    z = true;
                    if (charSequence.length() >= 1) {
                        dynamicDescriptorMainActivity = (DynamicDescriptorMainActivity) this.A00;
                    } else {
                        dynamicDescriptorMainActivity = (DynamicDescriptorMainActivity) this.A00;
                        z = false;
                    }
                }
                DynamicDescriptorMainActivity.A1E(dynamicDescriptorMainActivity, z);
                return;
            case 19:
                LTW ltw = (LTW) this.A00;
                ltw.A08.setClickable(C18O.A1T(charSequence.length()));
                ltw.A08.setSelected(charSequence.length() > 0);
                return;
            case 31:
                LT1 lt1 = (LT1) this.A00;
                AddressTypeAheadTextView addressTypeAheadTextView = lt1.A00;
                FbUserSession fbUserSession = lt1.A01;
                AnonymousClass066.A00(fbUserSession);
                String strTrim = charSequence.toString().trim();
                String str = addressTypeAheadTextView.A08;
                if (str == null || !str.equals(strTrim)) {
                    Runnable runnable = addressTypeAheadTextView.A07;
                    if (runnable != null) {
                        addressTypeAheadTextView.A00.removeCallbacks(runnable);
                    }
                    addressTypeAheadTextView.A08 = strTrim;
                    RunnableC50108OCu runnableC50108OCu = new RunnableC50108OCu(addressTypeAheadTextView, fbUserSession, strTrim);
                    addressTypeAheadTextView.A07 = runnableC50108OCu;
                    addressTypeAheadTextView.A00.postDelayed(runnableC50108OCu, 750L);
                    return;
                }
                return;
            default:
                return;
        }
        button.setEnabled(AbstractC44810L6p.A1U(charSequence));
    }
}
