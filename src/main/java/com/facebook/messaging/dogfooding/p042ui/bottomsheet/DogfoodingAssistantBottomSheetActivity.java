package com.facebook.messaging.dogfooding.p042ui.bottomsheet;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.litho.LithoView;
import com.facebook.litho.sections.p019fb.fragment.LoggingConfiguration;
import dalvik.annotation.optimization.NeverInline;
import java.util.BitSet;
import p000X.AbstractC08940Hq;
import p000X.AbstractC120205lZ;
import p000X.AbstractC165617oR;
import p000X.AbstractC187008qz;
import p000X.AbstractC22351AkC;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC272018e;
import p000X.AbstractC93724aA;
import p000X.C0RG;
import p000X.C145216qE;
import p000X.C145246qI;
import p000X.C145286qN;
import p000X.C18N;
import p000X.C18O;
import p000X.C1CO;
import p000X.C22395Akv;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C27791Ba;
import p000X.C2SV;
import p000X.C2SW;
import p000X.C2SY;
import p000X.C2Sd;
import p000X.C35714Gzh;
import p000X.C41681s6;
import p000X.C41892JrD;
import p000X.C44241wy;
import p000X.C479929i;
import p000X.C62112rg;
import p000X.ECF;
import p000X.ECG;
import p000X.ENZ;
import p000X.EnumC44251wz;
import p000X.FEX;
import p000X.KAC;

/* loaded from: classes7.dex */
public final class DogfoodingAssistantBottomSheetActivity extends FbFragmentActivity {
    public final C273418w A00 = C27791Ba.A00(this, 147610);

    public static final C2SV A1A(Context context, FbUserSession fbUserSession, DogfoodingAssistantBottomSheetActivity dogfoodingAssistantBottomSheetActivity, ENZ enz, C145216qE c145216qE) {
        C145286qN c145286qN = ((C145246qI) c145216qE.A00.get()).A03;
        C2Sd c2SdA01 = C145286qN.A01(new C479929i(), AbstractC22352AkD.A0L(context), new KAC(1, context, fbUserSession, dogfoodingAssistantBottomSheetActivity, enz), c145286qN);
        c2SdA01.A2a(true);
        AbstractC22358AkJ.A1L(new C2SW(), new C2SY(new C44241wy(null, null, null, EnumC44251wz.A04, null, null, 2.0f, 0, 0, 0, false, false, false, false, true), null, null, false, false), c2SdA01);
        return c2SdA01.A2N();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        FbUserSession fbUserSessionA2g = A2g();
        if (C18N.A1X(C1CO.A03(), 72343046154364362L)) {
            C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(this);
            String stringExtra = getIntent().getStringExtra("id");
            if (stringExtra != null) {
                FEX fex = new FEX();
                ECF.A1J(this, fex);
                BitSet bitSetA16 = ECG.A16(1);
                fex.A00 = stringExtra;
                bitSetA16.set(0);
                AbstractC120205lZ.A00(bitSetA16, new String[]{"sessionId"}, 1);
                C145216qE c145216qE = (C145216qE) AbstractC272018e.A05(49372);
                c145216qE.A04(this, LoggingConfiguration.A00("DogfoodingAssistantBottomSheetActivity").A00(), fex);
                LithoView lithoViewA00 = c145216qE.A00(new C35714Gzh(this, fbUserSessionA2g, this, c145216qE));
                C24750yX.A0F(lithoViewA00);
                new C41892JrD(this, lithoViewA00, null, null, null, null, c41681s6A0L, C0RG.A00, null, "", null, new C22395Akv(this, 38), null, 0, false, false).A03();
                AbstractC165617oR.A19(this.A00, fbUserSessionA2g, 0);
                C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), AbstractC22351AkC.A00(23));
                if (c62112rgA0A.isSampled()) {
                    c62112rgA0A.A7f(AbstractC93724aA.A00(26), "view_bottomsheet");
                    c62112rgA0A.Beo();
                    return;
                }
                return;
            }
        }
        finish();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A32(Bundle bundle) {
        super.A32(bundle);
        overridePendingTransition(0, 0);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    @NeverInline
    public void finish() {
        AbstractC08940Hq.A01(this);
        super.finish();
        overridePendingTransition(0, 0);
    }
}
