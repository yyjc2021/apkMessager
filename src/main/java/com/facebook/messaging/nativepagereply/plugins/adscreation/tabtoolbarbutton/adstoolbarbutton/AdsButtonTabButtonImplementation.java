package com.facebook.messaging.nativepagereply.plugins.adscreation.tabtoolbarbutton.adstoolbarbutton;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.C0M4;
import p000X.C18N;
import p000X.C18P;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C48707NLu;
import p000X.C57162hE;
import p000X.CLQ;
import p000X.EnumC25889CIj;
import p000X.I04;

/* loaded from: classes2.dex */
public final class AdsButtonTabButtonImplementation {
    public I04 A00;
    public final Context A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C57162hE A0B;
    public final MigColorScheme A0C;

    public AdsButtonTabButtonImplementation(FbUserSession fbUserSession, Context context) {
        C18P.A1I(context, fbUserSession);
        this.A01 = context;
        this.A02 = fbUserSession;
        this.A03 = C273318u.A00(68082);
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 132479);
        this.A05 = AbstractC29061Hl.A02(fbUserSession, 82258);
        this.A08 = C273518x.A00(16710);
        this.A09 = C273318u.A00(67245);
        this.A06 = C273518x.A00(65752);
        this.A07 = C18N.A0L();
        this.A0A = C273318u.A01(context, 101325);
        this.A0C = (MigColorScheme) AbstractC272018e.A08(context, null, 66203);
        this.A0B = new C57162hE();
    }

    public static final boolean A00(EnumC25889CIj enumC25889CIj, AdsButtonTabButtonImplementation adsButtonTabButtonImplementation) {
        C0M4 c0m4 = adsButtonTabButtonImplementation.A04.A00;
        C48707NLu c48707NLu = (C48707NLu) c0m4.get();
        Context context = adsButtonTabButtonImplementation.A01;
        CLQ clq = CLQ.A09;
        c48707NLu.A04(context, clq);
        C48707NLu.A02(context, (C48707NLu) c0m4.get(), clq, enumC25889CIj, null, true);
        return true;
    }
}
