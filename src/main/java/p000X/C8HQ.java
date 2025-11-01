package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rsys.call.gen.CallModel;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.8HQ */
/* loaded from: classes5.dex */
public final class C8HQ implements InterfaceC22287Aj7, C4AN {
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public C80113nm A08;
    public ImmutableList A09;
    public ImmutableList A0A;
    public ImmutableList A0B;
    public Integer A0C;
    public String A0D;
    public Map A0E;
    public Set A0F;
    public Set A0G;
    public boolean A0H;
    public boolean A0I;
    public final int A0J;
    public final C191398zc A0K;
    public final C273418w A0L;
    public final C273418w A0M;
    public final C273418w A0N;
    public final C273418w A0O;
    public final C273418w A0P;
    public final C273418w A0Q;
    public final C273418w A0R;
    public final C273418w A0S;
    public final C273418w A0T;
    public final C273418w A0U;
    public final C273418w A0V;
    public final C1916791i A0W;
    public final C1916491f A0X;
    public final C4JB A0Y;
    public final Set A0Z;
    public final FbUserSession A0a;

    public C8HQ(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A0a = fbUserSession;
        this.A0R = AbstractC29061Hl.A02(fbUserSession, 66438);
        this.A0L = AbstractC29061Hl.A02(fbUserSession, 68165);
        this.A0U = AbstractC29061Hl.A02(fbUserSession, 68132);
        this.A0T = AbstractC29061Hl.A02(fbUserSession, 68146);
        this.A0N = AbstractC29061Hl.A02(fbUserSession, 66419);
        this.A0O = AbstractC29061Hl.A02(fbUserSession, 65713);
        this.A0M = C273518x.A00(32776);
        this.A0V = AbstractC29061Hl.A02(fbUserSession, 68177);
        this.A0Q = C273318u.A00(66848);
        this.A0S = AbstractC29061Hl.A02(fbUserSession, 68192);
        this.A0P = AbstractC29061Hl.A02(fbUserSession, 66018);
        this.A0Z = new CopyOnWriteArraySet();
        C18170lm c18170lm = C18170lm.A00;
        this.A0F = c18170lm;
        this.A0G = c18170lm;
        this.A0W = new C1916791i(this, 11);
        this.A0Y = new C188508ub(this, 8);
        this.A0X = new C1916491f(this, 2);
        this.A0K = new C191398zc(this, 10);
        this.A0J = 8;
        this.A06 = 8;
        ImmutableList immutableListM410of = ImmutableList.m410of();
        C24750yX.A0C(immutableListM410of);
        this.A0A = immutableListM410of;
        ImmutableList immutableListM410of2 = ImmutableList.m410of();
        C24750yX.A0C(immutableListM410of2);
        this.A0B = immutableListM410of2;
        ImmutableList immutableListM410of3 = ImmutableList.m410of();
        C24750yX.A0C(immutableListM410of3);
        this.A09 = immutableListM410of3;
        this.A04 = 1;
        this.A05 = 1;
        this.A03 = 1;
        this.A00 = 1.0f;
        this.A0C = C0RG.A00;
        this.A0E = new LinkedHashMap();
    }

    public static final void A00(C8HQ c8hq) {
        ((C40561pr) c8hq.A0V.A00.get()).A04(EnumC175668Hv.A0G);
    }

    public static final void A01(C8HQ c8hq) {
        int i = c8hq.A0J;
        C0M4 c0m4 = c8hq.A0U.A00;
        if (((C40601pw) c0m4.get()).A05() && c8hq.A02 == 4) {
            i = 4;
        }
        int i2 = c8hq.A02;
        if ((i2 == 1 || i2 == 0) && !((C40601pw) c0m4.get()).A05()) {
            i = 50;
        }
        if (c8hq.A06 != i) {
            c8hq.A06 = i;
            Iterator it = c8hq.A0Z.iterator();
            while (it.hasNext()) {
                ((AbstractC190198xY) it.next()).A01();
            }
            A00(c8hq);
        }
    }

    @NeverInline
    public static void A02(Object obj) {
        ((C8HQ) obj).A05(null);
    }

    public void A03(ImmutableList immutableList) {
        if (C24750yX.areEqual(this.A09, immutableList)) {
            return;
        }
        this.A09 = immutableList;
        for (AbstractC190198xY abstractC190198xY : this.A0Z) {
            if (abstractC190198xY instanceof C1916391e) {
                C1916391e c1916391e = (C1916391e) abstractC190198xY;
                if (5 - c1916391e.f621$t == 0) {
                    C8K4.A01((C8K4) c1916391e.A00);
                }
            }
        }
        A00(this);
    }

    public void A04(ImmutableList immutableList) {
        C24750yX.A0G(immutableList, 0);
        if (C24750yX.areEqual(this.A0A, immutableList)) {
            return;
        }
        this.A0A = immutableList;
        Iterator it = this.A0Z.iterator();
        while (it.hasNext()) {
            ((AbstractC190198xY) it.next()).A03();
        }
        A00(this);
    }

