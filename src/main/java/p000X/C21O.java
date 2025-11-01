package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableSet;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.21O, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C21O {
    public final Context A00;
    public final C0SN A01;
    public final C0SN A02;
    public final FbUserSession A03;
    public final C0M4 A04;
    public final C0M4 A05;
    public final C0M4 A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C21P A0B;
    public final C21Q A0C;
    public final AtomicBoolean A0D;
    public final boolean A0E;
    public final AtomicBoolean A0F;
    public volatile ImmutableSet A0G;

    public C21O(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A03 = fbUserSession;
        this.A09 = C273318u.A00(68233);
        this.A07 = C273518x.A00(67028);
        this.A0A = C273318u.A00(66000);
        this.A08 = C273318u.A00(65999);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A00 = contextA00;
        this.A0F = new AtomicBoolean(false);
        RegularImmutableSet regularImmutableSet = RegularImmutableSet.A05;
        C24750yX.A0C(regularImmutableSet);
        this.A0G = regularImmutableSet;
        this.A02 = new C0SN(0);
        this.A01 = new C0SN(0);
        this.A0D = new AtomicBoolean(false);
        this.A0B = new C21P(this);
        C4MP c4mp = (C4MP) AbstractC272018e.A05(16933);
        this.A05 = AbstractC29061Hl.A02(fbUserSession, 16671);
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 67628);
        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        AbstractC272018e.A0F(c4mp);
        try {
            C21Q c21q = new C21Q(contextA002, this);
            AbstractC272018e.A0D();
            this.A0C = c21q;
            this.A0A.A00.get();
            this.A0E = true;
            this.A06 = AbstractC29061Hl.A02(fbUserSession, 66056);
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    public final String A00(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 0);
        synchronized (this.A0C.A02) {
        }
        return "NoPrefetchInvoked";
    }
}
