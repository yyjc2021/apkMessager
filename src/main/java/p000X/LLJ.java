package p000X;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.SpannableStringBuilder;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MediatorLiveData;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebookpay.logging.LoggingContext;
import com.facebookpay.paypal.model.LinkableTextParams;
import com.facebookpay.paypal.model.PaypalConsentLaunchParams;
import com.facebookpay.widget.button.FBPayButton;
import java.io.IOException;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LLJ extends Fragment {
    public static final String __redex_internal_original_name = "ECPPayPalConsentContentFragment";
    public ContextThemeWrapper A00;
    public ProgressBar A01;
    public TextView A02;
    public TextView A03;
    public TextView A04;
    public LoggingContext A05;
    public PaypalConsentLaunchParams A06;
    public FBPayButton A07;
    public FBPayButton A08;
    public final MediatorLiveData A09 = new MediatorLiveData();

    public static MDS A01(Fragment fragment) {
        Fragment fragment2 = fragment.mParentFragment;
        C24750yX.A0K(fragment2, "null cannot be cast to non-null type com.facebookpay.widget.bottomsheet.base.FBPayBottomSheetDialogFragment");
        return (MDS) fragment2;
    }

    public static final void A02(LLJ llj, boolean z) {
        String str = "progressIcon";
        ProgressBar progressBar = llj.A01;
        if (z) {
            if (progressBar != null) {
                progressBar.setVisibility(0);
                FBPayButton fBPayButton = llj.A07;
                if (fBPayButton != null) {
                    fBPayButton.setEnabled(false);
                    FBPayButton fBPayButton2 = llj.A07;
                    if (fBPayButton2 != null) {
                        fBPayButton2.setText((CharSequence) null);
                        return;
                    }
                }
                C24750yX.A0O("primaryButton");
            }
            C24750yX.A0O(str);
        } else {
            if (progressBar != null) {
                progressBar.setVisibility(8);
                FBPayButton fBPayButton3 = llj.A07;
                if (fBPayButton3 != null) {
                    fBPayButton3.setEnabled(true);
                    FBPayButton fBPayButton4 = llj.A07;
                    if (fBPayButton4 != null) {
                        PaypalConsentLaunchParams paypalConsentLaunchParams = llj.A06;
                        if (paypalConsentLaunchParams != null) {
                            fBPayButton4.setText(paypalConsentLaunchParams.A06);
                            return;
                        }
                        str = "launchParams";
                    }
                }
                C24750yX.A0O("primaryButton");
            }
            C24750yX.A0O(str);
        }
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws IOException {
        int iA02 = C0DX.A02(-1610865588);
        super.onCreate(bundle);
        Parcelable parcelable = requireArguments().getParcelable("PAYPAL_CONSENT_LAUNCH_PARAMS");
        C24750yX.A0K(parcelable, "null cannot be cast to non-null type com.facebookpay.paypal.model.PaypalConsentLaunchParams");
        this.A06 = (PaypalConsentLaunchParams) parcelable;
        C0DX.A08(-230617194, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1391283712);
        C24750yX.A0G(layoutInflater, 0);
        Context contextRequireContext = requireContext();
        C95914eP.A04();
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(contextRequireContext, C01942._name_removed__res_0x7f1f0146);
        this.A00 = contextThemeWrapper;
        View viewInflate = layoutInflater.cloneInContext(contextThemeWrapper).inflate(C01932._name_removed__res_0x7f1e01b6, viewGroup, false);
        C0DX.A08(-1682387365, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int i;
        int i2;
        String str;
        int iA02 = C0DX.A02(-1676276426);
        super.onResume();
        ContextThemeWrapper contextThemeWrapper = this.A00;
        if (contextThemeWrapper == null) {
            str = "viewContext";
        } else {
            MID mid = MID.A08;
            PaypalConsentLaunchParams paypalConsentLaunchParams = this.A06;
            if (paypalConsentLaunchParams != null) {
                String strA0t = paypalConsentLaunchParams.A04;
                OON oon = OON.A00;
                OOO ooo = OOO.A00;
                C24750yX.A0G(oon, 3);
                C24750yX.A0G(ooo, 4);
                int i3 = mid.title;
                if (strA0t != null && !AbstractC18130li.A0Q(strA0t)) {
                    A01(this).A0N.D61(strA0t, MDS.A0W[0]);
                } else if (i3 != 0) {
                    if (strA0t == null) {
                        strA0t = C18N.A0t(contextThemeWrapper, mid.title);
                    }
                    A01(this).A0N.D61(strA0t, MDS.A0W[0]);
                }
                SXA sxa = mid.titleIcon;
                if (sxa != null) {
                    A01(this).A0C.D61(sxa, MDS.A0W[1]);
                }
                SXA sxa2 = mid.leftIcon;
                if (sxa2 != null && (i2 = mid.leftIconHint) != 0) {
                    String string = contextThemeWrapper.getString(i2);
                    MDS mdsA01 = A01(this);
                    InterfaceC23460v8 interfaceC23460v8 = mdsA01.A0E;
                    C0K8[] c0k8Arr = MDS.A0W;
                    interfaceC23460v8.D61(sxa2, c0k8Arr[2]);
                    mdsA01.A0D.D61(string, c0k8Arr[16]);
                }
                boolean z = mid.isLeftProfileIcon;
                if (z) {
                    A01(this).A0P.D61(Boolean.valueOf(z), MDS.A0W[3]);
                }
                int i4 = mid.leftText;
                if (i4 != 0) {
                    String strA0t2 = C18N.A0t(contextThemeWrapper, i4);
                    MDS mdsA012 = A01(this);
                    InterfaceC23460v8 interfaceC23460v82 = mdsA012.A0H;
                    C0K8[] c0k8Arr2 = MDS.A0W;
                    interfaceC23460v82.D61(strA0t2, c0k8Arr2[4]);
                    mdsA012.A0G.D61(null, c0k8Arr2[15]);
                }
                SXA sxa3 = mid.rightIcon;
                if (sxa3 != null && (i = mid.rightIconHint) != 0) {
                    String string2 = contextThemeWrapper.getString(i);
                    MDS mdsA013 = A01(this);
                    InterfaceC23460v8 interfaceC23460v83 = mdsA013.A0J;
                    C0K8[] c0k8Arr3 = MDS.A0W;
                    interfaceC23460v83.D61(sxa3, c0k8Arr3[5]);
                    mdsA013.A0I.D61(string2, c0k8Arr3[17]);
                }
                boolean z2 = mid.isRightProfileIcon;
                if (z2) {
                    A01(this).A0Q.D61(Boolean.valueOf(z2), MDS.A0W[7]);
                }
                int i5 = mid.rightText;
                if (i5 != 0) {
                    String strA0t3 = C18N.A0t(contextThemeWrapper, i5);
                    MDS mdsA014 = A01(this);
                    InterfaceC23460v8 interfaceC23460v84 = mdsA014.A0M;
                    C0K8[] c0k8Arr4 = MDS.A0W;
                    interfaceC23460v84.D61(strA0t3, c0k8Arr4[6]);
                    mdsA014.A0K.D61(null, c0k8Arr4[18]);
                }
                boolean z3 = mid.showDivider;
                Fragment fragment = this.mParentFragment;
                C24750yX.A0K(fragment, "null cannot be cast to non-null type com.facebookpay.widget.bottomsheet.base.FBPayBottomSheetDialogFragment");
                InterfaceC23460v8 interfaceC23460v85 = ((MDS) fragment).A0B;
                C0K8[] c0k8Arr5 = MDS.A0W;
                interfaceC23460v85.D61(Boolean.valueOf(z3), c0k8Arr5[19]);
                Fragment fragment2 = this.mParentFragment;
                C24750yX.A0K(fragment2, "null cannot be cast to non-null type com.facebookpay.widget.bottomsheet.base.FBPayBottomSheetDialogFragment");
                ((MDS) fragment2).A0O.D61(false, c0k8Arr5[20]);
                ViewOnClickListenerC48815NbS viewOnClickListenerC48815NbSA00 = ViewOnClickListenerC48815NbS.A00(oon, 69);
                Fragment fragment3 = this.mParentFragment;
                C24750yX.A0K(fragment3, "null cannot be cast to non-null type com.facebookpay.widget.bottomsheet.base.FBPayBottomSheetDialogFragment");
                ((MDS) fragment3).A0F.D61(viewOnClickListenerC48815NbSA00, c0k8Arr5[11]);
                ViewOnClickListenerC48815NbS viewOnClickListenerC48815NbSA002 = ViewOnClickListenerC48815NbS.A00(ooo, 70);
                Fragment fragment4 = this.mParentFragment;
                C24750yX.A0K(fragment4, "null cannot be cast to non-null type com.facebookpay.widget.bottomsheet.base.FBPayBottomSheetDialogFragment");
                ((MDS) fragment4).A0L.D61(viewOnClickListenerC48815NbSA002, c0k8Arr5[14]);
                C0DX.A08(-1001200404, iA02);
                return;
            }
            str = "launchParams";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x01ef  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException, NumberFormatException {
        SpannableStringBuilder spannableStringBuilderInsert;
        String str;
        CharSequence charSequenceA00;
        C24750yX.A0G(view, 0);
        Parcelable parcelable = requireArguments().getParcelable("logging_context");
        if (parcelable == null) {
            throw AnonymousClass001.A0O();
        }
        this.A05 = (LoggingContext) parcelable;
        if (getActivity() != null) {
            ViewGroup viewGroup = (ViewGroup) view.requireViewById(R.id._name_removed__res_0x7f0b168c);
            if (MID.A08.showDivider) {
                C24750yX.A0F(viewGroup);
                C24750yX.A0G(viewGroup, 0);
                viewGroup.setClipToPadding(false);
                Context contextA0B = AbstractC93734aB.A0B(viewGroup);
                TypedValue typedValue = new TypedValue();
                contextA0B.getTheme().resolveAttribute(R.attr._name_removed__res_0x7f040405, typedValue, true);
                int dimension = (int) typedValue.getDimension(C18O.A08(contextA0B));
                Integer numValueOf = Integer.valueOf(dimension);
                int paddingLeft = viewGroup.getPaddingLeft();
                if (numValueOf == null) {
                    dimension = viewGroup.getPaddingTop();
                }
                viewGroup.setPadding(paddingLeft, dimension, viewGroup.getPaddingRight(), viewGroup.getPaddingBottom());
            }
            TextView textView = (TextView) AbstractC36436HSr.A0M(view, R.id._name_removed__res_0x7f0b09bc);
            JG5.A00(textView, SX9.A0s);
            JG6.A00(textView, C01942._name_removed__res_0x7f1f0142);
            this.A03 = textView;
            TextView textView2 = (TextView) AbstractC36436HSr.A0M(view, R.id._name_removed__res_0x7f0b15bb);
            JG5.A00(textView2, SX9.A0l);
            JG6.A00(textView2, C01942._name_removed__res_0x7f1f0142);
            this.A04 = textView2;
            TextView textView3 = (TextView) AbstractC36436HSr.A0M(view, R.id._name_removed__res_0x7f0b068e);
            JG5.A00(textView3, SX9.A0C);
            JG6.A00(textView3, C01942._name_removed__res_0x7f1f0141);
            this.A02 = textView3;
            FBPayButton fBPayButton = (FBPayButton) AbstractC36436HSr.A0M(view, R.id._name_removed__res_0x7f0b055d);
            JG6.A00(fBPayButton, C01942._name_removed__res_0x7f1f011b);
            this.A07 = fBPayButton;
            ProgressBar progressBar = (ProgressBar) AbstractC36436HSr.A0M(view, R.id._name_removed__res_0x7f0b122d);
            Drawable indeterminateDrawable = progressBar.getIndeterminateDrawable();
            if (indeterminateDrawable != null) {
                C40984JaE c40984JaEA04 = C95914eP.A04();
                C24750yX.A0C(progressBar.getContext());
                indeterminateDrawable.setColorFilter(c40984JaEA04.A01(7), PorterDuff.Mode.MULTIPLY);
            }
            this.A01 = progressBar;
            FBPayButton fBPayButton2 = (FBPayButton) AbstractC36436HSr.A0M(view, R.id._name_removed__res_0x7f0b03de);
            fBPayButton2.A00(EnumC39953Ixa.A04);
            JG6.A00(fBPayButton2, C01942._name_removed__res_0x7f1f011c);
            this.A08 = fBPayButton2;
            TextView textView4 = this.A03;
            if (textView4 != null) {
                PaypalConsentLaunchParams paypalConsentLaunchParams = this.A06;
                if (paypalConsentLaunchParams != null) {
                    textView4.setText(paypalConsentLaunchParams.A03);
                    TextView textView5 = this.A04;
                    if (textView5 == null) {
                        str = "subheaderTextView";
                    } else {
                        PaypalConsentLaunchParams paypalConsentLaunchParams2 = this.A06;
                        if (paypalConsentLaunchParams2 != null) {
                            textView5.setText(paypalConsentLaunchParams2.A0A);
                            TextView textView6 = this.A02;
                            String str2 = "descriptionTextView";
                            if (textView6 != null) {
                                PaypalConsentLaunchParams paypalConsentLaunchParams3 = this.A06;
                                if (paypalConsentLaunchParams3 != null) {
                                    String str3 = paypalConsentLaunchParams3.A02;
                                    if (str3 != null) {
                                        LinkableTextParams linkableTextParams = paypalConsentLaunchParams3.A01;
                                        if (linkableTextParams != null) {
                                            String str4 = linkableTextParams.A02;
                                            int i = linkableTextParams.A00;
                                            int i2 = linkableTextParams.A01;
                                            String str5 = linkableTextParams.A03;
                                            MT8 mt8 = new MT8();
                                            mt8.A00 = i;
                                            mt8.A01 = i2;
                                            mt8.A02 = str5;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            charSequenceA00 = AbstractC47410Mhf.A00(str4, C24750yX.A07(mt8)).A00(new C49853O1f(this));
                                        } else {
                                            charSequenceA00 = "";
                                        }
                                        spannableStringBuilderInsert = new SpannableStringBuilder(charSequenceA00).insert(0, (CharSequence) str3);
                                    } else {
                                        spannableStringBuilderInsert = null;
                                    }
                                    textView6.setText(spannableStringBuilderInsert);
                                    TextView textView7 = this.A02;
                                    if (textView7 != null) {
                                        AbstractC36439HSu.A1E(textView7);
                                        FBPayButton fBPayButton3 = this.A07;
                                        str2 = "primaryButton";
                                        if (fBPayButton3 != null) {
                                            PaypalConsentLaunchParams paypalConsentLaunchParams4 = this.A06;
                                            if (paypalConsentLaunchParams4 != null) {
                                                fBPayButton3.setText(paypalConsentLaunchParams4.A06);
                                                FBPayButton fBPayButton4 = this.A07;
                                                if (fBPayButton4 != null) {
                                                    ViewOnClickListenerC48815NbS.A01(fBPayButton4, this, 72);
                                                    FBPayButton fBPayButton5 = this.A08;
                                                    str2 = "secondaryButton";
                                                    if (fBPayButton5 != null) {
                                                        PaypalConsentLaunchParams paypalConsentLaunchParams5 = this.A06;
                                                        if (paypalConsentLaunchParams5 != null) {
                                                            fBPayButton5.setText(paypalConsentLaunchParams5.A08);
                                                            FBPayButton fBPayButton6 = this.A08;
                                                            if (fBPayButton6 != null) {
                                                                ViewOnClickListenerC48815NbS.A01(fBPayButton6, this, 71);
                                                                O1H o1h = C95914eP.A08().A02;
                                                                LoggingContext loggingContext = this.A05;
                                                                if (loggingContext == null) {
                                                                    str = "loggingContext";
                                                                } else {
                                                                    PaypalConsentLaunchParams paypalConsentLaunchParams6 = this.A06;
                                                                    if (paypalConsentLaunchParams6 != null) {
                                                                        O1H.A00(ECF.A0I(C18O.A0A(o1h.A00, "client_load_ecppaypalconversion_display"), 31), loggingContext, new C29729DxM(loggingContext, null, "paypal_consent", 3, Long.parseLong(paypalConsentLaunchParams6.A05)));
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                C24750yX.A0O("launchParams");
                            }
                            C24750yX.A0O(str2);
                        } else {
                            C24750yX.A0O("launchParams");
                        }
                    }
                }
                throw C0RU.createAndThrow();
            }
            str = "headerTextView";
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        DialogInterfaceOnDismissListenerC48751NQx dialogInterfaceOnDismissListenerC48751NQx = new DialogInterfaceOnDismissListenerC48751NQx(this, 5);
        Fragment fragment = this.mParentFragment;
        C24750yX.A0K(fragment, "null cannot be cast to non-null type com.facebookpay.widget.bottomsheet.base.FBPayBottomSheetDialogFragment");
        Dialog dialog = ((C09Z) fragment).mDialog;
        if (dialog != null) {
            dialog.setOnDismissListener(dialogInterfaceOnDismissListenerC48751NQx);
        }
    }
}
