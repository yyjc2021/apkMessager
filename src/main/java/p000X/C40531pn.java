package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rtc.interfaces.RtcCallStartParams;
import com.facebook.rtc.plugins.calllifecycle.fetchthreadmodel.FetchThreadModelCallLifecycle;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutionException;
import kotlin.Deprecated;

@Deprecated(message = "There should be no reason to introduce new usages of this class. For more information\n      on modern RP State Management see https://fburl.com/wiki/m01bky7a")
/* renamed from: X.1pn */
/* loaded from: classes2.dex */
public final class C40531pn implements C49W, C4AN {
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public TriState A04;
    public ThreadKey A05;
    public ThreadSummary A06;
    public C8LM A07;
    public RtcCallStartParams A08;
    public Integer A09;
    public Long A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public boolean A0R;
    public boolean A0S;
    public boolean A0T;
    public boolean A0U;
    public boolean A0V;
    public boolean A0W;
    public C40551pq A0X;
    public boolean A0Y;
    public final C273418w A0Z;
    public final C273418w A0a;
    public final C273418w A0b;
    public final C273418w A0c;
    public final C273418w A0d;
    public final C273418w A0e;
    public final C273418w A0f;
    public final Set A0g;
    public final FbUserSession A0h;
    public final C40541pp A0i;
    public volatile String A0j;
    public volatile boolean A0k;

    public C40531pn(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A0h = fbUserSession;
        this.A0g = new CopyOnWriteArraySet();
        this.A0c = C273518x.A00(32776);
        this.A0d = AbstractC29061Hl.A02(fbUserSession, 65714);
        this.A0e = C273518x.A00(66506);
        this.A0Z = C273518x.A00(68440);
        this.A0i = (C40541pp) AbstractC272018e.A05(68168);
        this.A0a = C273518x.A00(65751);
        this.A0f = C273318u.A00(81977);
        this.A0b = AbstractC29061Hl.A02(fbUserSession, 68177);
        this.A0j = "";
        this.A01 = -1;
        this.A0D = "";
        this.A0E = "";
        this.A04 = TriState.UNSET;
        this.A0X = new C40551pq(null, new HashSet(), null, null, false, false, false, false);
        this.A0F = "";
        this.A09 = C0RG.A01;
    }

    public static final void A00(InterfaceC75943eD interfaceC75943eD, C40531pn c40531pn) {
        Iterator it = c40531pn.A0g.iterator();
        while (it.hasNext()) {
            interfaceC75943eD.Ct2((AbstractC191298zS) it.next());
        }
    }

    public static void A01(C40531pn c40531pn) {
        c40531pn.A0G = false;
        c40531pn.A05(new C40551pq(null, new HashSet(), null, null, false, false, false, false));
        c40531pn.A0Y = false;
        c40531pn.A08 = null;
        c40531pn.A0Q = false;
        c40531pn.A02(0);
        c40531pn.A06(null);
        c40531pn.A09("");
        c40531pn.A0A("");
        c40531pn.A0E(false);
        c40531pn.A0S = false;
        c40531pn.A0I = false;
        if (c40531pn.A02 != 0) {
            c40531pn.A02 = 0L;
            A00(AnonymousClass938.A00, c40531pn);
        }
        c40531pn.A0K = false;
        c40531pn.A0W = false;
        c40531pn.A0C(false);
        if (!"".equals(c40531pn.A0E)) {
            c40531pn.A0E = "";
        }
        if (!"".equals(c40531pn.A0D)) {
            c40531pn.A0D = "";
        }
        c40531pn.A03(0L);
        c40531pn.A0B(false);
        c40531pn.A0H = false;
        c40531pn.A04(null);
        if (!AbstractC54002ao.A01(c40531pn.A06, null)) {
            c40531pn.A06 = null;
            A00(C8MT.A00, c40531pn);
        }
        c40531pn.A08(null);
        c40531pn.A0M = false;
        c40531pn.A04 = TriState.UNSET;
        c40531pn.A07(C0RG.A01);
        if (c40531pn.A0U) {
            c40531pn.A0U = false;
            A00(AG4.A00, c40531pn);
        }
        c40531pn.A0L = false;
        if (c40531pn.A0T) {
            c40531pn.A0D(false);
        }
        c40531pn.A0N = false;
        c40531pn.A0k = false;
        c40531pn.A0A = null;
    }

