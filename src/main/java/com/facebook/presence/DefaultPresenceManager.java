package com.facebook.presence;

import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.os.Build;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.util.TriState;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.platformmetadata.types.persona.MessagePlatformPersona;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.presence.plugins.msysreadpath.msyspresenceread.MsysPresenceReadImplementation;
import com.facebook.messaging.typingattribution.TypingAttributionData;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.presence.DefaultPresenceManager;
import com.facebook.presence.api.model.ColorFilterGlobalSetting;
import com.facebook.presence.model.PresenceItem;
import com.facebook.presence.model.upi.AppState;
import com.facebook.presence.plugins.colorfilter.impl.ColorFilterManagerImplementation;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.UserKey;
import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;
import com.google.common.collect.HashMultimap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p000X.AbstractC10760Rg;
import p000X.AbstractC203559l0;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AbstractC51252Oo;
import p000X.AbstractC83433u5;
import p000X.AbstractC882749i;
import p000X.AbstractC89004Da;
import p000X.AbstractC96914gL;
import p000X.AnonymousClass001;
import p000X.AnonymousClass214;
import p000X.AnonymousClass469;
import p000X.C02M;
import p000X.C02P;
import p000X.C08310Eq;
import p000X.C0CT;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0SN;
import p000X.C145516qp;
import p000X.C17340kF;
import p000X.C17700kr;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C19p;
import p000X.C1BN;
import p000X.C1CI;
import p000X.C1Dq;
import p000X.C1E5;
import p000X.C1E6;
import p000X.C1I7;
import p000X.C1Y1;
import p000X.C1Y3;
import p000X.C1Y5;
import p000X.C1Y6;
import p000X.C1YA;
import p000X.C1YE;
import p000X.C1YF;
import p000X.C1YG;
import p000X.C1YI;
import p000X.C1YJ;
import p000X.C1YL;
import p000X.C1YM;
import p000X.C21G;
import p000X.C22366AkS;
import p000X.C24750yX;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27594CyF;
import p000X.C27791Ba;
import p000X.C29561Jx;
import p000X.C2OI;
import p000X.C2OJ;
import p000X.C2Om;
import p000X.C31941Xh;
import p000X.C31951Xi;
import p000X.C31991Xn;
import p000X.C32001Xo;
import p000X.C32011Xq;
import p000X.C32021Xr;
import p000X.C32081Xy;
import p000X.C3B7;
import p000X.C3B8;
import p000X.C3T5;
import p000X.C45X;
import p000X.C46847MSr;
import p000X.C46M;
import p000X.C473626j;
import p000X.C49Y;
import p000X.C4DX;
import p000X.C4EB;
import p000X.C4G6;
import p000X.C4GG;
import p000X.C4GJ;
import p000X.C4GU;
import p000X.C4H2;
import p000X.C4H3;
import p000X.C4LW;
import p000X.C51242On;
import p000X.C51262Oq;
import p000X.C51S;
import p000X.C56K;
import p000X.C56O;
import p000X.C58162j1;
import p000X.C5OL;
import p000X.C62222rs;
import p000X.C62472sH;
import p000X.C62922t0;
import p000X.C62932t1;
import p000X.C63152tP;
import p000X.C63292tg;
import p000X.C71973Si;
import p000X.C77703jG;
import p000X.C78543ks;
import p000X.C7TK;
import p000X.C83403u2;
import p000X.C96894gJ;
import p000X.C96904gK;
import p000X.C96924gN;
import p000X.C96934gO;
import p000X.C96944gP;
import p000X.C97324h3;
import p000X.EnumC27841Bf;
import p000X.EnumC32091Xz;
import p000X.InterfaceC17960lN;
import p000X.InterfaceC55938Rsp;
import p000X.InterfaceC76543fW;
import p000X.InterfaceC88694Bl;
import p000X.InterfaceC90234Iy;
import p000X.InterfaceC90414Jv;
import p000X.MYL;
import p000X.RunnableC96974gT;
import redex.C$StoreFenceHelper;

/* loaded from: classes2.dex */
public final class DefaultPresenceManager implements C46M, InterfaceC90414Jv, C45X, C4H3 {
    public EnumC32091Xz A00;
    public EnumC32091Xz A01;
    public Boolean A02;
    public Boolean A03;
    public ScheduledFuture A04;
    public AtomicBoolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public final Context A0C;
    public final ConnectivityManager.NetworkCallback A0D;
    public final ConnectivityManager A0E;
    public final C0SN A0F;
    public final C4EB A0G;
    public final C17340kF A0H;
    public final C17340kF A0I;
    public final C17340kF A0J;
    public final C17340kF A0K;
    public final C32081Xy A0L;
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
    public final C273418w A0W;
    public final C273418w A0X;
    public final C273418w A0Y;
    public final C273418w A0Z;
    public final C273418w A0a;
    public final C273418w A0b;
    public final C273418w A0c;
    public final C273418w A0d;
    public final C273418w A0e;
    public final C32011Xq A0f;
    public final C4GU A0g;
    public final C1YJ A0h;
    public final C1YM A0i;
    public final C1YL A0j;
    public final C32001Xo A0k;
    public final C1YG A0l;
    public final C1YF A0m;
    public final InterfaceC55938Rsp A0n;
    public final InterfaceC76543fW A0o;
    public final C4G6 A0p;
    public final C4G6 A0q;
    public final C4G6 A0r;
    public final Object A0s;
    public final Runnable A0t;
    public final Map A0u;
    public final Set A0v;
    public final ConcurrentMap A0w;
    public final ConcurrentMap A0x;
    public final AtomicBoolean A0y;
    public final boolean A0z;
    public final Context A10;
    public final C273418w A11;
    public final C273418w A12;
    public final C273418w A13;
    public final C273418w A14;
    public final C273418w A15;
    public final C31991Xn A16;
    public volatile boolean A17;

    public DefaultPresenceManager() {
        InterfaceC76543fW interfaceC76543fW;
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        this.A0C = contextA00;
        Context contextA002 = FbInjector.A00();
        C24750yX.A0C(contextA002);
        this.A10 = contextA002;
        this.A0Q = C27791Ba.A00(contextA002, 65619);
        this.A11 = C273518x.A00(16424);
        this.A0P = C273518x.A00(16397);
        this.A0c = C273518x.A00(16398);
        this.A13 = C273518x.A00(83206);
        this.A0M = C273518x.A00(131160);
        this.A0b = C273518x.A00(16426);
        this.A0X = C273518x.A00(68944);
        this.A0S = C273318u.A00(66272);
        this.A0O = C273518x.A00(32777);
        this.A0e = C273318u.A00(66147);
        this.A0R = C273518x.A00(131142);
        this.A0Z = C273518x.A00(131141);
        this.A0V = C273518x.A00(67398);
        this.A0W = C273518x.A00(131335);
        this.A14 = C273518x.A00(67273);
        this.A0a = C27791Ba.A00(contextA002, 65901);
        this.A0d = C273518x.A00(82418);
        this.A0Y = C273518x.A00(67562);
        this.A0U = C273518x.A00(67561);
        this.A12 = C273518x.A00(68423);
        this.A0N = C273518x.A00(67028);
        this.A0T = C273518x.A00(67656);
        this.A16 = (C31991Xn) C272118f.A01(68262);
        this.A15 = C273318u.A00(65552);
        this.A0k = new C32001Xo();
        this.A0p = new HashMultimap();
        this.A0q = new HashMultimap();
        this.A0r = new HashMultimap();
        this.A0w = new ConcurrentHashMap();
        this.A0x = new ConcurrentHashMap();
        Map mapSynchronizedMap = Collections.synchronizedMap(new HashMap());
        C24750yX.A0C(mapSynchronizedMap);
        this.A0u = mapSynchronizedMap;
        this.A0J = new C17340kF(10);
        this.A0H = new C17340kF(20);
        this.A0K = new C17340kF(25);
        this.A0I = new C17340kF(10);
        Set setNewSetFromMap = Collections.newSetFromMap(new WeakHashMap());
        C24750yX.A0C(setNewSetFromMap);
        this.A0v = setNewSetFromMap;
        this.A0s = new Object();
        this.A0F = new C0SN(0);
        C32011Xq c32011Xq = (C32011Xq) C272118f.A01(66952);
        this.A0f = c32011Xq;
        boolean z = c32011Xq.A00.A7L;
        this.A0z = z;
        this.A0n = z ? new C3T5() : new C32021Xr();
        this.A0L = new C32081Xy("DefaultPresenceManagerThread");
        this.A05 = new AtomicBoolean(false);
        this.A00 = EnumC32091Xz.A03;
        this.A01 = EnumC32091Xz.A05;
        C1Y1 c1y1A06 = A06(this);
        synchronized (c1y1A06) {
            interfaceC76543fW = c1y1A06.A00;
            if (interfaceC76543fW == null) {
                Integer numA00 = c1y1A06.A00();
                interfaceC76543fW = numA00 == C0RG.A00 ? (C1Y3) AbstractC272018e.A05(67275) : numA00 == C0RG.A0Y ? (C77703jG) C272118f.A01(67274) : (C97324h3) C272118f.A01(67271);
                c1y1A06.A00 = interfaceC76543fW;
            }
        }
        if (interfaceC76543fW == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.A0o = interfaceC76543fW;
        FbUserSession fbUserSession = C19p.A07;
        this.A0m = new C1YF((C1Y6) C1Y5.A00("com_facebook_presence_plugins_interfaces_presenceupdate_PresenceUpdateInterfaceSpec", "All", new Object[]{contextA00, C1BN.A06(A00(this))}));
        this.A0l = C1YG.A00(contextA00, C1BN.A06(A00(this)));
        this.A0h = new C1YJ();
        this.A0g = new C63152tP(this, 5);
        this.A0t = new Runnable() { // from class: X.1YK
            public static final String __redex_internal_original_name = "DefaultPresenceManager$disableGenericPresenceRunnable$1";

            public C1YK() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                DefaultPresenceManager defaultPresenceManager = this.A00;
                defaultPresenceManager.A04 = null;
                DefaultPresenceManager.A02(defaultPresenceManager).A02("DefaultPresenceManager", "DisableGenericPresenceRunnable.run()", C18N.A1Z());
                if (defaultPresenceManager.A0o.AE8(C0RG.A15)) {
                    defaultPresenceManager.A0Y(EnumC32091Xz.A05);
                    DefaultPresenceManager.A0H(defaultPresenceManager);
                    DefaultPresenceManager.A0N(defaultPresenceManager, true);
                }
            }
        };
        C1Dq c1Dq = new C1Dq((C4DX) ((C49Y) this.A0Q.A00.get()));
        c1Dq.A05(new C63292tg(this, 2), "com.facebook.orca.contacts.CONTACTS_UPLOAD_STATE_CHANGED");
        c1Dq.A05(new C63292tg(this, 3), "com.facebook.contacts.ACTION_CONTACT_SYNC_PROGRESS");
        c1Dq.A05(new C63292tg(this, 4), "com.facebook.contacts.ACTION_CONTACT_ADDED");
        c1Dq.A05(new C62222rs(this, 17), "com.facebook.push.mqtt.ACTION_CHANNEL_STATE_CHANGED");
        c1Dq.A05(new C62222rs(this, 18), "com.facebook.presence.ACTION_PUSH_RECEIVED");
        c1Dq.A05(new C62222rs(this, 19), "com.facebook.presence.ACTION_OTHER_USER_TYPING_CHANGED");
        c1Dq.A05(new C63292tg(this, 5), "com.facebook.presence.ACTION_PRESENCE_RECEIVED");
        c1Dq.A05(new C62222rs(this, 20), "com.facebook.presence.ACTION_PUSH_STATE_RECEIVED");
        this.A0G = c1Dq.A02();
        this.A0j = new C1YL(this);
        this.A0D = new C62472sH(this, 2);
        Object systemService = contextA00.getSystemService("connectivity");
        this.A0E = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
        this.A0y = new AtomicBoolean(false);
        ((C29561Jx) C272118f.A01(67657)).A00.add(this);
        this.A0i = new C1YM(this);
    }

