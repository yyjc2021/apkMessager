package com.facebook.messaging.neue.nux.phoneconfirmation;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.common.util.StringLocaleUtil;
import com.facebook.litho.LithoView;
import com.facebook.messaging.neue.nux.NuxFragment;
import com.facebook.messaging.phoneconfirmation.protocol.ConfirmPhoneMethod$Params;
import com.facebook.messaging.phoneconfirmation.protocol.RequestConfirmationCodeParams;
import com.facebook.phonenumbers.PhoneNumberUtil;
import com.google.common.base.Objects;
import com.google.common.base.Strings;
import com.google.common.collect.ImmutableMap;
import java.util.BitSet;
import java.util.HashMap;
import p000X.AbstractC22359AkK;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44814L6t;
import p000X.AbstractC48665NFq;
import p000X.AbstractC88894Cm;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass066;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C106444zJ;
import p000X.C125865w9;
import p000X.C18M;
import p000X.C18O;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C27428Cuv;
import p000X.C27801Bb;
import p000X.C41681s6;
import p000X.C46212Ltp;
import p000X.C46964MYj;
import p000X.C47230Med;
import p000X.C47740MnP;
import p000X.C47770Mnu;
import p000X.C48395N2m;
import p000X.C48874NcV;
import p000X.C49611NrQ;
import p000X.C49614NrT;
import p000X.ECE;
import p000X.ECF;
import p000X.ECG;
import p000X.ECI;
import p000X.GD0;
import p000X.InterfaceC50420ORv;
import p000X.LL8;
import p000X.LrT;
import p000X.Ls7;
import p000X.N3U;
import p000X.NFA;
import p000X.NMC;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class ConfirmPhoneFragment extends NuxFragment implements CallerContextable {
    public long A01;
    public InputMethodManager A02;
    public FbUserSession A03;
    public C27428Cuv A04;
    public LL8 A05;
    public C46212Ltp A06;
    public N3U A07;
    public GD0 A08;
    public RequestConfirmationCodeParams A09;
    public C106444zJ A0A;
    public C46964MYj A0B;
    public C125865w9 A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public boolean A0G;
    public LithoView A0I;
    public final NMC A0O = (NMC) C272118f.A01(132367);
    public final C47230Med A0U = (C47230Med) C272118f.A01(132357);
    public final NFA A0R = (NFA) C272118f.A01(132356);
    public final C0M4 A0S = AbstractC44814L6t.A0J(this);
    public final C48395N2m A0P = (C48395N2m) C272118f.A01(98808);
    public final C0M4 A0K = C271918d.A00(132701);
    public final C0M4 A0L = C271818c.A00(131168);
    public final C0M4 A0J = AbstractC93744aC.A0H();
    public final C0M4 A0M = new C27801Bb(this, 49494);
    public int A0H = 0;
    public int A00 = 0;
    public final C47770Mnu A0T = new C47770Mnu(this);
    public final InterfaceC50420ORv A0Q = new C49614NrT(this, 4);
    public final C47740MnP A0N = new C47740MnP();

    public static void A01(ConfirmPhoneFragment confirmPhoneFragment) {
        C48874NcV c48874NcV = new C48874NcV(confirmPhoneFragment, 2);
        LithoView lithoView = confirmPhoneFragment.A0I;
        C41681s6 c41681s6 = lithoView.A0A;
        Ls7 ls7 = new Ls7();
        LrT lrT = new LrT(ls7, c41681s6, 0, 0);
        lrT.A03 = new String[]{"colorScheme", "fbUserSession", "loginStyle", "resendCodeText", "stateContainer"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(5);
        lrT.A02 = bitSetA1D;
        lrT.A01 = ls7;
        lrT.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        FbUserSession fbUserSession = confirmPhoneFragment.A03;
        AnonymousClass066.A00(fbUserSession);
        lrT.A01.A03 = fbUserSession;
        lrT.A02.set(1);
        lrT.A01.A07 = ECF.A0v(confirmPhoneFragment.A0S);
        lrT.A02.set(0);
        String str = confirmPhoneFragment.A0F;
        AbstractC48665NFq abstractC48665NFq = ("messenger_android_pna".equals(str) || "messenger_android_pna_device_prefill".equals(str)) ? (AbstractC48665NFq) confirmPhoneFragment.A0K.get() : confirmPhoneFragment.A06;
        Ls7 ls72 = lrT.A01;
        ls72.A05 = abstractC48665NFq;
        lrT.A02.set(2);
        ls72.A02 = c48874NcV;
        ls72.A06 = confirmPhoneFragment.A0T;
        String string = confirmPhoneFragment.getString(2132029731);
        Ls7 ls73 = lrT.A01;
        ls73.A08 = string;
        BitSet bitSet = lrT.A02;
        bitSet.set(3);
        ls73.A04 = confirmPhoneFragment.A0N;
        bitSet.set(4);
        ls73.A01 = confirmPhoneFragment.A01;
        ls73.A00 = 60000L;
        ls73.A0B = confirmPhoneFragment.A0G;
        String str2 = confirmPhoneFragment.A0F;
        lrT.A01.A0A = ("messenger_android_pna".equals(str2) || "messenger_android_pna_device_prefill".equals(str2)) ? confirmPhoneFragment.getString(2132024969) : null;
        String str3 = confirmPhoneFragment.A0F;
        String strA00 = null;
        if ("messenger_android_pna".equals(str3) || "messenger_android_pna_device_prefill".equals(str3)) {
            try {
                String string2 = confirmPhoneFragment.getString(2132024968);
                C0M4 c0m4 = confirmPhoneFragment.A0L;
                PhoneNumberUtil phoneNumberUtil = (PhoneNumberUtil) c0m4.get();
                C48395N2m c48395N2m = confirmPhoneFragment.A0P;
                String[] strArrSplit = ((PhoneNumberUtil) c0m4.get()).format(phoneNumberUtil.parse(c48395N2m.A01(null), c48395N2m.A00(null)), PhoneNumberUtil.PhoneNumberFormat.INTERNATIONAL).split(" ");
                String[] strArrSplit2 = strArrSplit[1].split("-", 2);
                String str4 = strArrSplit[0];
                String str5 = strArrSplit2[0];
                String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("(%s)", Strings.repeat("*", str5 != null ? str5.length() : 0));
                String strReplace = strArrSplit2[1].replace("-", "");
                String strRepeat = Strings.repeat("*", (strReplace != null ? strReplace.length() : 0) - 2);
                String str6 = strArrSplit2[1];
                strA00 = StringLocaleUtil.A00(string2, StringFormatUtil.formatStrLocaleSafe("%s%s%s", str4, strLocaleSafe, StringFormatUtil.formatStrLocaleSafe("%s%s", strRepeat, str6.substring((str6 != null ? str6.length() : 0) - 2))));
            } catch (Exception unused) {
            }
        }
        lrT.A01.A09 = strA00;
        AbstractC88894Cm.A04(lrT.A02, lrT.A03);
        lrT.A0D();
        lithoView.A10(lrT.A01);
    }

    public static void A02(ConfirmPhoneFragment confirmPhoneFragment, String str) {
        confirmPhoneFragment.A0D = str;
        confirmPhoneFragment.A0N.A00 = str;
        A01(confirmPhoneFragment);
        N3U n3u = confirmPhoneFragment.A07;
        AbstractC44814L6t.A1G(confirmPhoneFragment, n3u);
        N3U.A00(n3u, "confirm_phone_autofilled", null);
        confirmPhoneFragment.A0O.A04("confirm_phone", "phone_confirmation_confirm_code_autofilled");
        A03(confirmPhoneFragment, str);
        A04(confirmPhoneFragment, str);
    }

    public static void A03(ConfirmPhoneFragment confirmPhoneFragment, String str) {
        if (confirmPhoneFragment.A05.A1T()) {
            return;
        }
        GD0 gd0 = confirmPhoneFragment.A08;
        AnonymousClass066.A00(gd0);
        LL8 ll8 = gd0.A01;
        if (ll8 == null || !ll8.A1T()) {
            confirmPhoneFragment.A0H++;
            ConfirmPhoneMethod$Params confirmPhoneMethod$Params = new ConfirmPhoneMethod$Params();
            confirmPhoneMethod$Params.A00 = str;
            Bundle bundleA07 = ECG.A07();
            bundleA07.putParcelable(ECE.A00(469), confirmPhoneMethod$Params);
            LL8 ll82 = confirmPhoneFragment.A05;
            FbUserSession fbUserSession = confirmPhoneFragment.A03;
            AnonymousClass066.A00(fbUserSession);
            ll82.A1R(bundleA07, fbUserSession, C18M.A00(382));
        }
    }

    public static void A04(ConfirmPhoneFragment confirmPhoneFragment, String str) {
        ImmutableMap.Builder builderA0O = C18O.A0O();
        HashMap mapA0w = AnonymousClass001.A0w();
        builderA0O.put("attempt_count", Integer.toString(confirmPhoneFragment.A0H));
        AbstractC44810L6p.A1M("attempt_count", mapA0w, confirmPhoneFragment.A0H);
        String str2 = confirmPhoneFragment.A0D;
        if (str2 != null) {
            boolean zEqual = Objects.equal(str2, str);
            builderA0O.put("confirm_phone_used_autofill", Boolean.toString(zEqual));
            AbstractC44810L6p.A1O("used_autofill", mapA0w, zEqual);
        }
        N3U n3u = confirmPhoneFragment.A07;
        AbstractC44814L6t.A1G(confirmPhoneFragment, n3u);
        N3U.A00(n3u, "confirm_phone_submit", builderA0O.build());
        confirmPhoneFragment.A0O.A05("confirm_phone", "phone_confirmation_confirm_code_ok_click", mapA0w);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) throws PackageManager.NameNotFoundException {
        int iA02 = C0DX.A02(2027502466);
        super.onActivityCreated(bundle);
        A01(this);
        C46964MYj c46964MYj = this.A0B;
        AnonymousClass066.A00(c46964MYj);
        FbUserSession fbUserSession = this.A03;
        AnonymousClass066.A00(fbUserSession);
        c46964MYj.A01(fbUserSession, C0RG.A0N);
        GD0 gd0 = this.A08;
        Context contextA04 = AbstractC44810L6p.A04(this, gd0);
        C49611NrQ c49611NrQ = new C49611NrQ(this, 0);
        FbUserSession fbUserSession2 = this.A03;
        AnonymousClass066.A00(fbUserSession2);
        gd0.A01(contextA04, this, fbUserSession2, c49611NrQ, 2132029720);
        C0DX.A08(1364780956, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-2076396697);
        if (bundle != null) {
            this.A0G = AbstractC44810L6p.A1S(bundle, "hide_resend_code_button");
        }
        this.A0I = ECI.A0J(this);
        Activity activityA1Q = A1Q();
        this.A0F = activityA1Q == null ? null : activityA1Q.getIntent().getStringExtra("source_param");
        this.A0E = activityA1Q != null ? activityA1Q.getIntent().getStringExtra("qp_id_param") : null;
        LithoView lithoView = this.A0I;
        C0DX.A08(1688924152, iA02);
        return lithoView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-2078859595);
        C46964MYj c46964MYj = this.A0B;
        AnonymousClass066.A00(c46964MYj);
        c46964MYj.A00();
        super.onDestroy();
        C0DX.A08(-692286543, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(1704589512);
        super.onPause();
        this.A0R.A00(this.A0Q);
        InputMethodManager inputMethodManager = this.A02;
        AnonymousClass066.A00(inputMethodManager);
        View view = this.mView;
        AnonymousClass066.A00(view);
        AbstractC22359AkK.A1A(view, inputMethodManager);
        C0DX.A08(-1574321082, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putBoolean("hide_resend_code_button", this.A0G);
        bundle.putLong("last_clock_time", this.A01);
        super.onSaveInstanceState(bundle);
    }
}
