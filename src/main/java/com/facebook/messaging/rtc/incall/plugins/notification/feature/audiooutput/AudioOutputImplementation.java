package com.facebook.messaging.rtc.incall.plugins.notification.feature.audiooutput;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC199529br;
import p000X.AbstractC29061Hl;
import p000X.C18P;
import p000X.C21293AFy;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.InterfaceC22017AeF;

/* loaded from: classes5.dex */
public final class AudioOutputImplementation extends AbstractC199529br {
    public final Context A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final InterfaceC22017AeF A04;

    public AudioOutputImplementation(FbUserSession fbUserSession, Context context) {
        C18P.A1I(context, fbUserSession);
        this.A00 = context;
        this.A02 = AbstractC29061Hl.A02(fbUserSession, 66419);
        this.A03 = C273518x.A00(66853);
        this.A01 = C273318u.A00(66759);
        this.A04 = new C21293AFy(this, 1);
    }
}
