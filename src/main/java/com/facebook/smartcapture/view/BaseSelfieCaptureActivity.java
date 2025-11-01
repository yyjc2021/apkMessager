package com.facebook.smartcapture.view;

import android.R;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.facebook.smartcapture.capture.SelfieEvidence;
import com.facebook.smartcapture.flow.SelfieCaptureConfig;
import com.facebook.smartcapture.logging.CommonLoggingFields;
import com.facebook.smartcapture.logging.SelfieCaptureLogger;
import com.facebook.smartcapture.logging.SelfieCaptureLoggerActivity;
import com.facebook.smartcapture.logging.SelfieCaptureStep;
import com.facebook.smartcapture.logging.SmartCaptureLoggerProvider;
import com.facebook.smartcapture.p109ui.DefaultSelfieCaptureUi;
import com.facebook.smartcapture.resources.DefaultResourcesProvider;
import com.facebook.smartcapture.resources.stringoverride.StringOverrideFactory;
import com.google.common.collect.ImmutableList;
import java.util.Map;
import p000X.AbstractC08940Hq;
import p000X.AbstractC12100Xa;
import p000X.AbstractC22355AkG;
import p000X.AbstractC272018e;
import p000X.AbstractC36434HSp;
import p000X.AbstractC40881qX;
import p000X.AbstractC44809L6o;
import p000X.AbstractC44815L6u;
import p000X.AbstractC50864Ofz;
import p000X.AbstractC53306QBm;
import p000X.C05A;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C41788JnZ;
import p000X.C51393OsP;
import p000X.C53398QFp;
import p000X.HMC;
import p000X.InterfaceC44337Kuy;
import p000X.InterfaceC44338Kuz;
import p000X.InterfaceC44463Kx5;
import p000X.Js3;
import p000X.O03;
import p000X.Pds;
import p000X.Pf7;

/* loaded from: classes10.dex */
public abstract class BaseSelfieCaptureActivity extends FragmentActivity implements SelfieCaptureLoggerActivity, InterfaceC44337Kuy, InterfaceC44463Kx5, HMC {
    public Resources A00;
    public O03 A01;
    public SelfieCaptureConfig A02;
    public SelfieCaptureLogger A03;
    public C41788JnZ A04;
    public InterfaceC44338Kuz A05;
    public DefaultSelfieCaptureUi A06;

    public static SelfieCaptureLogger A00(BaseSelfieCaptureActivity baseSelfieCaptureActivity) {
        SelfieCaptureLogger logger = baseSelfieCaptureActivity.getLogger();
        C24750yX.A0F(logger);
        return logger;
    }

    private SelfieCaptureStep A2f() {
        return this instanceof SelfieTimeoutActivity ? SelfieCaptureStep.TIMEOUT : this instanceof SelfieReviewActivity ? SelfieCaptureStep.CONFIRMATION : ((this instanceof SelfieOnboardingActivity) || (this instanceof SelfieDataInformationActivity)) ? SelfieCaptureStep.ONBOARDING : this instanceof SelfieCapturePermissionsActivity ? SelfieCaptureStep.PERMISSIONS : SelfieCaptureStep.CAPTURE;
    }

    public final SelfieCaptureConfig A2e() {
        SelfieCaptureConfig selfieCaptureConfig = this.A02;
        if (selfieCaptureConfig != null) {
            return selfieCaptureConfig;
        }
        C24750yX.A0O("selfieCaptureConfig");
        throw C0RU.createAndThrow();
    }

    public void A2g() {
        int iA00 = Js3.A00(this, getColor(R.color.transparent));
        Js3.A01(this, iA00, iA00);
        if (Js3.A03(this)) {
            getWindow().setStatusBarColor(iA00);
            getWindow().setNavigationBarColor(iA00);
            AbstractC22355AkG.A0B(this).setSystemUiVisibility(9488);
        }
    }

    public final void A2h(Intent intent, SelfieCaptureStep selfieCaptureStep) {
        A00(this).nextStep = selfieCaptureStep;
        startActivityForResult(intent, 1);
    }

