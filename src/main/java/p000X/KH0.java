package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$style.C01942;
import com.facebook.surveyplatform.remix.p113ui.RemixComponentPopupModalFragment;
import com.facebook.surveyplatform.remix.p113ui.RemixFooterFragment;
import com.facebook.surveyplatform.remix.p113ui.RemixSurveyDialogActivity;
import com.facebook.tigon.tigonhuc.HucClient;

/* loaded from: classes8.dex */
public final class KH0 implements InterfaceC44466Kx8 {
    public JSu A00;
    public final C02P A01 = (C02P) AbstractC93734aB.A11();
    public final C40733JQc A02 = (C40733JQc) C272118f.A01(115198);

    public KH0() {
        JSu jSu = new JSu();
        this.A00 = jSu;
        jSu.A00 = this.A01.ordinal() != 0 ? 0 : C01942._name_removed__res_0x7f1f051c;
    }

    @Override // p000X.InterfaceC44466Kx8
    public J5I AVl() {
        Integer num = C0RG.A00;
        Integer num2 = C0RG.A01;
        J5I j5i = new J5I();
        j5i.A00 = num;
        j5i.A02 = num2;
        j5i.A01 = num2;
        j5i.A03 = num2;
        return j5i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC44466Kx8
    public void DAc(Context context, JYO jyo, boolean z) {
        InterfaceC44136Krg interfaceC44136Krg;
        C0X0 c0x0BH4;
        String str;
        RemixComponentPopupModalFragment remixComponentPopupModalFragment;
        if (!z || jyo == null) {
            return;
        }
        AbstractC93764aE.A0i();
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        JSu jSu = this.A00;
        J2P j2p = jyo.A09;
        C24750yX.A0G(j2p, 0);
        jSu.A02 = j2p.A00.getBooleanValue(-712673622);
        jSu.A03 = j2p.A00.getBooleanValue(1485967186);
        jSu.A01 = ((long) ((MobileConfigUnsafeContext) interfaceC90164IoA08).AkJ(37155122128552025L)) * 1000;
        InterfaceC879547v interfaceC879547v = (InterfaceC879547v) AnonymousClass039.A00(context, InterfaceC879547v.class);
        if (interfaceC879547v == null) {
            if (context == null) {
                C18O.A0D().DBJ("survey_platform_null_context_for_survey_builder", "Trying to launch a survey but the context is null", 1);
                return;
            }
            C40733JQc c40733JQc = this.A02;
            JSu jSu2 = this.A00;
            c40733JQc.A01 = jyo;
            c40733JQc.A00 = jSu2;
            Intent intentA0E = C18N.A0E(context, RemixSurveyDialogActivity.class);
            if (!(context instanceof Activity)) {
                intentA0E.setFlags(268435456);
            }
            AbstractC10200Or.A09(context, intentA0E);
            return;
        }
        if (C0A8.A01(interfaceC879547v.BH4())) {
            try {
                jyo.A01.A01(EnumC40000IyP.STARTSURVEY);
                interfaceC44136Krg = jyo.A07;
            } catch (C79303mM e) {
                C18960nH.A0M("Survey Remix: ", "%s: Starting violated the state machine. %s %s PLEASE FIX.", e, "Survey Remix: ", "You might have started the survey multiple times.", "We're dismissing the view since we're in an unknown state.");
                interfaceC44136Krg = null;
            }
            if (interfaceC44136Krg instanceof KH2) {
                JSu jSu3 = this.A00;
                int iA00 = C1Vd.A00(JJ9.A00, interfaceC90164IoA08, HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS);
                RemixFooterFragment remixFooterFragment = new RemixFooterFragment();
                remixFooterFragment.A05 = jyo;
                remixFooterFragment.A00 = iA00;
                remixFooterFragment.A04 = jSu3;
                c0x0BH4 = interfaceC879547v.BH4();
                str = "RemixFooterFragment";
                remixComponentPopupModalFragment = remixFooterFragment;
            } else {
                if (!(interfaceC44136Krg instanceof KH3)) {
                    return;
                }
                JSu jSu4 = this.A00;
                RemixComponentPopupModalFragment remixComponentPopupModalFragment2 = new RemixComponentPopupModalFragment();
                remixComponentPopupModalFragment2.A01 = jyo;
                remixComponentPopupModalFragment2.A00 = jSu4;
                c0x0BH4 = interfaceC879547v.BH4();
                str = "RemixComponentPopupModalFragment";
                remixComponentPopupModalFragment = remixComponentPopupModalFragment2;
            }
            remixComponentPopupModalFragment.A0x(c0x0BH4, str);
        }
    }
}
