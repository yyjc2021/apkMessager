package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import redex.C$StoreFenceHelper;

/* renamed from: X.8IF */
/* loaded from: classes5.dex */
public final class C8IF implements InterfaceC22023AeL {
    public int A00;
    public boolean A01;
    public C21312AGs A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C4BO A08;
    public final InterfaceC21967AdQ A09;
    public final Set A0A;
    public final Context A0B;
    public final FbUserSession A0C;

    public C8IF(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A0C = fbUserSession;
        this.A06 = AbstractC29061Hl.A02(fbUserSession, 66876);
        this.A07 = C273318u.A00(66399);
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 68177);
        this.A05 = AbstractC29061Hl.A02(fbUserSession, 66482);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A0B = contextA00;
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 67894);
        this.A0A = new CopyOnWriteArraySet();
        this.A08 = new C188478uY(this, 8);
        this.A09 = new InterfaceC21967AdQ() { // from class: X.8IG
            @Override // p000X.InterfaceC21967AdQ
            public void C7S(boolean z) {
                if (z) {
                    C8IF c8if = this.A00;
                    if (((C8IE) C273418w.A0D(c8if.A04)).A0G || !c8if.A01) {
                        return;
                    }
                    C201009gD c201009gD = (C201009gD) C273418w.A0D(c8if.A06);
                    EnumC175938Jd enumC175938Jd = EnumC175938Jd.A03;
                    C8LM c8lm = AbstractC165637oT.A0m(c201009gD.A01).A07;
                    if (c8lm != null) {
                        String str = enumC175938Jd.topicName;
                        C24750yX.A0G(str, 0);
                        C8LM.A01(c8lm, new H83(c8lm, str));
                    } else {
                        C78343kV.A03.A06("StateSyncManager", "Attempt to unsubscribe from state sync topic (%s) for an unavailable conference call.", enumC175938Jd);
                    }
                    c8if.A01 = false;
                }
            }
        };
    }

    public static final void A00(C8IF c8if) {
        if (c8if.A01) {
            return;
        }
        C201009gD c201009gD = (C201009gD) C273418w.A0D(c8if.A06);
        EnumC175938Jd enumC175938Jd = EnumC175938Jd.A03;
        C21315AGx c21315AGx = new C21315AGx();
        c21315AGx.matchId = null;
        c21315AGx.event = null;
        c21315AGx.isEligible = true;
        c21315AGx.gameId = null;
        c21315AGx.creatorId = null;
        c21315AGx.matchStatus = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c201009gD.A00(enumC175938Jd, ((C175928Jc) C273418w.A0D(c8if.A07)).A00(c21315AGx));
        c8if.A01 = true;
    }

    public final void A01(EnumC198529Zj enumC198529Zj, EnumC198539Zk enumC198539Zk, Long l, Long l2, Long l3) {
        C21315AGx c21315AGx = new C21315AGx();
        c21315AGx.matchId = l;
        c21315AGx.event = enumC198529Zj;
        c21315AGx.isEligible = null;
        c21315AGx.gameId = l2;
        c21315AGx.creatorId = l3;
        c21315AGx.matchStatus = enumC198539Zk;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ((C201009gD) C273418w.A0D(this.A06)).A00(EnumC175938Jd.A03, ((C175928Jc) C273418w.A0D(this.A07)).A00(c21315AGx));
    }

    @Override // p000X.InterfaceC22023AeL
    public void Bld(String str, byte[] bArr) {
        try {
            AbstractC30253EFc abstractC30253EFcA00 = AbstractC33482FqL.A00(new C58952lF(), bArr);
            abstractC30253EFcA00.A0o();
            C21314AGu c21314AGu = null;
            ArrayList arrayListA0u = null;
            loop0: while (true) {
                C58942lE c58942lEA0h = abstractC30253EFcA00.A0h();
                byte b = c58942lEA0h.A00;
                if (b == 0) {
                    abstractC30253EFcA00.A0p();
                    C21312AGs c21312AGs = new C21312AGs();
                    c21312AGs.matchState = c21314AGu;
                    c21312AGs.eligibleParticipants = arrayListA0u;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A02 = c21312AGs;
                    Iterator it = this.A0A.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC21966AdP) it.next()).CWM(c21312AGs);
                    }
                    return;
                }
                short s = c58942lEA0h.A03;
                if (s != 1) {
                    if (s == 2 && b == 15) {
                        int i = abstractC30253EFcA00.A0i().A01;
                        arrayListA0u = AnonymousClass001.A0u(Math.max(0, i));
                        if (i < 0) {
                            break;
                        }
                        for (int i2 = 0; i2 < i; i2++) {
                            arrayListA0u.add(abstractC30253EFcA00.A0l());
                        }
                    } else {
                        TIF.A00(abstractC30253EFcA00, b);
                    }
                } else if (b == 12) {
                    abstractC30253EFcA00.A0o();
                    Long lValueOf = null;
                    Long lValueOf2 = null;
                    Long lValueOf3 = null;
                    EnumC198539Zk enumC198539Zk = null;
                    ArrayList arrayListA0u2 = null;
                    while (true) {
                        C58942lE c58942lEA0h2 = abstractC30253EFcA00.A0h();
                        byte b2 = c58942lEA0h2.A00;
                        if (b2 == 0) {
                            abstractC30253EFcA00.A0p();
                            c21314AGu = new C21314AGu();
                            c21314AGu.matchId = lValueOf2;
                            c21314AGu.appId = lValueOf3;
                            c21314AGu.matchStatus = enumC198539Zk;
                            c21314AGu.participants = arrayListA0u2;
                            c21314AGu.creatorId = lValueOf;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            break;
                        }
                        short s2 = c58942lEA0h2.A03;
                        if (s2 != 1) {
                            if (s2 != 2) {
                                if (s2 != 3) {
                                    if (s2 != 4) {
                                        if (s2 == 5 && b2 == 10) {
                                            lValueOf = Long.valueOf(abstractC30253EFcA00.A0g());
                                        } else {
                                            TIF.A00(abstractC30253EFcA00, b2);
                                        }
                                    } else if (b2 == 15) {
                                        int i3 = abstractC30253EFcA00.A0i().A01;
                                        arrayListA0u2 = AnonymousClass001.A0u(Math.max(0, i3));
                                        if (i3 < 0) {
                                            break loop0;
                                        }
                                        for (int i4 = 0; i4 < i3; i4++) {
                                            abstractC30253EFcA00.A0o();
                                            Long lValueOf4 = null;
                                            while (true) {
                                                C58942lE c58942lEA0h3 = abstractC30253EFcA00.A0h();
                                                byte b3 = c58942lEA0h3.A00;
                                                if (b3 == 0) {
                                                    break;
                                                }
                                                if (c58942lEA0h3.A03 == 1 && b3 == 10) {
                                                    lValueOf4 = Long.valueOf(abstractC30253EFcA00.A0g());
                                                } else {
                                                    TIF.A00(abstractC30253EFcA00, b3);
                                                }
                                            }
                                            abstractC30253EFcA00.A0p();
                                            C21311AGr c21311AGr = new C21311AGr();
                                            c21311AGr.userId = lValueOf4;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            arrayListA0u2.add(c21311AGr);
                                        }
                                    } else {
                                        TIF.A00(abstractC30253EFcA00, b2);
                                    }
                                } else if (b2 == 8) {
                                    int iA0f = abstractC30253EFcA00.A0f();
                                    enumC198539Zk = iA0f != 1 ? iA0f != 2 ? iA0f != 3 ? iA0f != 4 ? null : EnumC198539Zk.ABANDONED : EnumC198539Zk.CONCLUDED : EnumC198539Zk.RUNNING : EnumC198539Zk.PENDING;
                                } else {
                                    TIF.A00(abstractC30253EFcA00, b2);
                                }
                            } else if (b2 == 10) {
                                lValueOf3 = Long.valueOf(abstractC30253EFcA00.A0g());
                            } else {
                                TIF.A00(abstractC30253EFcA00, b2);
                            }
                        } else if (b2 == 10) {
                            lValueOf2 = Long.valueOf(abstractC30253EFcA00.A0g());
                        } else {
                            TIF.A00(abstractC30253EFcA00, b2);
                        }
                    }
                } else {
                    TIF.A00(abstractC30253EFcA00, b);
                }
            }
            AbstractC30253EFc.A0D();
            throw C0RU.createAndThrow();
        } catch (C79233mE e) {
            C78343kV.A03.A02("CoplayStateSyncTopicManager", "Unable to deserialize coplay state update", e, C18N.A1Z());
        }
    }
}