    public void A02(int i) {
        int i2 = this.A00;
        if (i2 != i) {
            C78343kV.A03.A05("RtcCallStateImpl", "Changing call state from: %d, to: %d", Integer.valueOf(i2), Integer.valueOf(i));
            this.A00 = i;
            for (AbstractC191298zS abstractC191298zS : this.A0g) {
                C24750yX.A0G(abstractC191298zS, 0);
                abstractC191298zS.A04(i2, i);
            }
        }
    }

    public void A03(long j) {
        if (this.A03 != j) {
            this.A03 = j;
            for (AbstractC191298zS abstractC191298zS : this.A0g) {
                C24750yX.A0G(abstractC191298zS, 0);
                abstractC191298zS.A05(j);
            }
        }
    }

    public void A04(ThreadKey threadKey) {
        if (C24750yX.areEqual(this.A05, threadKey)) {
            return;
        }
        this.A05 = threadKey;
        A00(new InterfaceC75943eD() { // from class: X.8LK
            @Override // p000X.InterfaceC75943eD
            public final void Ct2(AbstractC191298zS abstractC191298zS) {
                C24750yX.A0G(abstractC191298zS, 0);
                if (abstractC191298zS instanceof C191408zd) {
                    C191408zd c191408zd = (C191408zd) abstractC191298zS;
                    if (18 - c191408zd.f605$t == 0) {
                        FetchThreadModelCallLifecycle.A00((FetchThreadModelCallLifecycle) c191408zd.A00);
                    }
                }
            }
        }, this);
    }

    public void A05(C40551pq c40551pq) {
        if (this.A0Y) {
            C78343kV.A03.A06("RtcCallStateImpl", "Overriding existing product capability", new Object[0]);
        }
        this.A0Y = true;
        this.A0X = c40551pq;
    }

