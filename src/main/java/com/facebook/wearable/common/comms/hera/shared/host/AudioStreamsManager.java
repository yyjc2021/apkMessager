package com.facebook.wearable.common.comms.hera.shared.host;

import com.facebook.wearable.common.comms.hera.shared.bridge.HeraAudioRepo;
import com.facebook.wearable.common.comms.hera.shared.bridge.VirtualRawAudioSource;
import com.facebook.wearable.common.comms.hera.shared.context.HeraContext;
import com.facebook.wearable.common.comms.hera.shared.host.config.AudioIntegrationType;
import com.facebook.wearable.common.comms.hera.shared.host.config.HeraHostConfig;
import com.facebook.wearable.common.comms.hera.shared.p135native.MockRawAudioSink;
import com.facebook.wearable.common.comms.hera.shared.p135native.MockRawAudioSource;
import com.facebook.wearable.common.comms.hera.shared.p135native.NativeFeatures;
import com.facebook.wearable.common.comms.hera.shared.p135native.NativeLoopbackAudioSinkSource;
import com.facebook.wearable.common.comms.rtc.hera.intf.IAudioReceiver;
import com.facebook.wearable.common.comms.rtc.hera.intf.IAudioSender;
import com.facebook.wearable.common.comms.rtc.hera.intf.IRawAudioSink;
import com.facebook.wearable.common.comms.rtc.hera.intf.IRawAudioSource;
import com.meta.wearable.warp.core.utils.logging.WarpLog;
import java.util.Iterator;
import java.util.Map;
import java.util.function.BiConsumer;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC10760Rg;
import p000X.AbstractC36437HSs;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC50864Ofz;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0M7;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C42911uX;
import p000X.C48M;
import p000X.EnumC52197Pff;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC55829RqR;
import p000X.InterfaceC55830RqS;
import p000X.InterfaceC55920RsO;
import p000X.InterfaceC55921RsP;