    public static final InterfaceC90234Iy A00(DefaultPresenceManager defaultPresenceManager) {
        return (InterfaceC90234Iy) defaultPresenceManager.A15.A00.get();
    }

    public static final C1CI A01(DefaultPresenceManager defaultPresenceManager) {
        return (C1CI) defaultPresenceManager.A11.A00.get();
    }

    public static final AnonymousClass214 A02(DefaultPresenceManager defaultPresenceManager) {
        FbUserSession fbUserSession = C19p.A07;
        return (AnonymousClass214) AbstractC29061Hl.A06(C1BN.A06(A00(defaultPresenceManager)), 66117);
    }

    public static final C51262Oq A03(DefaultPresenceManager defaultPresenceManager, UserKey userKey) {
        if (userKey == null) {
            return new C51262Oq();
        }
        ConcurrentMap concurrentMap = defaultPresenceManager.A0x;
        C51262Oq c51262Oq = (C51262Oq) concurrentMap.get(userKey);
        if (c51262Oq == null) {
            c51262Oq = new C51262Oq();
            c51262Oq.A06 = userKey;
            C51262Oq c51262Oq2 = (C51262Oq) concurrentMap.putIfAbsent(userKey, c51262Oq);
            if (c51262Oq2 != null) {
                return c51262Oq2;
            }
        }
        return c51262Oq;
    }

    public static final C21G A04(DefaultPresenceManager defaultPresenceManager) {
        return (C21G) defaultPresenceManager.A12.A00.get();
    }

    public static final C31951Xi A05(DefaultPresenceManager defaultPresenceManager) {
        return (C31951Xi) defaultPresenceManager.A13.A00.get();
    }

    public static final C1Y1 A06(DefaultPresenceManager defaultPresenceManager) {
        return (C1Y1) defaultPresenceManager.A14.A00.get();
    }

    @NeverInline
    public static Integer A07(DefaultPresenceManager defaultPresenceManager) {
        return A06(defaultPresenceManager).A00();
    }

    public static final ArrayList A08(DefaultPresenceManager defaultPresenceManager, boolean z) {
        int i;
        C02M.A05("PresenceManager:getOnlineUsersInternal", -1129442344);
        ArrayList arrayList = new ArrayList();
        try {
            A02(defaultPresenceManager).A02("DefaultPresenceManager", "getOnlineUsersInternal maxUsers: %s", -1);
            if (A0U(defaultPresenceManager) || z) {
                UserKey userKey = (UserKey) defaultPresenceManager.A0S.A00.get();
                for (Map.Entry entry : defaultPresenceManager.A0x.entrySet()) {
                    UserKey userKey2 = (UserKey) entry.getKey();
                    C51262Oq c51262Oq = (C51262Oq) entry.getValue();
                    if (!C24750yX.areEqual(userKey2, userKey) && c51262Oq.A08) {
                        arrayList.add(userKey2);
                    }
                }
                i = -1434733408;
            } else {
                i = 434436752;
            }
            C02M.A00(i);
            return arrayList;
        } catch (Throwable th) {
            C02M.A00(506112493);
            throw th;
        }
    }

    public static final void A09(Intent intent, DefaultPresenceManager defaultPresenceManager) {
        C3B7 c3b7;
        C51262Oq c51262Oq;
        C0SN c0sn;
        C56K c56k;
        String str;
        if (defaultPresenceManager.A0R()) {
            return;
        }
        try {
            UserKey userKey = Build.VERSION.SDK_INT >= 33 ? (UserKey) intent.getParcelableExtra("extra_user_key", UserKey.class) : (UserKey) intent.getParcelableExtra("extra_user_key");
            int intExtra = intent.getIntExtra("extra_new_state", -1);
            if (intExtra != -1) {
                Integer numValueOf = Integer.valueOf(intExtra);
                ThreadKey threadKeyA00 = (ThreadKey) intent.getParcelableExtra("extra_thread_key");
                boolean z = threadKeyA00 != null && (threadKeyA00.A1L() || threadKeyA00.A1P() || threadKeyA00.A1H());
                C7TK c7tk = null;
                if (!z || threadKeyA00 == null || userKey == null) {
                    c3b7 = null;
                    c51262Oq = z ? new C51262Oq() : A03(defaultPresenceManager, userKey);
                } else {
                    c3b7 = new C3B7();
                    c3b7.A00 = threadKeyA00;
                    c3b7.A01 = userKey;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    Map map = defaultPresenceManager.A0u;
                    c51262Oq = (C51262Oq) map.get(c3b7);
                    if (c51262Oq == null) {
                        c51262Oq = new C51262Oq();
                        c51262Oq.A06 = c3b7.A01;
                        map.put(c3b7, c51262Oq);
                    }
                }
                boolean zA00 = AbstractC203559l0.A00(intExtra);
                if (threadKeyA00 == null && (userKey == null || (threadKeyA00 = C51S.A00((C51S) C273418w.A0D(defaultPresenceManager.A0a), userKey)) == null)) {
                    return;
                }
                TypingAttributionData typingAttributionData = (TypingAttributionData) intent.getParcelableExtra("extra_typing_attribution");
                MessagePlatformPersona messagePlatformPersona = (MessagePlatformPersona) intent.getParcelableExtra("extra_typing_persona_info");
                if (zA00) {
                    c7tk = new C7TK();
                    c7tk.A01 = typingAttributionData;
                    c7tk.A00 = messagePlatformPersona;
                    c7tk.A02 = numValueOf;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
                c51262Oq.A00(threadKeyA00, c7tk);
                if (typingAttributionData == null || (!(((str = typingAttributionData.A02) == null || str.length() == 0) && (str = typingAttributionData.A03) == null) && str.equals("CANCEL"))) {
                    if (zA00 && c51262Oq.A03 > 0) {
                        c51262Oq.A03 = C273418w.A00(defaultPresenceManager.A0M) / 1000;
                    }
                    if (ThreadKey.A0q(threadKeyA00) || ThreadKey.A0k(threadKeyA00) || threadKeyA00.A13()) {
                        A0L(defaultPresenceManager, userKey);
                        return;
                    }
                    if ((threadKeyA00.A1L() || threadKeyA00.A1P() || threadKeyA00.A1H()) && c3b7 != null) {
                        ThreadKey threadKey = c3b7.A00;
                        C4G6 c4g6 = defaultPresenceManager.A0r;
                        synchronized (c4g6) {
                            Collection collectionAWR = c4g6.AWR(threadKey);
                            c0sn = collectionAWR == null ? null : new C0SN(collectionAWR);
                        }
                        FbUserSession fbUserSessionA07 = C1BN.A07(defaultPresenceManager);
                        C51262Oq c51262Oq2 = (C51262Oq) defaultPresenceManager.A0u.get(c3b7);
                        if (c51262Oq2 == null) {
                            c56k = C56K.A08;
                            C24750yX.A0D(c56k);
                        } else {
                            c56k = new C56K(TriState.UNSET, c51262Oq2.A07, C0RG.A01, 0, 0L, 0L, -1L, false);
                        }
                        A0A(c0sn, fbUserSessionA07, c3b7, defaultPresenceManager, c56k, c3b7.A01);
                    }
                }
            }
        } catch (ClassCastException e) {
            C18960nH.A0H("DefaultPresenceManager", "ClassCastException when getting user key from intent", e);
        }
    }

    public static final void A0A(final C0SN c0sn, final FbUserSession fbUserSession, final C3B7 c3b7, final DefaultPresenceManager defaultPresenceManager, final C56K c56k, UserKey userKey) {
        Parcelable parcelable;
        C4G6 c4g6;
        final UserKey userKey2 = userKey;
        if (!A01(defaultPresenceManager).A0A() && A04(defaultPresenceManager).A03()) {
            A01(defaultPresenceManager).A06(new Runnable() { // from class: X.3aE
                public static final String __redex_internal_original_name = "DefaultPresenceManager$notifyListenersPresenceStateChanged$1";

                @Override // java.lang.Runnable
                public final void run() {
                    DefaultPresenceManager defaultPresenceManager2 = defaultPresenceManager;
                    FbUserSession fbUserSession2 = fbUserSession;
                    C0SN c0sn2 = c0sn;
                    UserKey userKey3 = userKey2;
                    DefaultPresenceManager.A0A(c0sn2, fbUserSession2, c3b7, defaultPresenceManager2, c56k, userKey3);
                }
            });
            return;
        }
        A01(defaultPresenceManager).A01();
        Iterator it = AbstractC29061Hl.A07(fbUserSession, 220).iterator();
        if (it.hasNext()) {
            it.next();
            throw AnonymousClass001.A0R("onStateChanged");
        }
        final C56O c56o = (C56O) AbstractC29061Hl.A06(fbUserSession, 69547);
        if (C272118f.A01(131141) == C02P.A0Q) {
            final long jNow = ((InterfaceC17960lN) defaultPresenceManager.A0M.A00.get()).now();
            ((Executor) defaultPresenceManager.A0P.A00.get()).execute(new Runnable() { // from class: X.56P
                public static final String __redex_internal_original_name = "DefaultPresenceManager$notifyListenersPresenceStateChanged$2";

                @Override // java.lang.Runnable
                public final void run() {
                    C56O c56o2 = c56o;
                    UserKey userKey3 = userKey2;
                    C56K c56k2 = c56k;
                    long j = jNow;
                    C24750yX.A0G(userKey3, 0);
                    C24750yX.A0G(c56k2, 1);
                    LinkedBlockingDeque linkedBlockingDeque = c56o2.A00;
                    if (linkedBlockingDeque != null) {
                        if (linkedBlockingDeque.size() > 500) {
                            linkedBlockingDeque.removeFirst();
                        }
                        StringBuilder sb = new StringBuilder();
                        sb.append(AnonymousClass216.A00(j));
                        sb.append(" user_id: ");
                        sb.append(userKey3.f3830id);
                        sb.append(' ');
                        sb.append(c56k2);
                        linkedBlockingDeque.add(sb.toString());
                    }
                }
            });
        }
        if (c0sn != null) {
            int size = c0sn.size() - 1;
            boolean z = false;
            if (size >= 0) {
                while (true) {
                    int i = size - 1;
                    if (!((AbstractC89004Da) c0sn.A02[size]).A00(c56k, userKey2)) {
                        c0sn.A01(size);
                        z = true;
                    }
                    if (i < 0) {
                        break;
                    } else {
                        size = i;
                    }
                }
                if (z) {
                    if (c3b7 == null) {
                        C4G6 c4g62 = defaultPresenceManager.A0p;
                        c4g6 = c4g62;
                        parcelable = userKey2;
                        synchronized (c4g62) {
                        }
                    } else {
                        C4G6 c4g63 = defaultPresenceManager.A0r;
                        synchronized (c4g63) {
                            c4g6 = c4g63;
                            parcelable = c3b7.A00;
                        }
                    }
                    c4g6.CqK(c0sn, parcelable);
                }
            }
        }
    }

    public static final void A0B(FbUserSession fbUserSession, DefaultPresenceManager defaultPresenceManager) {
        if (defaultPresenceManager.A0o.BU8(fbUserSession, defaultPresenceManager.A0i)) {
            synchronized (defaultPresenceManager) {
                defaultPresenceManager.A0Y(EnumC32091Xz.A07);
            }
            defaultPresenceManager.A0X();
        }
    }

    public static final void A0C(FbUserSession fbUserSession, DefaultPresenceManager defaultPresenceManager) {
        Set set = defaultPresenceManager.A0v;
        if (set.isEmpty() && defaultPresenceManager.A09) {
            A0O(defaultPresenceManager, true);
            defaultPresenceManager.A09 = false;
        } else if (set.isEmpty() || defaultPresenceManager.A09) {
            A02(defaultPresenceManager).A02("DefaultPresenceManager", "No need to update GenericPresenceSubscription (/t_p)", new Object[0]);
        } else {
            A0S(fbUserSession, defaultPresenceManager);
            defaultPresenceManager.A09 = (((C473626j) defaultPresenceManager.A0Y.A00.get()).A00() || A0T(defaultPresenceManager)) ? false : true;
        }
    }

    public static final void A0D(FbUserSession fbUserSession, DefaultPresenceManager defaultPresenceManager) {
        C31951Xi c31951XiA05 = A05(defaultPresenceManager);
        long jAxM = C31951Xi.A00(c31951XiA05).AxM(C31951Xi.A01(c31951XiA05).A04, 0L);
        if (A05(defaultPresenceManager).A07() || jAxM == 0) {
            return;
        }
        ((C27594CyF) C273418w.A0D(defaultPresenceManager.A0d)).A01(fbUserSession, jAxM);
    }

    public static final void A0E(FbUserSession fbUserSession, DefaultPresenceManager defaultPresenceManager, ImmutableList immutableList, boolean z) {
        C02M.A05("DefaultPresenceManager.onPresenceReceivedInternal", 1261355207);
        try {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                C4GG it = immutableList.iterator();
                C24750yX.A0C(it);
                while (it.hasNext()) {
                    PresenceItem presenceItem = (PresenceItem) it.next();
                    UserKey userKey = presenceItem.A02;
                    C51262Oq c51262OqA03 = A03(defaultPresenceManager, userKey);
                    c51262OqA03.A08 = presenceItem.A07;
                    c51262OqA03.A00 = presenceItem.A00;
                    c51262OqA03.A03 = presenceItem.A01;
                    Long l = presenceItem.A03;
                    c51262OqA03.A01 = l != null ? l.longValue() : 0L;
                    Long l2 = presenceItem.A04;
                    c51262OqA03.A02 = l2 != null ? l2.longValue() : 0L;
                    c51262OqA03.A04 = jCurrentTimeMillis;
                    A0L(defaultPresenceManager, userKey);
                    C32001Xo c32001Xo = defaultPresenceManager.A0k;
                    UserKey userKey2 = c51262OqA03.A06;
                    C24750yX.A0B(userKey2);
                    Long l3 = (Long) c32001Xo.A01.get(userKey2);
                    if (l3 != null) {
                        A0K(defaultPresenceManager, l3.longValue());
                    }
                }
                A0N(defaultPresenceManager, z);
                if (!A04(defaultPresenceManager).A02()) {
                    A0C(fbUserSession, defaultPresenceManager);
                }
                C02M.A00(-7471360);
                C02M.A00(1131620710);
            } catch (Throwable th) {
                C02M.A00(-820424099);
                throw th;
            }
        } catch (Throwable th2) {
            C02M.A00(-1787389025);
            throw th2;
        }
    }

