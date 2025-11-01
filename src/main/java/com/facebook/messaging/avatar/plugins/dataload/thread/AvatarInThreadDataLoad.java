package com.facebook.messaging.avatar.plugins.dataload.thread;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.AbstractC29061Hl;
import p000X.AnonymousClass973;
import p000X.C180548eO;
import p000X.C186308pm;
import p000X.C18Q;
import p000X.C1927396x;
import p000X.C273418w;
import p000X.C273518x;
import p000X.InterfaceC880948m;

/* loaded from: classes5.dex */
public final class AvatarInThreadDataLoad {
    public C186308pm A00;
    public InterfaceC880948m A01;
    public boolean A02;
    public final FbUserSession A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C1927396x A08;
    public final ThreadKey A09;
    public final C180548eO A0A;
    public final Context A0B;

    public AvatarInThreadDataLoad(Context context, FbUserSession fbUserSession, ThreadKey threadKey, C180548eO c180548eO) {
        C18Q.A0J(1, context, c180548eO, fbUserSession, threadKey);
        this.A0B = context;
        this.A0A = c180548eO;
        this.A03 = fbUserSession;
        this.A09 = threadKey;
        this.A06 = AbstractC29061Hl.A00(context, fbUserSession, 67754);
        this.A05 = AbstractC29061Hl.A00(context, fbUserSession, 67685);
        this.A07 = AbstractC29061Hl.A00(context, fbUserSession, 66868);
        this.A04 = C273518x.A00(67365);
        this.A00 = new C186308pm(null, false, false, false, false, false);
        this.A08 = new C1927396x(new AnonymousClass973(this));
    }
}
