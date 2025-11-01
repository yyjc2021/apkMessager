package com.facebook.rsys.sdk;

import android.content.Context;
import com.facebook.rsys.appdrivenaudio.gen.AudioStateManagerProxy;
import com.facebook.rsys.appinfo.gen.AppInfo;
import com.facebook.rsys.callcontext.gen.CallContext;
import com.facebook.rsys.callintent.gen.CallIntent;
import com.facebook.rsys.callintent.gen.CallIntentFactory;
import com.facebook.rsys.callmanager.callclient.gen.CallManagerCallClient;
import com.facebook.rsys.callmanager.callintentcommon.gen.InitCallCallback;
import com.facebook.rsys.callmanager.callintentcommon.gen.InitCallConfig;
import com.facebook.rsys.callmanager.gen.Call;
import com.facebook.rsys.callmanager.gen.CallApi;
import com.facebook.rsys.callmanager.gen.CallManagerClient;
import com.facebook.rsys.callmanager.gen.UnregisterCallback;
import com.facebook.rsys.callmanager.gen.UserContext;
import com.facebook.rsys.crypto.gen.CryptoContextHolder;
import com.facebook.rsys.environmentvariables.gen.EnvironmentVariablesProxy;
import com.facebook.rsys.execution.gen.TaskExecutor;
import com.facebook.rsys.filelogging.gen.LargeLogUploadProxy;
import com.facebook.rsys.log.gen.LogPersistenceProxy;
import com.facebook.rsys.logringbuffer.gen.LogRingBufferProxy;
import com.facebook.rsys.outgoingcallconfig.gen.OutgoingCallConfig;
import com.facebook.rsys.overlayconfigmanager.OverlayConfigManagerHolder;
import com.facebook.rsys.sdk.RsysSdkImpl;
import com.facebook.rsys.turnallocation.gen.TurnAllocationProxy;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC12320Yq;
import p000X.AbstractC12330Yr;
import p000X.AbstractC165637oT;
import p000X.AbstractC198769aG;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.AnonymousClass913;
import p000X.AnonymousClass916;
import p000X.C0AV;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0K4;
import p000X.C0PP;
import p000X.C18N;
import p000X.C18O;
import p000X.C191228zL;
import p000X.C1915890x;
import p000X.C1915990y;
import p000X.C1FJ;
import p000X.C20050pB;
import p000X.C22419AlJ;
import p000X.C22685Apl;
import p000X.C22686Apm;
import p000X.C22688Apo;
import p000X.C22712AqD;
import p000X.C24750yX;
import p000X.C36550HYd;
import p000X.C90l;
import p000X.C90z;
import p000X.InterfaceC09350Kg;

/* loaded from: classes5.dex */
public final class RsysSdkImpl {
    public final Context A00;
    public final AnonymousClass916 A01;
    public final C22686Apm A02;
    public final CallManagerClient A03;
    public final EnvironmentVariablesProxy A04;
    public final TaskExecutor A05;
    public final TaskExecutor A06;
    public final Map A07;
    public final Map A08;
    public final CopyOnWriteArraySet A09;
    public final C0K4 A0A;
    public final C0K4 A0B;
    public final C0K4 A0C;
    public final C0K4 A0D;
    public final Function1 A0E;
    public final Function1 A0F;
    public final boolean A0G;

    public RsysSdkImpl(Context context, AnonymousClass916 anonymousClass916, CallManagerClient callManagerClient, TaskExecutor taskExecutor, TaskExecutor taskExecutor2, Function1 function1, Function1 function12, Function1 function13, boolean z) {
        C18O.A1M(taskExecutor, 3, taskExecutor2);
        AbstractC165637oT.A1O(function12, function13);
        this.A00 = context;
        this.A03 = callManagerClient;
        this.A06 = taskExecutor;
        this.A05 = taskExecutor2;
        this.A01 = anonymousClass916;
        this.A0G = z;
        this.A0E = function12;
        this.A0F = function13;
        this.A07 = Collections.synchronizedMap(C18N.A10());
        this.A08 = Collections.synchronizedMap(C18N.A10());
        this.A09 = new CopyOnWriteArraySet();
        this.A0B = AnonymousClass016.A01(new C22688Apo(23, function1, this));
        this.A04 = this.A03.getEnvironmentVariables();
        this.A02 = new C22686Apm(this, 1);
        this.A0D = AnonymousClass016.A01(AnonymousClass913.A00);
        this.A0A = C191228zL.A00(this, 31);
        this.A0C = C191228zL.A00(this, 32);
        C20050pB.loadLibrary("simplejni");
    }

