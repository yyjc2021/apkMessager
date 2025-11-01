package com.facebook.rtc.notification.metaai;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165597oP;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22359AkK;
import p000X.AbstractC24210xN;
import p000X.AbstractC29061Hl;
import p000X.AnonymousClass001;
import p000X.C0NL;
import p000X.C102934rL;
import p000X.C22689App;
import p000X.C24750yX;
import p000X.C3D8;
import p000X.C78333kU;
import p000X.InterfaceC30131E9r;

/* loaded from: classes6.dex */
public final class MetaAiVoiceBroadcastReceiver extends AbstractC24210xN {
    @Override // p000X.C0Mf
    public void A05(Context context, Intent intent, C0NL c0nl) {
        FbUserSession fbUserSessionA00;
        C24750yX.A0G(intent, 1);
        C78333kU c78333kU = C78333kU.A00;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("onReceive intent: ");
        c78333kU.A04("MetaAiVoiceBroadcastReceiver", AnonymousClass001.A0b(intent.getExtras(), sbA0k), null);
        Bundle bundleExtra = intent.getBundleExtra(AbstractC165597oP.A00(531));
        if (bundleExtra == null || (fbUserSessionA00 = C3D8.A00(bundleExtra)) == null) {
            c78333kU.A05("MetaAiVoiceBroadcastReceiver", "No FOA user session found in intent", null);
            return;
        }
        InterfaceC30131E9r interfaceC30131E9r = (InterfaceC30131E9r) AbstractC29061Hl.A06(fbUserSessionA00, 83199);
        C24750yX.A0C(interfaceC30131E9r);
        MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSessionAhw = interfaceC30131E9r.Ahw();
        if (metaAiRsysSdkRealTimeSessionAhw == null) {
            c78333kU.A05("MetaAiVoiceBroadcastReceiver", "No current session found", null);
            return;
        }
        String action = intent.getAction();
        if (action != null) {
            int iHashCode = action.hashCode();
            if (iHashCode != -832170377) {
                if (iHashCode == 1565025257 && action.equals(AbstractC165597oP.A00(485))) {
                    C22689App.A01(metaAiRsysSdkRealTimeSessionAhw, C102934rL.A00, 42);
                    return;
                }
            } else if (action.equals(AbstractC165597oP.A00(486))) {
                metaAiRsysSdkRealTimeSessionAhw.A05(!AbstractC22359AkK.A1b(AbstractC22355AkG.A0h(metaAiRsysSdkRealTimeSessionAhw).A08));
                return;
            }
        }
        c78333kU.A04("MetaAiVoiceBroadcastReceiver", AbstractC10760Rg.A0Z("Unhandled intent action: ", intent.getAction()), null);
    }
}
