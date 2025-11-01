package com.facebook.reportingcoordinator;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.flatbuffers.Flattenable;
import com.facebook.rapidreporting.model.DialogConfig;
import com.facebook.rapidreporting.model.DialogStateData;
import java.util.List;
import p000X.AbstractC22356AkH;
import p000X.AbstractC272018e;
import p000X.AbstractC36438HSt;
import p000X.AnonymousClass001;
import p000X.AnonymousClass039;
import p000X.AnonymousClass066;
import p000X.C18N;
import p000X.C1CO;
import p000X.C38022I4p;
import p000X.C41670JlT;
import p000X.InterfaceC44460Kx2;
import p000X.NQ3;

/* loaded from: classes8.dex */
public class RapidReportingHostActivity extends FbFragmentActivity implements InterfaceC44460Kx2 {
    public FbUserSession A00;
    public C41670JlT A01;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        this.A00 = AbstractC36438HSt.A0Z(this);
        this.A01 = (C41670JlT) AbstractC272018e.A07(this, 115375);
        DialogConfig dialogConfig = new DialogConfig(this, null, getIntent().getStringExtra("location"), getIntent().getStringExtra("object_id"), null);
        if (C18N.A1X(C1CO.A08(), 36324986553718822L) || AbstractC22356AkH.A0B(this).getParcelable("extra_report_prompt") == null) {
            C41670JlT c41670JlT = this.A01;
            AnonymousClass066.A00(c41670JlT);
            c41670JlT.A01(this, this.A00, dialogConfig);
            return;
        }
        Intent intent = getIntent();
        Flattenable flattenable = (Flattenable) (intent == null ? null : NQ3.A02(intent.getExtras(), "extra_report_prompt"));
        DialogStateData dialogStateData = new DialogStateData(dialogConfig);
        AnonymousClass066.A00(flattenable);
        dialogStateData.A03((C38022I4p) flattenable);
        C41670JlT c41670JlT2 = this.A01;
        AnonymousClass066.A00(c41670JlT2);
        FbUserSession fbUserSession = this.A00;
        Activity activity = (Activity) AnonymousClass039.A00(this, Activity.class);
        if (activity != null) {
            boolean zA1N = AnonymousClass001.A1N(activity.isDestroyed() ? 1 : 0);
            if (activity.isFinishing() || zA1N) {
                return;
            }
            c41670JlT2.A01.A05(this, fbUserSession, dialogStateData);
        }
    }

    @Override // p000X.InterfaceC44460Kx2
    public void CYB(List list) {
        finish();
    }

    @Override // p000X.InterfaceC44460Kx2
    public void onCancel() {
        finish();
    }
}