    public final void A2i(SelfieEvidence selfieEvidence) {
        String str;
        C24750yX.A0G(selfieEvidence, 0);
        Intent intent = new Intent();
        String str2 = selfieEvidence.A06;
        String strA00 = AbstractC44809L6o.A00(539);
        boolean z = true;
        if (str2 != null) {
            intent.setData(AbstractC50864Ofz.A0S(str2));
            C24750yX.A0F(intent.putExtra(strA00, str2));
        } else {
            ImmutableList immutableList = selfieEvidence.A00;
            if (immutableList == null || (str = (String) AbstractC12100Xa.A0V(immutableList)) == null) {
                z = false;
            } else {
                intent.setData(AbstractC50864Ofz.A0S(str));
                intent.putExtra(strA00, str);
            }
        }
        String str3 = selfieEvidence.A07;
        if (str3 != null) {
            if (!z) {
                intent.setData(AbstractC50864Ofz.A0S(str3));
            }
            intent.putExtra(AbstractC44809L6o.A00(540), str3);
        }
        if (A2e().A08 != null) {
            String string = new C53398QFp(this).A00.getString(AbstractC36434HSp.A00(294), "NOT_SET");
            intent.putExtra("result_user_consent", Pds.valueOf(string != null ? string : "NOT_SET").toString());
        }
        setResult(-1, intent);
        finish();
    }

    public final void A2j(String str, Throwable th) {
        SelfieCaptureLogger selfieCaptureLoggerA00 = A00(this);
        if (str == null) {
            str = "";
        }
        selfieCaptureLoggerA00.logError(str, th);
    }

    @Override // p000X.InterfaceC44337Kuy
    public C41788JnZ Akd() {
        return this.A04;
    }

    @Override // p000X.InterfaceC44463Kx5
    public Map AsD() {
        return this.A06 == null ? C05A.A0E() : AbstractC53306QBm.A00;
    }

