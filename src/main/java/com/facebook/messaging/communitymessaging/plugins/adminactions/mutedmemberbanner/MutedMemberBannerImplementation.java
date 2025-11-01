package com.facebook.messaging.communitymessaging.plugins.adminactions.mutedmemberbanner;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC29061Hl;
import p000X.C18Q;
import p000X.C273418w;
import p000X.C44031wc;
import p000X.DSP;
import p000X.InterfaceC88964Cw;
import p000X.LBf;

/* loaded from: classes9.dex */
public final class MutedMemberBannerImplementation {
    public LiveData A00;
    public boolean A01;
    public final Context A02;
    public final Observer A03;
    public final FbUserSession A04;
    public final C273418w A05;
    public final InterfaceC88964Cw A06;
    public final C44031wc A07;
    public final DSP A08;

    public MutedMemberBannerImplementation(Context context, FbUserSession fbUserSession, InterfaceC88964Cw interfaceC88964Cw, C44031wc c44031wc) {
        C18Q.A0W(context, fbUserSession, interfaceC88964Cw);
        this.A02 = context;
        this.A04 = fbUserSession;
        this.A06 = interfaceC88964Cw;
        this.A07 = c44031wc;
        this.A08 = new DSP(this, 1);
        this.A05 = AbstractC29061Hl.A02(fbUserSession, 67866);
        this.A03 = LBf.A00(this, 7);
    }
}