    public static final void A0F(final InterfaceC88694Bl interfaceC88694Bl, DefaultPresenceManager defaultPresenceManager) {
        if (A01(defaultPresenceManager).A0A()) {
            interfaceC88694Bl.Ch7();
        } else {
            A01(defaultPresenceManager).A06(new Runnable() { // from class: X.3X9
                public static final String __redex_internal_original_name = "DefaultPresenceManager$runOnUIOrExplicitLock$1";

                @Override // java.lang.Runnable
                public final void run() {
                    interfaceC88694Bl.Ch7();
                }
            });
        }
    }

    public static final void A0G(DefaultPresenceManager defaultPresenceManager) {
        A02(defaultPresenceManager).A02("DefaultPresenceManager", "Clearing all presence cache", new Object[0]);
        for (C51262Oq c51262Oq : defaultPresenceManager.A0x.values()) {
            C24750yX.A0F(c51262Oq);
            defaultPresenceManager.A0P(c51262Oq);
        }
    }

    public static final void A0H(DefaultPresenceManager defaultPresenceManager) {
        A02(defaultPresenceManager).A02("DefaultPresenceManager", "Clearing generic presence cache", C18N.A1Z());
        C17340kF.A00(defaultPresenceManager.A0H, -1);
        C17340kF.A00(defaultPresenceManager.A0K, -1);
        C0SN c0sn = defaultPresenceManager.A0F;
        synchronized (c0sn) {
            Iterator itA0u = C18O.A0u(defaultPresenceManager.A0x);
            while (itA0u.hasNext()) {
                C51262Oq c51262Oq = (C51262Oq) itA0u.next();
                if (!c0sn.contains(c51262Oq.A06)) {
                    defaultPresenceManager.A0P(c51262Oq);
                }
            }
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r2v0 com.facebook.presence.DefaultPresenceManager) */
    public static final synchronized void A0I(DefaultPresenceManager defaultPresenceManager) {
        synchronized (defaultPresenceManager) {
            defaultPresenceManager.A0A = false;
            if (defaultPresenceManager.A0B) {
                defaultPresenceManager.A0B = false;
                defaultPresenceManager.ARs();
            }
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r3v0 com.facebook.presence.DefaultPresenceManager) */
    public static final synchronized void A0J(final DefaultPresenceManager defaultPresenceManager) {
        int i;
        synchronized (defaultPresenceManager) {
            C02M.A05("DefaultPresenceManager.startUnifiedPresenceSync", 692470317);
            try {
                if (defaultPresenceManager.A06) {
                    i = -1266150832;
                } else {
                    final FbUserSession fbUserSessionA07 = C1BN.A07(defaultPresenceManager);
                    C1I7 c1i7A0M = C18P.A0M();
                    c1i7A0M.A03("PresenceStartDataSync");
                    c1i7A0M.A03 = "Other";
                    c1i7A0M.A02(ServerW3CShippingAddressConstants.DEFAULT);
                    c1i7A0M.A01 = new Runnable() { // from class: X.3YT
                        public static final String __redex_internal_original_name = "DefaultPresenceManager$startUnifiedPresenceSync$task$1";

                        @Override // java.lang.Runnable
                        public final void run() {
                            DefaultPresenceManager defaultPresenceManager2 = defaultPresenceManager;
                            if (defaultPresenceManager2.A06) {
                                return;
                            }
                            C1YI c1yi = defaultPresenceManager2.A0l.A00.A00;
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = c1yi.A02;
                            c1ye.A05("presence.perflogging.PresencePerfLoggingInterfaceSpec", "markMsysSyncStart");
                            try {
                                if (C1YI.A00(c1yi)) {
                                    try {
                                        C18N.A1G(c1ye, "markMsysSyncStart", atomicIntegerA15);
                                        try {
                                            C31941Xh c31941XhA03 = AbstractC29061Hl.A03(c1yi);
                                            synchronized (c31941XhA03) {
                                                if (!c31941XhA03.A05) {
                                                    c31941XhA03.A05 = true;
                                                    C31941Xh.A01(c31941XhA03, "msys_sync_start", "msys_sync_start");
                                                }
                                            }
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        C18P.A18(c1ye);
                                        throw th;
                                    }
                                }
                                c1ye.A00();
                                C3B8 c3b8 = ((C46847MSr) AbstractC29061Hl.A06(fbUserSessionA07, 131333)).A00;
                                C1YL c1yl = defaultPresenceManager2.A0j;
                                C24750yX.A0G(c1yl, 4);
                                C02M.A05("MsysUnifiedPresenceClient.start", -1371748593);
                                try {
                                    c3b8.A01.A0A = c1yl;
                                    C02M.A05("MsysUnifiedPresenceClient.enableSync", -2101494075);
                                    try {
                                        MYL myl = c3b8.A01;
                                        C02M.A05("UnifiedPresenceMailboxImpl.enableSync", 856967940);
                                        try {
                                            AtomicBoolean atomicBoolean = myl.A0D;
                                            synchronized (atomicBoolean) {
                                                if (!atomicBoolean.get()) {
                                                    C46803MQr c46803MQr = myl.A07;
                                                    LCT lct = myl.A08;
                                                    C24750yX.A0G(lct, 0);
                                                    AbstractC45281yp.A00(lct, (C4GJ) C273418w.A0D(c46803MQr.A00));
                                                    atomicBoolean.set(true);
                                                }
                                            }
                                            myl.A00();
                                            C02M.A00(68279695);
                                            C02M.A00(-1096865610);
                                            C02M.A00(1793574789);
                                            defaultPresenceManager2.A06 = true;
                                        } catch (Throwable th2) {
                                            C02M.A00(-1187915362);
                                            throw th2;
                                        }
                                    } catch (Throwable th3) {
                                        C02M.A00(-1249085976);
                                        throw th3;
                                    }
                                } catch (Throwable th4) {
                                    C02M.A00(1547391874);
                                    throw th4;
                                }
                            } catch (Throwable th5) {
                                c1ye.A00();
                                throw th5;
                            }
                        }
                    };
                    C273418w.A0F(c1i7A0M.A01(), defaultPresenceManager.A0N);
                    i = -666742048;
                }
                C02M.A00(i);
            } catch (Throwable th) {
                C02M.A00(135378538);
                throw th;
            }
        }
    }

    public static final void A0K(final DefaultPresenceManager defaultPresenceManager, final long j) {
        C0SN c0sn;
        if (!A01(defaultPresenceManager).A0A() && A04(defaultPresenceManager).A03()) {
            A01(defaultPresenceManager).A06(new Runnable() { // from class: X.3YR
                public static final String __redex_internal_original_name = "DefaultPresenceManager$notifyClientPkStateChanged$1";

                @Override // java.lang.Runnable
                public final void run() {
                    DefaultPresenceManager.A0K(this.A01, j);
                }
            });
            return;
        }
        C4G6 c4g6 = defaultPresenceManager.A0q;
        synchronized (c4g6) {
            Collection collectionAWR = c4g6.AWR(Long.valueOf(j));
            c0sn = collectionAWR == null ? null : new C0SN(collectionAWR);
        }
        if (c0sn != null) {
            Iterator it = c0sn.iterator();
            while (it.hasNext()) {
                final C5OL c5ol = ((C145516qp) it.next()).A00;
                c5ol.A04.execute(new Runnable() { // from class: X.803
                    public static final String __redex_internal_original_name = "ClientPkPresenceDataSource$presenceChangeListener$1$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C5OL c5ol2 = c5ol;
                        c5ol2.A09(c5ol2.A0C());
                    }
                });
            }
        }
    }

    public static final void A0L(DefaultPresenceManager defaultPresenceManager, UserKey userKey) {
        C0SN c0sn;
        C56K c56kB6u = defaultPresenceManager.B6u(userKey, -1);
        C4G6 c4g6 = defaultPresenceManager.A0p;
        synchronized (c4g6) {
            Collection collectionAWR = c4g6.AWR(userKey);
            c0sn = collectionAWR == null ? null : new C0SN(collectionAWR);
        }
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(A00(defaultPresenceManager));
        if (userKey != null) {
            A0A(c0sn, fbUserSessionA06, null, defaultPresenceManager, c56kB6u, userKey);
        }
    }

    public static final void A0M(final DefaultPresenceManager defaultPresenceManager, final List list) {
        int i;
        C02M.A05("DefaultPresenceManager.requestOnDemandSync", -693026185);
        try {
            if (list.isEmpty()) {
                i = -706027725;
            } else {
                final FbUserSession fbUserSessionA07 = C1BN.A07(defaultPresenceManager);
                C1I7 c1i7A0M = C18P.A0M();
                c1i7A0M.A03("PresenceOnDemandFetch");
                c1i7A0M.A03 = "Other";
                c1i7A0M.A02(ServerW3CShippingAddressConstants.DEFAULT);
                c1i7A0M.A01 = new Runnable() { // from class: X.3ZH
                    public static final String __redex_internal_original_name = "DefaultPresenceManager$requestOnDemandSync$task$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C3B8 c3b8 = ((C46847MSr) AbstractC29061Hl.A06(fbUserSessionA07, 131333)).A00;
                        List list2 = list;
                        C02M.A05("MsysUnifiedPresenceClient.requestOnDemandSync", -590114863);
                        try {
                            MYL myl = c3b8.A01;
                            C02M.A05("UnifiedPresenceMailboxImpl.onDemandFetchPresence", -1660796616);
                            try {
                                myl.A0B.A01(new MailboxCallback() { // from class: X.3Ss
                                    @Override // com.facebook.msys.mca.MailboxCallback
                                    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
                                    }
                                }, myl.A09, list2);
                                C02M.A00(-681137818);
                                C02M.A00(1506024610);
                            } catch (Throwable th) {
                                C02M.A00(-59296511);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            C02M.A00(-1110826802);
                            throw th2;
                        }
                    }
                };
                C273418w.A0F(c1i7A0M.A01(), defaultPresenceManager.A0N);
                i = -556866685;
            }
            C02M.A00(i);
        } catch (Throwable th) {
            C02M.A00(461406920);
            throw th;
        }
    }

    public static final void A0N(final DefaultPresenceManager defaultPresenceManager, final boolean z) {
        C0SN c0sn;
        C0SN c0sn2;
        if (!A01(defaultPresenceManager).A0A() && A04(defaultPresenceManager).A03()) {
            A01(defaultPresenceManager).A06(new Runnable() { // from class: X.3YS
                public static final String __redex_internal_original_name = "DefaultPresenceManager$notifyListeners$1";

                @Override // java.lang.Runnable
                public final void run() {
                    DefaultPresenceManager.A0N(this.A00, z);
                }
            });
            return;
        }
        try {
            C02M.A05("PresenceManager:notifyListeners", 1972291570);
            A02(defaultPresenceManager).A02("DefaultPresenceManager", "notifyListeners() fullList = %b", Boolean.valueOf(z));
            if (z) {
                C4G6 c4g6 = defaultPresenceManager.A0p;
                synchronized (c4g6) {
                    c0sn = new C0SN(c4g6.Bd1());
                }
                int size = c0sn.size();
                for (int i = 0; i < size; i++) {
                    A0L(defaultPresenceManager, (UserKey) c0sn.A02[i]);
                }
                C4G6 c4g62 = defaultPresenceManager.A0q;
                synchronized (c4g62) {
                    c0sn2 = new C0SN(c4g62.Bd1());
                }
                int size2 = c0sn2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    A0K(defaultPresenceManager, ((Number) c0sn2.A02[i2]).longValue());
                }
            }
            Iterator it = defaultPresenceManager.A0w.keySet().iterator();
            while (it.hasNext()) {
                ((AbstractC882749i) it.next()).A02();
            }
            C02M.A00(2003854774);
        } catch (Throwable th) {
            C02M.A00(-892563030);
            throw th;
        }
    }