    @Override // p000X.InterfaceC44463Kx5
    public InterfaceC44338Kuz BGR() {
        InterfaceC44338Kuz interfaceC44338Kuz = this.A05;
        if (interfaceC44338Kuz != null) {
            return interfaceC44338Kuz;
        }
        C24750yX.A0O("stringOverride");
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.smartcapture.logging.SelfieCaptureLoggerActivity
    public SelfieCaptureLogger getLogger() {
        return this.A03;
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        Resources resources = this.A00;
        if (resources != null) {
            return resources;
        }
        Resources resources2 = super.getResources();
        C24750yX.A0C(resources2);
        return resources2;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        A00(this).onActivityResult(i2);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        super.onBackPressed();
        A00(this).onBackPressed();
        setResult(0);
        finish();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x00f6  */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCreate(Bundle bundle) {
        int i;
        SelfieCaptureConfig selfieCaptureConfigA2e;
        DefaultResourcesProvider defaultResourcesProvider;
        SmartCaptureLoggerProvider smartCaptureLoggerProvider;
        SelfieCaptureLogger logger;
        int i2;
        String str;
        boolean zAc4;
        int iA00 = C0DX.A00(1793962689);
        if (AbstractC44815L6u.A1T(this)) {
            SelfieCaptureConfig selfieCaptureConfig = (SelfieCaptureConfig) getIntent().getParcelableExtra("selfie_capture_config");
            if (selfieCaptureConfig == null) {
                finish();
                i2 = -1141326930;
            } else {
                this.A02 = selfieCaptureConfig;
                SelfieCaptureConfig selfieCaptureConfigA2e2 = A2e();
                if (this instanceof SelfieCaptureActivity) {
                    Boolean bool = A2e().A0M;
                    if (bool != null) {
                        zAc4 = bool.booleanValue();
                    } else {
                        O03 o03 = this.A01;
                        if (o03 != null) {
                            zAc4 = O03.A00(o03).Ac4(18297887828742866L);
                        }
                        i = selfieCaptureConfigA2e2.A00;
                        if (i != 0) {
                        }
                        StringOverrideFactory stringOverrideFactoryA01 = selfieCaptureConfigA2e2.A01();
                        C24750yX.A0F(stringOverrideFactoryA01);
                        this.A05 = stringOverrideFactoryA01.AJ0();
                        super.onCreate(bundle);
                        Intent intent = getIntent();
                        selfieCaptureConfigA2e = A2e();
                        DefaultSelfieCaptureUi defaultSelfieCaptureUi = selfieCaptureConfigA2e.A0G;
                        C24750yX.A0F(defaultSelfieCaptureUi);
                        this.A06 = defaultSelfieCaptureUi;
                        defaultResourcesProvider = selfieCaptureConfigA2e.A0E;
                        if (defaultResourcesProvider != null) {
                        }
                        smartCaptureLoggerProvider = selfieCaptureConfigA2e.A0D;
                        if (smartCaptureLoggerProvider != null) {
                        }
                        if (selfieCaptureConfigA2e.A09 != null) {
                        }
                        logger = getLogger();
                        if (logger != null) {
                        }
                        if (AbstractC40881qX.A00(this)) {
                        }
                        i2 = -1278164223;
                    }
                    if (!zAc4 || (i = selfieCaptureConfigA2e2.A01) == 0) {
                    }
                    if (i != 0) {
                    }
                    StringOverrideFactory stringOverrideFactoryA012 = selfieCaptureConfigA2e2.A01();
                    C24750yX.A0F(stringOverrideFactoryA012);
                    this.A05 = stringOverrideFactoryA012.AJ0();
                    super.onCreate(bundle);
                    Intent intent2 = getIntent();
                    selfieCaptureConfigA2e = A2e();
                    DefaultSelfieCaptureUi defaultSelfieCaptureUi2 = selfieCaptureConfigA2e.A0G;
                    C24750yX.A0F(defaultSelfieCaptureUi2);
                    this.A06 = defaultSelfieCaptureUi2;
                    defaultResourcesProvider = selfieCaptureConfigA2e.A0E;
                    if (defaultResourcesProvider != null) {
                    }
                    smartCaptureLoggerProvider = selfieCaptureConfigA2e.A0D;
                    if (smartCaptureLoggerProvider != null) {
                    }
                    if (selfieCaptureConfigA2e.A09 != null) {
                    }
                    logger = getLogger();
                    if (logger != null) {
                    }
                    if (AbstractC40881qX.A00(this)) {
                    }
                    i2 = -1278164223;
                } else {
                    i = selfieCaptureConfigA2e2.A00;
                    if (i != 0) {
                        setTheme(i);
                    }
                    StringOverrideFactory stringOverrideFactoryA0122 = selfieCaptureConfigA2e2.A01();
                    C24750yX.A0F(stringOverrideFactoryA0122);
                    this.A05 = stringOverrideFactoryA0122.AJ0();
                    super.onCreate(bundle);
                    Intent intent22 = getIntent();
                    selfieCaptureConfigA2e = A2e();
                    DefaultSelfieCaptureUi defaultSelfieCaptureUi22 = selfieCaptureConfigA2e.A0G;
                    C24750yX.A0F(defaultSelfieCaptureUi22);
                    this.A06 = defaultSelfieCaptureUi22;
                    defaultResourcesProvider = selfieCaptureConfigA2e.A0E;
                    if (defaultResourcesProvider != null) {
                        defaultResourcesProvider.A01(this);
                        Resources resources = defaultResourcesProvider.A00;
                        if (resources == null) {
                            str = "resources";
                        } else {
                            this.A00 = resources;
                            C41788JnZ c41788JnZ = defaultResourcesProvider.A01;
                            if (c41788JnZ == null) {
                                str = "drawableProvider";
                            } else {
                                this.A04 = c41788JnZ;
                            }
                        }
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    smartCaptureLoggerProvider = selfieCaptureConfigA2e.A0D;
                    if (smartCaptureLoggerProvider != null) {
                        this.A03 = new SelfieCaptureLogger(smartCaptureLoggerProvider.get(this), A2f());
                        long j = selfieCaptureConfigA2e.A02;
                        String strValueOf = j != 0 ? String.valueOf(j) : null;
                        SelfieCaptureLogger selfieCaptureLoggerA00 = A00(this);
                        CommonLoggingFields commonLoggingFields = CommonLoggingFields.NO_OP_LOGGING_FIELDS;
                        Pf7 pf7A00 = selfieCaptureConfigA2e.A00();
                        C24750yX.A0C(pf7A00);
                        String str2 = selfieCaptureConfigA2e.A0S;
                        C24750yX.A0C(str2);
                        selfieCaptureLoggerA00.setCommonFields(new CommonLoggingFields(pf7A00, "v1_selfie", str2, selfieCaptureConfigA2e.A0R, selfieCaptureConfigA2e.A03, strValueOf));
                    } else {
                        this.A03 = new SelfieCaptureLogger(null, A2f());
                    }
                    if (selfieCaptureConfigA2e.A09 != null) {
                        this.A01 = (O03) AbstractC272018e.A05(132493);
                    }
                    logger = getLogger();
                    if (logger != null) {
                        logger.onCreate(intent22, bundle);
                    }
                    if (AbstractC40881qX.A00(this)) {
                        B3B().A05(new C51393OsP(this, 2));
                    }
                    i2 = -1278164223;
                }
            }
        } else {
            finish();
            i2 = 318867285;
        }
        C0DX.A07(i2, iA00);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        int iA00 = C0DX.A00(399267509);
        super.onResume();
        A00(this).onResume();
        C0DX.A07(-750278084, iA00);
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        A00(this).onSaveInstanceState(bundle);
    }
}
