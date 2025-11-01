package com.facebook.rtc.plugins.calllifecycle.rsys;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC29061Hl;
import p000X.C188478uY;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C4BO;

/* loaded from: classes5.dex */
public final class RsysCallLifecycle {
    public int A00;
    public boolean A01;
    public boolean A02;
    public final FbUserSession A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C4BO A07;
    public final Context A08;

    public RsysCallLifecycle(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A08 = context;
        this.A03 = fbUserSession;
        this.A06 = AbstractC29061Hl.A02(fbUserSession, 68177);
        this.A05 = AbstractC29061Hl.A02(fbUserSession, 65971);
        this.A04 = C273518x.A00(66450);
        this.A07 = new C188478uY(this, 22);
    }
}
