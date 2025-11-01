package p000X;

import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.cameracore.audiograph.AudioGraphClientProvider;
import com.facebook.cameracore.mediapipeline.arengineservices.messengereffectservicehost.MessengerEffectServiceHost;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.rsys.videoeffectcommunication.gen.VideoEffectCommunicationApi;
import com.facebook.tigon.tigonhuc.HucClient;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* renamed from: X.8Cw */
/* loaded from: classes5.dex */
public final class C174528Cw implements InterfaceC22260Aig {
    public AudioGraphClientProvider A00;
    public C174498Ct A01;
    public InterfaceC21937Acw A02;
    public C209219x1 A03;
    public C209219x1 A04;
    public C209219x1 A05;
    public EffectItem A06;
    public Runnable A07;
    public EffectItem A08;
    public final long A09;
    public final FbUserSession A0A;
    public final C1Ae A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C273418w A0H;
    public final C273418w A0I;
    public final C273418w A0J;
    public final C273418w A0K;
    public final C273418w A0L;
    public final C273418w A0M;
    public final C273418w A0N;
    public final C273418w A0O;
    public final C273418w A0P;
    public final AbstractC201739hl A0Q;
    public final ConcurrentHashMap A0R;
    public final C0K4 A0S;
    public final C273418w A0T;
    public final C0K4 A0U;

    public C174528Cw(C1Ae c1Ae) {
        this.A0B = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A0P = C273318u.A03(interfaceC76673fl, 16396);
        this.A0G = C273318u.A03(interfaceC76673fl, 67188);
        this.A0H = C273318u.A03(interfaceC76673fl, 66429);
        this.A0E = C273318u.A03(interfaceC76673fl, 67565);
        this.A0T = C273318u.A03(interfaceC76673fl, 66397);
        this.A0F = C273318u.A03(interfaceC76673fl, 66872);
        this.A0C = C273318u.A03(interfaceC76673fl, 69391);
        this.A0I = C273518x.A00(66440);
        this.A0N = C273318u.A03(interfaceC76673fl, 69582);
        this.A0K = C273518x.A00(65663);
        this.A0J = C273518x.A00(65727);
        this.A0D = C273318u.A03(interfaceC76673fl, 66026);
        this.A0O = C273318u.A03(interfaceC76673fl, 67102);
        this.A0M = C273318u.A03(interfaceC76673fl, 66453);
        this.A0L = C273318u.A03(interfaceC76673fl, 148556);
        C271918d c271918d = new C271918d(interfaceC76673fl, 65552);
        FbUserSession fbUserSession = C19p.A07;
        this.A0A = C1BN.A06((InterfaceC90234Iy) c271918d.get());
        this.A0S = AnonymousClass016.A01(new C186688qS(3, c1Ae, this));
        this.A0R = new ConcurrentHashMap();
        this.A09 = ((MobileConfigUnsafeContext) C177198Rk.A00((C177198Rk) this.A0O.A00.get())).AxI(36605727091007214L);
        this.A0U = AnonymousClass016.A01(new C186568qF(this, 7));
        this.A0Q = new C174538Cx(this);
    }

    public static final C8HU A00(C174528Cw c174528Cw) {
        return (C8HU) AbstractC29061Hl.A05(c174528Cw.A0B.A00.A00, c174528Cw.A0A, 66018);
    }

    public static final C8I7 A01(C174528Cw c174528Cw) {
        return (C8I7) AbstractC165617oR.A0m(c174528Cw.A0B, c174528Cw.A0A, 66475);
    }

    public static final C174978Eu A02(C174528Cw c174528Cw, C9Y9 c9y9) {
        C0K4 c0k4;
        int iOrdinal = c9y9.ordinal();
        if (iOrdinal != 2) {
            C8EQ c8eq = (C8EQ) C273418w.A0D(c174528Cw.A0H);
            c0k4 = iOrdinal != 1 ? c8eq.A04 : c8eq.A06;
        } else {
            c0k4 = ((C8EQ) C273418w.A0D(c174528Cw.A0H)).A07;
        }
        return (C174978Eu) c0k4.getValue();
    }

    public static final C177158Rg A03(C174528Cw c174528Cw) {
        return (C177158Rg) c174528Cw.A0T.A00.get();
    }

