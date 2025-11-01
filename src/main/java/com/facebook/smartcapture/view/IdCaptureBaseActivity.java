package com.facebook.smartcapture.view;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.FragmentActivity;
import com.facebook.smartcapture.docauth.DocumentType;
import com.facebook.smartcapture.experimentation.IdCaptureExperimentConfigProvider;
import com.facebook.smartcapture.flow.IdCaptureConfig;
import com.facebook.smartcapture.logging.CommonLoggingFields;
import com.facebook.smartcapture.logging.IdCaptureLogger;
import com.facebook.smartcapture.logging.IdCaptureStep;
import com.facebook.smartcapture.logging.SelfieCaptureLogger;
import com.facebook.smartcapture.logging.SmartCaptureLoggerProvider;
import com.facebook.smartcapture.p109ui.DefaultIdCaptureUi;
import com.facebook.smartcapture.resources.DefaultResourcesProvider;
import java.io.Serializable;
import java.util.Map;
import p000X.AbstractC08940Hq;
import p000X.AbstractC40881qX;
import p000X.AbstractC44815L6u;
import p000X.AbstractC53305QBl;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.C05A;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C41788JnZ;
import p000X.C50888OgQ;
import p000X.C51393OsP;
import p000X.EnumC52163Pdr;
import p000X.InterfaceC44338Kuz;
import p000X.InterfaceC44463Kx5;
import p000X.InterfaceC55939Rsq;
import p000X.InterfaceC56172RxC;
import p000X.Pf7;

/* loaded from: classes10.dex */
public abstract class IdCaptureBaseActivity extends FragmentActivity implements InterfaceC44463Kx5, InterfaceC56172RxC {
    public Resources A00;
    public InterfaceC55939Rsq A02;
    public IdCaptureConfig A03;
    public IdCaptureLogger A04;
    public IdCaptureStep A05;
    public C41788JnZ A07;
    public DefaultIdCaptureUi A08;
    public boolean A09;
    public DocumentType A01 = DocumentType.ID1;
    public IdCaptureStep A06 = IdCaptureStep.INITIAL;
    public final C0K4 A0A = AnonymousClass016.A01(new C50888OgQ(this, 11));

    private IdCaptureStep A2g() {
        return this instanceof PhotoReviewActivity ? getIntent().getSerializableExtra("capture_stage") == EnumC52163Pdr.A03 ? IdCaptureStep.FIRST_PHOTO_CONFIRMATION : IdCaptureStep.SECOND_PHOTO_CONFIRMATION : this instanceof PermissionsActivity ? IdCaptureStep.PERMISSIONS : this.A06 == IdCaptureStep.FIRST_PHOTO_CONFIRMATION ? IdCaptureStep.SECOND_PHOTO_CAPTURE : IdCaptureStep.FIRST_PHOTO_CAPTURE;
    }

    public final IdCaptureConfig A2e() {
        IdCaptureConfig idCaptureConfig = this.A03;
        if (idCaptureConfig != null) {
            return idCaptureConfig;
        }
        C24750yX.A0O("idCaptureConfig");
        throw C0RU.createAndThrow();
    }

