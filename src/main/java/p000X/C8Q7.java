package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.cowatch.gen.CowatchMediaInfoModel;
import com.facebook.rsys.cowatch.gen.CowatchPlayerModel;
import com.facebook.rsys.state.gen.State;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.8Q7 */
/* loaded from: classes5.dex */
public final class C8Q7 {
    public boolean A00;
    public boolean A01;
    public boolean A02;
    public final FbUserSession A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C4BO A0D;
    public final InterfaceC22214Ahr A0E;
    public final AbstractC191298zS A0F;
    public final Set A0G;

    public C8Q7(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A03 = fbUserSession;
        this.A08 = AbstractC29061Hl.A02(fbUserSession, 68144);
        this.A0C = AbstractC29061Hl.A02(fbUserSession, 65713);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A05 = C273318u.A01(contextA00, 114961);
        this.A09 = AbstractC29061Hl.A02(fbUserSession, 98593);
        AbstractC29061Hl.A02(fbUserSession, 114967);
        this.A0A = AbstractC29061Hl.A02(fbUserSession, 68132);
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 68165);
        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA002);
        this.A07 = C273318u.A01(contextA002, 98809);
        this.A06 = AbstractC29061Hl.A02(fbUserSession, 114969);
        this.A0B = AbstractC29061Hl.A02(fbUserSession, 68177);
        AbstractC29061Hl.A02(fbUserSession, 100202);
        this.A0G = new CopyOnWriteArraySet();
        this.A0D = new C4BO() { // from class: X.8Q8
            public int A00;
            public boolean A01;

            @Override // p000X.C4BO
            public String BKa() {
                return "MediaSyncSharedStateImpl";
            }

            /* JADX WARN: Removed duplicated region for block: B:28:0x0084  */
            /* JADX WARN: Removed duplicated region for block: B:48:0x00f3  */
            /* JADX WARN: Removed duplicated region for block: B:59:0x010d  */
            @Override // p000X.C4BO
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void CFc(AbstractC186988qx abstractC186988qx) {
                boolean z;
                boolean z2;
                int i;
                C24750yX.A0G(abstractC186988qx, 0);
                InterfaceC881448s interfaceC881448s = State.CONVERTER;
                C24750yX.A0D(interfaceC881448s);
                State state = (State) abstractC186988qx.A06(interfaceC881448s);
                if (state.callState == 4) {
                    C8Q7 c8q7 = this.A02;
                    C0M4 c0m4 = c8q7.A08.A00;
                    if (((C8IM) c0m4.get()).A01()) {
                        ((FfD) C273418w.A0D(c8q7.A07)).A05 = false;
                        if (c8q7.A00) {
                            ((C118295hQ) C273418w.A0D(c8q7.A05)).A03(c8q7.A03, "end_call");
                            C8Q7.A00(c8q7, false, false);
                        }
                        synchronized (c0m4.get()) {
                        }
                    } else if (state.callState == 2) {
                        InterfaceC881448s interfaceC881448s2 = CallModel.CONVERTER;
                        C24750yX.A0D(interfaceC881448s2);
                        CallModel callModel = (CallModel) abstractC186988qx.A05(interfaceC881448s2);
                        if (callModel != null) {
                            int i2 = this.A00;
                            int i3 = callModel.inCallState;
                            boolean z3 = i2 != i3;
                            this.A00 = i3;
                            if (z3 && i3 == 7) {
                                C8Q7 c8q72 = this.A02;
                                if (((C8IM) C273418w.A0D(c8q72.A08)).A01()) {
                                    C0M4 c0m42 = c8q72.A07.A00;
                                    if (C18N.A1X(C177168Rh.A00((C177168Rh) C273418w.A0D(((FfD) c0m42.get()).A02)), 36315984303041016L)) {
                                        ((FfD) c0m42.get()).A00(c8q72.A03, "call_start");
                                    }
                                }
                            }
                        }
                    }
                }
                InterfaceC881448s interfaceC881448s3 = CowatchPlayerModel.CONVERTER;
                C24750yX.A0D(interfaceC881448s3);
                CowatchPlayerModel cowatchPlayerModel = (CowatchPlayerModel) abstractC186988qx.A05(interfaceC881448s3);
                if (cowatchPlayerModel != null) {
                    CowatchMediaInfoModel cowatchMediaInfoModel = cowatchPlayerModel.mediaInfo;
                    boolean z4 = cowatchMediaInfoModel != null ? cowatchMediaInfoModel.isReel : false;
                    if (!this.A01 || !z4) {
                        C8Q7 c8q73 = this.A02;
                        if (!AbstractC165637oT.A1X(c8q73.A0A) && cowatchPlayerModel.adminMessage != null) {
                            Iterator it = c8q73.A0G.iterator();
                            while (it.hasNext()) {
                                it.next();
                            }
                        }
                    }
                    this.A01 = z4;
                    C8Q7 c8q74 = this.A02;
                    String str = cowatchPlayerModel.mediaID;
                    boolean z5 = true;
                    if (str != null) {
                        z = cowatchPlayerModel.mediaSource != null;
                    }
                    boolean z6 = str == null || str.length() == 0;
                    if (cowatchPlayerModel.mediaPlaybackState != 3 || cowatchPlayerModel.contentAvailability == 3) {
                        z2 = false;
                    } else {
                        z2 = true;
                        if (cowatchPlayerModel.internal.cowatchSessionID == null) {
                        }
                    }
                    if (!z && z6 && !z2) {
                        z5 = false;
                    }
                    C8Q7.A00(c8q74, z5, z4);
                    boolean z7 = "fb".equals(cowatchPlayerModel.mediaSource) && ((i = cowatchPlayerModel.mediaPlaybackState) == 4 || i == 5 || (i == 3 && cowatchPlayerModel.contentAvailability != 3));
                    if (c8q74.A02 != z7) {
                        if (z7) {
                            ((J7P) C273418w.A0D(c8q74.A09)).A00(null, null);
                        }
                        c8q74.A02 = z7;
                    }
                }
            }
        };
        this.A0F = new C191408zd(this, 9);
        this.A0E = new C1916791i(this, 9);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(C8Q7 c8q7, boolean z, boolean z2) {
        boolean z3;
        if (z == c8q7.A00 && c8q7.A01 == z2) {
            return;
        }
        c8q7.A00 = z;
        if (z) {
            z3 = z2;
        }
        c8q7.A01 = z3;
        if (z) {
            C118295hQ c118295hQ = (C118295hQ) C273418w.A0D(c8q7.A05);
            FbUserSession fbUserSession = c8q7.A03;
            C273418w.A0G(c118295hQ.A01);
            C118295hQ.A01(fbUserSession, c118295hQ, "cowatch_joined_on_client", C209769yX.A00(fbUserSession), null, null);
            C190588yF c190588yF = (C190588yF) AbstractC93754aD.A0m(c118295hQ.A00, fbUserSession, 114964);
            C273418w.A0G(c190588yF.A02);
            c190588yF.A00 = C209769yX.A00(c190588yF.A01);
        } else {
            ((J7P) C273418w.A0D(c8q7.A09)).A00(null, null);
        }
        Iterator it = c8q7.A0G.iterator();
        while (it.hasNext()) {
            ((AbstractC200819fu) it.next()).A00();
        }
        AbstractC165617oR.A0M(c8q7.A0B).A04(EnumC175668Hv.A0E);
    }

    public void A01(AbstractC200819fu abstractC200819fu) {
        C24750yX.A0G(abstractC200819fu, 0);
        if (((C8IM) this.A08.A00.get()).A01()) {
            Set set = this.A0G;
            if (set.isEmpty()) {
                ((InterfaceC22289Aj9) this.A04.A00.get()).A6M(this.A0E);
            }
            set.add(abstractC200819fu);
        }
    }

    public void A02(AbstractC200819fu abstractC200819fu) {
        C24750yX.A0G(abstractC200819fu, 0);
        Set set = this.A0G;
        if (set.remove(abstractC200819fu) && set.isEmpty()) {
            ((InterfaceC22289Aj9) this.A04.A00.get()).Cov(this.A0E);
            A00(this, false, false);
        }
    }
}