    public static final void A0O(DefaultPresenceManager defaultPresenceManager, boolean z) {
        A02(defaultPresenceManager).A02("DefaultPresenceManager", "Scheduling removal of GenericPresenceSubscription (/t_p)", new Object[0]);
        A01(defaultPresenceManager).A01();
        ScheduledFuture scheduledFuture = defaultPresenceManager.A04;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            defaultPresenceManager.A04 = null;
        }
        if (z) {
            defaultPresenceManager.A04 = ((ScheduledExecutorService) defaultPresenceManager.A0b.A00.get()).schedule(defaultPresenceManager.A0t, 300L, TimeUnit.SECONDS);
        } else {
            defaultPresenceManager.A0t.run();
        }
    }

    private final void A0P(C51262Oq c51262Oq) {
        boolean z = c51262Oq.A08;
        c51262Oq.A08 = false;
        synchronized (c51262Oq) {
            c51262Oq.A07 = RegularImmutableMap.A03;
        }
        c51262Oq.A00 = 0;
        c51262Oq.A03 = -1L;
        if (z) {
            Iterator it = AbstractC29061Hl.A07(C1BN.A07(this), 220).iterator();
            if (it.hasNext()) {
                it.next();
                throw AnonymousClass001.A0R("onStateChanged");
            }
        }
    }

    private final void A0Q(boolean z) {
        FbUserSession fbUserSessionA07 = C1BN.A07(this);
        Integer num = z ? C0RG.A01 : C0RG.A00;
        C3B8 c3b8 = ((C46847MSr) AbstractC29061Hl.A06(fbUserSessionA07, 131333)).A00;
        C24750yX.A0G(num, 0);
        boolean zA1W = C18O.A1W(num, C0RG.A01);
        MYL myl = c3b8.A01;
        C02M.A05("UnifiedPresenceMailboxImpl.reportUserStatus", -170914369);
        try {
            C2OJ c2oj = myl.A0B;
            C08310Eq c08310EqA00 = C08310Eq.A00();
            if (Boolean.valueOf(zA1W) != null) {
                String strA04 = zA1W ? c08310EqA00.A04(false) : c08310EqA00.A03(false);
                if (strA04 != null) {
                    c2oj.A00(new C71973Si(1, myl, zA1W), myl.A09, strA04, zA1W ? 1 : 0);
                    C02M.A00(131635081);
                    ((C58162j1) C273418w.A0D(c3b8.A00.A00)).A04(C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A05(65552)), zA1W);
                    return;
                }
            }
            throw AnonymousClass001.A0O();
        } catch (Throwable th) {
            C02M.A00(-806926963);
            throw th;
        }
    }

    private final boolean A0R() {
        if (this.A0Z.A00.get() == C02P.A0X) {
            return true;
        }
        Boolean bool = this.A02;
        if (bool == null) {
            bool = (Boolean) AbstractC272018e.A05(98344);
            this.A02 = bool;
        }
        return bool.booleanValue();
    }

    public static final boolean A0S(FbUserSession fbUserSession, DefaultPresenceManager defaultPresenceManager) {
        A02(defaultPresenceManager).A02("DefaultPresenceManager", "Adding GenericPresenceSubscription (/t_p)", new Object[0]);
        C1YI c1yi = defaultPresenceManager.A0l.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c1yi.A02;
        c1ye.A05("presence.perflogging.PresencePerfLoggingInterfaceSpec", "markMQTTStartConnecting");
        try {
            if (C1YI.A00(c1yi)) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.presence.inboxperf.perflogging.PresencePerfLoggingImplementation", "markMQTTStartConnecting");
                try {
                    try {
                        C31941Xh c31941Xh = (C31941Xh) AbstractC29061Hl.A06(c1yi.A00.A00, 67406);
                        synchronized (c31941Xh) {
                            C31941Xh.A01(c31941Xh, "mqtt_connect_start", "mqtt_connect_start");
                        }
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            }
            c1ye.A00();
            if (A0T(defaultPresenceManager)) {
                return false;
            }
            A01(defaultPresenceManager).A01();
            ScheduledFuture scheduledFuture = defaultPresenceManager.A04;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
                defaultPresenceManager.A04 = null;
            }
            A0B(fbUserSession, defaultPresenceManager);
            return true;
        } catch (Throwable th2) {
            c1ye.A00();
            throw th2;
        }
    }

    public static final boolean A0T(DefaultPresenceManager defaultPresenceManager) {
        return !A05(defaultPresenceManager).A07() && ((MobileConfigUnsafeContext) defaultPresenceManager.A0f.A02).Ac4(72341195023522425L);
    }

    public static final boolean A0U(DefaultPresenceManager defaultPresenceManager) {
        return !((C1YA) defaultPresenceManager.A0T.A00.get()).A00() && defaultPresenceManager.BZJ();
    }

    private final boolean A0V(UserKey userKey) {
        if (userKey == null) {
            return false;
        }
        if (((Boolean) this.A0R.A00.get()).booleanValue()) {
            C273418w.A0G(this.A0e);
        }
        return A0U(this);
    }

    public static final boolean A0W(UserKey userKey, UserKey userKey2, Set set) {
        if (userKey.type != EnumC27841Bf.FACEBOOK) {
            return false;
        }
        String str = userKey.f3830id;
        C24750yX.A0C(str);
        return (set.contains(str) || str.equals(userKey2 != null ? userKey2.f3830id : null)) ? false : true;
    }

    public synchronized void A0X() {
        if (!A0T(this) && this.A0o.isConnectedOrConnecting() && !A04(this).A02()) {
            if (this.A08) {
                this.A07 = true;
            } else {
                this.A08 = true;
                A02(this).A02("DefaultPresenceManager", "[presence] sendAdditionalContacts() - setPresenceFullListDownloadState(PresenceDownloadState.TP_WAITING_FOR_FULL_LIST) & sendAdditionalContacts()", new Object[0]);
                A0Y(EnumC32091Xz.A07);
                C0M4 c0m4 = this.A0X.A00;
                c0m4.get();
                ListenableFuture listenableFutureSubmit = (((C02P) C272118f.A01(131141)).ordinal() == 0 ? (AnonymousClass469) ((C83403u2) c0m4.get()).A00.A00.get() : (AnonymousClass469) C273418w.A0D(this.A0P)).submit(new Callable() { // from class: X.3u3
                    @Override // java.util.concurrent.Callable
                    public /* bridge */ /* synthetic */ Object call() {
                        int i;
                        String strA0e;
                        C62112rg c62112rgA00;
                        String str;
                        String strA0I;
                        String str2;
                        DefaultPresenceManager defaultPresenceManager = this.A00;
                        C02M.A05("DefaultPresenceManager.sendAdditionalContactsInternal", -859931531);
                        try {
                            DefaultPresenceManager.A01(defaultPresenceManager).A00();
                            try {
                                FbUserSession fbUserSession = C19p.A07;
                                FbUserSession fbUserSessionA06 = C1BN.A06(DefaultPresenceManager.A00(defaultPresenceManager));
                                C02M.A05("PresenceManager:sendAdditionalContactsInternal", -1174637093);
                                C17340kF c17340kF = defaultPresenceManager.A0J;
                                if (c17340kF.A01() == 0 && defaultPresenceManager.A0I.A01() == 0 && defaultPresenceManager.A0H.A01() == 0 && defaultPresenceManager.A0K.A01() == 0) {
                                    if (defaultPresenceManager.A17) {
                                        C02M.A00(907950023);
                                        i = 1546826478;
                                        C02M.A00(i);
                                        return C0Es.A00;
                                    }
                                    defaultPresenceManager.A17 = true;
                                } else {
                                    defaultPresenceManager.A17 = false;
                                }
                                ArrayList arrayList = new ArrayList();
                                C0SN c0sn = defaultPresenceManager.A0F;
                                synchronized (c0sn) {
                                    C0SN c0sn2 = new C0SN(0);
                                    c0sn.clear();
                                    Iterator it = c17340kF.A06().keySet().iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            UserKey userKey = (UserKey) it.next();
                                            if (userKey == null) {
                                                break;
                                            }
                                            if (DefaultPresenceManager.A0W(userKey, (UserKey) defaultPresenceManager.A0S.A00.get(), c0sn2)) {
                                                c0sn.add(userKey);
                                                String str3 = userKey.f3830id;
                                                C24750yX.A0C(str3);
                                                c0sn2.add(str3);
                                                String str4 = userKey.f3830id;
                                                C24750yX.A0C(str4);
                                                arrayList.add(Long.valueOf(Long.parseLong(str4)));
                                            }
                                        } else {
                                            for (UserKey userKey2 : defaultPresenceManager.A0I.A06().keySet()) {
                                                if (userKey2 != null) {
                                                    if (DefaultPresenceManager.A0W(userKey2, (UserKey) defaultPresenceManager.A0S.A00.get(), c0sn2)) {
                                                        c0sn.add(userKey2);
                                                        String str5 = userKey2.f3830id;
                                                        C24750yX.A0C(str5);
                                                        c0sn2.add(str5);
                                                        String str6 = userKey2.f3830id;
                                                        C24750yX.A0C(str6);
                                                        arrayList.add(Long.valueOf(Long.parseLong(str6)));
                                                    }
                                                }
                                            }
                                            for (UserKey userKey3 : defaultPresenceManager.A0H.A06().keySet()) {
                                                C24750yX.A0F(userKey3);
                                                if (DefaultPresenceManager.A0W(userKey3, (UserKey) C273418w.A0D(defaultPresenceManager.A0S), c0sn2)) {
                                                    c0sn.add(userKey3);
                                                    String str7 = userKey3.f3830id;
                                                    C24750yX.A0C(str7);
                                                    c0sn2.add(str7);
                                                    String str8 = userKey3.f3830id;
                                                    C24750yX.A0C(str8);
                                                    C18N.A1R(arrayList, Long.parseLong(str8));
                                                }
                                            }
                                            for (UserKey userKey4 : defaultPresenceManager.A0K.A06().keySet()) {
                                                C24750yX.A0F(userKey4);
                                                if (DefaultPresenceManager.A0W(userKey4, (UserKey) C273418w.A0D(defaultPresenceManager.A0S), c0sn2)) {
                                                    c0sn.add(userKey4);
                                                    String str9 = userKey4.f3830id;
                                                    C24750yX.A0C(str9);
                                                    c0sn2.add(str9);
                                                    String str10 = userKey4.f3830id;
                                                    C24750yX.A0C(str10);
                                                    C18N.A1R(arrayList, Long.parseLong(str10));
                                                }
                                            }
                                        }
                                    }
                                    C24750yX.A08();
                                    throw C0RU.createAndThrow();
                                }
                                if (DefaultPresenceManager.A04(defaultPresenceManager).A02()) {
                                    DefaultPresenceManager.A0M(defaultPresenceManager, arrayList);
                                } else {
                                    C83423u4 c83423u4 = (C83423u4) defaultPresenceManager.A0W.A00.get();
                                    Integer numA00 = DefaultPresenceManager.A06(defaultPresenceManager).A00();
                                    C24750yX.A0G(fbUserSessionA06, 0);
                                    Integer num = C0RG.A00;
                                    if (numA00 != num && numA00 != C0RG.A0Y) {
                                        C273418w.A0G(c83423u4.A00);
                                        String strA00 = AbstractC83433u5.A00(numA00);
                                        c62112rgA00 = C18O.A0A(AbstractC187008qz.A00(), "presence_bladerunner_migration_client");
                                        if (c62112rgA00.isSampled() && ((MobileConfigUnsafeContext) C1CO.A08()).Ac5(36314996459775296L, false)) {
                                            strA0e = C18O.A0e();
                                            c62112rgA00.A7f("event_id", strA0e);
                                            c62112rgA00.A7f("experiment_cohort", strA00);
                                            c62112rgA00.A6X("active_counts", -1L);
                                            c62112rgA00.A6X("recently_active_counts", -1L);
                                            strA0I = "ADDITIONAL_CONTACTS_REQUEST";
                                            str2 = TraceFieldType.AdhocEventName;
                                            c62112rgA00.A7f(str2, strA0I);
                                            c62112rgA00.Beo();
                                        }
                                        strA0e = "";
                                    } else if (numA00 == num) {
                                        C58162j1 c58162j1 = (C58162j1) c83423u4.A01.A00.get();
                                        String strA002 = AbstractC83433u5.A00(numA00);
                                        c62112rgA00 = C1NF.A00((C1NF) AbstractC187008qz.A00(), C1OD.A02, "msgr_presence_update");
                                        if (c62112rgA00.isSampled()) {
                                            c58162j1.A00.A00.get();
                                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313068019456559L)) {
                                                strA0e = C18O.A0e();
                                                switch (C0RG.A04.intValue()) {
                                                    case 6:
                                                        str = "batch_received";
                                                        break;
                                                    case 7:
                                                        str = "realtime_update_received";
                                                        break;
                                                    default:
                                                        str = "add_cont_req";
                                                        break;
                                                }
                                                c62112rgA00.A7f("event_type", str);
                                                c62112rgA00.A7f("client_request_id", strA0e);
                                                strA0I = AbstractC76803hP.A0I(strA002);
                                                str2 = "gateway";
                                                c62112rgA00.A7f(str2, strA0I);
                                                c62112rgA00.Beo();
                                            }
                                        }
                                        strA0e = "";
                                    } else {
                                        strA0e = "";
                                    }
                                    defaultPresenceManager.A0o.CrW(strA0e, arrayList);
                                }
                                C02M.A00(2114280601);
                                i = 367916084;
                                C02M.A00(i);
                                return C0Es.A00;
                            } catch (Throwable th) {
                                C02M.A00(294832925);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            C02M.A00(5267320);
                            throw th2;
                        }
                    }
                });
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
                FbUserSession fbUserSession = C19p.A07;
                C1E6.A0E(new C62932t1(C1BN.A06(interfaceC90234Iy), this, 5), listenableFutureSubmit, C1E5.A01);
            }
        }
    }

    public void A0Y(EnumC32091Xz enumC32091Xz) {
        this.A01 = enumC32091Xz;
        A02(this).A02("DefaultPresenceManager", "setPresenceFullListDownloadState(%s)", enumC32091Xz);
        this.A0h.A05 = enumC32091Xz;
    }

    @Override // p000X.C46M
    public void A64(Object obj) {
        if (((MobileConfigUnsafeContext) C31991Xn.A01(this.A16)).Ac4(72340009620082564L) && this.A0v.contains(obj)) {
            return;
        }
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        A0F(new InterfaceC88694Bl() { // from class: X.26L
            public final /* synthetic */ FbUserSession A00;
            public final /* synthetic */ DefaultPresenceManager A01;
            public final /* synthetic */ Object A02;

            public C26L(FbUserSession fbUserSession2, DefaultPresenceManager this, Object obj2) {
                defaultPresenceManager = this;
                obj = obj2;
                fbUserSession = fbUserSession2;
            }

            @Override // p000X.InterfaceC88694Bl
            public void Ch7() {
                DefaultPresenceManager defaultPresenceManager = defaultPresenceManager;
                AnonymousClass214 anonymousClass214A02 = DefaultPresenceManager.A02(defaultPresenceManager);
                Object obj2 = obj;
                anonymousClass214A02.A02("DefaultPresenceManager", "[presence] adding generic presence subscriber (%s)", obj2);
                if (DefaultPresenceManager.A06(defaultPresenceManager).A00() != C0RG.A0Y) {
                    if (DefaultPresenceManager.A04(defaultPresenceManager).A02()) {
                        DefaultPresenceManager.A0J(defaultPresenceManager);
                        return;
                    } else if (!((MobileConfigUnsafeContext) defaultPresenceManager.A0f.A02).Ac4(72341195023522425L)) {
                        defaultPresenceManager.A0v.add(obj2);
                        DefaultPresenceManager.A0C(fbUserSession, defaultPresenceManager);
                        return;
                    } else if (!DefaultPresenceManager.A0S(fbUserSession, defaultPresenceManager)) {
                        return;
                    }
                }
                defaultPresenceManager.A0v.add(obj2);
            }
        }, this);
    }

    @Override // p000X.C46M
    public void A6v(ThreadKey threadKey, AbstractC89004Da abstractC89004Da) {
        C4G6 c4g6 = this.A0r;
        synchronized (c4g6) {
            if (threadKey == null) {
                throw AnonymousClass001.A0O();
            }
            if (abstractC89004Da == null) {
                throw AnonymousClass001.A0O();
            }
            c4g6.Cjv(threadKey, abstractC89004Da);
        }
    }

    @Override // p000X.C46M
    public void A6w(AbstractC89004Da abstractC89004Da, UserKey userKey) {
        C4G6 c4g6 = this.A0p;
        synchronized (c4g6) {
            if (abstractC89004Da == null) {
                throw AnonymousClass001.A0O();
            }
            c4g6.Cjv(userKey, abstractC89004Da);
        }
    }

    @Override // p000X.C46M
    public void A7L(AbstractC882749i abstractC882749i) {
        A02(this).A02("DefaultPresenceManager", "addPresenceListener(listener=%s)", abstractC882749i);
        this.A0w.put(abstractC882749i, true);
    }

    @Override // p000X.C46M
    public void A7S(UserKey userKey) {
        if (userKey.equals(this.A0S.A00.get())) {
            return;
        }
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(A00(this));
        C271918d c271918d = new C271918d(148077);
        C51262Oq c51262Oq = (C51262Oq) this.A0x.get(userKey);
        if (A04(this).A02()) {
            if (c51262Oq != null && c51262Oq.A03 >= 0) {
                return;
            }
        } else if (this.A0Z.A00.get() == C02P.A0D) {
            c271918d.get();
            if (c51262Oq != null) {
                return;
            }
        }
        if (this.A0J.A05(userKey, userKey) == null && this.A0I.A03(userKey) == null) {
            if (!A04(this).A02()) {
                A0X();
                return;
            }
            try {
                String str = userKey.f3830id;
                C24750yX.A0C(str);
                List listAsList = Arrays.asList(C18O.A0c(str));
                C24750yX.A0C(listAsList);
                A0M(this, listAsList);
            } catch (NumberFormatException e) {
                C18960nH.A0H("DefaultPresenceManager", "User id format is not numeric. ", e);
            }
        }
    }

    @Override // p000X.C4H3
    public void AG0() {
        C1BN.A09();
        A02(this).A02("DefaultPresenceManager", "Clearing all additional contacts", C18N.A1Z());
        C0SN c0sn = this.A0F;
        synchronized (c0sn) {
            C17340kF.A00(this.A0J, -1);
            C17340kF.A00(this.A0I, -1);
            C17340kF.A00(this.A0H, -1);
            C17340kF.A00(this.A0K, -1);
            c0sn.clear();
        }
    }

    @Override // p000X.C46M
    public synchronized void ARs() {
        if (this.A0A) {
            this.A0B = true;
        } else {
            this.A0A = true;
            C1E6.A0E(new C62922t0(this, 6), ((AnonymousClass469) this.A0P.A00.get()).submit(new Runnable() { // from class: X.4rz
                public static final String __redex_internal_original_name = "DefaultPresenceManager$ensureUserDataLoaded$future$1";

                /* JADX WARN: Removed duplicated region for block: B:16:0x0086  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void run() {
                    boolean z;
                    DefaultPresenceManager defaultPresenceManager = this.A00;
                    DefaultPresenceManager.A01(defaultPresenceManager).A00();
                    C02M.A05("PresenceManager:loadFacebookUsers", 1227982081);
                    AnonymousClass033 anonymousClass033 = new AnonymousClass033(10);
                    try {
                        C478128n c478128n = (C478128n) ((C475527g) ((C103174s0) AbstractC29061Hl.A06(((C19p) C272118f.A01(66011)).A02(), 98457)).A00.A00.get()).A05.get();
                        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c478128n.mMailboxApiHandleMetaProvider.ARm(0);
                        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
                        if (!interfaceExecutorC879147rARm.CtE(new C30190ECh(c478128n, mailboxFutureImpl, 10))) {
                            mailboxFutureImpl.cancel(false);
                        }
                        try {
                            C103534sn c103534sn = (C103534sn) ((MailboxNullable) mailboxFutureImpl.get()).value;
                            ImmutableList.Builder builder = ImmutableList.builder();
                            if (c103534sn != null) {
                                for (int i = 0; i < c103534sn.mResultSet.getCount(); i++) {
                                    Integer nullableInteger = c103534sn.mResultSet.getNullableInteger(i, 2);
                                    if (nullableInteger != null) {
                                        z = true;
                                        if ((nullableInteger.intValue() & 134217728) == 0) {
                                            z = false;
                                        }
                                    }
                                    builder.add((Object) new C103544so(new UserKey(EnumC27841Bf.FACEBOOK, String.valueOf(c103534sn.mResultSet.getLong(i, 0))), c103534sn.mResultSet.getNullableLong(i, 3), z, c103534sn.mResultSet.getBoolean(i, 1)));
                                }
                            }
                            ImmutableList immutableListBuild = builder.build();
                            C24750yX.A0C(immutableListBuild);
                            C103554sp c103554sp = new C103554sp(immutableListBuild);
                            while (c103554sp.hasNext()) {
                                try {
                                    C103544so c103544so = (C103544so) c103554sp.next();
                                    UserKey userKey = c103544so.A00;
                                    C51262Oq c51262OqA03 = DefaultPresenceManager.A03(defaultPresenceManager, userKey);
                                    c51262OqA03.A09 = c103544so.A03;
                                    c51262OqA03.A05 = TriState.valueOf(c103544so.A02);
                                    Long l = c103544so.A01;
                                    if (l != null) {
                                        anonymousClass033.A0D(l.longValue(), userKey);
                                    }
                                } catch (Throwable th) {
                                    try {
                                        throw th;
                                    } catch (Throwable th2) {
                                        C0GM.A00(c103554sp, th);
                                        throw th2;
                                    }
                                }
                            }
                            C32001Xo c32001Xo = defaultPresenceManager.A0k;
                            ConcurrentMap concurrentMap = c32001Xo.A00;
                            concurrentMap.clear();
                            ConcurrentMap concurrentMap2 = c32001Xo.A01;
                            concurrentMap2.clear();
                            int iA01 = anonymousClass033.A01();
                            for (int i2 = 0; i2 < iA01; i2++) {
                                long jA03 = anonymousClass033.A03(i2);
                                Object objA05 = anonymousClass033.A05(i2);
                                if (objA05 != null) {
                                    Long lValueOf = Long.valueOf(jA03);
                                    concurrentMap.put(lValueOf, objA05);
                                    concurrentMap2.put(objA05, lValueOf);
                                }
                            }
                            C02M.A00(465839875);
                        } catch (InterruptedException | ExecutionException e) {
                        }
                    } catch (Throwable th3) {
                        C02M.A00(243101979);
                        throw th3;
                    }
                }
            }), (Executor) this.A0c.A00.get());
        }
    }

    @Override // p000X.C46M
    public Long AvK(UserKey userKey) {
        C51262Oq c51262Oq;
        if (!A0U(this) || (c51262Oq = (C51262Oq) this.A0x.get(userKey)) == null) {
            return null;
        }
        long j = c51262Oq.A03;
        if (j <= 0) {
            return null;
        }
        long j2 = j * 1000;
        if (Math.abs(((InterfaceC17960lN) this.A0M.A00.get()).now() - j2) > 15552000000L || A0R()) {
            return null;
        }
        return Long.valueOf(j2);
    }

    @Override // p000X.C46M
    public String AvL(Long l) {
        return ((C78543ks) this.A0O.A00.get()).A0U(C0RG.A0M, l != null ? l.longValue() : 0L);
    }

    @Override // p000X.C46M
    public ArrayList B3L() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return A08(this, false);
    }

    @Override // p000X.C46M
    public C56K B6u(UserKey userKey, int i) {
        Integer num;
        int i2;
        if (userKey == null) {
            C18960nH.A0G("DefaultPresenceManager", "userKey is null");
        } else {
            C51262Oq c51262Oq = (C51262Oq) this.A0x.get(userKey);
            if (c51262Oq != null) {
                if (!A0V(userKey) || (!c51262Oq.A08 && (i <= 0 || !DLV(userKey, i)))) {
                    num = C0RG.A01;
                    i2 = 0;
                } else {
                    num = C0RG.A00;
                    i2 = c51262Oq.A00;
                }
                return new C56K(c51262Oq.A05, c51262Oq.A07, num, i2, c51262Oq.A01, c51262Oq.A02, c51262Oq.A03 >= 0 ? TimeUnit.SECONDS.toMillis(c51262Oq.A03) : -1L, c51262Oq.A09);
            }
        }
        C56K c56k = C56K.A08;
        C24750yX.A0D(c56k);
        return c56k;
    }

    @Override // p000X.C46M
    public List B91(int i) {
        Long lAvK;
        if (!A0U(this)) {
            C17700kr c17700kr = C17700kr.A00;
            C24750yX.A0K(c17700kr, "null cannot be cast to non-null type kotlin.collections.Collection<com.facebook.user.model.UserKey>");
            return c17700kr;
        }
        ArrayList arrayList = new ArrayList();
        for (UserKey userKey : this.A0x.keySet()) {
            if (!C24750yX.areEqual(userKey, this.A0S.A00.get()) && (lAvK = AvK(userKey)) != null) {
                long jAbs = Math.abs(((InterfaceC17960lN) this.A0M.A00.get()).now() - lAvK.longValue());
                if (jAbs / 1000 >= 60 && jAbs <= i * 60000 && B6u(userKey, -1).A06 != C0RG.A00) {
                    C24750yX.A0F(userKey);
                    arrayList.add(userKey);
                }
            }
        }
        return arrayList;
    }

    @Override // p000X.C45X
    public String BEC() {
        return "DefaultPresenceManager";
    }

    @Override // p000X.C46M
    public boolean BZJ() {
        if (A0R()) {
            return false;
        }
        Boolean boolValueOf = this.A03;
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(A05(this).A07());
            this.A03 = boolValueOf;
            if (boolValueOf == null) {
                throw AnonymousClass001.A0O();
            }
        }
        return boolValueOf.booleanValue();
    }

    @Override // p000X.C46M
    public boolean BcN(UserKey userKey) throws NumberFormatException {
        long j;
        int i;
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolValueOf;
        if (userKey == null || userKey.f3830id == null || !A0V(userKey)) {
            return false;
        }
        if (userKey.type == EnumC27841Bf.FACEBOOK && !A04(this).A02()) {
            try {
                String str = userKey.f3830id;
                C24750yX.A0C(str);
                long j2 = Long.parseLong(str);
                FbUserSession fbUserSession = C19p.A07;
                C2Om c2Om = ((C51242On) AbstractC29061Hl.A06(C1BN.A06(A00(this)), 65607)).A00.A00;
                AtomicInteger atomicInteger = C1Y5.A04;
                atomicInteger.getAndIncrement();
                C1YE c1ye = c2Om.A05;
                c1ye.A05("presence.presenceread.PresenceReadInterfaceSpec", "getPresenceStateByContactId");
                try {
                    if (c2Om.A01 == null) {
                        try {
                            atomicInteger.getAndIncrement();
                            c1ye.A02("messaging.presence.msysreadpath.msyspresenceread.MsysPresenceReadImplementation");
                            try {
                                Boolean boolBZU = c2Om.A04.BZU("com.facebook.messaging.presence.plugins.msysreadpath.MsysReadPathKillSwitch");
                                if (boolBZU != null) {
                                    zBooleanValue = boolBZU.booleanValue();
                                } else {
                                    int i2 = C1Y5.A00;
                                    int i3 = AbstractC51252Oo.A00;
                                    if (i3 != i2 || (bool = AbstractC51252Oo.A01) == null) {
                                        if (AbstractC51252Oo.A01 == null || i3 != i2) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A03("messaging.presence.msysreadpath.MsysReadPathKillSwitch");
                                            try {
                                                try {
                                                    C272118f.A01(67424);
                                                    AbstractC51252Oo.A01 = true;
                                                    AbstractC51252Oo.A00 = i2;
                                                } catch (Exception e) {
                                                    throw e;
                                                }
                                            } finally {
                                                c1ye.A01();
                                            }
                                        }
                                        zBooleanValue = AbstractC51252Oo.A01.booleanValue();
                                    } else {
                                        zBooleanValue = bool.booleanValue();
                                    }
                                }
                                if (zBooleanValue) {
                                    c2Om.A00 = new MsysPresenceReadImplementation(c2Om.A03, c2Om.A02);
                                    obj = C1Y5.A02;
                                } else {
                                    obj = C1Y5.A03;
                                }
                                c2Om.A01 = obj;
                                long j3 = c1ye.A00;
                                if (Systrace.A0F(j3)) {
                                    C0CT.A00(j3, -1763805368);
                                }
                            } catch (Exception e2) {
                                c2Om.A01 = C1Y5.A03;
                                throw e2;
                            }
                        } catch (Throwable th) {
                            th = th;
                            j = c1ye.A00;
                            if (!Systrace.A0F(j)) {
                                throw th;
                            }
                            i = -1763805368;
                            C0CT.A00(j, i);
                            throw th;
                        }
                    }
                    if (c2Om.A01 != C1Y5.A03) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.presence.msysreadpath.msyspresenceread.MsysPresenceReadImplementation", "getPresenceStateByContactId");
                        try {
                            try {
                                Integer num = (Integer) ((C2OI) c2Om.A00.A00.A00.get()).A00.get(Long.valueOf(j2));
                                if (num == null) {
                                    boolValueOf = null;
                                } else {
                                    boolValueOf = Boolean.valueOf(num.intValue() == 2);
                                }
                                long j4 = c1ye.A00;
                                if (Systrace.A0F(j4)) {
                                    C0CT.A00(j4, 820237276);
                                }
                                if (boolValueOf != null) {
                                    return boolValueOf.booleanValue();
                                }
                            } catch (Exception e3) {
                                throw e3;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            j = c1ye.A00;
                            if (!Systrace.A0F(j)) {
                                throw th;
                            }
                            i = 820237276;
                            C0CT.A00(j, i);
                            throw th;
                        }
                    } else {
                        c1ye.A00();
                    }
                } finally {
                    c1ye.A00();
                }
            } catch (NumberFormatException unused) {
            }
        }
        C51262Oq c51262Oq = (C51262Oq) this.A0x.get(userKey);
        return c51262Oq != null && c51262Oq.A08;
    }

    @Override // p000X.C46M
    public void Col(Object obj) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        A0F(new InterfaceC88694Bl() { // from class: X.5im
            public final /* synthetic */ FbUserSession A00;
            public final /* synthetic */ DefaultPresenceManager A01;
            public final /* synthetic */ Object A02;

            public C118885im(FbUserSession fbUserSession2, DefaultPresenceManager this, Object obj2) {
                defaultPresenceManager = this;
                obj = obj2;
                fbUserSession = fbUserSession2;
            }

            @Override // p000X.InterfaceC88694Bl
            public void Ch7() {
                DefaultPresenceManager defaultPresenceManager = defaultPresenceManager;
                AnonymousClass214 anonymousClass214A02 = DefaultPresenceManager.A02(defaultPresenceManager);
                Object obj2 = obj;
                anonymousClass214A02.A02("DefaultPresenceManager", "[presence] removing generic presence subscriber (%s)", obj2);
                if (DefaultPresenceManager.A06(defaultPresenceManager).A00() == C0RG.A0Y) {
                    defaultPresenceManager.A0v.remove(obj2);
                    return;
                }
                if (DefaultPresenceManager.A04(defaultPresenceManager).A02()) {
                    return;
                }
                defaultPresenceManager.A0v.remove(obj2);
                if (((MobileConfigUnsafeContext) defaultPresenceManager.A0f.A02).Ac4(72341195023522425L)) {
                    DefaultPresenceManager.A0O(defaultPresenceManager, true);
                } else {
                    DefaultPresenceManager.A0C(fbUserSession, defaultPresenceManager);
                }
            }
        }, this);
    }

    @Override // p000X.C46M
    public void CpA(ThreadKey threadKey, AbstractC89004Da abstractC89004Da) {
        C4G6 c4g6 = this.A0r;
        synchronized (c4g6) {
            c4g6.remove(threadKey, abstractC89004Da);
        }
    }

    @Override // p000X.C46M
    public void CpB(AbstractC89004Da abstractC89004Da, UserKey userKey) {
        C4G6 c4g6 = this.A0p;
        synchronized (c4g6) {
            c4g6.remove(userKey, abstractC89004Da);
        }
    }

    @Override // p000X.C46M
    public void CpP(AbstractC882749i abstractC882749i) {
        A02(this).A02("DefaultPresenceManager", "removePresenceReceivedListener(listener=%s)", abstractC882749i);
        this.A0w.remove(abstractC882749i);
    }

    @Override // p000X.C46M
    public boolean DLV(UserKey userKey, int i) {
        if (!A0V(userKey)) {
            return false;
        }
        long jNow = ((InterfaceC17960lN) this.A0M.A00.get()).now() - TimeUnit.MINUTES.toMillis(i);
        Long lAvK = AvK(userKey);
        return lAvK != null && lAvK.longValue() >= jNow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:249:0x00eb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v3, types: [X.1YE] */
    @Override // p000X.C45X
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void init() {
        long j;
        int i;
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        int readHoldCount;
        int readHoldCount2;
        ConnectivityManager connectivityManager;
        int iA03 = C0DX.A03(2125571469);
        try {
            C02M.A05("PresenceManager:init", 1688903228);
            FbUserSession fbUserSessionA07 = C1BN.A07(this);
            A02(this).A02("DefaultPresenceManager", "init()", new Object[0]);
            this.A0G.Cm1();
            A05(this).A04(this.A0g);
            C1YE c1ye = "All";
            C96894gJ c96894gJ = (C96894gJ) C1Y5.A00("com_facebook_presence_plugins_interfaces_colorfilter_ColorFilterInterfaceSpec", "All", new Object[]{fbUserSessionA07, this.A0C});
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C96904gK c96904gK = c96894gJ.A00;
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye2 = c96904gK.A03;
            c1ye2.A05("presence.colorfilter.ColorFilterInterfaceSpec", "fetchColorFilterGlobalSetting");
            try {
                if (c96904gK.A05 != null) {
                    if (c96904gK.A05 != C1Y5.A03) {
                    }
                    if (this.A0y.compareAndSet(false, true)) {
                        connectivityManager.registerDefaultNetworkCallback(this.A0D);
                    }
                    this.A0L.A02(new RunnableC96974gT(this));
                    C02M.A00(429805617);
                    C0DX.A09(-1522944607, iA03);
                    return;
                }
                try {
                    atomicIntegerA15.getAndIncrement();
                    c1ye = c96904gK.A03;
                    c1ye.A02("presence.colorfilter.impl.ColorFilterManagerImplementation");
                    try {
                        C4H2 c4h2 = c96904gK.A02;
                        if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.presence.plugins.colorfilter.ColorfilterKillSwitch")) == null) {
                            int i2 = C1Y5.A00;
                            int i3 = AbstractC96914gL.A00;
                            if (i3 != i2 || (bool = AbstractC96914gL.A01) == null) {
                                if (AbstractC96914gL.A01 == null || i3 != i2) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A03("presence.colorfilter.ColorfilterKillSwitch");
                                    try {
                                        try {
                                            AbstractC96914gL.A01 = true;
                                            AbstractC96914gL.A00 = i2;
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } finally {
                                        c1ye.A01();
                                    }
                                }
                                zBooleanValue = AbstractC96914gL.A01.booleanValue();
                            } else {
                                zBooleanValue = bool.booleanValue();
                            }
                        } else {
                            zBooleanValue = boolBZU.booleanValue();
                        }
                        if (zBooleanValue) {
                            Context context = c96904gK.A00;
                            FbUserSession fbUserSession = c96904gK.A01;
                            C24750yX.A0G(context, 1);
                            C24750yX.A0G(fbUserSession, 2);
                            ColorFilterManagerImplementation colorFilterManagerImplementation = new ColorFilterManagerImplementation();
                            colorFilterManagerImplementation.A00 = context;
                            colorFilterManagerImplementation.A01 = fbUserSession;
                            colorFilterManagerImplementation.A02 = new C96924gN(colorFilterManagerImplementation);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c96904gK.A04 = colorFilterManagerImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c96904gK.A05 = obj;
                        C18P.A17(c1ye);
                        if (c96904gK.A05 != C1Y5.A03) {
                            try {
                                atomicIntegerA15.getAndIncrement();
                                c1ye2.A04("presence.colorfilter.impl.ColorFilterManagerImplementation", "fetchColorFilterGlobalSetting");
                                try {
                                    final ColorFilterManagerImplementation colorFilterManagerImplementation2 = c96904gK.A04;
                                    FbUserSession fbUserSession2 = colorFilterManagerImplementation2.A01;
                                    final C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession2, 83207);
                                    C96934gO c96934gO = (C96934gO) AbstractC29061Hl.A06(fbUserSession2, 83204);
                                    C1E6.A0D(new C4LW() { // from class: X.4gQ
                                        @Override // p000X.C4LW
                                        public void onFailure(Throwable th) {
                                            C18960nH.A0Q("ColorFilterManagerImpl", th, "MsysGlobalColorFilterSettingManager.fetchGlobalSetting() failed");
                                        }

                                        @Override // p000X.C4LW
                                        public /* bridge */ /* synthetic */ void onSuccess(Object obj2) {
                                            int i4;
                                            String strA00;
                                            ColorFilterGlobalSetting colorFilterGlobalSetting = (ColorFilterGlobalSetting) obj2;
                                            if (colorFilterGlobalSetting != null) {
                                                C26178CWh c26178CWh = (C26178CWh) C273418w.A0D(c273418wA02);
                                                int i5 = colorFilterGlobalSetting.A00;
                                                if (i5 == 1) {
                                                    i4 = 271;
                                                } else if (i5 == 2) {
                                                    i4 = 301;
                                                } else {
                                                    if (i5 != 3) {
                                                        strA00 = AbstractC22351AkC.A00(122);
                                                        c26178CWh.A00(strA00);
                                                    }
                                                    i4 = 285;
                                                }
                                                strA00 = C18M.A00(i4);
                                                c26178CWh.A00(strA00);
                                            }
                                        }
                                    }, c96934gO.A00());
                                    C96924gN c96924gN = colorFilterManagerImplementation2.A02;
                                    C24750yX.A0G(c96924gN, 0);
                                    ReentrantReadWriteLock reentrantReadWriteLock = c96934gO.A04;
                                    ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
                                    int i4 = 0;
                                    if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
                                        readHoldCount = reentrantReadWriteLock.getReadHoldCount();
                                        for (int i5 = 0; i5 < readHoldCount; i5++) {
                                            lock.unlock();
                                        }
                                    } else {
                                        readHoldCount = 0;
                                    }
                                    ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
                                    writeLock.lock();
                                    try {
                                        Set set = c96934gO.A03;
                                        if (set.remove(c96924gN) && set.isEmpty()) {
                                            C4GJ mailboxProvider = ((C96944gP) C273418w.A0D(c96934gO.A01)).getMailboxProvider();
                                            C24750yX.A0F(mailboxProvider);
                                            mailboxProvider.A09(new C22366AkS(c96934gO, 20));
                                        }
                                        while (i4 < readHoldCount) {
                                            lock.lock();
                                            i4++;
                                        }
                                        writeLock.unlock();
                                        ReentrantReadWriteLock reentrantReadWriteLock2 = c96934gO.A04;
                                        ReentrantReadWriteLock.ReadLock lock2 = reentrantReadWriteLock2.readLock();
                                        int i6 = 0;
                                        if (reentrantReadWriteLock2.getWriteHoldCount() == 0) {
                                            readHoldCount2 = reentrantReadWriteLock2.getReadHoldCount();
                                            for (int i7 = 0; i7 < readHoldCount2; i7++) {
                                                lock2.unlock();
                                            }
                                        } else {
                                            readHoldCount2 = 0;
                                        }
                                        ReentrantReadWriteLock.WriteLock writeLock2 = reentrantReadWriteLock2.writeLock();
                                        writeLock2.lock();
                                        try {
                                            Set set2 = c96934gO.A03;
                                            boolean zIsEmpty = set2.isEmpty();
                                            set2.add(c96924gN);
                                            if (zIsEmpty) {
                                                C4GJ mailboxProvider2 = ((C96944gP) C273418w.A0D(c96934gO.A01)).getMailboxProvider();
                                                C24750yX.A0F(mailboxProvider2);
                                                mailboxProvider2.A09(new C22366AkS(c96934gO, 19));
                                            }
                                            while (i6 < readHoldCount2) {
                                                lock2.lock();
                                                i6++;
                                            }
                                            writeLock2.unlock();
                                            C18P.A18(c1ye2);
                                        } catch (Throwable th) {
                                            while (i6 < readHoldCount2) {
                                                lock2.lock();
                                                i6++;
                                            }
                                            writeLock2.unlock();
                                            throw th;
                                        }
                                    } catch (Throwable th2) {
                                        while (i4 < readHoldCount) {
                                            lock.lock();
                                            i4++;
                                        }
                                        writeLock.unlock();
                                        throw th2;
                                    }
                                } catch (Exception e2) {
                                    throw e2;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                j = c1ye2.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i = 820237276;
                            }
                        }
                        try {
                            if (this.A0y.compareAndSet(false, true) && (connectivityManager = this.A0E) != null) {
                                connectivityManager.registerDefaultNetworkCallback(this.A0D);
                            }
                        } catch (Exception unused) {
                        }
                        this.A0L.A02(new RunnableC96974gT(this));
                        C02M.A00(429805617);
                        C0DX.A09(-1522944607, iA03);
                        return;
                    } catch (Exception e3) {
                        c96904gK.A05 = C1Y5.A03;
                        throw e3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    j = c1ye.A00;
                    if (!Systrace.A0F(j)) {
                        throw th;
                    }
                    i = -1763805368;
                }
                C0CT.A00(j, i);
                throw th;
            } finally {
                c1ye2.A00();
            }
        } catch (Throwable th5) {
            C02M.A00(1602126025);
            throw th5;
        }
    }

    @Override // p000X.InterfaceC90414Jv
    public void onAppActive() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        A02(this).A02("DefaultPresenceManager", AbstractC10760Rg.A0a("[presence] onAppActive(): appTransport {", AbstractC83433u5.A00(A06(this).A00()), '}'), new Object[0]);
        Integer numA00 = A06(this).A00();
        Integer num = C0RG.A0Y;
        if (numA00 == num) {
            AppState appState = AppState.A04;
            if (A07(this) == num) {
                A02(this).A02("DefaultPresenceManager", "[presence] handleAppStateChangeEvent: %s", "FOREGROUND");
                ((C58162j1) C273418w.A0D(this.A0V)).A02(fbUserSessionA06, true);
                this.A0o.CqT(this.A0i, appState);
            }
        } else {
            ((C58162j1) this.A0V.A00.get()).A02(fbUserSessionA06, true);
            if (A04(this).A04(fbUserSessionA06)) {
                A0Q(true);
            } else if (!((MobileConfigUnsafeContext) this.A0f.A02).Ac4(72341195023456888L)) {
                this.A0m.A00(true);
            }
        }
        ((Executor) this.A0b.A00.get()).execute(new Runnable() { // from class: X.5FV
            public static final String __redex_internal_original_name = "DefaultPresenceManager$onAppActive$1";

            @Override // java.lang.Runnable
            public final void run() {
                C02P c02p;
                DefaultPresenceManager defaultPresenceManager = this.A00;
                if (!DefaultPresenceManager.A04(defaultPresenceManager).A02()) {
                    C0M4 c0m4 = defaultPresenceManager.A0U.A00;
                    C5FW c5fw = (C5FW) c0m4.get();
                    Object obj = c5fw.A00.A00.get();
                    c02p = C02P.A0D;
                    if (obj == c02p && c5fw.A04) {
                        DefaultPresenceManager.A02(defaultPresenceManager).A02("DefaultPresenceManager", "onAppActive() - initiateSpecificPresenceRequest()", new Object[0]);
                        defaultPresenceManager.A0o.BU9(defaultPresenceManager.A0i);
                    }
                    if (((C5FW) c0m4.get()).A00.A00.get() != c02p) {
                        AnonymousClass214 anonymousClass214A02 = DefaultPresenceManager.A02(defaultPresenceManager);
                        Object obj2 = defaultPresenceManager.A0s;
                        anonymousClass214A02.A02("DefaultPresenceManager", "onAppActive() - addGenericPresenceSubscription(%s)", obj2);
                        defaultPresenceManager.A64(obj2);
                    }
                    if (!defaultPresenceManager.A0o.BXw() || DefaultPresenceManager.A0T(defaultPresenceManager)) {
                    }
                    defaultPresenceManager.A0X();
                }
                Object objA0D = C273418w.A0D(defaultPresenceManager.A0Z);
                c02p = C02P.A0D;
                if (objA0D == c02p) {
                    DefaultPresenceManager.A0J(defaultPresenceManager);
                }
                if (C273418w.A0D(defaultPresenceManager.A0Z) != c02p) {
                    DefaultPresenceManager.A02(defaultPresenceManager).A02("DefaultPresenceManager", "onAppActive() - sendAdditionalContacts()", new Object[0]);
                    defaultPresenceManager.A0X();
                }
            }
        });
        A0D(fbUserSessionA06, this);
    }

    @Override // p000X.InterfaceC90414Jv
    public void onAppPaused() {
        A02(this).A02("DefaultPresenceManager", "onAppPaused()", C18N.A1Z());
    }

    @Override // p000X.InterfaceC90414Jv
    public void onAppStopped() {
        FbUserSession fbUserSessionA03 = C1BN.A03();
        Integer numA07 = A07(this);
        final String strA00 = numA07 != null ? AbstractC83433u5.A00(numA07) : XplatRemoteAsset.UNKNOWN;
        A02(this).A02("DefaultPresenceManager", AbstractC10760Rg.A0Z("[presence] onAppStopped(), appTransport: ", strA00), new Object[0]);
        if (A07(this) == C0RG.A0Y) {
            this.A0o.AFr(C0RG.A0N);
            A0Y(EnumC32091Xz.A05);
        } else {
            ((C58162j1) C273418w.A0D(this.A0V)).A02(fbUserSessionA03, false);
            if (A04(this).A04(fbUserSessionA03)) {
                A0Q(false);
            } else if (!C18N.A1X(this.A0f.A02, 72341195023456888L)) {
                this.A0m.A00(false);
            }
        }
        C273418w.A0E(this.A0b).execute(new Runnable() { // from class: X.5il
            public static final String __redex_internal_original_name = "DefaultPresenceManager$onAppStopped$1";

            @Override // java.lang.Runnable
            public final void run() {
                DefaultPresenceManager defaultPresenceManager = this.A00;
                if (DefaultPresenceManager.A04(defaultPresenceManager).A02()) {
                    return;
                }
                if (AbstractC93744aC.A1X(C273418w.A0D(((C5FW) C273418w.A0D(defaultPresenceManager.A0U)).A00), C02P.A0D)) {
                    AnonymousClass214 anonymousClass214A02 = DefaultPresenceManager.A02(defaultPresenceManager);
                    String strA0Z = AbstractC10760Rg.A0Z("[presence] onAppStopped() - removeGenericPresenceSubscription(%s) appTransport: ", strA00);
                    Object obj = defaultPresenceManager.A0s;
                    anonymousClass214A02.A02("DefaultPresenceManager", strA0Z, obj);
                    defaultPresenceManager.Col(obj);
                }
                DefaultPresenceManager.A0G(defaultPresenceManager);
                DefaultPresenceManager.A0N(defaultPresenceManager, true);
                if (defaultPresenceManager.A0o.BXw()) {
                    DefaultPresenceManager.A02(defaultPresenceManager).A02("DefaultPresenceManager", "onAppStopped() - setPresenceFullListDownloadState(PresenceDownloadState.TP_DISABLED)", new Object[0]);
                    defaultPresenceManager.A0Y(EnumC32091Xz.A05);
                    DefaultPresenceManager.A0H(defaultPresenceManager);
                    DefaultPresenceManager.A0N(defaultPresenceManager, true);
                }
            }
        });
    }

    @Override // p000X.InterfaceC90414Jv
    public void onDeviceActive() {
    }

    @Override // p000X.InterfaceC90414Jv
    public void onDeviceStopped() {
    }
}