    private final void A04(C9YP c9yp, C9Y9 c9y9, EffectItem effectItem) {
        Integer num;
        if (this.A02 != null) {
            if (effectItem != null) {
                C92Q c92q = C92Q.A01;
                if (!AbstractC202069iL.A00(effectItem)) {
                    this.A0R.put(c9y9, AbstractC165617oR.A0k(effectItem));
                    FbUserSession fbUserSession = this.A0A;
                    C1Ae c1Ae = this.A0B;
                    InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
                    C175698Hy c175698Hy = (C175698Hy) AbstractC29061Hl.A05(interfaceC76673fl, fbUserSession, 114750);
                    A03(this);
                    C193639Bv c193639Bv = new C193639Bv(this, effectItem, 0);
                    C0M4 c0m4A0I = AbstractC165607oQ.A0I(this.A0D);
                    QYq qYq = new QYq();
                    C48619NCr c48619NCr = C51699OyR.A02;
                    C200579f6 c200579f6 = (C200579f6) AbstractC29061Hl.A05(interfaceC76673fl, fbUserSession, 66505);
                    String str = ((BaseItem) effectItem).A09;
                    C24750yX.A0F(str);
                    C24750yX.A0G(str, 0);
                    qYq.A00(c48619NCr, new C51699OyR(c200579f6.A04, c200579f6.A00, c200579f6.A01, c200579f6.A02, str));
                    Context context = (Context) c0m4A0I.get();
                    C273418w.A0G(this.A0M);
                    C1BN.A0A();
                    qYq.A05 = new C207839te(context, this.A00, C18N.A1X(C1CO.A08(), 36318363714074439L));
                    C51701OyT c51701OyT = !effectItem.A0x ? null : new C51701OyT(new C21134A9q(this, effectItem), C0RG.A00, ((ViewerContext) AbstractC93744aC.A0f(c1Ae, 66264)).mUserId, ((ViewerContext) AbstractC93744aC.A0f(c1Ae, 66264)).mAuthToken);
                    InterfaceC21938Acx interfaceC21938Acx = (InterfaceC21938Acx) C273418w.A0D(this.A0N);
                    if (effectItem.A0l) {
                        C273418w c273418w = A01(this).A0G;
                        num = (((A2B) C273418w.A0D(c273418w)).A08 != null || ((A2B) C273418w.A0D(c273418w)).A0H) ? C0RG.A0C : C0RG.A01;
                    } else {
                        num = C0RG.A00;
                    }
                    C174498Ct c174498Ct = this.A01;
                    R3L r3l = (R3L) C273418w.A0D(this.A0L);
                    C273418w.A0G(this.A0C);
                    c175698Hy.A04(c193639Bv, interfaceC21938Acx.BDH(fbUserSession, qYq, c51701OyT, c174498Ct, r3l, effectItem, num, C123985sb.A00(fbUserSession) || (!A01(this).A09 && ((C40531pn) AbstractC29061Hl.A05(interfaceC76673fl, fbUserSession, 65715)).BYq())), c9yp, new ACP(this, c9y9, effectItem), effectItem, "messenger_rtc");
                    return;
                }
            }
            this.A0R.remove(c9y9);
            AHP ahp = new AHP(null, null);
            C174978Eu c174978EuA02 = A02(this, c9y9);
            InterfaceC21937Acw interfaceC21937Acw = this.A02;
            if (interfaceC21937Acw != null) {
                interfaceC21937Acw.CvW(ahp, c174978EuA02);
            }
        }
    }

    public static void A05(C174528Cw c174528Cw, C186998qy c186998qy, C92Q c92q, Integer num) {
        c186998qy.A00 = c92q.A01();
        c186998qy.A01 = num;
        c174528Cw.Cyc(new A26(c186998qy));
    }

