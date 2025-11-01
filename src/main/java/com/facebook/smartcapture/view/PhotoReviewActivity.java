package com.facebook.smartcapture.view;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.smartcapture.logging.IdCaptureLogger;
import com.facebook.smartcapture.p109ui.DefaultIdCaptureUi;
import p000X.AbstractC08940Hq;
import p000X.AbstractC22357AkI;
import p000X.AbstractC51818P4g;
import p000X.AnonymousClass001;
import p000X.C0A7;
import p000X.C0DX;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C37302Hmr;
import p000X.EnumC52163Pdr;
import p000X.InterfaceC55541RkA;
import p000X.Js3;
import p000X.P4f;
import p000X.PeF;
import p000X.Q7Z;

/* loaded from: classes10.dex */
public final class PhotoReviewActivity extends IdCaptureBaseActivity implements InterfaceC55541RkA {
    public AbstractC51818P4g A00;
    public String A01;

    @Override // com.facebook.smartcapture.view.IdCaptureBaseActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        AbstractC51818P4g abstractC51818P4g = this.A00;
        if (abstractC51818P4g != null) {
            P4f p4f = (P4f) abstractC51818P4g;
            if (p4f.A0Z) {
                C37302Hmr c37302Hmr = p4f.A0U;
                if (c37302Hmr != null) {
                    c37302Hmr.A00();
                    p4f.A0U = null;
                }
                p4f.A0Z = false;
                return;
            }
        }
        super.onBackPressed();
    }

    @Override // com.facebook.smartcapture.view.IdCaptureBaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        int iA00 = C0DX.A00(-32020218);
        super.onCreate(bundle);
        setContentView(C01932._name_removed__res_0x7f1e0644);
        Intent intent = getIntent();
        EnumC52163Pdr enumC52163Pdr = (EnumC52163Pdr) intent.getSerializableExtra("capture_stage");
        if (enumC52163Pdr == null) {
            throw AnonymousClass001.A0L("CaptureStage is required");
        }
        this.A01 = Q7Z.A00(enumC52163Pdr, A2e());
        Parcelable[] parcelableArrayExtra = intent.getParcelableArrayExtra("skewed_crop_points");
        if (this.A08 == null || this.A01 == null) {
            A2f().logError("IdCaptureUi and/or file path is null", null);
            throw AnonymousClass001.A0P("IdCaptureUi must not be null");
        }
        boolean booleanExtra = intent.getBooleanExtra("is_cancel_confirmation_action_sheet_enabled", false);
        try {
            DefaultIdCaptureUi defaultIdCaptureUi = this.A08;
            C24750yX.A0F(defaultIdCaptureUi);
            AbstractC51818P4g abstractC51818P4g = (AbstractC51818P4g) defaultIdCaptureUi.A02().newInstance();
            PeF peFA00 = A2e().A00();
            String str = this.A01;
            C24750yX.A0F(str);
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putSerializable("capture_mode", peFA00);
            bundleA0G.putSerializable("capture_stage", enumC52163Pdr);
            bundleA0G.putString("photo_file_path", str);
            bundleA0G.putParcelableArray("skewed_crop_points", parcelableArrayExtra);
            bundleA0G.putString("sync_feedback_error", null);
            bundleA0G.putBoolean("is_cancel_confirmation_action_sheet_enabled", booleanExtra);
            abstractC51818P4g.setArguments(bundleA0G);
            C0A7 c0a7A0F = AbstractC22357AkI.A0F(this);
            c0a7A0F.A0P(abstractC51818P4g, R.id._name_removed__res_0x7f0b113a);
            c0a7A0F.A06();
            this.A00 = abstractC51818P4g;
        } catch (IllegalAccessException | InstantiationException e) {
            IdCaptureLogger idCaptureLoggerA2f = A2f();
            String message = e.getMessage();
            C24750yX.A0F(message);
            idCaptureLoggerA2f.logError(message, e);
        }
        int iA002 = Js3.A00(this, getColor(android.R.color.transparent));
        Js3.A01(this, iA002, iA002);
        C0DX.A07(1100610643, iA00);
    }
}
