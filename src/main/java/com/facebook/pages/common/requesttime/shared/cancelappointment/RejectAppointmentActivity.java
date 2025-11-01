package com.facebook.pages.common.requesttime.shared.cancelappointment;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.util.concurrent.ListenableFuture;
import p000X.AbstractC08940Hq;
import p000X.AbstractC1072652a;
import p000X.AbstractC165597oP;
import p000X.AbstractC165627oS;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22361AkM;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36438HSt;
import p000X.AbstractC44809L6o;
import p000X.AbstractC93724aA;
import p000X.AbstractC93734aB;
import p000X.C06T;
import p000X.C0RU;
import p000X.C178148Ze;
import p000X.C18N;
import p000X.C18O;
import p000X.C1BN;
import p000X.C1C7;
import p000X.C1CL;
import p000X.C1OB;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C27791Ba;
import p000X.C37815Hxx;
import p000X.C37819Hy1;
import p000X.C84783ws;
import p000X.C99824lL;
import p000X.CallableC36721Hc9;
import p000X.CallableC43210Kas;
import p000X.ECE;
import p000X.ECG;
import p000X.ECH;
import p000X.I2K;
import p000X.K07;

/* loaded from: classes8.dex */
public final class RejectAppointmentActivity extends FbFragmentActivity {
    public EditText A00;
    public Toolbar A01;
    public FbUserSession A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public boolean A07;
    public ViewerContext A08;
    public String A09;
    public final C273418w A0B = C273318u.A00(49277);
    public final C178148Ze A0D = (C178148Ze) C272118f.A01(115201);
    public final C273418w A0C = C27791Ba.A00(this, 49494);
    public final C273418w A0A = C273318u.A00(115111);

