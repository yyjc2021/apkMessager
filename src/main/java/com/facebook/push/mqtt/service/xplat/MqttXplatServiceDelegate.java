package com.facebook.push.mqtt.service.xplat;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.DeadObjectException;
import android.util.Pair;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.dextricks.Constants;
import com.facebook.inject.FbInjector;
import com.facebook.jni.HybridData;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.mqtt.service.ConnectionConfig;
import com.facebook.mqtt.service.MqttPublishListener;
import com.facebook.mqtt.service.MqttSubscribeListener;
import com.facebook.mqtt.service.PersonalizationConfig;
import com.facebook.mqtt.service.XplatServiceDelegate;
import com.facebook.mqttbypass.IMqttBypassClientHolder;
import com.facebook.mqttbypass.implementation.MqttBypassClientHolder;
import com.facebook.mqttbypass.implementation.MqttBypassConfig;
import com.facebook.msys.mci.AuthDataStorage;
import com.facebook.msys.mci.Execution;
import com.facebook.msys.mci.Proxies;
import com.facebook.perf.startupstatemachine.StartupStateMachine;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.push.mqtt.service.xplat.MqttXplatServiceDelegate;
import com.facebook.rti.mqtt.protocol.messages.SubscribeTopic;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractC07800Ch;
import p000X.AbstractC272018e;
import p000X.AbstractC29281Ij;
import p000X.AbstractC57952ie;
import p000X.AbstractC57972ih;
import p000X.AbstractServiceC24500xv;
import p000X.AnonymousClass001;
import p000X.C07750Cc;
import p000X.C07780Cf;
import p000X.C07890Cs;
import p000X.C07900Ct;
import p000X.C07910Cu;
import p000X.C09a;
import p000X.C0C8;
import p000X.C0D9;
import p000X.C0DA;
import p000X.C0DB;
import p000X.C0DM;
import p000X.C0EH;
import p000X.C0Js;
import p000X.C0K1;
import p000X.C0M4;
import p000X.C0NB;
import p000X.C0NH;
import p000X.C0RG;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C19p;
import p000X.C1BN;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C1D3;
import p000X.C1E2;
import p000X.C1GO;
import p000X.C1RO;
import p000X.C1Z9;
import p000X.C23940wd;
import p000X.C24750yX;
import p000X.C26V;
import p000X.C272118f;
import p000X.C27P;
import p000X.C27U;
import p000X.C2NU;
import p000X.C2j2;
import p000X.C31951Xi;
import p000X.C36841iS;
import p000X.C4GG;
import p000X.C4GU;
import p000X.C50992Nk;
import p000X.C51002Nl;
import p000X.C54482bo;
import p000X.C54492bp;
import p000X.C54502bq;
import p000X.C57932ib;
import p000X.C57942ic;
import p000X.C57962if;
import p000X.C58092iu;
import p000X.C58132iy;
import p000X.C58162j1;
import p000X.C58272jI;
import p000X.C80943pN;
import p000X.EnumC58082it;
import p000X.InterfaceC09600Lq;
import p000X.InterfaceC75913e9;
import p000X.InterfaceC90164Io;
import p000X.InterfaceC90234Iy;
import p000X.RunnableC58882l3;

/* loaded from: classes2.dex */
public class MqttXplatServiceDelegate extends XplatServiceDelegate {
    public static final AtomicBoolean A05 = new AtomicBoolean(false);
    public C58272jI A00;
    public long A01;
    public long A02;
    public final InterfaceC75913e9 A03;
    public final C07750Cc A04;

