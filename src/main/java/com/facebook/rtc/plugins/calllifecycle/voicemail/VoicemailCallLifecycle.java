package com.facebook.rtc.plugins.calllifecycle.voicemail;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC43031uk;
import p000X.AbstractC43061un;
import p000X.AnonymousClass016;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C186628qL;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C4D0;
import p000X.InterfaceC880948m;

/* loaded from: classes5.dex */
public final class VoicemailCallLifecycle {
    public InterfaceC880948m A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C0K4 A04;
    public final C0K4 A05;
    public final C4D0 A06;
    public final Context A07;

    public VoicemailCallLifecycle(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A07 = context;
        this.A01 = fbUserSession;
        this.A03 = C273518x.A00(69371);
        this.A02 = C273318u.A00(67836);
        this.A06 = AbstractC43061un.A01(AbstractC43031uk.A02(C0RG.A00));
        this.A05 = AnonymousClass016.A01(new C186628qL(this, 6));
        this.A04 = AnonymousClass016.A01(new C186628qL(this, 5));
    }

    public static final void A00(VoicemailCallLifecycle voicemailCallLifecycle) {
        InterfaceC880948m interfaceC880948m;
        InterfaceC880948m interfaceC880948m2 = voicemailCallLifecycle.A00;
        if (interfaceC880948m2 != null && interfaceC880948m2.BV1() && (interfaceC880948m = voicemailCallLifecycle.A00) != null) {
            interfaceC880948m.ADv(null);
        }
        voicemailCallLifecycle.A00 = null;
    }
}