    public final IdCaptureLogger A2f() {
        IdCaptureLogger idCaptureLogger = this.A04;
        if (idCaptureLogger != null) {
            return idCaptureLogger;
        }
        C24750yX.A0O("mIdCaptureLogger");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC44337Kuy
    public C41788JnZ Akd() {
        return this.A07;
    }

    @Override // p000X.InterfaceC44463Kx5
    public Map AsD() {
        return this.A08 != null ? AbstractC53305QBl.A00 : C05A.A0E();
    }

    @Override // p000X.InterfaceC44463Kx5
    public InterfaceC44338Kuz BGR() {
        return (InterfaceC44338Kuz) this.A0A.getValue();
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
        if (i2 == 0) {
            this.A09 = false;
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        setResult(0);
        finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        int i;
        IdCaptureStep idCaptureStep;
        String str;
        int iA00 = C0DX.A00(767907818);
        if (AbstractC44815L6u.A1T(this)) {
            Parcelable parcelableExtra = getIntent().getParcelableExtra("id_capture_config");
            if (parcelableExtra == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            IdCaptureConfig idCaptureConfig = (IdCaptureConfig) parcelableExtra;
            C24750yX.A0G(idCaptureConfig, 0);
            this.A03 = idCaptureConfig;
            this.A08 = A2e().A0C;
            DefaultResourcesProvider defaultResourcesProvider = A2e().A0A;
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
                        this.A07 = c41788JnZ;
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            }
            SmartCaptureLoggerProvider smartCaptureLoggerProvider = A2e().A09;
            String string = null;
            if (smartCaptureLoggerProvider != null) {
                this.A04 = new IdCaptureLogger(smartCaptureLoggerProvider.get(this));
                long j = A2e().A02;
                Long lValueOf = Long.valueOf(j);
                if (j != 0 && lValueOf != null) {
                    string = lValueOf.toString();
                }
                IdCaptureLogger idCaptureLoggerA2f = A2f();
                CommonLoggingFields commonLoggingFields = CommonLoggingFields.NO_OP_LOGGING_FIELDS;
                Pf7 pf7A01 = A2e().A01();
                C24750yX.A0C(pf7A01);
                String str2 = A2e().A0M ? "v1_cc" : A2e().A0P ? "v1_mrz" : "v2_id";
                String str3 = A2e().A0H;
                C24750yX.A0C(str3);
                idCaptureLoggerA2f.setCommonFields(new CommonLoggingFields(pf7A01, str2, str3, A2e().A0G, A2e().A03, string));
            } else {
                this.A04 = new IdCaptureLogger(null);
            }
            A2f().setCurrentScreen(A2g().getText());
            IdCaptureExperimentConfigProvider idCaptureExperimentConfigProvider = A2e().A08;
            if (idCaptureExperimentConfigProvider != null) {
                this.A02 = idCaptureExperimentConfigProvider.AWg();
            }
            if (getIntent().hasExtra("preset_document_type")) {
                DocumentType documentType = (DocumentType) getIntent().getSerializableExtra("preset_document_type");
                if (documentType == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                this.A01 = documentType;
            }
            if (getIntent().hasExtra(SelfieCaptureLogger.ARG_PREVIOUS_STEP)) {
                Serializable serializableExtra = getIntent().getSerializableExtra(SelfieCaptureLogger.ARG_PREVIOUS_STEP);
                if (!(serializableExtra instanceof IdCaptureStep) || (idCaptureStep = (IdCaptureStep) serializableExtra) == null) {
                    idCaptureStep = IdCaptureStep.INITIAL;
                }
                this.A06 = idCaptureStep;
            }
            this.A09 = bundle != null ? bundle.getBoolean(SelfieCaptureLogger.ARG_STEP_CHANGE_LOGGED) : false;
            if (A2e().A0P) {
                this.A01 = DocumentType.ID3;
            }
            int i2 = A2e().A00;
            if (i2 != 0) {
                setTheme(i2);
                A2e();
            }
            if (AbstractC40881qX.A00(this)) {
                B3B().A05(new C51393OsP(this, 3));
            }
            super.onCreate(bundle);
            i = -1156466062;
        } else {
            finish();
            i = -1430302424;
        }
        C0DX.A07(i, iA00);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        int iA00 = C0DX.A00(1105477442);
        super.onResume();
        if (!this.A09) {
            this.A09 = true;
            IdCaptureStep idCaptureStep = this.A05;
            IdCaptureLogger idCaptureLoggerA2f = A2f();
            if (idCaptureStep != null) {
                IdCaptureStep idCaptureStep2 = this.A05;
                C24750yX.A0F(idCaptureStep2);
                idCaptureLoggerA2f.logStepChange(idCaptureStep2, A2g());
                this.A05 = null;
            } else {
                idCaptureLoggerA2f.logStepChange(this.A06, A2g());
            }
        }
        C0DX.A07(-597636205, iA00);
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        bundle.putBoolean(SelfieCaptureLogger.ARG_STEP_CHANGE_LOGGED, this.A09);
    }
}