    public MqttXplatServiceDelegate(AbstractServiceC24500xv abstractServiceC24500xv) {
        super(abstractServiceC24500xv);
        this.A04 = new C07750Cc(new InterfaceC09600Lq() { // from class: X.2NY
            @Override // p000X.InterfaceC09600Lq
            public ArrayList Aty() {
                IntentFilter intentFilter = new IntentFilter("com.facebook.rti.mqtt.ACTION_MQTT_CONFIG_CHANGED");
                ArrayList arrayList = new ArrayList();
                arrayList.add(intentFilter);
                return arrayList;
            }

            @Override // p000X.InterfaceC09600Lq
            public void CO9(Context context, Intent intent, C0NL c0nl) {
                MqttXplatServiceDelegate mqttXplatServiceDelegate = this.A00;
                AtomicBoolean atomicBoolean = MqttXplatServiceDelegate.A05;
                XplatServiceDelegate.A01.A02(new C3X3(mqttXplatServiceDelegate));
            }
        });
        this.A03 = new InterfaceC75913e9() { // from class: X.2NZ
            public Boolean A00 = null;
            public final C32011Xq A01 = (C32011Xq) C272118f.A01(66952);

            /* JADX WARN: Removed duplicated region for block: B:32:0x00de  */
            @Override // p000X.InterfaceC75913e9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void DHZ(List list, List list2, final boolean z) {
                Boolean bool = this.A00;
                if (bool == null || bool.booleanValue() != z) {
                    this.A00 = Boolean.valueOf(z);
                    final MqttPublishListener mqttPublishListener = null;
                    byte b = 0;
                    InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
                    FbUserSession fbUserSession = C19p.A07;
                    final FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                    C32011Xq c32011Xq = this.A01;
                    if (!c32011Xq.A01(fbUserSessionA06)) {
                        C24750yX.A0G(fbUserSessionA06, 0);
                        if ((c32011Xq.A01.A00.get() == C02P.A0D && C24750yX.areEqual(C18N.A0v(C1CO.A08(), 36876352981304048L), "RS_DGW")) || c32011Xq.A00()) {
                            AtomicBoolean atomicBoolean = MqttXplatServiceDelegate.A05;
                            final int i = 0;
                            C32081Xy c32081Xy = XplatServiceDelegate.A01;
                            final byte b2 = b == true ? 1 : 0;
                            final byte b3 = 0 == true ? 1 : 0;
                            c32081Xy.A02(new Runnable() { // from class: X.2lA
                                public static final String __redex_internal_original_name = "XplatServiceDelegate$setForeground$1";

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte[] bArrA00;
                                    String str;
                                    if (!b3 || (str = b2) == null) {
                                        bArrA00 = null;
                                    } else {
                                        try {
                                            bArrA00 = new C58962lG(new C58952lF()).A00(new C58932lC(z, str, i));
                                        } catch (C79233mE unused) {
                                            bArrA00 = null;
                                        }
                                    }
                                    InterfaceC76563fY interfaceC76563fY = XplatServiceDelegate.A08;
                                    if (interfaceC76563fY != null) {
                                        interfaceC76563fY.setForeground(z, bArrA00, mqttPublishListener);
                                    }
                                }
                            });
                        } else {
                            AtomicBoolean atomicBoolean2 = MqttXplatServiceDelegate.A05;
                            final String string = AbstractC066106z.A00().toString();
                            C272118f.A01(16779);
                            final C58162j1 c58162j1 = (C58162j1) C272118f.A01(67398);
                            final int iAxI = (int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(z ? 36592240894870138L : 36592240894935675L);
                            final MqttPublishListener mqttPublishListener2 = new MqttPublishListener() { // from class: X.2l8
                                @Override // com.facebook.mqtt.service.MqttPublishListener
                                public void onFailure(int i2, int i3) {
                                }

                                @Override // com.facebook.mqtt.service.MqttPublishListener
                                public void onSuccess(int i2) {
                                    c58162j1.A03(fbUserSessionA06, z);
                                }

                                @Override // com.facebook.mqtt.service.MqttPublishListener
                                public void onTimeout(int i2, boolean z2) {
                                }
                            };
                            final boolean z2 = true;
                            XplatServiceDelegate.A01.A02(new Runnable() { // from class: X.2lA
                                public static final String __redex_internal_original_name = "XplatServiceDelegate$setForeground$1";

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte[] bArrA00;
                                    String str;
                                    if (!z2 || (str = string) == null) {
                                        bArrA00 = null;
                                    } else {
                                        try {
                                            bArrA00 = new C58962lG(new C58952lF()).A00(new C58932lC(z, str, iAxI));
                                        } catch (C79233mE unused) {
                                            bArrA00 = null;
                                        }
                                    }
                                    InterfaceC76563fY interfaceC76563fY = XplatServiceDelegate.A08;
                                    if (interfaceC76563fY != null) {
                                        interfaceC76563fY.setForeground(z, bArrA00, mqttPublishListener2);
                                    }
                                }
                            });
                            c58162j1.A01(fbUserSessionA06, z ? C0RG.A01 : C0RG.A0C, string, false);
                        }
                    }
                }
                if (C0DB.A00(list)) {
                    ArrayList<C5FY> arrayList = new ArrayList(list.size());
                    C58092iu c58092iu = (C58092iu) C272118f.A01(16835);
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        SubscribeTopic subscribeTopic = (SubscribeTopic) it.next();
                        arrayList.add(new C5FY(c58092iu, AbstractC84113vX.A00(subscribeTopic.A00), subscribeTopic.A01));
                    }
                    AtomicBoolean atomicBoolean3 = MqttXplatServiceDelegate.A05;
                    loop1: while (true) {
                        boolean z3 = true;
                        for (C5FY c5fy : arrayList) {
                            if (z3) {
                                C24750yX.A0G(c5fy, 0);
                                if (XplatServiceDelegate.A03.A02(c5fy)) {
                                    break;
                                }
                            }
                            z3 = false;
                        }
                    }
                }
                if (C0DB.A00(list2)) {
                    ArrayList arrayListA0r = C18O.A0r(list2);
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        arrayListA0r.add(((SubscribeTopic) it2.next()).A01);
                    }
                    AtomicBoolean atomicBoolean4 = MqttXplatServiceDelegate.A05;
                    XplatServiceDelegate.A03.A03(arrayListA0r);
                }
            }
        };
    }

    @Override // com.facebook.mqtt.service.XplatServiceDelegate, p000X.AbstractC09830Mx
    public int A0D(Intent intent, int i, int i2) {
        C36841iS c36841iS = (C36841iS) C272118f.A01(16679);
        if (c36841iS != null) {
            c36841iS.A00("dgwInitHelper");
        }
        return super.A0D(intent, i, i2);
    }

    @Override // com.facebook.mqtt.service.XplatServiceDelegate
    public ConnectionConfig A0M(boolean z) throws IOException {
        int iA03;
        int iA032;
        int iA033;
        int iA034;
        int iA035;
        int iA036;
        PersonalizationConfig personalizationConfig;
        IMqttBypassClientHolder iMqttBypassClientHolder;
        C07780Cf c07780Cf;
        int i;
        C50992Nk c50992Nk = (C50992Nk) C272118f.A01(16779);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        if (A05.compareAndSet(false, true)) {
            Context applicationContext = c50992Nk.A02.getApplicationContext();
            C0NB c0nb = (C0NB) c50992Nk.A03.get();
            C07910Cu c07910Cu = new C07910Cu(applicationContext, (C0NH) C272118f.A01(65727), ((C07890Cs) AbstractC07800Ch.A00).A02(), C07900Ct.A00, c0nb, C0RG.A00);
            c0nb.A01(c07910Cu);
            c07910Cu.A03();
            c0nb.A01(new C0D9(applicationContext));
            c0nb.A01(new C0DA(5));
            c0nb.A04();
            Set setA02 = C272118f.A02(92);
            if (C0DB.A00(setA02)) {
                Iterator it = setA02.iterator();
                while (it.hasNext()) {
                    it.next();
                    C24750yX.A0G(fbUserSessionA06, 0);
                    C1RO c1ro = (C1RO) C272118f.A01(16609);
                    try {
                        c1ro.A00(fbUserSessionA06).A0J.run();
                        Integer num = c1ro.A00(fbUserSessionA06).A0I;
                        c1ro.A00(fbUserSessionA06);
                        Execution.initialize(num, null);
                        AuthDataStorage.initialize(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02);
                        Proxies.configure(c1ro.A00(fbUserSessionA06).A0C);
                    } catch (IllegalStateException unused) {
                    }
                }
            }
        }
        try {
            Context context = c50992Nk.A02;
            String canonicalPath = context.getCacheDir().getCanonicalPath();
            if (canonicalPath != null) {
                if (((C1Z9) c50992Nk.A05.get()).A0L) {
                    C18960nH.A0E("MqttXplatConnectionConfigProvider", "Unable to start mqtt as is disabled in PushManager");
                    return null;
                }
                C0K1 c0k1 = (C0K1) AbstractC272018e.A05(32859);
                C54482bo c54482bo = (C54482bo) AbstractC272018e.A05(16808);
                C54492bp c54492bp = (C54492bp) C272118f.A01(66076);
                if (!((FbUserSessionImpl) fbUserSessionA06).A04) {
                    Set setA07 = C1C7.A07(fbUserSessionA06, 91);
                    HashMap map = new HashMap();
                    Iterator it2 = setA07.iterator();
                    while (it2.hasNext()) {
                        map.putAll(((C54502bq) it2.next()).A00());
                    }
                    if (z) {
                        c50992Nk.A01 = !c50992Nk.A01;
                    }
                    C07780Cf c07780Cf2 = ((C51002Nl) c50992Nk.A03.get()).A05;
                    String str = c0k1.Av8() != null ? (String) ((Pair) c0k1.Av8()).first : "";
                    String strA02 = C1D3.A00() ? ((C1D3) C272118f.A01(16469)).A02() : null;
                    Context applicationContext2 = context.getApplicationContext();
                    C0EH c0eh = new C0EH(applicationContext2, C0DM.A00(applicationContext2), c54482bo.A01, strA02, map);
                    InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                    long jLongValue = ((Number) AbstractC272018e.A05(98322)).longValue();
                    Set setA022 = C272118f.A02(93);
                    if (C0DB.A00(setA022)) {
                        C0M4 c0m4 = ((C57932ib) setA022.iterator().next()).A00.A00;
                        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) ((InterfaceC90164Io) c0m4.get());
                        int iAxI = (int) mobileConfigUnsafeContext.AxI(36592240895853187L);
                        iA03 = (int) mobileConfigUnsafeContext.AxI(36603008376773125L);
                        iA032 = (int) mobileConfigUnsafeContext.AxI(36603008376707588L);
                        iA033 = (int) mobileConfigUnsafeContext.AxI(36603008376838662L);
                        iA034 = (int) mobileConfigUnsafeContext.AxI(36603008376642051L);
                        iA035 = (int) mobileConfigUnsafeContext.AxI(36603008376904199L);
                        iA036 = (int) mobileConfigUnsafeContext.AxI(36603008376969736L);
                        if (!mobileConfigUnsafeContext.Ac4(36321533400336044L)) {
                            mobileConfigUnsafeContext.Ac4(36310765918946656L);
                        }
                        boolean zAc4 = mobileConfigUnsafeContext.Ac4(36321533401843373L);
                        int iAxI2 = (int) ((MobileConfigUnsafeContext) ((InterfaceC90164Io) c0m4.get())).AxI(36603008377166345L);
                        ((MobileConfigUnsafeContext) ((InterfaceC90164Io) c0m4.get())).AxI(36603008377297419L);
                        if (iAxI == 4) {
                            iAxI = C18N.A08((InterfaceC90164Io) c0m4.get(), 36603008377231882L);
                        }
                        int iAxI3 = (int) mobileConfigUnsafeContext.AxI(36603008377362956L);
                        int iAxI4 = (int) mobileConfigUnsafeContext.AxI(36603008377559566L);
                        int iAxI5 = (int) mobileConfigUnsafeContext.AxI(36603008377690640L);
                        int iAxI6 = (int) mobileConfigUnsafeContext.AxI(36603008377625103L);
                        int iAxI7 = (int) mobileConfigUnsafeContext.AxI(36603008377756177L);
                        int iAxI8 = (int) mobileConfigUnsafeContext.AxI(36603008377887251L);
                        int iAxI9 = (int) mobileConfigUnsafeContext.AxI(36603008377821714L);
                        int iAxI10 = (int) mobileConfigUnsafeContext.AxI(36603008377952788L);
                        int iAxI11 = (int) mobileConfigUnsafeContext.AxI(36603008378083862L);
                        int iAxI12 = (int) mobileConfigUnsafeContext.AxI(36603008378018325L);
                        int iAxI13 = (int) mobileConfigUnsafeContext.AxI(36603008378149399L);
                        int iAxI14 = (int) mobileConfigUnsafeContext.AxI(36603008378214936L);
                        int iAxI15 = (int) mobileConfigUnsafeContext.AxI(36603008378346010L);
                        int iAxI16 = (int) mobileConfigUnsafeContext.AxI(36603008378477084L);
                        int iAxI17 = (int) mobileConfigUnsafeContext.AxI(36603008378411547L);
                        C57942ic c57942ic = new C57942ic();
                        c57942ic.A0J = zAc4;
                        c57942ic.A05 = iAxI2;
                        c57942ic.A0C = iAxI;
                        c57942ic.A06 = iAxI3;
                        c57942ic.A0I = 10;
                        c57942ic.A0D = 10;
                        c57942ic.A00 = iAxI4;
                        c57942ic.A0E = iAxI5;
                        c57942ic.A07 = iAxI6;
                        c57942ic.A03 = iAxI7;
                        c57942ic.A0H = iAxI8;
                        c57942ic.A0A = iAxI9;
                        c57942ic.A02 = iAxI10;
                        c57942ic.A0G = iAxI11;
                        c57942ic.A09 = iAxI12;
                        c57942ic.A04 = iAxI13;
                        c57942ic.A0B = iAxI14;
                        c57942ic.A01 = iAxI15;
                        c57942ic.A0F = iAxI16;
                        c57942ic.A08 = iAxI17;
                        C0M4 c0m42 = ((C57932ib) setA022.iterator().next()).A00.A00;
                        MobileConfigUnsafeContext mobileConfigUnsafeContext2 = (MobileConfigUnsafeContext) ((InterfaceC90164Io) c0m42.get());
                        int iAxI18 = (int) mobileConfigUnsafeContext2.AxI(36592240895853187L);
                        mobileConfigUnsafeContext2.AxI(36603008376773125L);
                        mobileConfigUnsafeContext2.AxI(36603008376707588L);
                        mobileConfigUnsafeContext2.AxI(36603008376838662L);
                        mobileConfigUnsafeContext2.AxI(36603008376642051L);
                        mobileConfigUnsafeContext2.AxI(36603008376904199L);
                        mobileConfigUnsafeContext2.AxI(36603008376969736L);
                        if (!mobileConfigUnsafeContext2.Ac4(36321533400336044L)) {
                            mobileConfigUnsafeContext2.Ac4(36310765918946656L);
                        }
                        boolean zAc42 = mobileConfigUnsafeContext2.Ac4(36321533401843373L);
                        int iAxI19 = (int) ((MobileConfigUnsafeContext) ((InterfaceC90164Io) c0m42.get())).AxI(36603008377166345L);
                        ((MobileConfigUnsafeContext) ((InterfaceC90164Io) c0m42.get())).AxI(36603008377297419L);
                        if (iAxI18 == 4) {
                            iAxI18 = C18N.A08((InterfaceC90164Io) c0m42.get(), 36603008377231882L);
                        }
                        int iAxI20 = (int) mobileConfigUnsafeContext2.AxI(36603008377362956L);
                        int iAxI21 = (int) mobileConfigUnsafeContext2.AxI(36603008377559566L);
                        int iAxI22 = (int) mobileConfigUnsafeContext2.AxI(36603008377690640L);
                        int iAxI23 = (int) mobileConfigUnsafeContext2.AxI(36603008377625103L);
                        int iAxI24 = (int) mobileConfigUnsafeContext2.AxI(36603008377756177L);
                        int iAxI25 = (int) mobileConfigUnsafeContext2.AxI(36603008377887251L);
                        int iAxI26 = (int) mobileConfigUnsafeContext2.AxI(36603008377821714L);
                        int iAxI27 = (int) mobileConfigUnsafeContext2.AxI(36603008377952788L);
                        int iAxI28 = (int) mobileConfigUnsafeContext2.AxI(36603008378083862L);
                        int iAxI29 = (int) mobileConfigUnsafeContext2.AxI(36603008378018325L);
                        int iAxI30 = (int) mobileConfigUnsafeContext2.AxI(36603008378149399L);
                        int iAxI31 = (int) mobileConfigUnsafeContext2.AxI(36603008378214936L);
                        int iAxI32 = (int) mobileConfigUnsafeContext2.AxI(36603008378346010L);
                        int iAxI33 = (int) mobileConfigUnsafeContext2.AxI(36603008378477084L);
                        int iAxI34 = (int) mobileConfigUnsafeContext2.AxI(36603008378411547L);
                        C57942ic c57942ic2 = new C57942ic();
                        c57942ic2.A0J = zAc42;
                        c57942ic2.A05 = iAxI19;
                        c57942ic2.A0C = iAxI18;
                        c57942ic2.A06 = iAxI20;
                        c57942ic2.A0I = 10;
                        c57942ic2.A0D = 10;
                        c57942ic2.A00 = iAxI21;
                        c57942ic2.A0E = iAxI22;
                        c57942ic2.A07 = iAxI23;
                        c57942ic2.A03 = iAxI24;
                        c57942ic2.A0H = iAxI25;
                        c57942ic2.A0A = iAxI26;
                        c57942ic2.A02 = iAxI27;
                        c57942ic2.A0G = iAxI28;
                        c57942ic2.A09 = iAxI29;
                        c57942ic2.A04 = iAxI30;
                        c57942ic2.A0B = iAxI31;
                        c57942ic2.A01 = iAxI32;
                        c57942ic2.A0F = iAxI33;
                        c57942ic2.A08 = iAxI34;
                        personalizationConfig = new PersonalizationConfig(false, false, zAc42, iAxI19, iAxI18, iAxI18, iAxI20, 10, 10, iAxI21, iAxI22, iAxI23, iAxI24, iAxI25, iAxI26, iAxI27, iAxI28, iAxI29, iAxI30, 0, iAxI31, iAxI32, iAxI33, iAxI34);
                    } else {
                        MobileConfigUnsafeContext mobileConfigUnsafeContext3 = (MobileConfigUnsafeContext) interfaceC90164IoA08;
                        iA03 = C18N.A03(mobileConfigUnsafeContext3, 36592240894870138L);
                        iA032 = C18N.A03(mobileConfigUnsafeContext3, 36592240894935675L);
                        iA033 = C18N.A03(mobileConfigUnsafeContext3, 36592240895001212L);
                        iA034 = C18N.A03(mobileConfigUnsafeContext3, 36592240895066749L);
                        iA035 = C18N.A03(mobileConfigUnsafeContext3, 36592240895132286L);
                        iA036 = C18N.A03(mobileConfigUnsafeContext3, 36592240895197823L);
                        int iA037 = C18N.A03(mobileConfigUnsafeContext3, 36592240895132286L);
                        personalizationConfig = new PersonalizationConfig(mobileConfigUnsafeContext3.Ac4(36310765918946656L), false, mobileConfigUnsafeContext3.Ac4(36321533401843373L), C18N.A03(mobileConfigUnsafeContext3, 36592240895722113L), C18N.A03(mobileConfigUnsafeContext3, 36592240895787650L), C18N.A03(mobileConfigUnsafeContext3, 36592240895853187L), iA037, iA037, iA037, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
                    }
                    Executor executor = (Executor) AbstractC272018e.A05(65984);
                    C1GO c1go = (C1GO) C272118f.A01(65725);
                    String str2 = c0k1.Av8() != null ? (String) ((Pair) c0k1.Av8()).second : "";
                    String strA01 = c0eh.A01();
                    String deviceId = c54482bo.getDeviceId();
                    C1E2 c1e2 = (C1E2) AbstractC272018e.A05(67710);
                    int i2 = 23;
                    if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36310722968093969L) && !c1e2.A01()) {
                        i2 = 535;
                    }
                    if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323938584777651L)) {
                        i2 |= Constants.LOAD_RESULT_PGO;
                    }
                    String strA022 = c54492bp.A02(fbUserSessionA06);
                    int i3 = AbstractC57952ie.A00(applicationContext2.getApplicationContext()) ? 1 : 2;
                    boolean zA0I = c1go.A0I();
                    C57962if c57962if = (C57962if) c50992Nk.A04.get();
                    C24750yX.A0G(str, 0);
                    C24750yX.A0G(str2, 1);
                    C24750yX.A0G(strA01, 2);
                    synchronized (c57962if) {
                        C80943pN c80943pN = c57962if.A01;
                        if (c80943pN == null) {
                            iMqttBypassClientHolder = null;
                        } else {
                            String str3 = c80943pN.A05;
                            String str4 = c80943pN.A04;
                            HashSet hashSetA0x = AnonymousClass001.A0x();
                            HashSet hashSetA0x2 = AnonymousClass001.A0x();
                            try {
                                JSONArray jSONArray = new JSONArray(str3);
                                int length = jSONArray.length();
                                for (int i4 = 0; i4 < length; i4++) {
                                    String string = jSONArray.getString(i4);
                                    C24750yX.A0C(string);
                                    hashSetA0x.add(string);
                                }
                            } catch (JSONException e) {
                                C18960nH.A0K("MqttBypass", "MqttBypass unable to parse enabled publish topics %s", e, str3);
                            }
                            try {
                                JSONArray jSONArray2 = new JSONArray(str4);
                                int length2 = jSONArray2.length();
                                for (int i5 = 0; i5 < length2; i5++) {
                                    String string2 = jSONArray2.getString(i5);
                                    C24750yX.A0C(string2);
                                    hashSetA0x2.add(string2);
                                }
                            } catch (JSONException e2) {
                                C18960nH.A0K("MqttBypass", "MqttBypass unable to parse enabled subscribe topics %s", e2, str3);
                            }
                            HybridData hybridDataInitHybrid = MqttBypassClientHolder.initHybrid(new MqttBypassConfig(str, str2, 1, strA01, deviceId, c57962if.A03, i2, null, hashSetA0x, hashSetA0x2, c57962if.A00, c57962if.A04, c57962if.A02, null, c80943pN.A0A, c80943pN.A00, c80943pN.A03, c80943pN.A02, c80943pN.A01, i3, zA0I, c80943pN.A09, c80943pN.A06, !c80943pN.A08, c80943pN.A07, "", false));
                            if (hybridDataInitHybrid == null) {
                                throw AnonymousClass001.A0O();
                            }
                            c57962if.A05 = new MqttBypassClientHolder(hybridDataInitHybrid);
                            iMqttBypassClientHolder = c57962if.A05;
                        }
                    }
                    String str5 = c07780Cf2.A0U;
                    if (c50992Nk.A01) {
                        c07780Cf = c07780Cf2;
                        i = c07780Cf.A0A;
                    } else {
                        c07780Cf = c07780Cf2;
                        i = c07780Cf.A0O;
                    }
                    String strAev = c0k1.Aev();
                    String str6 = c07780Cf.A0V;
                    long j = i2;
                    MobileConfigUnsafeContext mobileConfigUnsafeContext4 = (MobileConfigUnsafeContext) interfaceC90164IoA08;
                    boolean zAc43 = mobileConfigUnsafeContext4.Ac4(36310765917439322L);
                    boolean zBooleanValue = ((Boolean) AbstractC272018e.A05(65776)).booleanValue();
                    C26V c26v = (C26V) C272118f.A01(16738);
                    HashSet hashSet = new HashSet();
                    C4GG it3 = c26v.A00().iterator();
                    while (it3.hasNext()) {
                        hashSet.add(((SubscribeTopic) it3.next()).A01);
                    }
                    ConnectionConfig connectionConfig = new ConnectionConfig(str, str2, str5, i, strA01, deviceId, strAev, str6, "256002347743983", i3, j, jLongValue, strA022, zAc43, zBooleanValue, zA0I, hashSet, map, canonicalPath, executor, null, iA03, iA032, iA033, iA034, iA035, iA036, (int) mobileConfigUnsafeContext4.AxI(36592240895591040L), mobileConfigUnsafeContext4.Ac4(36310765919274338L), mobileConfigUnsafeContext4.Ac4(36310765919208801L), mobileConfigUnsafeContext4.Ac4(36310765919339875L), personalizationConfig, false, false, iMqttBypassClientHolder, false, c07780Cf2.A02, c07780Cf2.A01, (int) mobileConfigUnsafeContext4.AxI(36604404241079464L), false, 0.2d, 30.0d, mobileConfigUnsafeContext4.Ac4(36317186893033581L));
                    try {
                        if (AbstractC29281Ij.A0A(connectionConfig.userId) || Long.parseLong(connectionConfig.userId) == 0) {
                            C18960nH.A0N("MqttXplatConnectionConfigProvider", "Connection config have invalid user id %s", connectionConfig);
                            return null;
                        }
                        if (!AbstractC29281Ij.A0A(connectionConfig.deviceId) && !AbstractC29281Ij.A0A(connectionConfig.appId) && !AbstractC29281Ij.A0A(connectionConfig.userAgent) && !AbstractC29281Ij.A0A(connectionConfig.password) && !AbstractC29281Ij.A0A(connectionConfig.cacheDir) && !AbstractC57972ih.A00(connectionConfig, c50992Nk.A00)) {
                            return connectionConfig;
                        }
                        C18960nH.A0N("MqttXplatConnectionConfigProvider", "Connection config is invalid %s", connectionConfig);
                        return null;
                    } catch (NumberFormatException e3) {
                        C18960nH.A0H("MqttXplatConnectionConfigProvider", "Error converting user id to number for xplat client", e3);
                        return null;
                    }
                }
            }
            return null;
        } catch (IOException | SecurityException e4) {
            C18960nH.A0H("MqttXplatConnectionConfigProvider", "Error getting cache dir", e4);
            return null;
        }
    }

    @Override // com.facebook.mqtt.service.XplatServiceDelegate
    public MqttSubscribeListener A0N(C2NU c2nu) {
        C58092iu c58092iu = (C58092iu) C272118f.A01(16835);
        c58092iu.A00 = c2nu;
        return c58092iu;
    }

    @Override // com.facebook.mqtt.service.XplatServiceDelegate
    public String A0O() {
        C0K1 c0k1;
        C272118f.A01(16779);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36310765919536484L) || (c0k1 = (C0K1) AbstractC272018e.A05(32859)) == null) {
            return null;
        }
        return (String) ((Pair) c0k1.Av8()).first;
    }

    @Override // com.facebook.mqtt.service.XplatServiceDelegate
    public List A0P() {
        return Collections.singletonList(new C58132iy());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.2jI, X.4GU] */
    @Override // com.facebook.mqtt.service.XplatServiceDelegate
    public void A0Q() {
        try {
            C09a.A00();
            Context applicationContext = super.A01.getApplicationContext();
            C24750yX.A0C(applicationContext);
            C23940wd.A04(applicationContext, this.A04);
            C31951Xi c31951Xi = (C31951Xi) C272118f.A01(83206);
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
            FbUserSession fbUserSession = C19p.A07;
            final FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
            ?? r0 = new C4GU(fbUserSessionA06, this) { // from class: X.2jI
                public final C32011Xq A00 = (C32011Xq) C272118f.A01(66952);
                public final FbUserSession A01;
                public final /* synthetic */ MqttXplatServiceDelegate A02;

                {
                    this.A02 = this;
                    this.A01 = fbUserSessionA06;
                }

                @Override // p000X.C4GU
                public void onSharedPreferenceChanged(FbSharedPreferences fbSharedPreferences, C28051Cd c28051Cd) throws JSONException, UnsupportedEncodingException {
                    AtomicBoolean atomicBoolean = MqttXplatServiceDelegate.A05;
                    C32011Xq c32011Xq = this.A00;
                    FbUserSession fbUserSession2 = this.A01;
                    if (c32011Xq.A01(fbUserSession2) || c32011Xq.A00()) {
                        return;
                    }
                    boolean zA07 = ((C31951Xi) C272118f.A01(83206)).A07();
                    JSONObject jSONObjectA15 = AnonymousClass001.A15();
                    try {
                        String strA0e = C18O.A0e();
                        jSONObjectA15.put("client_request_id", strA0e);
                        jSONObjectA15.put("make_user_available_when_in_foreground", zA07);
                        C58162j1 c58162j1 = (C58162j1) C272118f.A01(67398);
                        byte[] bytes = jSONObjectA15.toString().getBytes("UTF-8");
                        EnumC58182j6 enumC58182j6 = EnumC58182j6.A03;
                        C18P.A1I(bytes, enumC58182j6);
                        XplatServiceDelegate.A02.A00(null, enumC58182j6, "/set_client_settings", null, bytes);
                        c58162j1.A05(fbUserSession2, zA07);
                        c58162j1.A01(fbUserSession2, zA07 ? C0RG.A0N : C0RG.A0Y, strA0e, false);
                    } catch (UnsupportedEncodingException | JSONException e) {
                        C18960nH.A0Q("MqttXplatServiceDelegate", e, "Error updating presence preferences");
                    }
                }
            };
            c31951Xi.A04(r0);
            this.A00 = r0;
        } catch (IllegalArgumentException e) {
            C18960nH.A0Q("MqttXplatServiceDelegate", e, "Illegal argument passed to register");
        } catch (RuntimeException e2) {
            if (!(e2.getCause() instanceof DeadObjectException)) {
                throw e2;
            }
            C18960nH.A0Q("MqttXplatServiceDelegate", e2, "Error subscribing connection config listener. System is dead");
        }
    }

    @Override // com.facebook.mqtt.service.XplatServiceDelegate
    public void A0R(EnumC58082it enumC58082it, String str) {
        int iOrdinal = enumC58082it.ordinal();
        C0C8 c0c8 = iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? C0C8.DISCONNECTED : C0C8.CONNECTED : C0C8.CONNECT_SENT : C0C8.CONNECTING;
        C58162j1 c58162j1 = (C58162j1) C272118f.A01(67398);
        long jNow = ((C0Js) C272118f.A01(65750)).now();
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        int iOrdinal2 = c0c8.ordinal();
        if (iOrdinal2 == 1) {
            C24750yX.A0G(fbUserSessionA06, 0);
            Integer num = C0RG.A1G;
            Integer num2 = C0RG.A00;
            C58162j1.A00(c58162j1, null, null, null, num, ((StartupStateMachine) c58162j1.A01.A00.get()).A00() == 3 ? num2 : C0RG.A01, num2, null, str, false);
            C36841iS c36841iS = (C36841iS) C272118f.A01(16679);
            if (c36841iS != null) {
                c36841iS.A00("dgwInitHelper:connect_sent");
            }
        } else if (iOrdinal2 == 2) {
            this.A01 = jNow;
            C27P c27p = (C27P) C272118f.A01(16749);
            c27p.A02.execute(new RunnableC58882l3(c27p, this.A03));
            long j = this.A01;
            C24750yX.A0G(fbUserSessionA06, 0);
            c58162j1.A02.set(j);
            Integer num3 = C0RG.A1O;
            Integer num4 = C0RG.A00;
            C58162j1.A00(c58162j1, null, null, null, num3, ((StartupStateMachine) c58162j1.A01.A00.get()).A00() == 3 ? num4 : C0RG.A01, num4, null, str, false);
        } else if (iOrdinal2 == 3) {
            this.A02 = jNow;
            C24750yX.A0G(fbUserSessionA06, 0);
            AtomicLong atomicLong = c58162j1.A02;
            if (atomicLong.get() != 0) {
                atomicLong.set(0L);
                C58162j1.A00(c58162j1, null, null, null, C0RG.A03, null, C0RG.A00, null, null, false);
            }
        }
        ((C27U) C272118f.A01(16750)).A02(new C2j2(c0c8, jNow, this.A01, this.A02));
    }
}