    public static final SettableFuture A00(final C22685Apl c22685Apl, C1915890x c1915890x, final RsysSdkImpl rsysSdkImpl) {
        CallIntent callIntent = (CallIntent) c22685Apl.A01;
        C24750yX.A0B(callIntent.callContext.selfId);
        synchronized (c1915890x) {
            if (!c1915890x.A00) {
                c1915890x.A00 = true;
                C36550HYd c36550HYd = c1915890x.A01;
                CallManagerCallClient callManagerCallClient = (CallManagerCallClient) rsysSdkImpl.A0B.getValue();
                String str = c36550HYd.A03;
                AppInfo appInfo = (AppInfo) c36550HYd.A00;
                C90z c90z = (C90z) c36550HYd.A01;
                CryptoContextHolder cryptoContextHolder = (CryptoContextHolder) c90z.A00.getValue();
                LogPersistenceProxy logPersistenceProxy = (LogPersistenceProxy) c90z.A02.getValue();
                LargeLogUploadProxy largeLogUploadProxy = (LargeLogUploadProxy) c90z.A01.getValue();
                C1915990y c1915990y = c90z.A07;
                callManagerCallClient.registerUser(new UserContext(str, null, appInfo, cryptoContextHolder, null, null, logPersistenceProxy, largeLogUploadProxy, c1915990y.A0B, (OverlayConfigManagerHolder) c90z.A04.getValue(), (TurnAllocationProxy) c90z.A06.getValue(), null, null, c1915990y.A04, ((CallIntentFactory) rsysSdkImpl.A0A.getValue()).getPerfLogger(str, appInfo.appId), null, (LogRingBufferProxy) c90z.A03.getValue()), null);
            }
        }
        final SettableFuture settableFutureA0f = C18N.A0f();
        ((CallManagerCallClient) rsysSdkImpl.A0B.getValue()).initCall(new InitCallConfig(callIntent, AnonymousClass001.A0v((Collection) c22685Apl.A03), c22685Apl.A05), new InitCallCallback() { // from class: X.90b
            @Override // com.facebook.rsys.callmanager.callintentcommon.gen.InitCallCallback
            public AudioStateManagerProxy getAudioStateManagerProxy(String str2) {
                return null;
            }

            @Override // com.facebook.rsys.callmanager.callintentcommon.gen.InitCallCallback
            public void onCall(Call call) {
                C24750yX.A0G(call, 0);
                C22685Apl c22685Apl2 = c22685Apl;
                CallIntent callIntent2 = (CallIntent) c22685Apl2.A01;
                String str2 = callIntent2.localCallId;
                C24750yX.A0B(str2);
                CallContext callContext = callIntent2.callContext;
                C24750yX.A0B(callContext);
                C9U2 c9u2 = (C9U2) c22685Apl2.A00;
                C9U6 c9u6 = (C9U6) c22685Apl2.A02;
                RsysSdkImpl rsysSdkImpl2 = rsysSdkImpl;
                AnonymousClass916 anonymousClass916 = rsysSdkImpl2.A01;
                C90e c90e = new C90e(rsysSdkImpl2.A00, anonymousClass916, c9u2, callContext, (CallApi) rsysSdkImpl2.A0F.invoke(call), c9u6, rsysSdkImpl2.A06, (C8PV) rsysSdkImpl2.A0E.invoke(call), str2);
                Map map = rsysSdkImpl2.A07;
                C24750yX.A0C(map);
                map.put(c90e.A03, c90e);
                c90e.A6P(rsysSdkImpl2.A02);
                Iterator it = rsysSdkImpl2.A09.iterator();
                while (it.hasNext()) {
                    it.next();
                }
                settableFutureA0f.set(new C90g(c90e));
            }

            @Override // com.facebook.rsys.callmanager.callintentcommon.gen.InitCallCallback
            public void onCallRemoved(Call call) {
            }
        });
        return settableFutureA0f;
    }

