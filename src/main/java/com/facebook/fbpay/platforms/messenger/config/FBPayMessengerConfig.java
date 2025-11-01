package com.facebook.fbpay.platforms.messenger.config;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import p000X.AbstractC10760Rg;
import p000X.AbstractC93754aD;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass469;
import p000X.C06D;
import p000X.C155217Mu;
import p000X.C18960nH;
import p000X.C19p;
import p000X.C24750yX;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C33651cP;
import p000X.C44825L7h;
import p000X.C79W;
import p000X.C8sZ;
import p000X.C95214d3;
import p000X.C95224d5;
import p000X.C95254d9;
import p000X.C95274dB;
import p000X.C95284dC;
import p000X.C95404dS;
import p000X.C95414dT;
import p000X.C95434dV;
import p000X.C95814eC;
import p000X.C95904eO;
import p000X.C95914eP;
import p000X.HTV;
import p000X.InterfaceC12750aj;
import p000X.L84;
import p000X.L8E;
import redex.C$StoreFenceHelper;

/* loaded from: classes4.dex */
public final class FBPayMessengerConfig {
    public final C273418w A05 = C273318u.A00(65552);
    public final Context A07 = FbInjector.A00();
    public final C273418w A04 = C273518x.A00(16398);
    public final C273418w A02 = C273518x.A00(16436);
    public final C273418w A01 = C273518x.A00(16407);
    public final C273418w A00 = C273518x.A00(67028);
    public final C273418w A03 = C273518x.A00(131090);
    public final AtomicReference A06 = new AtomicReference();

