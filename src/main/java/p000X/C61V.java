package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.collect.ImmutableList;

/* renamed from: X.61V */
/* loaded from: classes4.dex */
public final class C61V extends AnonymousClass797 {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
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
    public final C273418w A0K;
    public final Context A0L;

    public C61V(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A03 = C273318u.A00(69003);
        this.A0I = C273318u.A00(68561);
        this.A01 = C273318u.A00(68511);
        this.A0J = C273318u.A00(69015);
        this.A05 = C273518x.A00(68555);
        this.A0F = C273518x.A00(68537);
        this.A02 = AbstractC29061Hl.A02(fbUserSession, 68995);
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 69190);
        this.A07 = AbstractC29061Hl.A02(fbUserSession, 68556);
        this.A08 = AbstractC29061Hl.A02(fbUserSession, 68613);
        this.A09 = AbstractC29061Hl.A02(fbUserSession, 68552);
        this.A0A = AbstractC29061Hl.A02(fbUserSession, 68553);
        this.A0B = AbstractC29061Hl.A02(fbUserSession, 68554);
        this.A0C = AbstractC29061Hl.A02(fbUserSession, 69468);
        this.A0E = AbstractC29061Hl.A02(fbUserSession, 83160);
        this.A0D = AbstractC29061Hl.A02(fbUserSession, 68560);
        this.A0G = AbstractC29061Hl.A02(fbUserSession, 68558);
        this.A0H = AbstractC29061Hl.A02(fbUserSession, 69005);
        this.A0K = AbstractC29061Hl.A02(fbUserSession, 69012);
        this.A06 = AbstractC29061Hl.A02(fbUserSession, 68614);
        this.A0L = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
    }

    @Override // p000X.InterfaceC164377m3
    public InterfaceC163977lN Aid(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 0);
        ImmutableList.Builder builder = ImmutableList.builder();
        builder.add((Object) ((C61W) this.A02.A00.get()).Aid(threadKey));
        builder.add((Object) ((C1279661a) this.A07.A00.get()).Aid(threadKey));
        builder.add((Object) ((C1279761b) this.A09.A00.get()).Aid(threadKey));
        builder.add((Object) ((C1279861c) this.A0B.A00.get()).Aid(threadKey));
        builder.add((Object) ((C1279961d) this.A0C.A00.get()).Aid(threadKey));
        builder.add((Object) ((C1280061e) this.A0E.A00.get()).Aid(threadKey));
        builder.add((Object) ((C1280161f) this.A0K.A00.get()).Aid(threadKey));
        if (((C1280261g) this.A0I.A00.get()).A02()) {
            builder.add((Object) ((C1280361h) this.A0D.A00.get()).Aid(threadKey));
        }
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323655113855519L)) {
            builder.add((Object) ((C9WW) C273418w.A0D(this.A08)).Aid(threadKey));
        }
        this.A03.A00.get();
        FbUserSession fbUserSession = this.A00;
        if (C1280461i.A00(fbUserSession, threadKey)) {
            builder.add((Object) ((C133806Qf) this.A04.A00.get()).Aid(threadKey));
        }
        if (((C1280561j) this.A01.A00.get()).A00(fbUserSession, threadKey)) {
            builder.add((Object) ((C67F) this.A0A.A00.get()).Aid(threadKey));
        }
        this.A0J.A00.get();
        builder.add((Object) ((C1280761l) this.A0H.A00.get()).Aid(threadKey));
        if (threadKey.A1R() || threadKey.A15()) {
            builder.add((Object) ((C67G) this.A0G.A00.get()).Aid(threadKey));
        }
        if (((C1280861m) this.A05.A00.get()).A01(this.A0L, fbUserSession, threadKey)) {
            builder.add((Object) ((C188588uj) this.A06.A00.get()).Aid(threadKey));
        }
        this.A0F.A00.get();
        if (C1281061o.A00(threadKey)) {
            builder.add((Object) C7VZ.A00(fbUserSession, threadKey));
        }
        ImmutableList immutableListBuild = builder.build();
        C24750yX.A0C(immutableListBuild);
        return new C5OI(immutableListBuild);
    }
}