    public ListenableFuture A01(C22685Apl c22685Apl) {
        ListenableFuture c1fj;
        AbstractC12320Yq.A01("RsysSdkImpl::initCall");
        try {
            CallIntent callIntent = (CallIntent) c22685Apl.A01;
            final String str = callIntent.callContext.selfId;
            C1915890x c1915890x = (C1915890x) this.A08.get(C18N.A17(str, callIntent.appId));
            if (c1915890x == null) {
                C24750yX.A0F(str);
                c1fj = new C1FJ(new AbstractC198769aG(str) { // from class: X.9UL
                    public final String A00;

                    {
                        C24750yX.A0G(str, 1);
                        this.A00 = str;
                    }

                    public boolean equals(Object obj) {
                        return this == obj || ((obj instanceof C9UL) && C24750yX.areEqual(this.A00, ((C9UL) obj).A00));
                    }

                    public int hashCode() {
                        return this.A00.hashCode();
                    }
                });
            } else {
                SettableFuture settableFutureA0f = C18N.A0f();
                OutgoingCallConfig outgoingCallConfig = callIntent.outgoingCallConfig;
                if (outgoingCallConfig != null) {
                    final C90l c90l = outgoingCallConfig.startWithVideo ? C90l.A04 : C90l.A03;
                    if (this.A01 != null) {
                        new C22419AlJ(38, this, c90l, c22685Apl, settableFutureA0f, c1915890x).invoke(AnonymousClass001.A0K());
                        c1fj = settableFutureA0f;
                    } else {
                        String[] strArr = c90l.permissions;
                        int length = strArr.length;
                        int i = 0;
                        while (true) {
                            if (i >= length) {
                                break;
                            }
                            String str2 = strArr[i];
                            if (this.A00.checkSelfPermission(str2) != -1) {
                                i++;
                            } else if (str2 != null) {
                                settableFutureA0f.set(new AbstractC198769aG(c90l) { // from class: X.9UJ
                                    public final C90l A00;

                                    {
                                        this.A00 = c90l;
                                    }

                                    public boolean equals(Object obj) {
                                        return this == obj || ((obj instanceof C9UJ) && this.A00 == ((C9UJ) obj).A00);
                                    }

                                    public int hashCode() {
                                        return this.A00.hashCode();
                                    }
                                });
                                c1fj = settableFutureA0f;
                            }
                        }
                        settableFutureA0f.setFuture(A00(c22685Apl, c1915890x, this));
                        c1fj = settableFutureA0f;
                    }
                } else {
                    settableFutureA0f.setFuture(A00(c22685Apl, c1915890x, this));
                    c1fj = settableFutureA0f;
                }
            }
            return c1fj;
        } finally {
            AbstractC12330Yr.A00();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A02(String str, String str2, InterfaceC09350Kg interfaceC09350Kg) {
        C22712AqD c22712AqD;
        RsysSdkImpl rsysSdkImpl;
        if (C22712AqD.A02(30, interfaceC09350Kg)) {
            c22712AqD = (C22712AqD) interfaceC09350Kg;
            int i = c22712AqD.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22712AqD.A00 = i - Integer.MIN_VALUE;
            } else {
                c22712AqD = new C22712AqD(this, interfaceC09350Kg, 30);
            }
        }
        Object obj = c22712AqD.A04;
        C0AY c0ay = C0AY.A02;
        int i2 = c22712AqD.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            C1915890x c1915890x = (C1915890x) this.A08.remove(C18N.A17(str, str2));
            if (c1915890x != null) {
                if (c1915890x.A00) {
                    c22712AqD.A01 = this;
                    c22712AqD.A02 = str;
                    c22712AqD.A03 = str2;
                    c22712AqD.A00 = 1;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0PP.A01;
                    final C0PP c0pp = new C0PP(C0AV.A02(c22712AqD));
                    ((CallManagerCallClient) this.A0B.getValue()).unregisterUser(str, str2, new UnregisterCallback() { // from class: X.9U5
                        @Override // com.facebook.rsys.callmanager.gen.UnregisterCallback
                        public void onUnregister(String str3) {
                            c0pp.resumeWith(C0Es.A00);
                        }
                    });
                    if (c0pp.A00() == c0ay) {
                        return c0ay;
                    }
                }
                rsysSdkImpl = this;
            }
            return C0Es.A00;
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        str2 = (String) c22712AqD.A03;
        str = (String) c22712AqD.A02;
        rsysSdkImpl = (RsysSdkImpl) c22712AqD.A01;
        C0AX.A01(obj);
        ((CallIntentFactory) rsysSdkImpl.A0A.getValue()).unregisterUser(str, str2, null);
        return C0Es.A00;
    }
}