    public final void A05(List list) {
        C8MC c8mcAkI;
        C80113nm c80113nm;
        C80023nd c80023ndA0u;
        Object objA00;
        C0M4 c0m4 = this.A0L.A00;
        int i = 3;
        if (!((InterfaceC22289Aj9) c0m4.get()).A9Q() || !AbstractC165617oR.A0O(this.A0T).A02) {
            C80113nm c80113nm2 = this.A08;
            int i2 = 1;
            if ((c80113nm2 == null || (objA00 = ((C80023nd) c80113nm2.AqB().invoke()).A00(C9v0.class)) == null || !(objA00 instanceof C8CP)) && (!((InterfaceC22289Aj9) c0m4.get()).A9S() || AbstractC165617oR.A0O(this.A0T).A02)) {
                if (((C8HT) this.A0T.A00.get()).A02) {
                    i = 4;
                } else {
                    if (list == null) {
                        AbstractC186988qx abstractC186988qxA01 = ((C40561pr) this.A0V.A00.get()).A01();
                        InterfaceC881448s interfaceC881448s = CallModel.CONVERTER;
                        C24750yX.A0D(interfaceC881448s);
                        list = C8R2.A08((CallModel) abstractC186988qxA01.A05(interfaceC881448s));
                    }
                    int size = list.size();
                    if (((C40601pw) this.A0U.A00.get()).A05()) {
                        if (size == 2 && !AbstractC165637oT.A0m(this.A0O).A0V) {
                            i2 = 0;
                        }
                    } else if (size > 2) {
                        if (this.A02 == 2 && (c8mcAkI = AbstractC165617oR.A0V(this.A0O).AkI()) != null && (c80113nm = this.A08) != null && (c80023ndA0u = AbstractC165607oQ.A0u(c80113nm)) != null) {
                            String str = c8mcAkI.A03.A03;
                            C24750yX.A0C(str);
                            if (C8JG.A01(c80023ndA0u, str)) {
                                return;
                            }
                        }
                    } else if (!((C175558Hj) this.A0R.A00.get()).A04() && size == 2) {
                        Cyf(0);
                        return;
                    }
                }
            }
            Cyf(i2);
            return;
        }
        Cyf(i);
    }

    @Override // p000X.InterfaceC22287Aj7
    public void A6N(AbstractC190198xY abstractC190198xY) {
        C24750yX.A0G(abstractC190198xY, 0);
        this.A0Z.add(abstractC190198xY);
    }

    @Override // p000X.InterfaceC22287Aj7
    public boolean Bb7() {
        int i = this.A02;
        if (i == 0) {
            return this.A07 >= 2;
        }
        if (i != 1) {
            return false;
        }
        ((C8M8) this.A0S.A00.get()).A00();
        return false;
    }

    @Override // p000X.C4AN
    public Map Cih() {
        ImmutableMap immutableMapM426of = ImmutableMap.m426of((Object) "remoteGridParticipants", (Object) this.A0A.toString(), (Object) "remoteChicletParticipants", (Object) this.A09.toString(), (Object) "participantsInScreen", (Object) this.A0B.toString());
        C24750yX.A0C(immutableMapM426of);
        return immutableMapM426of;
    }

    @Override // p000X.InterfaceC22287Aj7
    public void Cow(AbstractC190198xY abstractC190198xY) {
        C24750yX.A0G(abstractC190198xY, 0);
        this.A0Z.remove(abstractC190198xY);
    }

    @Override // p000X.InterfaceC22287Aj7
    public void Cyf(int i) {
        if (this.A02 != i) {
            this.A02 = i;
            C78343kV.A03.A05("MultiParticipantSharedStateImpl", "videoMode: %s", C175658Hu.A00[i]);
            A01(this);
            if (i != 0 && i != 1 && this.A0I) {
                this.A0I = false;
                Iterator it = this.A0Z.iterator();
                while (it.hasNext()) {
                    ((AbstractC190198xY) it.next()).A04();
                }
            }
            Iterator it2 = this.A0Z.iterator();
            while (it2.hasNext()) {
                ((AbstractC190198xY) it2.next()).A00();
            }
            A00(this);
        }
    }

    @Override // p000X.InterfaceC22287Aj7
    public void D2a(Map map) {
        if (C24750yX.areEqual(this.A0E, map)) {
            return;
        }
        this.A0E = map;
        for (AbstractC190198xY abstractC190198xY : this.A0Z) {
            if (abstractC190198xY instanceof C1916391e) {
                C1916391e c1916391e = (C1916391e) abstractC190198xY;
                if (7 - c1916391e.f621$t == 0) {
                    C176128Kb.A0D((C176128Kb) c1916391e.A00);
                }
            }
        }
        A00(this);
    }

    @Override // p000X.InterfaceC22287Aj7
    public boolean D8x() {
        int i;
        if (Bb7() && this.A0I && (i = this.A07) > 1) {
            return i <= 2 || C18N.A1X(AbstractC93744aC.A0L(((C8G1) C273418w.A0D(this.A0Q)).A00), 36314910564623437L);
        }
        return false;
    }

    @Override // p000X.InterfaceC22287Aj7
    public boolean D9H() {
        if (this.A0A.size() < 2) {
            this.A0Q.A00.get();
        }
        return (((C40601pw) this.A0U.A00.get()).A05() || D8x()) ? false : true;
    }
}