/* loaded from: classes10.dex */
public final class AudioStreamsManager {
    public static final Companion Companion = new Companion();
    public static final String TAG = "Hera.AudioStreamsManager";
    public final IRawAudioSink audioSink;
    public final IRawAudioSource audioSource;
    public final C48M mutex;
    public final InterfaceC55920RsO remoteAudioEndpoint;
    public final Map remoteClients;

    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AudioIntegrationType.values().length];
            try {
                AbstractC36437HSs.A1T(AudioIntegrationType.DISABLED, iArr);
            } catch (NoSuchFieldError unused) {
            }
            try {
                AbstractC36437HSs.A1U(AudioIntegrationType.MOCK, iArr);
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AudioIntegrationType.LOOPBACK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AudioIntegrationType.RSYS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @DebugMetadata(m488c = "com.facebook.wearable.common.comms.hera.shared.host.AudioStreamsManager", m489f = "AudioStreamsManager.kt", i = {0, 0, 1}, m490l = {240, 205}, m491m = "onCallEnded", n = {"this", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0"})
    /* renamed from: com.facebook.wearable.common.comms.hera.shared.host.AudioStreamsManager$onCallEnded$1 */
    public final class C03171 extends C0M7 {
        public Object L$0;
        public Object L$1;
        public int label;
        public /* synthetic */ Object result;

        public C03171(InterfaceC09350Kg interfaceC09350Kg) {
            super(interfaceC09350Kg);
        }

        @Override // p000X.AbstractC09620Lt
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AudioStreamsManager.this.onCallEnded(this);
        }
    }

    @DebugMetadata(m488c = "com.facebook.wearable.common.comms.hera.shared.host.AudioStreamsManager", m489f = "AudioStreamsManager.kt", i = {0, 0, 0, 0, 1, 1, 1, 2, 2, 2, 2, 4, 4, 4}, m490l = {240, 174, 251, 179, 262, 184}, m491m = "onRemoteAvailability", n = {"this", "mediaFactory", "$this$withLock_u24default$iv", "remoteNodeId", "this", "client", "remoteNodeId", "this", "client", "$this$withLock_u24default$iv", "remoteNodeId", "this", "$this$withLock_u24default$iv", "remoteNodeId"}, s = {"L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "I$0", "L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "I$0"})
    /* renamed from: com.facebook.wearable.common.comms.hera.shared.host.AudioStreamsManager$onRemoteAvailability$1 */
    public final class C03181 extends C0M7 {
        public int I$0;
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public int label;
        public /* synthetic */ Object result;

        public C03181(InterfaceC09350Kg interfaceC09350Kg) {
            super(interfaceC09350Kg);
        }

        @Override // p000X.AbstractC09620Lt
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AudioStreamsManager.this.onRemoteAvailability(0, false, null, this);
        }
    }

    @DebugMetadata(m488c = "com.facebook.wearable.common.comms.hera.shared.host.AudioStreamsManager", m489f = "AudioStreamsManager.kt", i = {0, 0, 0, 1}, m490l = {240, 199}, m491m = "startClientAudioReceiver", n = {"this", "$this$withLock_u24default$iv", "remoteNodeId", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "I$0", "L$0"})
    /* renamed from: com.facebook.wearable.common.comms.hera.shared.host.AudioStreamsManager$startClientAudioReceiver$1 */
    public final class C03191 extends C0M7 {
        public int I$0;
        public Object L$0;
        public Object L$1;
        public int label;
        public /* synthetic */ Object result;

        public C03191(InterfaceC09350Kg interfaceC09350Kg) {
            super(interfaceC09350Kg);
        }

        @Override // p000X.AbstractC09620Lt
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AudioStreamsManager.this.startClientAudioReceiver(0, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AudioStreamsManager(HeraHostConfig heraHostConfig) {
        IRawAudioSource mockRawAudioSource;
        int iOrdinal;
        WarpLog.Companion companion;
        String str;
        C24750yX.A0G(heraHostConfig, 1);
        HeraContext heraContext = heraHostConfig.heraContext;
        String strA0t = AbstractC50863Ofy.A0t(InterfaceC55920RsO.class);
        if (strA0t == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        InterfaceC55920RsO interfaceC55920RsO = (InterfaceC55920RsO) heraContext.getObject(strA0t);
        if (interfaceC55920RsO == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.remoteAudioEndpoint = interfaceC55920RsO;
        int iOrdinal2 = heraHostConfig.audioIntegrationType.ordinal();
        IRawAudioSink mockRawAudioSink = null;
        if (iOrdinal2 == 0) {
            WarpLog.Companion.m483i(TAG, "Audio integration disabled.");
        } else if (iOrdinal2 == 1) {
            boolean zA1Z = C18P.A1Z(NativeFeatures.hasMockAudio$delegate);
            companion = WarpLog.Companion;
            if (zA1Z) {
                companion.m483i(TAG, "Mock audio source created.");
                mockRawAudioSource = new MockRawAudioSource();
                this.audioSource = mockRawAudioSource;
                iOrdinal = heraHostConfig.audioIntegrationType.ordinal();
                if (iOrdinal != 0) {
                }
                this.audioSink = mockRawAudioSink;
                this.remoteClients = C18N.A10();
                this.mutex = new C42911uX();
            }
            str = "Mock audio source not available!";
            companion.m481e(TAG, str, new String[0]);
        } else if (iOrdinal2 == 2) {
            NativeLoopbackAudioSinkSource.Companion companion2 = NativeLoopbackAudioSinkSource.Companion;
            boolean zA1Z2 = C18P.A1Z(NativeFeatures.hasLoopbackAudio$delegate);
            companion = WarpLog.Companion;
            if (zA1Z2) {
                companion.m483i(TAG, "Loopback audio source created.");
                mockRawAudioSource = companion2.getInstance();
                this.audioSource = mockRawAudioSource;
                iOrdinal = heraHostConfig.audioIntegrationType.ordinal();
                if (iOrdinal != 0) {
                }
                this.audioSink = mockRawAudioSink;
                this.remoteClients = C18N.A10();
                this.mutex = new C42911uX();
            }
            str = "Loopback audio source not available!";
            companion.m481e(TAG, str, new String[0]);
        } else {
            if (iOrdinal2 != 3) {
                throw C18N.A16();
            }
            boolean zA1Z3 = C18P.A1Z(NativeFeatures.hasRsysAudio$delegate);
            companion = WarpLog.Companion;
            if (zA1Z3) {
                companion.m483i(TAG, "Rsys audio source selected.");
                VirtualRawAudioSource virtualRawAudioSource = HeraAudioRepo.virtualRawAudioSource;
                virtualRawAudioSource.setVadEnabled(heraHostConfig.enableVadForIncomingAudio);
                mockRawAudioSource = virtualRawAudioSource;
                this.audioSource = mockRawAudioSource;
                iOrdinal = heraHostConfig.audioIntegrationType.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal == 1) {
                        boolean zA1Z4 = C18P.A1Z(NativeFeatures.hasMockAudio$delegate);
                        WarpLog.Companion companion3 = WarpLog.Companion;
                        if (zA1Z4) {
                            companion3.m483i(TAG, "Mock audio sink created.");
                            mockRawAudioSink = new MockRawAudioSink();
                        } else {
                            companion3.m481e(TAG, "Mock audio sink not available!", new String[0]);
                        }
                    } else if (iOrdinal == 2) {
                        NativeLoopbackAudioSinkSource.Companion companion4 = NativeLoopbackAudioSinkSource.Companion;
                        boolean zA1Z5 = C18P.A1Z(NativeFeatures.hasLoopbackAudio$delegate);
                        WarpLog.Companion companion5 = WarpLog.Companion;
                        if (zA1Z5) {
                            companion5.m483i(TAG, "Loopback audio sink created.");
                            mockRawAudioSink = companion4.getInstance();
                        } else {
                            companion5.m481e(TAG, "Loopback audio sink not available!", new String[0]);
                        }
                    } else {
                        if (iOrdinal != 3) {
                            throw C18N.A16();
                        }
                        boolean zA1Z6 = C18P.A1Z(NativeFeatures.hasRsysAudio$delegate);
                        WarpLog.Companion companion6 = WarpLog.Companion;
                        if (zA1Z6) {
                            companion6.m483i(TAG, "Rsys audio sink selected.");
                            mockRawAudioSink = HeraAudioRepo.virtualRawAudioSink;
                        } else {
                            companion6.m481e(TAG, "Rsys audio sink not available!", new String[0]);
                        }
                    }
                }
                this.audioSink = mockRawAudioSink;
                this.remoteClients = C18N.A10();
                this.mutex = new C42911uX();
            }
            str = "Rsys audio source not available!";
            companion.m481e(TAG, str, new String[0]);
        }
        mockRawAudioSource = null;
        this.audioSource = mockRawAudioSource;
        iOrdinal = heraHostConfig.audioIntegrationType.ordinal();
        if (iOrdinal != 0) {
        }
        this.audioSink = mockRawAudioSink;
        this.remoteClients = C18N.A10();
        this.mutex = new C42911uX();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object startClientAudioReceiver(int i, InterfaceC09350Kg interfaceC09350Kg) throws Throwable {
        C03191 c03191;
        C48M c48m;
        AudioStreamsManager audioStreamsManager;
        if (interfaceC09350Kg instanceof C03191) {
            c03191 = (C03191) interfaceC09350Kg;
            int i2 = c03191.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c03191.label = i2 - Integer.MIN_VALUE;
            } else {
                c03191 = new C03191(interfaceC09350Kg);
            }
        }
        Object obj = c03191.result;
        C0AY c0ay = C0AY.A02;
        int i3 = c03191.label;
        try {
            if (i3 == 0) {
                C0AX.A01(obj);
                c48m = this.mutex;
                c03191.L$0 = this;
                c03191.L$1 = c48m;
                c03191.I$0 = i;
                c03191.label = 1;
                if (c48m.Bej(c03191) == c0ay) {
                    return c0ay;
                }
                audioStreamsManager = this;
            } else {
                if (i3 != 1) {
                    if (i3 != 2) {
                        throw AnonymousClass001.A0N();
                    }
                    c48m = (C48M) c03191.L$0;
                    try {
                        C0AX.A01(obj);
                        c48m.DGa(null);
                        return C0Es.A00;
                    } catch (Throwable th) {
                        th = th;
                        c48m.DGa(null);
                        throw th;
                    }
                }
                i = c03191.I$0;
                c48m = (C48M) c03191.L$1;
                audioStreamsManager = (AudioStreamsManager) c03191.L$0;
                C0AX.A01(obj);
            }
            RemoteClientAudioState remoteClientAudioState = (RemoteClientAudioState) audioStreamsManager.remoteClients.get(new Integer(i));
            if (remoteClientAudioState != null) {
                c03191.L$0 = c48m;
                c03191.L$1 = null;
                c03191.label = 2;
                remoteClientAudioState.initAndStartReceiver(c03191);
            }
            c48m.DGa(null);
            return C0Es.A00;
        } catch (Throwable th2) {
            th = th2;
            c48m.DGa(null);
            throw th;
        }
    }

    public final String getDebugStats() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        synchronized (this.remoteClients) {
            if (this.remoteClients.isEmpty()) {
                sbA0k.append("no remote clients available");
                sbA0k.append('\n');
            } else {
                Map map = this.remoteClients;
                final AudioStreamsManager$getDebugStats$1$1 audioStreamsManager$getDebugStats$1$1 = new AudioStreamsManager$getDebugStats$1$1(sbA0k);
                map.forEach(new BiConsumer(audioStreamsManager$getDebugStats$1$1) { // from class: com.facebook.wearable.common.comms.hera.shared.host.AudioStreamsManager$sam$java_util_function_BiConsumer$0
                    public final /* synthetic */ Function2 function;

                    {
                        C24750yX.A0G(audioStreamsManager$getDebugStats$1$1, 1);
                        this.function = audioStreamsManager$getDebugStats$1$1;
                    }

                    @Override // java.util.function.BiConsumer
                    public final /* synthetic */ void accept(Object obj, Object obj2) {
                        this.function.invoke(obj, obj2);
                    }
                });
            }
        }
        return C24750yX.A03(sbA0k);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0064 A[Catch: all -> 0x007a, LOOP:0: B:22:0x005e->B:24:0x0064, LOOP_END, TryCatch #0 {all -> 0x007a, blocks: (B:21:0x005b, B:22:0x005e, B:24:0x0064, B:25:0x0074, B:20:0x0054), top: B:31:0x001b }] */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.48M] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v4, types: [X.48M, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object onCallEnded(InterfaceC09350Kg interfaceC09350Kg) {
        C03171 c03171;
        AudioStreamsManager audioStreamsManager;
        C48M c48m;
        Iterator itA0u;
        if (interfaceC09350Kg instanceof C03171) {
            c03171 = (C03171) interfaceC09350Kg;
            int i = c03171.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03171.label = i - Integer.MIN_VALUE;
            } else {
                c03171 = new C03171(interfaceC09350Kg);
            }
        }
        Object obj = c03171.result;
        C0AY c0ay = C0AY.A02;
        ?? r1 = c03171.label;
        try {
            if (r1 == 0) {
                C0AX.A01(obj);
                C48M c48m2 = this.mutex;
                c03171.L$0 = this;
                c03171.L$1 = c48m2;
                c03171.label = 1;
                if (c48m2.Bej(c03171) == c0ay) {
                    return c0ay;
                }
                audioStreamsManager = this;
                c48m = c48m2;
            } else {
                if (r1 != 1) {
                    if (r1 != 2) {
                        throw AnonymousClass001.A0N();
                    }
                    itA0u = (Iterator) c03171.L$1;
                    C48M c48m3 = (C48M) c03171.L$0;
                    C0AX.A01(obj);
                    r1 = c48m3;
                    while (itA0u.hasNext()) {
                        RemoteClientAudioState remoteClientAudioState = (RemoteClientAudioState) itA0u.next();
                        c03171.L$0 = r1;
                        c03171.L$1 = itA0u;
                        c03171.label = 2;
                        remoteClientAudioState.deinitReceiver(c03171);
                    }
                    return C0Es.A00;
                }
                C48M c48m4 = (C48M) c03171.L$1;
                audioStreamsManager = (AudioStreamsManager) c03171.L$0;
                C0AX.A01(obj);
                c48m = c48m4;
            }
            itA0u = C18O.A0u(audioStreamsManager.remoteClients);
            r1 = c48m;
            while (itA0u.hasNext()) {
            }
            return C0Es.A00;
        } finally {
            r1.DGa(null);
        }
    }

    public final Object onCallStarting(int i, InterfaceC09350Kg interfaceC09350Kg) throws Throwable {
        WarpLog.Companion.m478d(TAG, AbstractC10760Rg.A0V("onCallStarting: Starting Client audio receiver for remoteNodeId=", i));
        Object objStartClientAudioReceiver = startClientAudioReceiver(i, interfaceC09350Kg);
        return objStartClientAudioReceiver != C0AY.A02 ? C0Es.A00 : objStartClientAudioReceiver;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00d7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object onRemoteAvailability(int i, boolean z, InterfaceC55829RqR interfaceC55829RqR, InterfaceC09350Kg interfaceC09350Kg) {
        C03181 c03181;
        AudioStreamsManager audioStreamsManager;
        AudioStreamsManager audioStreamsManager2;
        C48M c48m;
        RemoteClientAudioState remoteClientAudioState;
        C48M c48m2;
        RemoteClientAudioState remoteClientAudioState2;
        C48M c48m3;
        C48M c48m4;
        RemoteClientAudioState remoteClientAudioState3;
        if (interfaceC09350Kg instanceof C03181) {
            c03181 = (C03181) interfaceC09350Kg;
            int i2 = c03181.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c03181.label = i2 - Integer.MIN_VALUE;
            } else {
                c03181 = new C03181(interfaceC09350Kg);
            }
        }
        Object obj = c03181.result;
        C0AY c0ay = C0AY.A02;
        try {
            switch (c03181.label) {
                case 0:
                    C0AX.A01(obj);
                    WarpLog.Companion companion = WarpLog.Companion;
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("onRemoteAvailability: remoteNodeId=");
                    sbA0k.append(i);
                    companion.m478d(TAG, AbstractC50864Ofz.A17(", available=", sbA0k, z));
                    C48M c48m5 = this.mutex;
                    c03181.L$0 = this;
                    if (!z) {
                        c03181.L$1 = c48m5;
                        c03181.I$0 = i;
                        c03181.label = 5;
                        if (c48m5.Bej(c03181) == c0ay) {
                            return c0ay;
                        }
                        audioStreamsManager = this;
                        c48m4 = c48m5;
                        remoteClientAudioState3 = (RemoteClientAudioState) audioStreamsManager.remoteClients.remove(new Integer(i));
                        if (remoteClientAudioState3 != null) {
                            c03181.L$0 = null;
                            c03181.L$1 = null;
                            c03181.label = 6;
                            remoteClientAudioState3.deinitSenderReceiver(c03181);
                            c48m3 = c48m4;
                        }
                        return C0Es.A00;
                    }
                    c03181.L$1 = interfaceC55829RqR;
                    c03181.L$2 = c48m5;
                    c03181.I$0 = i;
                    c03181.label = 1;
                    if (c48m5.Bej(c03181) == c0ay) {
                        return c0ay;
                    }
                    audioStreamsManager2 = this;
                    c48m = c48m5;
                    if (!audioStreamsManager2.remoteClients.containsKey(new Integer(i))) {
                        RemoteClientAudioState remoteClientAudioState4 = new RemoteClientAudioState(audioStreamsManager2, i, interfaceC55829RqR, true);
                        c03181.L$0 = audioStreamsManager2;
                        c03181.L$1 = remoteClientAudioState4;
                        c03181.L$2 = null;
                        c03181.I$0 = i;
                        c03181.label = 2;
                        remoteClientAudioState4.initAndStartSender(c03181);
                        remoteClientAudioState = remoteClientAudioState4;
                        c48m2 = audioStreamsManager2.mutex;
                        c03181.L$0 = audioStreamsManager2;
                        c03181.L$1 = remoteClientAudioState;
                        c03181.L$2 = c48m2;
                        c03181.I$0 = i;
                        c03181.label = 3;
                        remoteClientAudioState2 = remoteClientAudioState;
                        if (c48m2.Bej(c03181) == c0ay) {
                            return c0ay;
                        }
                        try {
                            audioStreamsManager2.remoteClients.put(new Integer(i), remoteClientAudioState2);
                            C0Es c0Es = C0Es.A00;
                            c48m2.DGa(null);
                            if (AbstractC93744aC.A0h(EnumC52197Pff.A00, i) != EnumC52197Pff.A03) {
                                return c0Es;
                            }
                            c03181.L$0 = null;
                            c03181.L$1 = null;
                            c03181.L$2 = null;
                            c03181.label = 4;
                            remoteClientAudioState2.initAndStartReceiver(c03181);
                            c48m3 = remoteClientAudioState2;
                        } finally {
                            c48m2.DGa(null);
                        }
                    }
                    return C0Es.A00;
                case 1:
                    i = c03181.I$0;
                    C48M c48m6 = (C48M) c03181.L$2;
                    interfaceC55829RqR = (InterfaceC55829RqR) c03181.L$1;
                    audioStreamsManager2 = (AudioStreamsManager) c03181.L$0;
                    C0AX.A01(obj);
                    c48m = c48m6;
                    if (!audioStreamsManager2.remoteClients.containsKey(new Integer(i))) {
                    }
                    return C0Es.A00;
                case 2:
                    i = c03181.I$0;
                    RemoteClientAudioState remoteClientAudioState5 = (RemoteClientAudioState) c03181.L$1;
                    audioStreamsManager2 = (AudioStreamsManager) c03181.L$0;
                    C0AX.A01(obj);
                    remoteClientAudioState = remoteClientAudioState5;
                    c48m2 = audioStreamsManager2.mutex;
                    c03181.L$0 = audioStreamsManager2;
                    c03181.L$1 = remoteClientAudioState;
                    c03181.L$2 = c48m2;
                    c03181.I$0 = i;
                    c03181.label = 3;
                    remoteClientAudioState2 = remoteClientAudioState;
                    if (c48m2.Bej(c03181) == c0ay) {
                    }
                    audioStreamsManager2.remoteClients.put(new Integer(i), remoteClientAudioState2);
                    C0Es c0Es2 = C0Es.A00;
                    c48m2.DGa(null);
                    if (AbstractC93744aC.A0h(EnumC52197Pff.A00, i) != EnumC52197Pff.A03) {
                    }
                    break;
                case 3:
                    i = c03181.I$0;
                    c48m2 = (C48M) c03181.L$2;
                    RemoteClientAudioState remoteClientAudioState6 = (RemoteClientAudioState) c03181.L$1;
                    audioStreamsManager2 = (AudioStreamsManager) c03181.L$0;
                    C0AX.A01(obj);
                    remoteClientAudioState2 = remoteClientAudioState6;
                    audioStreamsManager2.remoteClients.put(new Integer(i), remoteClientAudioState2);
                    C0Es c0Es22 = C0Es.A00;
                    c48m2.DGa(null);
                    if (AbstractC93744aC.A0h(EnumC52197Pff.A00, i) != EnumC52197Pff.A03) {
                    }
                    break;
                case 4:
                case 6:
                    C0AX.A01(obj);
                    return C0Es.A00;
                case 5:
                    i = c03181.I$0;
                    C48M c48m7 = (C48M) c03181.L$1;
                    audioStreamsManager = (AudioStreamsManager) c03181.L$0;
                    C0AX.A01(obj);
                    c48m4 = c48m7;
                    remoteClientAudioState3 = (RemoteClientAudioState) audioStreamsManager.remoteClients.remove(new Integer(i));
                    if (remoteClientAudioState3 != null) {
                    }
                    return C0Es.A00;
                default:
                    throw AnonymousClass001.A0N();
            }
        } catch (Throwable th) {
            c48m3.DGa(null);
            throw th;
        }
    }

    public final Object release(InterfaceC09350Kg interfaceC09350Kg) {
        WarpLog.Companion.m478d(TAG, "release audio source and sink");
        IRawAudioSource iRawAudioSource = this.audioSource;
        if (iRawAudioSource != null) {
            iRawAudioSource.release();
        }
        IRawAudioSink iRawAudioSink = this.audioSink;
        if (iRawAudioSink != null) {
            iRawAudioSink.release();
        }
        return C0Es.A00;
    }

    public final void setAudioEnabled(int i, boolean z) {
        WarpLog.Companion companion = WarpLog.Companion;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("setAudioEnabled: remoteNodeId=");
        sbA0k.append(i);
        companion.m478d(TAG, AbstractC50864Ofz.A17(", enabled=", sbA0k, z));
        RemoteClientAudioState remoteClientAudioState = (RemoteClientAudioState) AbstractC93744aC.A0h(this.remoteClients, i);
        if (remoteClientAudioState != null) {
            remoteClientAudioState.audioEnabled = z;
        }
    }

    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public Companion() {
        }
    }

    public final class RemoteClientAudioState {
        public boolean audioEnabled;
        public final IAudioReceiver audioReceiver;
        public final IAudioSender audioSender;
        public final InterfaceC55829RqR mediaFactory;
        public final int remoteNodeId;
        public final /* synthetic */ AudioStreamsManager this$0;

        public RemoteClientAudioState(AudioStreamsManager audioStreamsManager, int i, InterfaceC55829RqR interfaceC55829RqR, boolean z) {
            C24750yX.A0G(interfaceC55829RqR, 3);
            this.this$0 = audioStreamsManager;
            this.remoteNodeId = i;
            this.mediaFactory = interfaceC55829RqR;
            this.audioEnabled = z;
            IRawAudioSource iRawAudioSource = audioStreamsManager.audioSource;
            InterfaceC55921RsP interfaceC55921RsPCreateMediaSender = iRawAudioSource != null ? interfaceC55829RqR.createMediaSender(i, iRawAudioSource) : null;
            this.audioSender = interfaceC55921RsPCreateMediaSender instanceof IAudioSender ? (IAudioSender) interfaceC55921RsPCreateMediaSender : null;
            IRawAudioSink iRawAudioSink = audioStreamsManager.audioSink;
            InterfaceC55830RqS interfaceC55830RqSCreateMediaReceiver = iRawAudioSink != null ? interfaceC55829RqR.createMediaReceiver(i, iRawAudioSink, null, null, null, false, false) : null;
            this.audioReceiver = interfaceC55830RqSCreateMediaReceiver instanceof IAudioReceiver ? (IAudioReceiver) interfaceC55830RqSCreateMediaReceiver : null;
        }

        public final Object deinitReceiver(InterfaceC09350Kg interfaceC09350Kg) {
            IAudioReceiver iAudioReceiver = this.audioReceiver;
            if (iAudioReceiver != null) {
                AudioStreamsManager audioStreamsManager = this.this$0;
                WarpLog.Companion.m478d(AudioStreamsManager.TAG, "Deinit and disconnect audio receiver");
                iAudioReceiver.disconnect();
                audioStreamsManager.remoteAudioEndpoint.removeLocalAudioReceiver(iAudioReceiver);
            }
            return C0Es.A00;
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x004d  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object deinitSenderReceiver(InterfaceC09350Kg interfaceC09350Kg) {
            C0316x3cc14786 c0316x3cc14786;
            RemoteClientAudioState remoteClientAudioState;
            if (interfaceC09350Kg instanceof C0316x3cc14786) {
                c0316x3cc14786 = (C0316x3cc14786) interfaceC09350Kg;
                int i = c0316x3cc14786.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c0316x3cc14786.label = i - Integer.MIN_VALUE;
                } else {
                    c0316x3cc14786 = new C0316x3cc14786(this, interfaceC09350Kg);
                }
            }
            Object obj = c0316x3cc14786.result;
            int i2 = c0316x3cc14786.label;
            if (i2 == 0) {
                C0AX.A01(obj);
                c0316x3cc14786.L$0 = this;
                c0316x3cc14786.label = 1;
                deinitReceiver(c0316x3cc14786);
                remoteClientAudioState = this;
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                remoteClientAudioState = (RemoteClientAudioState) c0316x3cc14786.L$0;
                C0AX.A01(obj);
            }
            WarpLog.Companion companion = WarpLog.Companion;
            companion.m478d(AudioStreamsManager.TAG, "stopping audio sender");
            IAudioSender iAudioSender = remoteClientAudioState.audioSender;
            if (iAudioSender != null) {
                AudioStreamsManager audioStreamsManager = remoteClientAudioState.this$0;
                companion.m478d(AudioStreamsManager.TAG, "deactivate and remove audio sender");
                iAudioSender.deactivate();
                audioStreamsManager.remoteAudioEndpoint.removeLocalAudioSender(iAudioSender);
            }
            return C0Es.A00;
        }

        public final boolean getAudioEnabled() {
            return this.audioEnabled;
        }

        public final String getDebugStats() {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("ASend:");
            IAudioSender iAudioSender = this.audioSender;
            sbA0k.append(iAudioSender != null ? iAudioSender.getDebugStats() : "No ASend");
            sbA0k.append('\n');
            sbA0k.append("ARecv:");
            IAudioReceiver iAudioReceiver = this.audioReceiver;
            sbA0k.append(iAudioReceiver != null ? iAudioReceiver.getDebugStats() : "No ARecv");
            sbA0k.append('\n');
            return C24750yX.A03(sbA0k);
        }

        public final Object initAndStartReceiver(InterfaceC09350Kg interfaceC09350Kg) {
            IAudioReceiver iAudioReceiver = this.audioReceiver;
            if (iAudioReceiver != null) {
                AudioStreamsManager audioStreamsManager = this.this$0;
                WarpLog.Companion.m478d(AudioStreamsManager.TAG, "Initiating and starting audio receiver");
                audioStreamsManager.remoteAudioEndpoint.addLocalAudioReceiver(iAudioReceiver, this.remoteNodeId, iAudioReceiver.getStreamId());
                iAudioReceiver.connect();
            }
            return C0Es.A00;
        }

        public final Object initAndStartSender(InterfaceC09350Kg interfaceC09350Kg) {
            IAudioSender iAudioSender = this.audioSender;
            if (iAudioSender != null) {
                AudioStreamsManager audioStreamsManager = this.this$0;
                WarpLog.Companion.m478d(AudioStreamsManager.TAG, "Initiating and starting audio sender");
                audioStreamsManager.remoteAudioEndpoint.addLocalAudioSender(iAudioSender, this.remoteNodeId, iAudioSender.getStreamId());
                iAudioSender.activate();
            }
            return C0Es.A00;
        }

        public final void setAudioEnabled(boolean z) {
            this.audioEnabled = z;
        }

        public /* synthetic */ RemoteClientAudioState(AudioStreamsManager audioStreamsManager, int i, InterfaceC55829RqR interfaceC55829RqR, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(audioStreamsManager, i, interfaceC55829RqR, (i2 & 4) != 0 ? true : z);
        }
    }
}
