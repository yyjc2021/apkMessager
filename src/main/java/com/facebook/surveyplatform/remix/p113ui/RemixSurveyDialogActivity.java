package com.facebook.surveyplatform.remix.p113ui;

import android.os.Bundle;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.tigon.tigonhuc.HucClient;
import p000X.AbstractC55342df;
import p000X.AnonymousClass039;
import p000X.C0X0;
import p000X.C18960nH;
import p000X.C1CO;
import p000X.C1Vd;
import p000X.C272118f;
import p000X.C40733JQc;
import p000X.C79303mM;
import p000X.EnumC40000IyP;
import p000X.InterfaceC44136Krg;
import p000X.InterfaceC879547v;
import p000X.JJA;
import p000X.JSu;
import p000X.JYO;
import p000X.KH2;
import p000X.KH3;

/* loaded from: classes8.dex */
public class RemixSurveyDialogActivity extends FbFragmentActivity {
    public final C40733JQc A00 = (C40733JQc) C272118f.A01(115198);

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        super.A2n();
        this.A00.A01 = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        InterfaceC44136Krg interfaceC44136Krg;
        C0X0 c0x0BH4;
        String str;
        RemixComponentPopupModalFragment remixComponentPopupModalFragment;
        super.A31(bundle);
        AbstractC55342df.A00(this, 1);
        C40733JQc c40733JQc = this.A00;
        A2g();
        if (c40733JQc.A01 != null) {
            InterfaceC879547v interfaceC879547v = (InterfaceC879547v) AnonymousClass039.A00(this, InterfaceC879547v.class);
            try {
                JYO jyo = c40733JQc.A01;
                jyo.A01.A01(EnumC40000IyP.STARTSURVEY);
                interfaceC44136Krg = jyo.A07;
            } catch (C79303mM e) {
                C18960nH.A0M("Survey Remix: ", "%s: Starting violated the state machine. %s %s PLEASE FIX.", e, "Survey Remix: ", "You might have started the survey mutiple times.", "We're dismissing the view since we're in an unknown state.");
                interfaceC44136Krg = null;
            }
            if (interfaceC44136Krg instanceof KH2) {
                JYO jyo2 = c40733JQc.A01;
                JSu jSu = c40733JQc.A00;
                int iA00 = C1Vd.A00(JJA.A00, C1CO.A08(), HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS);
                RemixFooterFragment remixFooterFragment = new RemixFooterFragment();
                remixFooterFragment.A05 = jyo2;
                remixFooterFragment.A00 = iA00;
                remixFooterFragment.A04 = jSu;
                c0x0BH4 = interfaceC879547v.BH4();
                str = "RemixFooterFragment";
                remixComponentPopupModalFragment = remixFooterFragment;
            } else {
                if (!(interfaceC44136Krg instanceof KH3)) {
                    return;
                }
                JYO jyo3 = c40733JQc.A01;
                JSu jSu2 = c40733JQc.A00;
                RemixComponentPopupModalFragment remixComponentPopupModalFragment2 = new RemixComponentPopupModalFragment();
                remixComponentPopupModalFragment2.A01 = jyo3;
                remixComponentPopupModalFragment2.A00 = jSu2;
                c0x0BH4 = interfaceC879547v.BH4();
                str = "RemixComponentPopupModalFragment";
                remixComponentPopupModalFragment = remixComponentPopupModalFragment2;
            }
            remixComponentPopupModalFragment.A0x(c0x0BH4, str);
        }
    }
}
