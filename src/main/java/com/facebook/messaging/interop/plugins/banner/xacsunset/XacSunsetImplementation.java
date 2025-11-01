package com.facebook.messaging.interop.plugins.banner.xacsunset;

import android.content.Context;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import p000X.AbstractC47232Mef;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass016;
import p000X.C0K4;
import p000X.C18N;
import p000X.C1CO;
import p000X.C21742AZd;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C5TE;
import p000X.C6YA;
import p000X.ECF;
import p000X.InterfaceC165037nE;
import p000X.LBf;
import p000X.LC1;
import p000X.ViewOnClickListenerC48816NbT;

/* loaded from: classes9.dex */
public final class XacSunsetImplementation {
    public LC1 A00;
    public final Context A01;
    public final Observer A02;
    public final FbUserSession A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final ThreadKey A07;
    public final InterfaceC165037nE A08;
    public final C0K4 A09;
    public final C0K4 A0A;
    public final C0K4 A0B;

    public XacSunsetImplementation(Context context, FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC165037nE interfaceC165037nE) {
        AbstractC93764aE.A0k(1, context, interfaceC165037nE, fbUserSession);
        this.A01 = context;
        this.A07 = threadKey;
        this.A08 = interfaceC165037nE;
        this.A03 = fbUserSession;
        this.A05 = C273318u.A00(67367);
        this.A04 = C273318u.A00(99182);
        this.A06 = C273518x.A00(65894);
        this.A0A = AnonymousClass016.A01(new C21742AZd(this, 28));
        this.A09 = AnonymousClass016.A01(new C21742AZd(this, 27));
        this.A0B = AnonymousClass016.A01(new C21742AZd(this, 29));
        this.A02 = LBf.A00(this, 14);
    }

    public static final void A00(FbUserSession fbUserSession, XacSunsetImplementation xacSunsetImplementation, ThreadSummary threadSummary, LC1 lc1) {
        if (lc1 == null || threadSummary == null || !((C5TE) C273418w.A0D(xacSunsetImplementation.A05)).A02(xacSunsetImplementation.A01, fbUserSession, threadSummary, null, null).A00(193)) {
            return;
        }
        String str = (String) xacSunsetImplementation.A0A.getValue();
        ECF.A1Y(str);
        String str2 = (String) xacSunsetImplementation.A09.getValue();
        C273418w.A0G(xacSunsetImplementation.A04);
        lc1.A01(new C6YA(null, null, null, null, AbstractC47232Mef.A00(new ViewOnClickListenerC48816NbT(fbUserSession, xacSunsetImplementation, 23), (String) xacSunsetImplementation.A0B.getValue()), null, null, "ls://circleicon?icon=comment_left_right&iconColor=staticwhite&circleColor=blue", str2, str, null, null, C18N.A08(C1CO.A08(), 36603223125072547L), false));
    }
}