    public static final void A1A(RejectAppointmentActivity rejectAppointmentActivity, String str) {
        ECH.A0d(rejectAppointmentActivity.A0B).A08(new C37819Hy1(rejectAppointmentActivity, 9), "cancel_recurring_appointment", new CallableC43210Kas(str, rejectAppointmentActivity, 5));
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0124  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A1B(RejectAppointmentActivity rejectAppointmentActivity, String str, String str2) {
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        int i;
        Toolbar toolbar;
        View viewFindViewById = rejectAppointmentActivity.findViewById(R.id._name_removed__res_0x7f0b0694);
        C24750yX.A0K(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) viewFindViewById;
        View viewFindViewById2 = rejectAppointmentActivity.findViewById(R.id._name_removed__res_0x7f0b0891);
        String strA00 = AbstractC165597oP.A00(102);
        C24750yX.A0K(viewFindViewById2, strA00);
        TextView textView2 = (TextView) viewFindViewById2;
        View viewFindViewById3 = rejectAppointmentActivity.findViewById(R.id._name_removed__res_0x7f0b13e6);
        C24750yX.A0K(viewFindViewById3, strA00);
        TextView textView3 = (TextView) viewFindViewById3;
        View viewFindViewById4 = rejectAppointmentActivity.findViewById(R.id._name_removed__res_0x7f0b0e1d);
        C24750yX.A0C(viewFindViewById4);
        if (C24750yX.areEqual(rejectAppointmentActivity.A05, "ADMIN_CANCEL") || C24750yX.areEqual(rejectAppointmentActivity.A05, "USER_CANCEL")) {
            boolean zAreEqual = C24750yX.areEqual(rejectAppointmentActivity.A05, "ADMIN_CANCEL");
            C178148Ze c178148Ze = rejectAppointmentActivity.A0D;
            if (zAreEqual) {
                str3 = rejectAppointmentActivity.A03;
                str4 = rejectAppointmentActivity.A06;
                str5 = rejectAppointmentActivity.A04;
                C1BN.A09();
                str6 = "booking_admin_enter_cancel_flow";
            } else {
                if (rejectAppointmentActivity.A02 == null) {
                    str7 = "fbUserSession";
                    C24750yX.A0O(str7);
                    throw C0RU.createAndThrow();
                }
                str3 = rejectAppointmentActivity.A03;
                str4 = rejectAppointmentActivity.A06;
                str5 = rejectAppointmentActivity.A04;
                str6 = "booking_consumer_enter_cancel_flow";
            }
            C178148Ze.A00(c178148Ze, str6, str3, str5, str4);
            ViewerContext viewerContext = rejectAppointmentActivity.A08;
            String string = (viewerContext == null || !viewerContext.mIsPageContext) ? rejectAppointmentActivity.getString(2132035074) : C18O.A0f(rejectAppointmentActivity, str, 2132029996);
            C24750yX.A0F(string);
            if (str2 != null) {
                boolean z = str2.length() == 0;
                boolean z2 = !z;
                EditText editText = rejectAppointmentActivity.A00;
                if (editText != null) {
                    if (z) {
                        str2 = string;
                    }
                    editText.setText(str2);
                }
                EditText editText2 = rejectAppointmentActivity.A00;
                if (editText2 != null) {
                    editText2.setEnabled(!z2);
                }
                String str8 = rejectAppointmentActivity.A09;
                if (C24750yX.areEqual(str8, "WHOLE_SERIES")) {
                    AbstractC36436HSr.A0z(rejectAppointmentActivity, textView2, 2132031491);
                    i = 12;
                } else if (C24750yX.areEqual(str8, "SINGLE_APPOINTMENT")) {
                    textView3.setVisibility(0);
                    AbstractC36436HSr.A0z(rejectAppointmentActivity, textView3, 2132031492);
                    AbstractC36436HSr.A0z(rejectAppointmentActivity, textView2, 2132031493);
                    K07.A01(textView2, rejectAppointmentActivity, 13);
                    K07.A01(textView3, rejectAppointmentActivity, 14);
                    textView.setText(z ? rejectAppointmentActivity.getString(2132019755) : C18O.A0f(rejectAppointmentActivity, str, 2132019754));
                    viewFindViewById4.setVisibility(z ? 0 : 8);
                    String strA0v = ECG.A0v(rejectAppointmentActivity, 2132018654);
                    C24750yX.A0C(strA0v);
                    toolbar = rejectAppointmentActivity.A01;
                    if (toolbar != null) {
                        toolbar.A0S(strA0v);
                        return;
                    }
                } else {
                    AbstractC36436HSr.A0z(rejectAppointmentActivity, textView2, 2132027590);
                    i = 15;
                }
                K07.A01(textView2, rejectAppointmentActivity, i);
                textView.setText(z ? rejectAppointmentActivity.getString(2132019755) : C18O.A0f(rejectAppointmentActivity, str, 2132019754));
                viewFindViewById4.setVisibility(z ? 0 : 8);
                String strA0v2 = ECG.A0v(rejectAppointmentActivity, 2132018654);
                C24750yX.A0C(strA0v2);
                toolbar = rejectAppointmentActivity.A01;
                if (toolbar != null) {
                }
            }
            C24750yX.A0O(str7);
            throw C0RU.createAndThrow();
        }
        if (!C24750yX.areEqual(rejectAppointmentActivity.A05, "ADMIN_DECLINE")) {
            return;
        }
        C178148Ze c178148Ze2 = rejectAppointmentActivity.A0D;
        String str9 = rejectAppointmentActivity.A03;
        String str10 = rejectAppointmentActivity.A06;
        String str11 = rejectAppointmentActivity.A04;
        C1BN.A09();
        C178148Ze.A00(c178148Ze2, "booking_admin_enter_decline_flow", str9, str11, str10);
        String strA14 = AbstractC165627oS.A14(rejectAppointmentActivity, str, 2132029997);
        EditText editText3 = rejectAppointmentActivity.A00;
        if (editText3 != null) {
            editText3.setText(strA14);
        }
        EditText editText4 = rejectAppointmentActivity.A00;
        if (editText4 != null) {
            editText4.selectAll();
        }
        AbstractC36436HSr.A0z(rejectAppointmentActivity, textView2, 2132018073);
        AbstractC36438HSt.A13(rejectAppointmentActivity, textView, str, 2132021477);
        String strA0v3 = ECG.A0v(rejectAppointmentActivity, 2132031043);
        C24750yX.A0C(strA0v3);
        Toolbar toolbar2 = rejectAppointmentActivity.A01;
        if (toolbar2 != null) {
            toolbar2.A0S(strA0v3);
            K07.A01(textView2, rejectAppointmentActivity, 16);
            return;
        }
        str7 = "toolbar";
        C24750yX.A0O(str7);
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        this.A02 = AbstractC22361AkM.A0B(this);
        setContentView(C01932._name_removed__res_0x7f1e06c4);
        View viewA2e = A2e(R.id._name_removed__res_0x7f0b1731);
        C24750yX.A0K(viewA2e, AbstractC44809L6o.A00(61));
        Toolbar toolbar = (Toolbar) viewA2e;
        this.A01 = toolbar;
        K07.A02(toolbar, this, 17);
        Bundle bundleA0B = AbstractC22356AkH.A0B(this);
        if (bundleA0B != null) {
            String string = bundleA0B.getString("arg_recipient");
            this.A03 = bundleA0B.getString("arg_page_id");
            this.A06 = bundleA0B.getString("arg_request_id");
            this.A04 = bundleA0B.getString("arg_referrer");
            this.A05 = bundleA0B.getString("arg_rejection_type");
            this.A07 = bundleA0B.getBoolean("arg_is_instagram_appt", false);
            this.A09 = bundleA0B.getString("arg_recurring_appointment_type", "");
            View viewFindViewById = findViewById(R.id._name_removed__res_0x7f0b0e1c);
            C24750yX.A0K(viewFindViewById, ECE.A00(185));
            this.A00 = (EditText) viewFindViewById;
            if (C24750yX.areEqual(this.A05, "USER_CANCEL") || C24750yX.areEqual(this.A05, "ADMIN_DECLINE")) {
                A1B(this, string, null);
                return;
            }
            ECH.A0d(this.A0B).A08(new C37815Hxx(string, this, 1), "is_appointment_with_offline_user", new CallableC36721Hc9(this, 10));
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A32(Bundle bundle) {
        super.A32(bundle);
        this.A08 = C1CL.A02(AbstractC22361AkM.A0B(this));
    }

    public final ListenableFuture A3F() {
        I2K i2k = new I2K();
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, this.A06, TraceFieldType.RequestID);
        C06T.A00(c06tA0Q, this.A05, "action");
        C06T.A00(c06tA0Q, this.A04, "referrer");
        EditText editText = this.A00;
        C06T.A00(c06tA0Q, String.valueOf(editText != null ? editText.getText() : null), AbstractC93724aA.A00(171));
        if (C24750yX.areEqual(this.A05, "ADMIN_DECLINE") || C24750yX.areEqual(this.A05, "ADMIN_CANCEL")) {
            C06T.A00(c06tA0Q, this.A03, "actor_id");
        } else {
            ViewerContext viewerContext = this.A08;
            C06T.A00(c06tA0Q, String.valueOf(viewerContext != null ? viewerContext.mUserId : null), "actor_id");
        }
        GraphQlQueryParamSet.A00(c06tA0Q, ((C84783ws) i2k).A00, "input");
        FbUserSession fbUserSession = this.A02;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        C1OB c1ob = (C1OB) C1C7.A02(null, fbUserSession, 16586);
        C99824lL c99824lL = new C99824lL(i2k);
        AbstractC93734aB.A1N(c99824lL, 719088512172496L);
        return c1ob.A04(c99824lL);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        super.onBackPressed();
        AbstractC1072652a.A00(this);
    }
}
