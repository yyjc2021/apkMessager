package com.facebook.smartcapture.view;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.smartcapture.capture.SelfieEvidence;
import com.facebook.smartcapture.config.ChallengeProvider;
import com.facebook.smartcapture.p109ui.DefaultSelfieCaptureUi;
import java.util.Collections;
import java.util.List;
import p000X.AbstractC22351AkC;
import p000X.AbstractC22357AkI;
import p000X.AbstractC44815L6u;
import p000X.AnonymousClass001;
import p000X.C0A7;
import p000X.C0DX;
import p000X.C18N;
import p000X.C18O;
import p000X.C24750yX;
import p000X.EnumC39886IwV;
import p000X.EnumC52172Pec;
import p000X.HMD;
import p000X.O03;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class SelfieReviewActivity extends BaseSelfieCaptureActivity implements HMD {
    public SelfieEvidence A00;

    public SelfieReviewActivity() {
        SelfieEvidence selfieEvidence = new SelfieEvidence();
        selfieEvidence.A06 = null;
        selfieEvidence.A00 = null;
        selfieEvidence.A02 = null;
        selfieEvidence.A01 = null;
        selfieEvidence.A03 = null;
        selfieEvidence.A07 = null;
        selfieEvidence.A05 = null;
        selfieEvidence.A04 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = selfieEvidence;
    }

    @Override // com.facebook.smartcapture.view.BaseSelfieCaptureActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        Throwable thA0L;
        int i;
        int i2;
        List listUnmodifiableList;
        String string;
        String string2;
        int iA00 = C0DX.A00(-1907602095);
        super.onCreate(bundle);
        if (AbstractC44815L6u.A1T(this)) {
            Parcelable parcelableExtra = getIntent().getParcelableExtra("selfie_evidence");
            if (parcelableExtra instanceof SelfieEvidence) {
                this.A00 = (SelfieEvidence) parcelableExtra;
                setContentView(C01932._name_removed__res_0x7f1e0711);
                if (bundle == null) {
                    DefaultSelfieCaptureUi defaultSelfieCaptureUi = this.A06;
                    String string3 = null;
                    if (defaultSelfieCaptureUi != null) {
                        try {
                            EnumC52172Pec enumC52172Pec = A2e().A07;
                            if (enumC52172Pec == null) {
                                enumC52172Pec = EnumC52172Pec.A05;
                            }
                            ChallengeProvider challengeProvider = A2e().A05;
                            String str = A2e().A0S;
                            C24750yX.A0C(str);
                            O03 o03 = this.A01;
                            if (o03 == null || !o03.A01(str, false) || challengeProvider == null) {
                                listUnmodifiableList = null;
                            } else {
                                listUnmodifiableList = Collections.unmodifiableList(challengeProvider.A03);
                                C24750yX.A0C(listUnmodifiableList);
                            }
                            Fragment fragment = (Fragment) defaultSelfieCaptureUi.A01().newInstance();
                            Bundle bundle2 = A2e().A03;
                            String string4 = bundle2 != null ? bundle2.getString("product_surface") : null;
                            SelfieEvidence selfieEvidence = this.A00;
                            String str2 = A2e().A0P;
                            String str3 = A2e().A0T;
                            if (bundle2 != null) {
                                string = bundle2.getString("challenge_use_case");
                                string2 = bundle2.getString("av_session_id");
                                string3 = bundle2.getString("flow_id");
                            } else {
                                string = null;
                                string2 = null;
                            }
                            if (string4 != null) {
                                str = string4;
                            }
                            String str4 = A2e().A0U;
                            String str5 = A2e().A0Q;
                            boolean zA1Y = C18O.A1Y(A2e().A0K, true);
                            Bundle bundleA0G = C18N.A0G();
                            bundleA0G.putParcelable("selfie_evidence", selfieEvidence);
                            bundleA0G.putSerializable("review_type", enumC52172Pec);
                            if (str2 != null) {
                                bundleA0G.putString("challenge_id", str2);
                            }
                            if (str3 != null) {
                                bundleA0G.putString("IgSessionManager.SESSION_TOKEN_KEY", str3);
                            }
                            if (string != null) {
                                bundleA0G.putString("challenge_use_case", string);
                            }
                            if (string2 != null) {
                                bundleA0G.putString("av_session_id", string2);
                            }
                            if (string3 != null) {
                                bundleA0G.putString("flow_id", string3);
                            }
                            if (str != null) {
                                bundleA0G.putString("product_surface", str);
                            }
                            if (listUnmodifiableList != null) {
                                String[] strArr = new String[listUnmodifiableList.size()];
                                int size = listUnmodifiableList.size();
                                for (int i3 = 0; i3 < size; i3++) {
                                    strArr[i3] = ((EnumC39886IwV) listUnmodifiableList.get(i3)).text;
                                }
                                bundleA0G.putStringArray("challenge", strArr);
                            }
                            if (str4 != null) {
                                bundleA0G.putString(AbstractC22351AkC.A00(155), str4);
                            }
                            if (str5 != null) {
                                bundleA0G.putString("entity_id", str5);
                            }
                            bundleA0G.putBoolean("is_cancel_confirmation_action_sheet_enabled", zA1Y);
                            fragment.setArguments(bundleA0G);
                            C0A7 c0a7A0F = AbstractC22357AkI.A0F(this);
                            c0a7A0F.A0P(fragment, R.id._name_removed__res_0x7f0b08f6);
                            c0a7A0F.A06();
                        } catch (IllegalAccessException | InstantiationException e) {
                            A2j(e.getMessage(), e);
                        }
                    } else {
                        A2j("SmartCaptureUi is null", null);
                        thA0L = AnonymousClass001.A0P("SmartCaptureUi must not be null");
                        i = 560833265;
                    }
                }
                A2g();
                i2 = -1422980204;
            } else {
                thA0L = AnonymousClass001.A0L("SelfieEvidence must be set");
                i = 1357078678;
            }
            C0DX.A07(i, iA00);
            throw thA0L;
        }
        finish();
        i2 = -1762662060;
        C0DX.A07(i2, iA00);
    }
}
