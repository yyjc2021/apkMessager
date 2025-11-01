package com.facebook.messaging.rtc.plugins.threadviewbutton.voip.implementation;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.rtc.interfaces.CallSurfaceLoggingParams;
import p000X.A20;
import p000X.AbstractC201819hw;
import p000X.AbstractC29061Hl;
import p000X.AbstractC31971Xk;
import p000X.AbstractC40721qH;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass463;
import p000X.C0NH;
import p000X.C0RG;
import p000X.C0X0;
import p000X.C18O;
import p000X.C1C7;
import p000X.C1Z9;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C2M9;
import p000X.C2N6;
import p000X.C40371pX;
import p000X.C5TV;
import p000X.C60U;
import p000X.C8BB;
import p000X.C9UY;

/* loaded from: classes5.dex */
public final class VoipButtonImplementation {
    public final Context A00;
    public final C0X0 A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C5TV A0D;
    public final ThreadKey A0E;
    public final NavigationTrigger A0F;
    public final C60U A0G;
    public final String A0H;

    public VoipButtonImplementation(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadKey threadKey, NavigationTrigger navigationTrigger, C60U c60u, String str) {
        C24750yX.A0G(c0x0, 6);
        this.A00 = context;
        this.A0E = threadKey;
        this.A0G = c60u;
        this.A0F = navigationTrigger;
        this.A0H = str;
        this.A01 = c0x0;
        this.A02 = fbUserSession;
        this.A0A = C273318u.A00(66873);
        this.A0C = C273518x.A00(100108);
        this.A08 = C273318u.A01(context, 69059);
        this.A06 = C273318u.A00(100203);
        this.A04 = C273318u.A00(68454);
        this.A07 = C273518x.A00(65727);
        this.A03 = C273518x.A00(131187);
        this.A09 = C273318u.A00(66967);
        this.A0B = C273518x.A00(66086);
        this.A0D = (C5TV) C1C7.A02(null, fbUserSession, 49281);
        this.A05 = C273318u.A00(67294);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(FbUserSession fbUserSession, VoipButtonImplementation voipButtonImplementation) {
        String string;
        boolean z;
        ThreadKey threadKey = voipButtonImplementation.A0E;
        if (!ThreadKey.A0q(threadKey)) {
            C0NH c0nhA06 = C273418w.A06(voipButtonImplementation.A07);
            C2M9 c2m9 = threadKey.A06;
            if (c2m9 == null || (string = c2m9.toString()) == null) {
                string = "null-thread-key";
            }
            c0nhA06.DBI("ThreadViewFragment_VoipCall_UnexpectedThreadType", string);
            return;
        }
        C40371pX c40371pX = (C40371pX) C273418w.A0D(voipButtonImplementation.A03);
        Integer num = C0RG.A15;
        c40371pX.A00("Click on Voip call button", num);
        String strA00 = AbstractC201819hw.A00(num);
        C2N6.A07(strA00, "callTrigger");
        CallSurfaceLoggingParams callSurfaceLoggingParams = new CallSurfaceLoggingParams(strA00, voipButtonImplementation.A0H);
        A20 a20 = (A20) C273418w.A0D(voipButtonImplementation.A06);
        Context context = voipButtonImplementation.A00;
        if (!AbstractC31971Xk.A00(context)) {
            z = AbstractC40721qH.A00(context);
        }
        String strA01 = a20.A01(fbUserSession, threadKey, z, false);
        AnonymousClass463 anonymousClass463 = (AnonymousClass463) AbstractC29061Hl.A06(fbUserSession, 66124);
        long j = threadKey.A02;
        NavigationTrigger navigationTrigger = voipButtonImplementation.A0F;
        anonymousClass463.A0F(context, fbUserSession, new C9UY(threadKey, callSurfaceLoggingParams, C18O.A0e(), strA01, AbstractC93754aD.A0s(navigationTrigger), "thread_nav_bar_icon", null, j, false, true, false, false));
        ((C1Z9) C272118f.A01(16644)).A09();
        C273418w.A0G(voipButtonImplementation.A04);
        C8BB.A00(fbUserSession, navigationTrigger, j, false, false);
    }
}