    public static final void A00(FbUserSession fbUserSession, FBPayMessengerConfig fBPayMessengerConfig) {
        try {
            AtomicReference atomicReference = fBPayMessengerConfig.A06;
            if (atomicReference.get() == null) {
                synchronized (fBPayMessengerConfig) {
                    try {
                        if (atomicReference.get() == null) {
                            C95214d3 c95214d3 = (C95214d3) AbstractC93754aD.A0l(49521);
                            C95224d5 c95224d5 = (C95224d5) AbstractC93754aD.A0l(82153);
                            Executor executorA0E = C273418w.A0E(fBPayMessengerConfig.A04);
                            Executor executorA0E2 = C273418w.A0E(fBPayMessengerConfig.A02);
                            C79W c79w = new C79W(fbUserSession, c95214d3, 0);
                            C95254d9 c95254d9 = new C95254d9();
                            c95254d9.A03 = executorA0E;
                            c95254d9.A02 = executorA0E2;
                            c95254d9.A00 = c95224d5;
                            c95254d9.A01 = c79w;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C95274dB c95274dB = new C95274dB();
                            c95274dB.A00 = c95254d9;
                            c95274dB.A01 = false;
                            Context context = fBPayMessengerConfig.A07;
                            C06D.A02(context);
                            Context applicationContext = context.getApplicationContext();
                            C24750yX.A0G(fbUserSession, 0);
                            C95284dC c95284dC = new C95284dC();
                            c95284dC.A01 = fbUserSession;
                            c95284dC.A00 = context;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            InterfaceC12750aj interfaceC12750ajA00 = C95274dB.A00((InterfaceC12750aj) c95284dC);
                            AnonymousClass469 anonymousClass469 = (AnonymousClass469) C273418w.A0D(fBPayMessengerConfig.A01);
                            C44825L7h c44825L7h = new C44825L7h(new L84(0), 17);
                            C95404dS c95404dS = new InterfaceC12750aj() { // from class: X.4dS
                                @Override // p000X.InterfaceC12750aj
                                public /* bridge */ /* synthetic */ Object get() {
                                    HashMap mapA0w = AnonymousClass001.A0w();
                                    Integer numValueOf = Integer.valueOf(C01942._name_removed__res_0x7f1f0165);
                                    Integer numA10 = AbstractC93734aB.A10();
                                    mapA0w.put(M79.class, new C82663sU(numValueOf, numA10));
                                    mapA0w.put(M77.class, new C82663sU(Integer.valueOf(C01942._name_removed__res_0x7f1f0162), numA10));
                                    mapA0w.put(M78.class, new C82663sU(Integer.valueOf(C01942._name_removed__res_0x7f1f0119), numA10));
                                    mapA0w.put(M7A.class, new C82663sU(numA10, Integer.valueOf(C01932._name_removed__res_0x7f1e0803)));
                                    HashMap map = new HashMap(Collections.unmodifiableMap(mapA0w));
                                    map.put(M79.class, new C82663sU(Integer.valueOf(C01942._name_removed__res_0x7f1f0166), numA10));
                                    Map mapUnmodifiableMap = Collections.unmodifiableMap(map);
                                    C24750yX.A0C(mapUnmodifiableMap);
                                    return mapUnmodifiableMap;
                                }
                            };
                            C06D.A02(c95404dS);
                            C44825L7h c44825L7h2 = new C44825L7h(c95404dS, 18);
                            C44825L7h c44825L7h3 = new C44825L7h(context, 5);
                            C95414dT c95414dT = new C95414dT();
                            c95414dT.A00 = context;
                            c95414dT.A04 = c95274dB;
                            c95414dT.A02 = anonymousClass469;
                            c95414dT.A01 = c95214d3;
                            c95414dT.A05 = c44825L7h;
                            c95414dT.A03 = c44825L7h2;
                            c95414dT.A06 = c44825L7h3;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            InterfaceC12750aj interfaceC12750ajA002 = C95274dB.A00((InterfaceC12750aj) c95414dT);
                            C95434dV c95434dV = new C95434dV();
                            c95434dV.A00 = context;
                            c95434dV.A01 = AbstractC10760Rg.A0Z(C33651cP.A1C, "payments/paypal_close/");
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            InterfaceC12750aj interfaceC12750ajA003 = C95274dB.A00((InterfaceC12750aj) c95434dV);
                            InterfaceC12750aj interfaceC12750ajA004 = C95274dB.A00((InterfaceC12750aj) new C44825L7h(context, 6));
                            InterfaceC12750aj interfaceC12750ajA005 = C95274dB.A00((InterfaceC12750aj) new L8E(fbUserSession, context, 1));
                            InterfaceC12750aj interfaceC12750ajA006 = C95274dB.A00((InterfaceC12750aj) new C8sZ(context, fbUserSession, 1));
                            InterfaceC12750aj interfaceC12750ajA007 = C95274dB.A00((InterfaceC12750aj) new HTV(fbUserSession, context, 1));
                            C95814eC c95814eC = new C95814eC();
                            c95814eC.A04 = new C271918d(c95814eC, 66264);
                            c95814eC.A03 = C271918d.A00(147616);
                            c95814eC.A01 = C271818c.A00(16518);
                            c95814eC.A02 = C271918d.A00(132039);
                            c95814eC.A05 = c95274dB;
                            c95814eC.A00 = context;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            InterfaceC12750aj interfaceC12750ajA008 = C95274dB.A00((InterfaceC12750aj) c95814eC);
                            InterfaceC12750aj interfaceC12750ajA009 = C95274dB.A00((InterfaceC12750aj) new C44825L7h(context, 4));
                            InterfaceC12750aj interfaceC12750ajA0010 = C95274dB.A00((InterfaceC12750aj) new L8E(fbUserSession, context, 0));
                            InterfaceC12750aj interfaceC12750ajA0011 = C95274dB.A00((InterfaceC12750aj) new InterfaceC12750aj() { // from class: X.4eK
                                @Override // p000X.InterfaceC12750aj
                                public /* bridge */ /* synthetic */ Object get() {
                                    return AbstractC272018e.A05(131928);
                                }
                            });
                            HTV htv = new HTV(fbUserSession, context, 0);
                            L8E l8e = new L8E(fbUserSession, context, 2);
                            InterfaceC12750aj interfaceC12750ajA0012 = C95274dB.A00((InterfaceC12750aj) new C44825L7h(context, 9));
                            InterfaceC12750aj interfaceC12750ajA0013 = C95274dB.A00((InterfaceC12750aj) new InterfaceC12750aj() { // from class: X.4eN
                                @Override // p000X.InterfaceC12750aj
                                public /* bridge */ /* synthetic */ Object get() {
                                    return new C156207Ug();
                                }
                            });
                            InterfaceC12750aj interfaceC12750ajA0014 = C95274dB.A00((InterfaceC12750aj) new C44825L7h(AbstractC93764aE.A08(context), 8));
                            HTV htv2 = new HTV(fbUserSession, context, 2);
                            C95904eO c95904eO = new C95904eO();
                            c95904eO.A00 = applicationContext;
                            c95904eO.A02 = interfaceC12750ajA002;
                            c95904eO.A0A = interfaceC12750ajA00;
                            c95904eO.A07 = interfaceC12750ajA003;
                            c95904eO.A0F = interfaceC12750ajA004;
                            c95904eO.A05 = interfaceC12750ajA005;
                            c95904eO.A0B = interfaceC12750ajA006;
                            c95904eO.A0E = interfaceC12750ajA007;
                            c95904eO.A0C = interfaceC12750ajA008;
                            c95904eO.A06 = interfaceC12750ajA009;
                            c95904eO.A08 = c95274dB;
                            c95904eO.A01 = interfaceC12750ajA0010;
                            c95904eO.A09 = interfaceC12750ajA0011;
                            c95904eO.A0D = htv;
                            c95904eO.A0I = l8e;
                            c95904eO.A0H = interfaceC12750ajA0012;
                            c95904eO.A04 = interfaceC12750ajA0013;
                            c95904eO.A03 = interfaceC12750ajA0014;
                            c95904eO.A0G = htv2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            atomicReference.set(c95904eO);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            C95904eO c95904eO2 = (C95904eO) atomicReference.get();
            if (c95904eO2 != null) {
                synchronized (C95914eP.class) {
                    try {
                        if (!C95914eP.A0C().A01) {
                            C95914eP c95914ePA0C = C95914eP.A0C();
                            c95914ePA0C.A01 = true;
                            c95914ePA0C.A00 = c95904eO2;
                        } else if (!C95914eP.A0C().A00.equals(c95904eO2)) {
                            throw new C155217Mu();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        } catch (C155217Mu e) {
            C18960nH.A0H("FBPayMessengerConfig", "FBPay config object is already initialized!", e);
        }
    }

    public void A01() {
        FbUserSession fbUserSession = C19p.A07;
        A00(C273418w.A04(this.A05), this);
    }
}
