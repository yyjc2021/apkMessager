package com.facebook.zero.zerobalance.p122ui;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC158517c5;
import p000X.AbstractC272018e;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.C0M4;
import p000X.C18N;
import p000X.C19p;
import p000X.C1BN;
import p000X.C1CO;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C39300Ile;
import p000X.C40691qE;
import p000X.InterfaceC90234Iy;
import p000X.JX2;
import p000X.JXJ;

/* loaded from: classes4.dex */
public final class ZeroOptInPrefetchManager extends AbstractC158517c5 {
    public final C0M4 A03 = C271918d.A00(115161);
    public final C0M4 A01 = C271818c.A00(16691);
    public final C0M4 A02 = C271818c.A00(115162);
    public final C0M4 A00 = AbstractC93744aC.A0F();

    public static void A00(Context context, ZeroOptInPrefetchManager zeroOptInPrefetchManager) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        C0M4 c0m4 = zeroOptInPrefetchManager.A01;
        if (((C40691qE) c0m4.get()).A06("optin_group_interstitial") && AbstractC93734aB.A0t(c0m4).A06("freemium_models") && C18N.A1X(C1CO.A08(), 36310632788132892L)) {
            if (((JX2) zeroOptInPrefetchManager.A02.get()).A00(C39300Ile.A00(context, C18N.A0Q(zeroOptInPrefetchManager.A00)))) {
                ((JXJ) zeroOptInPrefetchManager.A03.get()).A00(fbUserSessionA06, null, 0);
            }
        }
    }

    @Override // p000X.InterfaceC76143eZ
    public void onAfterDialtoneStateChanged(boolean z, Context context) {
        A00(context, this);
    }
}
