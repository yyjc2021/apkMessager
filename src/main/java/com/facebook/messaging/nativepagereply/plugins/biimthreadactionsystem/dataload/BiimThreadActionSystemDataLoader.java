package com.facebook.messaging.nativepagereply.plugins.biimthreadactionsystem.dataload;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxCallback;
import p000X.AbstractC165607oQ;
import p000X.AbstractC93734aB;
import p000X.C180548eO;
import p000X.C187208rO;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C9T6;

/* loaded from: classes5.dex */
public final class BiimThreadActionSystemDataLoader {
    public C9T6 A00;
    public String A01;
    public boolean A02;
    public final FbUserSession A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final ThreadKey A07;
    public final C180548eO A08;
    public final MailboxCallback A09;
    public final Context A0A;

    public BiimThreadActionSystemDataLoader(Context context, FbUserSession fbUserSession, ThreadKey threadKey, C180548eO c180548eO) {
        C24750yX.A0G(c180548eO, 3);
        this.A0A = context;
        this.A03 = fbUserSession;
        this.A08 = c180548eO;
        this.A07 = threadKey;
        this.A01 = "";
        this.A06 = AbstractC165607oQ.A0J();
        this.A04 = AbstractC93734aB.A0W();
        this.A09 = new C187208rO(this, 19);
        this.A05 = C273518x.A00(66262);
    }
}