    public static void A06(C174528Cw c174528Cw, C209219x1 c209219x1) {
        c209219x1.A00();
        C209659yG c209659yG = (C209659yG) c174528Cw.A0F.A00.get();
        FbUserSession fbUserSession = c174528Cw.A0A;
        boolean zA0F = A01(c174528Cw).A0F();
        C24750yX.A0G(fbUserSession, 0);
        if (c209219x1.A03 != -1) {
            C209659yG.A00(fbUserSession, c209219x1, c209659yG, Boolean.valueOf(zA0F), C0RG.A01, c209659yG.A01());
        }
        C207309sf c207309sf = c209659yG.A01;
        synchronized (c207309sf) {
            int i = c207309sf.A00;
            if (i != 0) {
                int i2 = i - 1;
                c207309sf.A00 = i2;
                if (i2 == 0) {
                    c207309sf.A02 += SystemClock.elapsedRealtime() - c207309sf.A01;
                    c207309sf.A01 = -1L;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:208:0x00a2  */
    /* JADX WARN: Type inference failed for: r0v60, types: [X.9oi] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A07(final C174528Cw c174528Cw, EffectItem effectItem, Integer num, Integer num2, String str, String str2) {
        C9Y9 c9y9;
        EffectItem effectItem2;
        C8I3 c8i3;
        C48c c48cEdit;
        C8I3 c8i32;
        String str3 = str;
        if ((effectItem != null ? ((BaseItem) effectItem).A04 : null) != C8I3.REACTION) {
            Runnable runnable = c174528Cw.A07;
            if (runnable != null) {
                AbstractC93754aD.A0I(c174528Cw.A0P).removeCallbacks(runnable);
            }
            c174528Cw.A07 = null;
        }
        if (A01(c174528Cw).A0F()) {
            if (effectItem != null) {
                if (!effectItem.A04()) {
                    c8i32 = ((BaseItem) effectItem).A04;
                }
            } else {
                c8i32 = null;
            }
            if (c8i32 != C8I3.FILTERS) {
                if ((effectItem != null ? ((BaseItem) effectItem).A04 : null) != C8I3.THIRD_PARTY) {
                    return;
                }
                C273418w.A0G(c174528Cw.A0C);
                if (!C123985sb.A01(c174528Cw.A0A)) {
                    return;
                }
            }
            c9y9 = C9Y9.A03;
        } else {
            if ((effectItem != null ? ((BaseItem) effectItem).A04 : null) == C8I3.FILTERS && A03(c174528Cw).A07()) {
                c9y9 = C9Y9.A03;
            } else {
                c9y9 = ((effectItem != null ? ((BaseItem) effectItem).A04 : null) == C8I3.TOUCH_UP && A03(c174528Cw).A09()) ? C9Y9.A04 : C9Y9.A02;
            }
        }
        int iOrdinal = c9y9.ordinal();
        if (iOrdinal == 2) {
            effectItem2 = A00(c174528Cw).A06;
        } else if (iOrdinal != 1) {
            effectItem2 = A00(c174528Cw).A00;
            C0M4 c0m4 = c174528Cw.A0E.A00;
            ((C207479t0) c0m4.get()).A00 = new Object() { // from class: X.9oi
            };
            C207479t0 c207479t0 = (C207479t0) c0m4.get();
            FbUserSession fbUserSession = c174528Cw.A0A;
            C24750yX.A0G(fbUserSession, 0);
            C0M4 c0m42 = c207479t0.A01.A00;
            C201189gd c201189gd = ((C177198Rk) c0m42.get()).A02(fbUserSession, str2) ? (C201189gd) C1C7.A05(fbUserSession, 66878) : null;
            if (effectItem != null) {
                boolean z = effectItem.A06();
                if (z) {
                    if (c201189gd == null) {
                        return;
                    }
                    if (effectItem == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    C206299qV c206299qV = c207479t0.A02;
                    C24750yX.A0G(c206299qV, 0);
                    c201189gd.A05 = c206299qV;
                    if (c201189gd.A06 != null) {
                        c201189gd.A00(num);
                    }
                    c201189gd.A06 = AbstractC165617oR.A0k(effectItem);
                    C273418w.A0G(c201189gd.A04);
                    VideoEffectCommunicationApi videoEffectCommunicationApiA00 = C209919ym.A00();
                    if (videoEffectCommunicationApiA00 != null) {
                        videoEffectCommunicationApiA00.multipeerStartListening(effectItem.A01());
                    }
                    if (num == C0RG.A0u || num == C0RG.A07) {
                        boolean zA1X = C18N.A1X(C177198Rk.A01(c201189gd.A03.A00), 36318037296559410L);
                        boolean zA1X2 = C18N.A1X(C177198Rk.A01(c201189gd.A03.A00), 36318037296690484L);
                        String str4 = (String) AbstractC93754aD.A0l(66270);
                        Context contextA00 = FbInjector.A00();
                        C2BR c2brA0L = AbstractC165617oR.A0L(c201189gd.A02);
                        FbUserSession fbUserSession2 = c201189gd.A00;
                        C24750yX.A0F(contextA00);
                        c2brA0L.A00(contextA00, fbUserSession2, C18N.A0a(str4)).A02(new AC5(c201189gd, effectItem, str4, str2, zA1X, zA1X2));
                    }
                } else if (c201189gd != null) {
                    c201189gd.A00(num);
                    c201189gd.A05 = null;
                }
                C208059uE c208059uE = C18N.A1V(C1DO.A0A, C177198Rk.A01(c0m42), 2342158246192883282L) ? (C208059uE) C1C7.A05(fbUserSession, 66768) : null;
                if (effectItem == null || !effectItem.A0k) {
                    if (c208059uE != null) {
                        c208059uE.A07 = null;
                        AbstractC165617oR.A0V(c208059uE.A03).CpX(c208059uE.A06);
                        AbstractC165627oS.A0O(c208059uE.A04).A0A(c208059uE.A02);
                        C208059uE.A00(c208059uE);
                    }
                } else {
                    if (c208059uE == null) {
                        return;
                    }
                    long jA01 = effectItem.A01();
                    c208059uE.A07 = Long.valueOf(jA01);
                    AbstractC165617oR.A0V(c208059uE.A03).A7U(c208059uE.A06);
                    AbstractC165627oS.A0O(c208059uE.A04).A09(c208059uE.A02);
                    C273418w.A0G(c208059uE.A05);
                    VideoEffectCommunicationApi videoEffectCommunicationApiA002 = C209919ym.A00();
                    if (videoEffectCommunicationApiA002 != null) {
                        videoEffectCommunicationApiA002.participantModuleInitialize(jA01);
                    }
                }
            }
        } else {
            effectItem2 = A00(c174528Cw).A01;
        }
        if (!A01(c174528Cw).A0F() && effectItem2 != null && ((BaseItem) effectItem2).A04 != C8I3.FILTERS && !effectItem2.equals(effectItem)) {
            R3L r3l = (R3L) C273418w.A0D(c174528Cw.A0L);
            synchronized (r3l) {
                r3l.A01 = ImmutableList.m410of();
                InterfaceC22089AfW interfaceC22089AfW = r3l.A00;
                if (interfaceC22089AfW != null) {
                    interfaceC22089AfW.BuU();
                }
            }
        }
        c174528Cw.A08(effectItem2, effectItem, num, num2, str);
        C8HU c8huA00 = A00(c174528Cw);
        if (str == null) {
            str3 = "";
        }
        if (effectItem == null || !effectItem.A04()) {
            AbstractC21063A0r abstractC21063A0r = (AbstractC21063A0r) C272118f.A01(67449);
            abstractC21063A0r.A03 = false;
            C4BV c4bv = abstractC21063A0r.A02;
            if (c4bv != null) {
                c4bv.ADv(null);
            }
            abstractC21063A0r.A02 = null;
            AbstractC21063A0r.A01(abstractC21063A0r, null);
        } else {
            EffectItem effectItem3 = c8huA00.A00;
            if (effectItem3 == null || !effectItem3.A04()) {
                AbstractC21063A0r abstractC21063A0r2 = (AbstractC21063A0r) C272118f.A01(67449);
                abstractC21063A0r2.A03 = false;
                AbstractC21063A0r.A01(abstractC21063A0r2, 5);
                AbstractC21063A0r.A00(abstractC21063A0r2, 5, HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS);
            }
        }
        c8huA00.A02 = null;
        c8huA00.A09 = null;
        if (effectItem != null && str2 != null && str2.length() != 0) {
            c8huA00.A0R.put(AbstractC165617oR.A0k(effectItem), str2);
        }
        if (c9y9 == C9Y9.A03) {
            EffectItem effectItem4 = c8huA00.A01;
            if (effectItem4 != null) {
                c8huA00.A0Q.remove(((BaseItem) effectItem4).A09);
            }
            c8huA00.A01 = effectItem;
        } else if (c9y9 == C9Y9.A04) {
            c8huA00.A06 = effectItem;
        } else if (c9y9 == C9Y9.A02) {
            EffectItem effectItem5 = c8huA00.A00;
            if (effectItem5 != null) {
                c8huA00.A0Q.remove(((BaseItem) effectItem5).A09);
            }
            c8huA00.A03 = c8huA00.A00;
            c8huA00.A05 = effectItem;
            c8huA00.A00 = effectItem;
            c8huA00.A08 = num;
            c8huA00.A07 = null;
        }
        if (effectItem != null && effectItem.A05()) {
            ((C175558Hj) AbstractC29061Hl.A06(c8huA00.A0E, 66438)).A02 = str3;
        }
        C273418w.A0E(c8huA00.A0N).execute(new ATW(c9y9, c8huA00, num));
        if (num != C0RG.A15 && num != C0RG.A01 && effectItem != null && (c8i3 = ((BaseItem) effectItem).A04) != null && c8i3.ordinal() == 2 && A03(c174528Cw).A09()) {
            C92Q c92q = C92Q.A01;
            boolean zA00 = AbstractC202069iL.A00(effectItem);
            FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(c174528Cw.A0K);
            if (zA00) {
                c48cEdit = fbSharedPreferencesA0B.edit();
                c48cEdit.Co4(AbstractC103204s7.A0h);
            } else {
                c48cEdit = fbSharedPreferencesA0B.edit().putBoolean(AbstractC103204s7.A0h, true);
            }
            c48cEdit.commit();
        }
        c174528Cw.A04(C9YP.USER_INTERACTION, c9y9, effectItem);
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0011  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A08(EffectItem effectItem, EffectItem effectItem2, Integer num, Integer num2, String str) {
        boolean z;
        boolean z2;
        if (Objects.equal(effectItem, effectItem2)) {
            return;
        }
        C92Q c92q = C92Q.A01;
        if (effectItem != null) {
            z = AbstractC202069iL.A00(effectItem) ? false : true;
        }
        if (effectItem2 != null) {
            z2 = AbstractC202069iL.A00(effectItem2) ? false : true;
        }
        if (z) {
            C209219x1 c209219x1 = this.A04;
            if (c209219x1 == null) {
                C209219x1 c209219x12 = this.A05;
                if (c209219x12 == null) {
                    C209219x1 c209219x13 = this.A03;
                    if (c209219x13 != null) {
                        A06(this, c209219x13);
                        this.A03 = null;
                    }
                } else {
                    if ((effectItem != null ? ((BaseItem) effectItem).A04 : null) == C8I3.TOUCH_UP) {
                        A06(this, c209219x12);
                        this.A05 = null;
                    }
                }
            } else {
                if ((effectItem != null ? ((BaseItem) effectItem).A04 : null) == C8I3.FILTERS) {
                    A06(this, c209219x1);
                    this.A04 = null;
                }
            }
        }
        if (z2) {
            if (effectItem2 == null) {
                throw AnonymousClass001.A0O();
            }
            String str2 = null;
            if (!effectItem2.A06()) {
                str = str2;
            } else {
                int iIntValue = num.intValue();
                if (iIntValue == 6) {
                    str2 = ((ViewerContext) AbstractC93744aC.A0f(this.A0B, 66264)).mUserId;
                } else if (iIntValue != 8) {
                }
                str = str2;
            }
            if (this.A04 == null && ((BaseItem) effectItem2).A04 == C8I3.FILTERS && A03(this).A07()) {
                C273418w.A0G(this.A0G);
                this.A04 = new C209219x1(effectItem2, num, num2, str);
            } else if (this.A05 == null && ((BaseItem) effectItem2).A04 == C8I3.TOUCH_UP && A03(this).A09()) {
                C273418w.A0G(this.A0G);
                this.A05 = new C209219x1(effectItem2, num, num2, str);
            } else if (this.A03 == null) {
                C273418w.A0G(this.A0G);
                this.A03 = new C209219x1(effectItem2, num, num2, str);
            }
        }
    }

    @Override // p000X.InterfaceC22260Aig
    public boolean APF() {
        EffectItem effectItem = A00(this).A00;
        C92Q c92q = C92Q.A01;
        return (effectItem == null || AbstractC202069iL.A00(effectItem) || !effectItem.A11) ? false : true;
    }

    @Override // p000X.InterfaceC22260Aig
    public List Aaf() {
        return (List) this.A0U.getValue();
    }

    @Override // p000X.InterfaceC22260Aig
    public List AlF() {
        ArrayList arrayList = new ArrayList();
        if (A03(this).A09()) {
            arrayList.add(((C8EQ) this.A0H.A00.get()).A07.getValue());
        }
        C0M4 c0m4 = this.A0H.A00;
        arrayList.add(((C8EQ) c0m4.get()).A04.getValue());
        if (A03(this).A07()) {
            arrayList.add(((C8EQ) c0m4.get()).A06.getValue());
        }
        return arrayList;
    }

    @Override // p000X.InterfaceC22260Aig
    public boolean BDo() {
        return C18N.A1W(C273418w.A0B(this.A0K), AbstractC103204s7.A0h);
    }

    @Override // p000X.InterfaceC22260Aig
    public boolean BWf() {
        return A00(this).A0C() || A00(this).A0D() || A00(this).A0E();
    }

    @Override // p000X.InterfaceC22260Aig
    public void Bsu() {
        EffectItem effectItem = A00(this).A00;
        Integer num = C0RG.A00;
        A08(null, effectItem, num, null, null);
        A08(null, A00(this).A01, num, null, null);
        A08(null, A00(this).A06, num, null, null);
        Runnable runnable = this.A07;
        if (runnable != null) {
            AbstractC93754aD.A0I(this.A0P).post(runnable);
            this.A07 = null;
        }
    }

    @Override // p000X.InterfaceC22260Aig
    public void Ci4() {
        C9Y9 c9y9 = C9Y9.A02;
        InterfaceC21937Acw interfaceC21937Acw = this.A02;
        if (interfaceC21937Acw != null) {
            interfaceC21937Acw.CvW(new AHH(), A02(this, c9y9));
        }
    }

    @Override // p000X.InterfaceC22260Aig
    public void Ci5() {
        C9Y9 c9y9 = C9Y9.A03;
        InterfaceC21937Acw interfaceC21937Acw = this.A02;
        if (interfaceC21937Acw != null) {
            interfaceC21937Acw.CvW(new AHH(), A02(this, c9y9));
        }
    }

    @Override // p000X.InterfaceC22260Aig
    public void Cl9() {
        JSONObject jSONObject;
        EffectItem effectItem = A00(this).A00;
        if (effectItem != null) {
            A04(C9YP.SYSTEM, C9Y9.A02, effectItem);
            if (effectItem.A01() == this.A09 && (jSONObject = A00(this).A0A) != null) {
                CvQ(jSONObject);
            }
        }
        EffectItem effectItem2 = A00(this).A01;
        if (effectItem2 != null) {
            A04(C9YP.SYSTEM, C9Y9.A03, effectItem2);
        }
        EffectItem effectItem3 = A00(this).A06;
        if (effectItem3 != null) {
            A04(C9YP.SYSTEM, C9Y9.A04, effectItem3);
        }
    }

    @Override // p000X.InterfaceC22260Aig
    public void Co7(EffectItem effectItem, Integer num) {
        C24750yX.A0G(num, 1);
        C8I3 c8i3 = ((BaseItem) effectItem).A04;
        A05(this, new C186998qy(), (c8i3 == C8I3.FILTERS && A03(this).A07()) ? C92Q.A03 : (c8i3 == C8I3.TOUCH_UP && A03(this).A09()) ? C92Q.A05 : C92Q.A04, num);
    }

    @Override // p000X.InterfaceC22260Aig
    public void CoE(Integer num) {
        C186998qy c186998qy;
        C92Q c92q;
        EffectItem effectItem;
        C24750yX.A0G(num, 0);
        if (BWf()) {
            int iIntValue = num.intValue();
            if (iIntValue == 7) {
                c186998qy = new C186998qy();
                c92q = C92Q.A03;
            } else {
                if (iIntValue != 16) {
                    if (iIntValue == 17) {
                        C273418w.A0G(this.A0C);
                        if (C123985sb.A01(this.A0A)) {
                            A05(this, new C186998qy(), C92Q.A03, num);
                        }
                        EffectItem effectItem2 = this.A08;
                        if (effectItem2 != null) {
                            C186998qy c186998qy2 = new C186998qy();
                            c186998qy2.A00 = effectItem2;
                            c186998qy2.A01 = num;
                            Cyc(new A26(c186998qy2));
                            this.A08 = null;
                        }
                    }
                    if (num == C0RG.A08 || (effectItem = A00(this).A00) == null || !effectItem.A04()) {
                        A05(this, new C186998qy(), C92Q.A04, num);
                    }
                    return;
                }
                this.A08 = A00(this).A06;
                c186998qy = new C186998qy();
                c92q = C92Q.A05;
            }
            A05(this, c186998qy, c92q, num);
            if (num == C0RG.A08) {
            }
            A05(this, new C186998qy(), C92Q.A04, num);
        }
    }

    @Override // p000X.InterfaceC22260Aig
    public void CvQ(JSONObject jSONObject) {
        QN8 qn8;
        EffectItem effectItem = A00(this).A00;
        if (effectItem == null || !effectItem.A0t) {
            return;
        }
        C51698OyQ c51698OyQ = ((C207289sd) AbstractC165617oR.A0m(this.A0B, this.A0A, 67314)).A00;
        if (c51698OyQ != null && (qn8 = c51698OyQ.A00) != null) {
            qn8.A00(jSONObject);
        }
        if (effectItem.A01() == this.A09) {
            A00(this).A0A = jSONObject;
        }
    }

    @Override // p000X.InterfaceC22260Aig
    public void Cvt(TextView textView) {
        ((C175698Hy) AbstractC165617oR.A0m(this.A0B, this.A0A, 114750)).A03(textView);
    }

    @Override // p000X.InterfaceC22260Aig
    public void CwQ(AudioGraphClientProvider audioGraphClientProvider) {
        this.A00 = audioGraphClientProvider;
    }

    @Override // p000X.InterfaceC22260Aig
    public void CwX(InterfaceC22267Ain interfaceC22267Ain) {
        ((A2B) C273418w.A0D(A01(this).A0G)).A03(interfaceC22267Ain);
    }

    /* JADX WARN: Code restructure failed: missing block: B:89:0x005a, code lost:
    
        if (r8.A0v == false) goto L90;
     */
    /* JADX WARN: Removed duplicated region for block: B:108:0x00c2 A[Catch: all -> 0x00df, TryCatch #0 {, blocks: (B:62:0x0002, B:64:0x0013, B:67:0x0019, B:69:0x0023, B:71:0x002e, B:73:0x0032, B:84:0x0047, B:86:0x0054, B:88:0x0058, B:90:0x005c, B:91:0x005e, B:93:0x0062, B:95:0x0068, B:97:0x006e, B:99:0x0076, B:107:0x00b9, B:101:0x007a, B:103:0x007e, B:104:0x0085, B:106:0x009d, B:108:0x00c2, B:109:0x00cc), top: B:115:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0054 A[Catch: all -> 0x00df, TryCatch #0 {, blocks: (B:62:0x0002, B:64:0x0013, B:67:0x0019, B:69:0x0023, B:71:0x002e, B:73:0x0032, B:84:0x0047, B:86:0x0054, B:88:0x0058, B:90:0x005c, B:91:0x005e, B:93:0x0062, B:95:0x0068, B:97:0x006e, B:99:0x0076, B:107:0x00b9, B:101:0x007a, B:103:0x007e, B:104:0x0085, B:106:0x009d, B:108:0x00c2, B:109:0x00cc), top: B:115:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0062 A[Catch: all -> 0x00df, TryCatch #0 {, blocks: (B:62:0x0002, B:64:0x0013, B:67:0x0019, B:69:0x0023, B:71:0x002e, B:73:0x0032, B:84:0x0047, B:86:0x0054, B:88:0x0058, B:90:0x005c, B:91:0x005e, B:93:0x0062, B:95:0x0068, B:97:0x006e, B:99:0x0076, B:107:0x00b9, B:101:0x007a, B:103:0x007e, B:104:0x0085, B:106:0x009d, B:108:0x00c2, B:109:0x00cc), top: B:115:0x0002 }] */
    @Override // p000X.InterfaceC22260Aig
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void Cyc(A26 a26) {
        C8I3 c8i3;
        C8I3 c8i32;
        EffectItem effectItem;
        EffectItem effectItem2 = a26.A00;
        Integer num = a26.A01;
        C24750yX.A0C(num);
        if (!A01(this).A0F() || num == C0RG.A15) {
            if (effectItem2 == null) {
                c8i3 = null;
            }
            c8i32 = C8I3.REACTION;
            if (c8i3 != c8i32) {
                if (BWf() && (!BWf() || (effectItem = A00(this).A00) == null || ((BaseItem) effectItem).A04 != c8i32)) {
                    this.A06 = A00(this).A00;
                }
                if (this.A07 == null) {
                    this.A07 = new APK(this);
                }
                A07(this, effectItem2, C0RG.A0u, null, ((ViewerContext) AbstractC93744aC.A0f(this.A0B, 66264)).mUserId, null);
                Runnable runnable = this.A07;
                if (runnable != null) {
                    C0M4 c0m4 = this.A0P.A00;
                    ((Handler) c0m4.get()).removeCallbacks(runnable);
                    Handler handler = (Handler) c0m4.get();
                    A03(this);
                    handler.postDelayed(runnable, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
                }
            } else {
                A07(this, effectItem2, num, a26.A02, a26.A04, a26.A03);
            }
        } else {
            if (effectItem2 != null && effectItem2.A01() != -1) {
                if (effectItem2.A01() != -2) {
                    C8I3 c8i33 = ((BaseItem) effectItem2).A04;
                    if (c8i33 == null) {
                        C273418w.A0G(this.A0C);
                        if (C123985sb.A01(this.A0A)) {
                            if (!effectItem2.A0w) {
                            }
                        }
                    } else {
                        int iOrdinal = c8i33.ordinal();
                        if (iOrdinal != 1) {
                            if (iOrdinal != 7 && iOrdinal != 9) {
                                if (iOrdinal != 2) {
                                    C273418w.A0G(this.A0C);
                                    if (C123985sb.A01(this.A0A)) {
                                    }
                                }
                            }
                        }
                    }
                }
            }
            C273418w.A06(this.A0J).DBH(C09D.A00("EffectManager", "Applying effect blocked by avatarMode"));
        }
        c8i3 = ((BaseItem) effectItem2).A04;
        c8i32 = C8I3.REACTION;
        if (c8i3 != c8i32) {
        }
    }

    @Override // p000X.InterfaceC22260Aig
    public void CzV(List list) {
        R3L r3l = (R3L) C273418w.A0D(this.A0L);
        synchronized (r3l) {
            ImmutableList.Builder builder = ImmutableList.builder();
            if (list != null) {
                builder.addAll(list);
            }
            r3l.A01 = builder.build();
            InterfaceC22089AfW interfaceC22089AfW = r3l.A00;
            if (interfaceC22089AfW != null) {
                interfaceC22089AfW.CTq();
            }
        }
    }

    @Override // p000X.InterfaceC22260Aig
    public void D3S(C174498Ct c174498Ct) {
        this.A01 = c174498Ct;
    }

    @Override // p000X.InterfaceC22260Aig
    public void D43(InterfaceC21937Acw interfaceC21937Acw) {
        this.A02 = interfaceC21937Acw;
    }

    @Override // p000X.InterfaceC22260Aig
    public void DLS() {
        if (this.A0S.getValue() != null) {
            MessengerEffectServiceHost.ensureLibraryLoaded();
        }
    }

    @Override // p000X.InterfaceC22260Aig
    public void onStop() {
        Runnable runnable = this.A07;
        if (runnable != null) {
            AbstractC93754aD.A0I(this.A0P).removeCallbacks(runnable);
        }
        EffectItem effectItem = A00(this).A00;
        EffectItem effectItem2 = A00(this).A01;
        EffectItem effectItem3 = A00(this).A06;
        Integer num = C0RG.A00;
        A08(effectItem, null, num, null, null);
        A08(effectItem2, null, num, null, null);
        A08(effectItem3, null, num, null, null);
    }
}
