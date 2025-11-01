package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.pages.common.requesttime.shared.cancelappointment.RejectAppointmentActivity;

/* renamed from: X.HxA */
/* loaded from: classes8.dex */
public final class C37770HxA extends C62082rd {
    public static final String __redex_internal_original_name = "ConsumerAppointmentDetailFragment";
    public FbUserSession A00;
    public DialogC37024HhJ A01;
    public C58462jc A02;
    public LithoView A03;
    public C40670JNm A04;
    public String A05;
    public String A06;
    public final C273418w A08 = C27791Ba.A01(this, 49494);
    public final C178148Ze A09 = (C178148Ze) C272118f.A01(115201);
    public final C273418w A07 = C273318u.A00(49277);

    /* JADX WARN: Removed duplicated region for block: B:72:0x004b A[PHI: r5
      0x004b: PHI (r5v3 java.lang.String) = (r5v0 java.lang.String), (r5v4 java.lang.String) binds: [B:71:0x0049, B:69:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0057 A[PHI: r5
      0x0057: PHI (r5v1 java.lang.String) = (r5v0 java.lang.String), (r5v3 java.lang.String), (r5v3 java.lang.String) binds: [B:71:0x0049, B:73:0x004f, B:75:0x0055] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(C37770HxA c37770HxA, String str) {
        C58462jc c58462jcA11;
        String strA0m;
        String strA0m2;
        C58462jc c58462jcA112;
        C58462jc c58462jcA12;
        C58462jc c58462jcA113;
        C58462jc c58462jcA122;
        C58462jc c58462jc = c37770HxA.A02;
        String strA0l = null;
        if (c58462jc == null || (c58462jcA11 = c58462jc.A11()) == null || c58462jcA11.A12() == null) {
            return;
        }
        Context context = c37770HxA.getContext();
        String str2 = c37770HxA.A06;
        if (context == null || str2 == null) {
            return;
        }
        C58462jc c58462jc2 = c37770HxA.A02;
        if (c58462jc2 != null && (c58462jcA113 = c58462jc2.A11()) != null && (c58462jcA122 = c58462jcA113.A12()) != null) {
            strA0l = c58462jcA122.A0l();
        }
        if (strA0l == null) {
            strA0l = "";
        }
        if (c58462jc2 == null || (c58462jcA112 = c58462jc2.A11()) == null || (c58462jcA12 = c58462jcA112.A12()) == null || (strA0m = c58462jcA12.A0m()) == null) {
            strA0m = "";
            if (c58462jc2 != null) {
                C58462jc c58462jcA114 = c58462jc2.A11();
                if (c58462jcA114 == null || (strA0m2 = c58462jcA114.A0m()) == null) {
                    strA0m2 = "";
                }
            }
        }
        Intent intentA0E = C18N.A0E(context, RejectAppointmentActivity.class);
        intentA0E.putExtra("arg_rejection_type", "USER_CANCEL");
        intentA0E.putExtra("arg_recipient", strA0l);
        intentA0E.putExtra("arg_page_id", strA0m);
        intentA0E.putExtra("arg_request_id", strA0m2);
        intentA0E.putExtra("arg_recurring_appointment_type", str);
        intentA0E.putExtra("arg_referrer", str2);
        intentA0E.putExtra("arg_is_instagram_appt", false);
        AbstractC10200Or.A04(intentA0E, c37770HxA, 100);
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = C18P.A0L(this);
        Bundle bundle2 = this.mArguments;
        this.A06 = bundle2 != null ? bundle2.getString("referrer") : null;
        Bundle bundle3 = this.mArguments;
        this.A05 = bundle3 != null ? bundle3.getString("arg_appointment_id") : null;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 100 && i2 == 1) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.setResult(1);
            }
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                activity2.onBackPressed();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1001305802);
        DialogC37024HhJ dialogC37024HhJA00 = this.A01;
        if (dialogC37024HhJA00 == null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(C01932._name_removed__res_0x7f1e05e6, (ViewGroup) null);
            C24750yX.A0K(viewInflate, "null cannot be cast to non-null type com.facebook.widget.framerateprogressbar.FrameRateProgressBar");
            C41804Jnv c41804Jnv = new C41804Jnv(getContext(), C01942._name_removed__res_0x7f1f00e7);
            c41804Jnv.A09(viewInflate);
            dialogC37024HhJA00 = c41804Jnv.A00();
            this.A01 = dialogC37024HhJA00;
        }
        dialogC37024HhJA00.show();
        ECH.A0d(this.A07).A08(new C37819Hy1(this, 6), "fetch_appointment_detail", new CallableC36721Hc9(this, 5));
        LithoView lithoViewA0E = ECH.A0E(this);
        this.A03 = lithoViewA0E;
        C0DX.A08(1798758154, iA02);
        return lithoViewA0E;
    }
}
