package com.facebook.rtc.plugins.calllifecycle.callaudio;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rsys.call.gen.CallModel;
import p000X.AbstractC165637oT;
import p000X.AbstractC29061Hl;
import p000X.AnonymousClass016;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C174148Bf;
import p000X.C176358Li;
import p000X.C186628qL;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27791Ba;
import p000X.C40531pn;
import p000X.C49W;
import p000X.C8BY;
import p000X.C8QN;

/* loaded from: classes5.dex */
public final class CallAudioCallLifecycle {
    public static final String A0M;
    public static final long[] A0N;
    public boolean A00;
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
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C273418w A0H;
    public final C273418w A0I;
    public final C273418w A0J;
    public final C176358Li A0K;
    public final C0K4 A0L;

    static {
        String string = Uri.EMPTY.toString();
        C24750yX.A0C(string);
        A0M = string;
        A0N = new long[]{0, 800, 1838};
    }

    /* JADX WARN: Type inference failed for: r0v38, types: [X.8Li] */
    public CallAudioCallLifecycle(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A01 = context;
        this.A02 = fbUserSession;
        this.A0D = C273518x.A00(68449);
        this.A08 = AbstractC29061Hl.A02(fbUserSession, 65713);
        this.A05 = C273518x.A00(66371);
        this.A0B = C273518x.A00(65663);
        this.A06 = C27791Ba.A00(context, 131211);
        this.A0J = C27791Ba.A00(context, 131261);
        this.A0I = C273318u.A00(66518);
        this.A07 = AbstractC29061Hl.A02(fbUserSession, 66419);
        this.A0H = C273518x.A00(66853);
        this.A0F = AbstractC29061Hl.A02(fbUserSession, 68177);
        this.A0G = C273518x.A00(66855);
        this.A03 = C273318u.A00(66761);
        this.A04 = C273318u.A00(66510);
        this.A09 = AbstractC29061Hl.A02(fbUserSession, 66400);
        this.A0E = AbstractC29061Hl.A02(fbUserSession, 66863);
        this.A0C = C273518x.A00(68188);
        this.A0A = AbstractC29061Hl.A02(fbUserSession, 68170);
        this.A0L = AnonymousClass016.A00(C0RG.A01, new C186628qL(this, 4));
        this.A0K = new Object() { // from class: X.8Li
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(CallAudioCallLifecycle callAudioCallLifecycle) {
        boolean z;
        CallModel callModelA01;
        if (((C174148Bf) callAudioCallLifecycle.A0H.A00.get()).A01()) {
            return;
        }
        if ((((C40531pn) ((C49W) callAudioCallLifecycle.A08.A00.get())).A02 > 0) || (callModelA01 = C8QN.A01(AbstractC165637oT.A0k(callAudioCallLifecycle.A0F))) == null) {
            z = true;
        } else {
            z = false;
            if (callModelA01.initialDirection != 1) {
            }
        }
        ((C8BY) callAudioCallLifecycle.A07.A00.get()).A0Y().AF7(true, z);
    }
}