    public void A06(C8LD c8ld) {
        C8LM c8lm = this.A07;
        if (c8lm != null) {
            ((C4N0) this.A0c.A00.get()).A04(c8lm);
        }
        if (c8ld == null) {
            this.A07 = null;
            return;
        }
        this.A07 = C40541pp.A00(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, this.A0h, c8ld);
        C4N0 c4n0 = (C4N0) this.A0c.A00.get();
        C8LM c8lm2 = this.A07;
        if (c8lm2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        c4n0.A03(c8lm2);
    }

    public void A07(Integer num) {
        C24750yX.A0G(num, 0);
        Integer num2 = this.A09;
        if (num2 != num) {
            this.A09 = num;
            this.A0G |= num == C0RG.A00;
            for (AbstractC191298zS abstractC191298zS : this.A0g) {
                C24750yX.A0G(abstractC191298zS, 0);
                abstractC191298zS.A06(num2, num);
            }
        }
    }

    public void A08(String str) {
        if (AbstractC54002ao.A01(this.A0B, str)) {
            return;
        }
        this.A0B = str;
        A00(new InterfaceC75943eD() { // from class: X.2xC
            @Override // p000X.InterfaceC75943eD
            public final void Ct2(AbstractC191298zS abstractC191298zS) {
                C24750yX.A0G(abstractC191298zS, 0);
            }
        }, this);
    }

    public void A09(String str) {
        if (C24750yX.areEqual(this.A0j, str)) {
            return;
        }
        this.A0j = str;
        A00(new InterfaceC75943eD() { // from class: X.8MQ
            @Override // p000X.InterfaceC75943eD
            public final void Ct2(AbstractC191298zS abstractC191298zS) {
                C24750yX.A0G(abstractC191298zS, 0);
                if (abstractC191298zS instanceof C1917191o) {
                    C1917191o c1917191o = (C1917191o) abstractC191298zS;
                    if (9 - c1917191o.f626$t == 0) {
                        C186958qt.A02((C186958qt) c1917191o.A00);
                        return;
                    }
                    return;
                }
                if (abstractC191298zS instanceof C191408zd) {
                    C191408zd c191408zd = (C191408zd) abstractC191298zS;
                    if (16 - c191408zd.f605$t == 0) {
                        C78343kV.A03.A05("RtcAppDeathObserver", "onLocalCallIdChanged", C18N.A1Z());
                        C176998Qn c176998Qn = (C176998Qn) c191408zd.A00;
                        C0M4 c0m4 = c176998Qn.A03.A00;
                        if (!(!"".equals(AbstractC165627oS.A0u(c0m4).A0j)) || !((C49W) c0m4.get()).BV1()) {
                            c176998Qn.A02();
                            return;
                        }
                        if (!C18N.A1X(C1CO.A08(), 36324715970713418L)) {
                            AbstractC12450a4.A00(c176998Qn.A05);
                        }
                        C176998Qn.A01(C0R9.A01, AbstractC165627oS.A0u(c0m4).A0j);
                        return;
                    }
                    return;
                }
                C8BY c8by = ((C8CG) abstractC191298zS).A01;
                C40531pn c40531pn = c8by.A1W;
                if (!"".equals(c40531pn.A0j)) {
                    String str2 = c40531pn.A0j;
                    RtcCallStartParams rtcCallStartParams = c40531pn.A08;
                    if (rtcCallStartParams != null) {
                        String str3 = rtcCallStartParams.A0H;
                        C24750yX.A0C(str3);
                        String str4 = rtcCallStartParams.A0C;
                        if (str4 != null) {
                            Iterator it = c8by.A1b.iterator();
                            while (it.hasNext()) {
                                ((InterfaceC22126AgA) it.next()).Bsa(c8by.A0M, str2, str3, str4);
                            }
                        }
                    }
                    C8oM.A03(c40531pn, c8by).Bia("local_call_id", str2);
                }
            }
        }, this);
    }

    public void A0A(String str) {
        if (C24750yX.areEqual(this.A0F, str)) {
            return;
        }
        C78343kV.A03.A07("RtcCallStateImpl", "setServerInfoData - current: %s, new: %s", this.A0F, str);
        this.A0F = str;
        for (AbstractC191298zS abstractC191298zS : this.A0g) {
            C24750yX.A0G(abstractC191298zS, 0);
            abstractC191298zS.A07(str);
        }
    }

    public void A0B(boolean z) {
        if (this.A0O != z) {
            this.A0O = z;
            A00(new InterfaceC75943eD() { // from class: X.2xL
                @Override // p000X.InterfaceC75943eD
                public final void Ct2(AbstractC191298zS abstractC191298zS) {
                    C24750yX.A0G(abstractC191298zS, 0);
                    abstractC191298zS.A00();
                }
            }, this);
        }
    }

    public void A0C(boolean z) {
        if (this.A0P != z) {
            this.A0P = z;
            A00(new InterfaceC75943eD() { // from class: X.2x6
                @Override // p000X.InterfaceC75943eD
                public final void Ct2(AbstractC191298zS abstractC191298zS) {
                    C24750yX.A0G(abstractC191298zS, 0);
                    abstractC191298zS.A01();
                }
            }, this);
        }
    }

    public void A0D(boolean z) {
        if (this.A0T != z) {
            this.A0T = z;
            A00(new InterfaceC75943eD() { // from class: X.3Tc
                @Override // p000X.InterfaceC75943eD
                public final void Ct2(AbstractC191298zS abstractC191298zS) {
                    C24750yX.A0G(abstractC191298zS, 0);
                }
            }, this);
        }
    }

    public void A0E(boolean z) {
        if (this.A0V != z) {
            this.A0V = z;
            A00(new InterfaceC75943eD() { // from class: X.8CQ
                @Override // p000X.InterfaceC75943eD
                public final void Ct2(AbstractC191298zS abstractC191298zS) {
                    C24750yX.A0G(abstractC191298zS, 0);
                    if (abstractC191298zS instanceof C191408zd) {
                        C191408zd c191408zd = (C191408zd) abstractC191298zS;
                        switch (c191408zd.f605$t) {
                            case 2:
                                C8GI c8gi = (C8GI) c191408zd.A00;
                                C8KV c8kvA06 = C8GI.A06(c8gi);
                                c8kvA06.A0L = C8GI.A0H(c8gi);
                                C8KW.A00(c8kvA06, c8gi);
                                break;
                            case 15:
                                C176128Kb c176128Kb = (C176128Kb) c191408zd.A00;
                                C176128Kb.A0D(c176128Kb);
                                C176128Kb.A09(c176128Kb);
                                C176128Kb.A0H(c176128Kb);
                                break;
                        }
                    }
                }
            }, this);
        }
    }

    @Override // p000X.C49W
    public void A7U(AbstractC191298zS abstractC191298zS) {
        C24750yX.A0G(abstractC191298zS, 0);
        this.A0g.add(abstractC191298zS);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:47:? A[RETURN, SYNTHETIC] */
    @Override // p000X.C49W
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String Afi() throws ExecutionException, InterruptedException {
        C78353kW c78353kW;
        String str;
        Object obj;
        ThreadKey threadKey = this.A05;
        if (ThreadKey.A0m(threadKey) && threadKey != null) {
            return C18O.A0g(threadKey);
        }
        if (threadKey == null || !threadKey.A11()) {
            return null;
        }
        try {
            obj = ((G6t) C273418w.A0D(this.A0f)).A00(this.A0h, threadKey).get();
        } catch (InterruptedException unused) {
            c78353kW = C78343kV.A03;
            str = "InterruptedException occurred, unable to get conference group ID";
            c78353kW.A06("ThreadPkToIdConverterImpl", str, new Object[0]);
            obj = null;
            if (obj != null) {
            }
        } catch (ExecutionException unused2) {
            c78353kW = C78343kV.A03;
            str = "ExecutionException occurred, unable to get conference group ID";
            c78353kW.A06("ThreadPkToIdConverterImpl", str, new Object[0]);
            obj = null;
            if (obj != null) {
            }
        }
        if (obj != null) {
            return obj.toString();
        }
        return null;
    }

    @Override // p000X.C49W
    public long Afz() {
        if (this.A00 != 4 || this.A02 <= 0) {
            return 0L;
        }
        return ((C0Js) this.A0a.A00.get()).now() - this.A02;
    }

    @Override // p000X.C49W
    public C8MC AkI() {
        String str = this.A0B;
        if (str != null) {
            return ((C4FH) C273418w.A0D(this.A0d)).B4a(str);
        }
        return null;
    }

    @Override // p000X.C49W
    public String Aqh() {
        if (this.A07 == null || this.A06 == null) {
            return null;
        }
        return ((C8BU) C273418w.A0D(this.A0e)).A03(this.A0h, this.A06);
    }

    @Override // p000X.C49W
    public C40551pq B7d() {
        if (!this.A0Y) {
            C78343kV.A03.A06("RtcCallStateImpl", "Attempting to fetch product capability before it is initialized", new Object[0]);
        }
        return this.A0X;
    }

    @Override // p000X.C49W
    public boolean BV1() {
        boolean z;
        if (this.A00 != 0) {
            return true;
        }
        C8CD c8cd = (C8CD) this.A0Z.A00.get();
        synchronized (c8cd) {
            z = c8cd.A03;
        }
        return z;
    }

    @Override // p000X.C49W
    public boolean BVJ(boolean z) {
        return C8R2.A0M(C8QN.A01(((C40561pr) this.A0b.A00.get()).A01()), z);
    }

    @Override // p000X.C49W
    public boolean BVK() {
        CallModel callModelA01 = C8QN.A01(((C40561pr) C273418w.A0D(this.A0b)).A01());
        return callModelA01 != null && C8R2.A0D(callModelA01);
    }

    @Override // p000X.C49W
    public boolean BYq() {
        return this.A09 == C0RG.A00;
    }

    @Override // p000X.C49W
    public boolean BZS() {
        return (this.A0Q || !this.A0U || this.A0G || this.A09 == C0RG.A0C || this.A00 != 4 || this.A04.isSet()) ? false : true;
    }

    @Override // p000X.C4AN
    public Map Cih() {
        C06A c06a = new C06A(0);
        c06a.put("RtcCallState localCallId", this.A0j);
        c06a.put("RtcCallState threadKey", String.valueOf(this.A05));
        c06a.put("RtcCallState isVideoCall", String.valueOf(this.A0V));
        c06a.put("RtcCallState selfSupportVideo", String.valueOf(this.A0W));
        c06a.put("RtcCallState localVideoMuted", String.valueOf(this.A0P));
        c06a.put("RtcCallState localVideoState", C8FG.A00(this.A09));
        c06a.put("RtcCallState remoteVideoOn", String.valueOf(this.A0U));
        c06a.put("RtcCallState hasSharedLocalVideo", String.valueOf(this.A0G));
        c06a.put("RtcCallState shouldEscalateToVideoOnConnection", String.valueOf(false));
        c06a.put("RtcCallState isE2eeMandated", String.valueOf(this.A0N));
        c06a.put("RtcCallState ttrcTraceId", String.valueOf(this.A0A));
        return c06a;
    }

    @Override // p000X.C49W
    public void CpX(AbstractC191298zS abstractC191298zS) {
        C24750yX.A0G(abstractC191298zS, 0);
        this.A0g.remove(abstractC191298zS);
    }
}
