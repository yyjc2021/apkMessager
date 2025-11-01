package com.facebook.wearable.common.comms.hera.shared.logging;

import com.facebook.endtoend.EndToEnd;
import com.facebook.wearable.common.comms.hera.host.intf.IHeraHostEventLogger;
import com.facebook.wearable.common.comms.rtc.callengine2.callcore.proto.Call;
import com.facebook.wearable.common.comms.rtc.callengine2.callcore.proto.CallIntent;
import com.facebook.wearable.common.comms.rtc.hera.proto.CallEventMessage;
import com.facebook.wearable.common.comms.rtc.hera.proto.ConsoleMessage;
import com.facebook.wearable.common.comms.rtc.hera.proto.ImmutableDeviceInfoMessage;
import com.facebook.wearable.common.comms.rtc.hera.proto.LogMessage;
import com.facebook.wearable.common.comms.rtc.hera.proto.MutableDeviceInfoMessage;
import com.meta.hera.engine.device.DevicePeripheralState;
import com.meta.wearable.comms.calling.hera.engine.audio.FeatureAudioTelemetryEvent;
import com.meta.wearable.comms.calling.hera.engine.audio.FeatureAudioTelemetryProxy;
import com.meta.wearable.comms.calling.hera.engine.core.FeatureCoreTelemetryEvent;
import com.meta.wearable.comms.calling.hera.engine.core.FeatureCoreTelemetryProxy;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC10760Rg;
import p000X.AbstractC11850Vz;
import p000X.AbstractC18130li;
import p000X.AbstractC18180ln;
import p000X.AbstractC36437HSs;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC51198OmT;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C0RQ;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C51197OmS;
import p000X.C52043PTr;
import p000X.EnumC51196OmQ;
import p000X.EnumC52262PjU;
import p000X.EnumC52263PjV;
import p000X.EnumC52265PjX;
import p000X.EnumC52268Pja;
import p000X.EnumC52274Pjg;
import p000X.Pd4;

/* loaded from: classes10.dex */
public abstract class HeraHostEventLoggerBase implements IHeraHostEventLogger {
    public String activeWearableDeviceIdentifier;
    public String currentCallId;
    public String currentMediaStreamSessionId;
    public String lastCallId;
    public String lastUsedWearableDeviceIdentifier;
    public WearableDeviceInfo lastUsedWearableDeviceInfo;
    public final Map callIdToRemoteIdMap = Collections.synchronizedMap(C18N.A10());
    public final Map remoteNodeIdToDeviceIdMap = C18N.A10();
    public final Map wearableDevices = C18N.A10();
    public int lastLogSequenceNumber = -1;
    public final CopyOnWriteArrayList missingLogs = AbstractC50863Ofy.A16();
    public final String defaultUnknown = "";
    public final String defaultDeprecated = "DEPRECATED";
    public String currentCallType = "";
    public EnumC52262PjU currentCallRole = EnumC52262PjU.UNKNOWN_ROLE;
    public final FeatureCoreTelemetryProxy coreTelemetryProxy = new FeatureCoreTelemetryProxy() { // from class: com.facebook.wearable.common.comms.hera.shared.logging.HeraHostEventLoggerBase$coreTelemetryProxy$1

        /* loaded from: classes11.dex */
        public abstract /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[FeatureCoreTelemetryEvent.values().length];
                try {
                    iArr[FeatureCoreTelemetryEvent.CALL_ADDED.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[FeatureCoreTelemetryEvent.CALL_CONNECTING.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[FeatureCoreTelemetryEvent.CALL_CONNECTED.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[FeatureCoreTelemetryEvent.CALL_RECONNECTING.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[FeatureCoreTelemetryEvent.CALL_ENDING.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[FeatureCoreTelemetryEvent.CALL_ENDED.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[FeatureCoreTelemetryEvent.CALL_REMOVED.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        @Override // com.meta.wearable.comms.calling.hera.engine.core.FeatureCoreTelemetryProxy
        public void onEvent(Call call, FeatureCoreTelemetryEvent featureCoreTelemetryEvent, String str, String str2) {
            EnumC51196OmQ enumC51196OmQ;
            C24750yX.A0I(call, featureCoreTelemetryEvent);
            switch (featureCoreTelemetryEvent) {
                case CALL_ADDED:
                    enumC51196OmQ = EnumC51196OmQ.A0T;
                    break;
                case CALL_CONNECTING:
                    enumC51196OmQ = EnumC51196OmQ.A0K;
                    break;
                case CALL_CONNECTED:
                    enumC51196OmQ = EnumC51196OmQ.A0J;
                    break;
                case CALL_RECONNECTING:
                    enumC51196OmQ = EnumC51196OmQ.A0R;
                    break;
                case CALL_ENDING:
                    enumC51196OmQ = EnumC51196OmQ.A0M;
                    break;
                case CALL_ENDED:
                    enumC51196OmQ = EnumC51196OmQ.A0L;
                    break;
                case CALL_REMOVED:
                    enumC51196OmQ = EnumC51196OmQ.A0S;
                    break;
                default:
                    throw C18N.A16();
            }
            CallEventMessage callEventMessageBuildCallEventMessage = this.this$0.buildCallEventMessage(enumC51196OmQ, str, str2, null, call.id_);
            if (featureCoreTelemetryEvent == FeatureCoreTelemetryEvent.CALL_ADDED) {
                HeraHostEventLoggerBase heraHostEventLoggerBase = this.this$0;
                String str3 = call.id_;
                C24750yX.A0C(str3);
                CallIntent callIntent = call.intent_;
                if (callIntent == null) {
                    callIntent = CallIntent.DEFAULT_INSTANCE;
                }
                heraHostEventLoggerBase.setCallTypeVideo(str3, callIntent.startWithVideo_);
            }
            this.this$0.handleCallEventMessage(callEventMessageBuildCallEventMessage, null);
        }
    };
    public final FeatureAudioTelemetryProxy audioTelemetryProxy = new FeatureAudioTelemetryProxy() { // from class: com.facebook.wearable.common.comms.hera.shared.logging.HeraHostEventLoggerBase$audioTelemetryProxy$1

        public abstract /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[FeatureAudioTelemetryEvent.values().length];
                try {
                    AbstractC36437HSs.A1T(FeatureAudioTelemetryEvent.MIC_ON, iArr);
                } catch (NoSuchFieldError unused) {
                }
                try {
                    AbstractC36437HSs.A1U(FeatureAudioTelemetryEvent.MIC_OFF, iArr);
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        @Override // com.meta.wearable.comms.calling.hera.engine.audio.FeatureAudioTelemetryProxy
        public void onEvent(String str, FeatureAudioTelemetryEvent featureAudioTelemetryEvent, String str2, String str3) {
            EnumC51196OmQ enumC51196OmQ;
            boolean zA0Q = C24750yX.A0Q(0, str, featureAudioTelemetryEvent);
            int iOrdinal = featureAudioTelemetryEvent.ordinal();
            if (iOrdinal == 0) {
                enumC51196OmQ = EnumC51196OmQ.A1F;
            } else {
                if (iOrdinal != zA0Q) {
                    throw C18N.A16();
                }
                enumC51196OmQ = EnumC51196OmQ.A1E;
            }
            this.this$0.handleCallEventMessage(this.this$0.buildCallEventMessage(enumC51196OmQ, str2, str3, null, str), null);
        }
    };

    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;

        static {
            int[] iArr = new int[EnumC52263PjV.values().length];
            try {
                iArr[1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[2] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[EnumC52274Pjg.values().length];
            try {
                iArr2[4] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[5] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[6] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[EnumC52265PjX.values().length];
            try {
                iArr3[2] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[1] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[EnumC52268Pja.values().length];
            try {
                iArr4[1] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr4[2] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr4[3] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$3 = iArr4;
        }
    }

    /* renamed from: com.facebook.wearable.common.comms.hera.shared.logging.HeraHostEventLoggerBase$onWearableDisconnected$1 */
    public final class C03441 extends C0RQ implements Function1 {
        public final /* synthetic */ String $deviceIdentifier;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C03441(String str) {
            super(1);
            this.$deviceIdentifier = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(Map.Entry entry) {
            C24750yX.A0G(entry, 0);
            return Boolean.valueOf(C24750yX.areEqual(entry.getValue(), this.$deviceIdentifier));
        }
    }

    public static /* synthetic */ CallEventMessage buildCallEventMessage$default(HeraHostEventLoggerBase heraHostEventLoggerBase, EnumC51196OmQ enumC51196OmQ, String str, String str2, String str3, String str4, int i, Object obj) {
        if (obj != null) {
            throw AnonymousClass001.A0q("Super calls with default arguments not supported in this target, function: buildCallEventMessage");
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        if ((i & 16) != 0) {
            str4 = null;
        }
        return heraHostEventLoggerBase.buildCallEventMessage(enumC51196OmQ, str, str2, str3, str4);
    }

    public static /* synthetic */ Object buildLogByCallEventMessage$default(HeraHostEventLoggerBase heraHostEventLoggerBase, CallEventMessage callEventMessage, String str, int i, Object obj) {
        if (obj != null) {
            throw AnonymousClass001.A0q("Super calls with default arguments not supported in this target, function: buildLogByCallEventMessage");
        }
        if ((i & 2) != 0) {
            str = null;
        }
        return heraHostEventLoggerBase.buildLogByCallEventMessage(callEventMessage, str);
    }

    private final void checkForMissingLogs(CallEventMessage callEventMessage) {
        int i = callEventMessage.logSequence_;
        this.missingLogs.remove(Integer.valueOf(i));
        int i2 = this.lastLogSequenceNumber;
        while (true) {
            i2++;
            if (i2 >= i) {
                break;
            }
            this.missingLogs.add(Integer.valueOf(i2));
        }
        EnumC51196OmQ enumC51196OmQForNumber = EnumC51196OmQ.forNumber(callEventMessage.callEvent_);
        if (enumC51196OmQForNumber == null) {
            enumC51196OmQForNumber = EnumC51196OmQ.A22;
        }
        if (enumC51196OmQForNumber != EnumC51196OmQ.A0L) {
            this.lastLogSequenceNumber = i;
            return;
        }
        if (!this.missingLogs.isEmpty()) {
            C51197OmS c51197OmSNewBuilder = CallEventMessage.newBuilder();
            String str = callEventMessage.callId_;
            if (str == null) {
                str = this.currentCallId;
            }
            CallEventMessage callEventMessage2 = (CallEventMessage) AbstractC51198OmT.A00(c51197OmSNewBuilder);
            str.getClass();
            callEventMessage2.bitField0_ |= 1;
            callEventMessage2.callId_ = str;
            ((CallEventMessage) AbstractC51198OmT.A00(c51197OmSNewBuilder)).callEvent_ = EnumC51196OmQ.A1G.getNumber();
            String strValueOf = String.valueOf(this.missingLogs.size());
            CallEventMessage callEventMessage3 = (CallEventMessage) AbstractC51198OmT.A00(c51197OmSNewBuilder);
            strValueOf.getClass();
            callEventMessage3.callEventSubreason_ = strValueOf;
            ((CallEventMessage) AbstractC51198OmT.A00(c51197OmSNewBuilder)).logSequence_ = i;
            MutableDeviceInfoMessage mutableDeviceInfoMessage = callEventMessage.mutableDeviceInfo_;
            if (mutableDeviceInfoMessage == null) {
                mutableDeviceInfoMessage = MutableDeviceInfoMessage.DEFAULT_INSTANCE;
            }
            CallEventMessage callEventMessage4 = (CallEventMessage) AbstractC51198OmT.A00(c51197OmSNewBuilder);
            mutableDeviceInfoMessage.getClass();
            callEventMessage4.mutableDeviceInfo_ = mutableDeviceInfoMessage;
            ImmutableDeviceInfoMessage immutableDeviceInfoMessage = callEventMessage.immutableDeviceInfo_;
            if (immutableDeviceInfoMessage == null) {
                immutableDeviceInfoMessage = ImmutableDeviceInfoMessage.DEFAULT_INSTANCE;
            }
            CallEventMessage callEventMessage5 = (CallEventMessage) AbstractC51198OmT.A00(c51197OmSNewBuilder);
            immutableDeviceInfoMessage.getClass();
            callEventMessage5.immutableDeviceInfo_ = immutableDeviceInfoMessage;
            CallEventMessage callEventMessage6 = (CallEventMessage) c51197OmSNewBuilder.A01();
            C24750yX.A0F(callEventMessage6);
            logCallEventMessage(callEventMessage6, null);
            this.missingLogs.clear();
        }
        this.lastLogSequenceNumber = -1;
    }

    public static /* synthetic */ void getCurrentCallId$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleCallEventMessage(CallEventMessage callEventMessage, String str) {
        checkForMissingLogs(callEventMessage);
        logCallEventMessage(callEventMessage, str);
    }

    public static /* synthetic */ void handleCallEventMessage$default(HeraHostEventLoggerBase heraHostEventLoggerBase, CallEventMessage callEventMessage, String str, int i, Object obj) {
        if (obj != null) {
            throw AnonymousClass001.A0q("Super calls with default arguments not supported in this target, function: handleCallEventMessage");
        }
        if ((i & 2) != 0) {
            str = null;
        }
        heraHostEventLoggerBase.handleCallEventMessage(callEventMessage, str);
    }

    private final void handleConsoleEventMessage(int i, ConsoleMessage consoleMessage) {
        String str;
        StringBuilder sbA0n;
        String str2 = consoleMessage.message_;
        EnumC52268Pja enumC52268PjaForNumber = EnumC52268Pja.forNumber(consoleMessage.logLevel_);
        if (enumC52268PjaForNumber == null) {
            enumC52268PjaForNumber = EnumC52268Pja.UNRECOGNIZED;
        }
        int iOrdinal = enumC52268PjaForNumber.ordinal();
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                str = "HeraMSGHostEventLogger";
                sbA0n = AnonymousClass001.A0n("[Remote Console:");
                sbA0n.append(i);
                sbA0n.append("]:");
                sbA0n.append(str2);
            } else {
                if (iOrdinal == 3) {
                    C18960nH.A0E("HeraMSGHostEventLogger", AbstractC10760Rg.A0F(i, "[Remote Console:", "]:", str2));
                    return;
                }
                str = "HeraMSGHostEventLogger";
                sbA0n = AnonymousClass001.A0n("[Remote Console:");
                sbA0n.append(i);
                sbA0n.append("]:Unknown log level: ");
                sbA0n.append(enumC52268PjaForNumber.name());
            }
            C18960nH.A0F(str, sbA0n.toString());
        }
    }

    public static /* synthetic */ void logCallEventMessage$default(HeraHostEventLoggerBase heraHostEventLoggerBase, CallEventMessage callEventMessage, String str, int i, Object obj) {
        if (obj != null) {
            throw AnonymousClass001.A0q("Super calls with default arguments not supported in this target, function: logCallEventMessage");
        }
        if ((i & 2) != 0) {
            str = null;
        }
        heraHostEventLoggerBase.logCallEventMessage(callEventMessage, str);
    }

    public final CallEventMessage buildCallEventMessage(EnumC51196OmQ enumC51196OmQ, String str, String str2, String str3, String str4) {
        C24750yX.A0G(enumC51196OmQ, 0);
        C51197OmS c51197OmSNewBuilder = CallEventMessage.newBuilder();
        ((CallEventMessage) AbstractC51198OmT.A00(c51197OmSNewBuilder)).callEvent_ = enumC51196OmQ.getNumber();
        if (str != null) {
            ((CallEventMessage) AbstractC51198OmT.A00(c51197OmSNewBuilder)).callEventReason_ = str;
        }
        if (str2 != null) {
            ((CallEventMessage) AbstractC51198OmT.A00(c51197OmSNewBuilder)).callEventSubreason_ = str2;
        }
        if (str3 != null) {
            C52043PTr c52043PTrNewBuilder = ImmutableDeviceInfoMessage.newBuilder();
            ((ImmutableDeviceInfoMessage) AbstractC51198OmT.A00(c52043PTrNewBuilder)).deviceSerial_ = str3;
            ImmutableDeviceInfoMessage immutableDeviceInfoMessage = (ImmutableDeviceInfoMessage) c52043PTrNewBuilder.A01();
            CallEventMessage callEventMessage = (CallEventMessage) AbstractC51198OmT.A00(c51197OmSNewBuilder);
            immutableDeviceInfoMessage.getClass();
            callEventMessage.immutableDeviceInfo_ = immutableDeviceInfoMessage;
        }
        if (str4 != null) {
            CallEventMessage callEventMessage2 = (CallEventMessage) AbstractC51198OmT.A00(c51197OmSNewBuilder);
            callEventMessage2.bitField0_ |= 1;
            callEventMessage2.callId_ = str4;
        }
        CallEventMessage callEventMessage3 = (CallEventMessage) c51197OmSNewBuilder.A01();
        if (callEventMessage3 == null) {
            C24750yX.A0F(callEventMessage3);
        }
        return callEventMessage3;
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00e6 A[PHI: r0
      0x00e6: PHI (r0v34 java.lang.String) = (r0v23 java.lang.String), (r0v37 java.lang.String) binds: [B:68:0x00e4, B:62:0x00d8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ea A[PHI: r0
      0x00ea: PHI (r0v33 java.lang.String) = (r0v23 java.lang.String), (r0v34 java.lang.String) binds: [B:68:0x00e4, B:70:0x00e8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0108 A[PHI: r4 r10
      0x0108: PHI (r4v0 java.lang.String) = (r4v4 java.lang.String), (r4v6 java.lang.String) binds: [B:84:0x0106, B:78:0x00fa] A[DONT_GENERATE, DONT_INLINE]
      0x0108: PHI (r10v2 int) = (r10v9 int), (r10v10 int) binds: [B:84:0x0106, B:78:0x00fa] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x010c A[PHI: r4 r10
      0x010c: PHI (r4v2 java.lang.String) = (r4v0 java.lang.String), (r4v4 java.lang.String) binds: [B:86:0x010a, B:84:0x0106] A[DONT_GENERATE, DONT_INLINE]
      0x010c: PHI (r10v8 int) = (r10v2 int), (r10v9 int) binds: [B:86:0x010a, B:84:0x0106] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object buildLogByCallEventMessage(CallEventMessage callEventMessage, String str) {
        String strName;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        WearableDeviceInfo wearableDeviceInfo;
        WearableDeviceInfo wearableDeviceInfo2;
        String str8;
        String str9;
        String strA0c;
        String str10;
        String str11 = str;
        C24750yX.A0G(callEventMessage, 0);
        long j = callEventMessage.logSequence_;
        EnumC51196OmQ enumC51196OmQForNumber = EnumC51196OmQ.forNumber(callEventMessage.callEvent_);
        if (enumC51196OmQForNumber == null) {
            enumC51196OmQForNumber = EnumC51196OmQ.A22;
        }
        if (enumC51196OmQForNumber != EnumC51196OmQ.A1W || (str10 = callEventMessage.callEventName_) == null || AbstractC18130li.A0Q(str10)) {
            EnumC51196OmQ enumC51196OmQForNumber2 = EnumC51196OmQ.forNumber(callEventMessage.callEvent_);
            if (enumC51196OmQForNumber2 == null) {
                enumC51196OmQForNumber2 = EnumC51196OmQ.A22;
            }
            strName = enumC51196OmQForNumber2.name();
        } else {
            strName = callEventMessage.callEventName_;
        }
        String str12 = callEventMessage.callEventReason_;
        String str13 = callEventMessage.callEventSubreason_;
        MutableDeviceInfoMessage mutableDeviceInfoMessage = callEventMessage.mutableDeviceInfo_;
        if (mutableDeviceInfoMessage == null) {
            mutableDeviceInfoMessage = MutableDeviceInfoMessage.DEFAULT_INSTANCE;
        }
        ImmutableDeviceInfoMessage immutableDeviceInfoMessage = callEventMessage.immutableDeviceInfo_;
        if (immutableDeviceInfoMessage == null) {
            immutableDeviceInfoMessage = ImmutableDeviceInfoMessage.DEFAULT_INSTANCE;
        }
        long j2 = mutableDeviceInfoMessage.batteryPercentage_;
        String str14 = mutableDeviceInfoMessage.callDeviceState_;
        String str15 = mutableDeviceInfoMessage.connectionType_;
        String str16 = mutableDeviceInfoMessage.thermalState_;
        String str17 = mutableDeviceInfoMessage.timeSync_;
        String str18 = mutableDeviceInfoMessage.arciMediaStreamSessionId_;
        String string = this.currentCallRole.toString();
        setMediaStreamSessionCache(str18);
        if ((callEventMessage.bitField0_ & 1) != 0) {
            String str19 = callEventMessage.callId_;
            C24750yX.A0C(str19);
            if (AbstractC18130li.A0Q(str19)) {
                str2 = this.currentCallId;
                if (str2 == null) {
                    str2 = this.lastCallId;
                }
            } else {
                str2 = callEventMessage.callId_;
            }
            if (str2 == null) {
                C18960nH.A0E("HeraMSGHostEventLogger", "logCallEventMessage(): Call id is null");
            }
        }
        if (str == null || str11.length() == 0) {
            str11 = this.activeWearableDeviceIdentifier;
            if (str11 == null) {
                str11 = "";
            }
            if (str11.length() == 0 && (str11 = this.lastUsedWearableDeviceIdentifier) == null) {
                str11 = "";
            }
        }
        WearableDeviceInfo wearableDeviceInfo3 = (WearableDeviceInfo) this.wearableDevices.get(str11);
        if (wearableDeviceInfo3 == null || (str3 = wearableDeviceInfo3.sessionId) == null) {
            str3 = this.defaultUnknown;
        }
        int i = -1;
        if (wearableDeviceInfo3 == null) {
            WearableDeviceInfo wearableDeviceInfo4 = this.lastUsedWearableDeviceInfo;
            if (wearableDeviceInfo4 == null || (str4 = wearableDeviceInfo4.appBuildNumber) == null) {
                str4 = "";
            }
            if (wearableDeviceInfo3 != null) {
                str5 = wearableDeviceInfo3.appVersion;
                if (str5 == null) {
                    WearableDeviceInfo wearableDeviceInfo5 = this.lastUsedWearableDeviceInfo;
                    if (wearableDeviceInfo5 == null || (str5 = wearableDeviceInfo5.appVersion) == null) {
                        str5 = "";
                    }
                }
            }
        } else {
            str4 = wearableDeviceInfo3.appBuildNumber;
            if (str4 == null || str4.length() == 0) {
                str4 = immutableDeviceInfoMessage.appBuildNumber_;
                wearableDeviceInfo3.appBuildNumber = str4;
            }
            String str20 = wearableDeviceInfo3.appVersion;
            if (str20 == null || str20.length() == 0) {
                wearableDeviceInfo3.appVersion = immutableDeviceInfoMessage.appVersion_;
            }
            if (wearableDeviceInfo3.callEngineVersion == -1) {
                wearableDeviceInfo3.callEngineVersion = immutableDeviceInfoMessage.callEngineVersion_;
            }
            String str21 = wearableDeviceInfo3.deviceSerial;
            if (str21 == null || str21.length() == 0) {
                wearableDeviceInfo3.deviceSerial = immutableDeviceInfoMessage.deviceSerial_;
            }
            if (str4 == null) {
            }
        }
        if (wearableDeviceInfo3 != null) {
            i = wearableDeviceInfo3.callEngineVersion;
            str6 = wearableDeviceInfo3.deviceType;
            if (str6 != null) {
                str7 = wearableDeviceInfo3.deviceFirmwareVersion;
                if (str7 == null) {
                    WearableDeviceInfo wearableDeviceInfo6 = this.lastUsedWearableDeviceInfo;
                    if (wearableDeviceInfo6 == null || (str7 = wearableDeviceInfo6.deviceFirmwareVersion) == null) {
                        str7 = "";
                    }
                }
            }
            if ((wearableDeviceInfo3 != null || (str = wearableDeviceInfo3.deviceOSBuildFlavor) == null) && ((wearableDeviceInfo = this.lastUsedWearableDeviceInfo) == null || (str = wearableDeviceInfo.deviceOSBuildFlavor) == null)) {
            }
            if ((wearableDeviceInfo3 != null || (str = wearableDeviceInfo3.socVersion) == null) && ((wearableDeviceInfo2 = this.lastUsedWearableDeviceInfo) == null || (str = wearableDeviceInfo2.socVersion) == null)) {
            }
            boolean zIsRunningEndToEndTest = EndToEnd.isRunningEndToEndTest();
            if (wearableDeviceInfo3 != null || (str8 = wearableDeviceInfo3.deviceSerial) == null) {
                str8 = "";
            }
            long j3 = i;
            String str22 = str2;
            if (str2 == null) {
                str22 = "";
            }
            C24750yX.A0F(strName);
            String str23 = this.currentCallType;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jA0A = AbstractC93754aD.A0A(AbstractC18180ln.A0g(str4));
            String str24 = this.defaultUnknown;
            C24750yX.A0F(str15);
            C24750yX.A0F(str16);
            C24750yX.A0F(str17);
            str9 = this.currentMediaStreamSessionId;
            if (str9 == null) {
                str9 = "";
            }
            C24750yX.A0F(str12);
            C24750yX.A0F(str13);
            strA0c = AnonymousClass001.A0c(str2, this.callIdToRemoteIdMap);
            if (strA0c == null) {
                strA0c = this.defaultUnknown;
            }
            C24750yX.A0F(str14);
            return buildLogEvent(str3, j3, str22, strName, str23, jCurrentTimeMillis, zIsRunningEndToEndTest, j, string, jA0A, str5, j2, str24, str15, str11, str8, str6, str7, str, str, str16, str17, str9, str12, str13, strA0c, str14);
        }
        WearableDeviceInfo wearableDeviceInfo7 = this.lastUsedWearableDeviceInfo;
        if (wearableDeviceInfo7 != null) {
            i = wearableDeviceInfo7.callEngineVersion;
        }
        WearableDeviceInfo wearableDeviceInfo8 = this.lastUsedWearableDeviceInfo;
        if (wearableDeviceInfo8 == null || (str6 = wearableDeviceInfo8.deviceType) == null) {
            str6 = "";
        }
        if (wearableDeviceInfo3 != null) {
        }
        String str25 = wearableDeviceInfo3 != null ? "" : "";
        String str26 = wearableDeviceInfo3 != null ? "" : "";
        boolean zIsRunningEndToEndTest2 = EndToEnd.isRunningEndToEndTest();
        if (wearableDeviceInfo3 != null) {
            str8 = "";
        }
        long j32 = i;
        String str222 = str2;
        if (str2 == null) {
        }
        C24750yX.A0F(strName);
        String str232 = this.currentCallType;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        long jA0A2 = AbstractC93754aD.A0A(AbstractC18180ln.A0g(str4));
        String str242 = this.defaultUnknown;
        C24750yX.A0F(str15);
        C24750yX.A0F(str16);
        C24750yX.A0F(str17);
        str9 = this.currentMediaStreamSessionId;
        if (str9 == null) {
        }
        C24750yX.A0F(str12);
        C24750yX.A0F(str13);
        strA0c = AnonymousClass001.A0c(str2, this.callIdToRemoteIdMap);
        if (strA0c == null) {
        }
        C24750yX.A0F(str14);
        return buildLogEvent(str3, j32, str222, strName, str232, jCurrentTimeMillis2, zIsRunningEndToEndTest2, j, string, jA0A2, str5, j2, str242, str15, str11, str8, str6, str7, str25, str26, str16, str17, str9, str12, str13, strA0c, str14);
    }

    public abstract Object buildLogEvent(String str, long j, String str2, String str3, String str4, long j2, boolean z, long j3, String str5, long j4, String str6, long j5, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21);

    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraHostEventLogger
    public FeatureAudioTelemetryProxy getAudioTelemetryProxy() {
        return this.audioTelemetryProxy;
    }

    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraHostEventLogger
    public FeatureCoreTelemetryProxy getCoreTelemetryProxy() {
        return this.coreTelemetryProxy;
    }

    public final String getCurrentCallId() {
        return this.currentCallId;
    }

    public final EnumC52262PjU getCurrentCallRole() {
        return this.currentCallRole;
    }

    public abstract String getKTAG();

    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraHostEventLogger
    @Deprecated(message = "Use [coreTelemetryProxy] instead")
    public void handleAcceptedMessage(String str, String str2) {
        handleCallEventMessage(buildCallEventMessage(EnumC51196OmQ.A0I, str, str2, null, null), null);
    }

    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraHostEventLogger
    @Deprecated(message = "Do not log client event on host")
    public void handleCallEnded(String str, String str2) {
        String str3;
        String str4 = this.activeWearableDeviceIdentifier;
        if (str4 != null) {
            WearableDeviceInfo wearableDeviceInfo = (WearableDeviceInfo) this.wearableDevices.get(str4);
            if (wearableDeviceInfo == null || (str3 = wearableDeviceInfo.deviceType) == null) {
                str3 = this.defaultUnknown;
            }
            if (str3.equals("hammerhead")) {
                handleCallEventMessage(buildCallEventMessage(EnumC51196OmQ.A04, str, str2, null, null), null);
            }
        }
        this.currentCallId = null;
    }

    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraHostEventLogger
    public void handleCallEventMessageBypassCheckForMissingLogs(ByteBuffer byteBuffer) {
        C24750yX.A0G(byteBuffer, 0);
        try {
            CallEventMessage from = CallEventMessage.parseFrom(byteBuffer);
            C24750yX.A0F(from);
            logCallEventMessage(from, null);
        } catch (Pd4 e) {
            C18960nH.A0H("HeraMSGHostEventLogger", "Failed to parse log message", e);
        }
    }

    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraHostEventLogger
    public void handleCallInstanceAdded(String str, String str2, String str3) {
        C24750yX.A0G(str, 0);
        if (this.currentCallId == null) {
            this.currentCallId = str;
            this.lastCallId = str;
        }
        handleCallEventMessage(buildCallEventMessage(EnumC51196OmQ.A0y, str2, str3, null, str), null);
    }

    @Override // p000X.InterfaceC56011RuG
    public void handleConnectivityErrorMessage(String str, String str2, String str3, String str4, String str5) {
        handleCallEventMessage(buildCallEventMessage(EnumC51196OmQ.A0A, str, str2, str4, str5), str3);
    }

    @Override // p000X.InterfaceC56011RuG
    public void handleConnectivitySoftErrorMessage(String str, String str2, String str3, String str4, String str5) {
        handleCallEventMessage(buildCallEventMessage(EnumC51196OmQ.A0V, str, str2, str4, str5), str3);
    }

    @Override // p000X.InterfaceC56011RuG
    public void handleConnectivityTracingMessage(String str, String str2, String str3, String str4, String str5) {
        handleCallEventMessage(buildCallEventMessage(EnumC51196OmQ.A0W, str, str2, str4, str5), str3);
    }

    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraHostEventLogger
    public void handleDeviceStateMessage(String str, String str2, DevicePeripheralState devicePeripheralState, DevicePeripheralState devicePeripheralState2) {
        EnumC52274Pjg enumC52274PjgForNumber;
        EnumC52265PjX enumC52265PjXForNumber;
        String str3;
        String str4;
        C24750yX.A0G(str, 0);
        C24750yX.A0G(str2, 1);
        if (devicePeripheralState2 != null) {
            if (devicePeripheralState == null || (devicePeripheralState.bitField0_ & 4) == 0) {
                enumC52274PjgForNumber = null;
            } else {
                enumC52274PjgForNumber = EnumC52274Pjg.forNumber(devicePeripheralState.deviceThermalState_);
                if (enumC52274PjgForNumber == null) {
                    enumC52274PjgForNumber = EnumC52274Pjg.UNRECOGNIZED;
                }
            }
            String str5 = "";
            if (AnonymousClass001.A1N(devicePeripheralState2.bitField0_ & 4)) {
                EnumC52274Pjg enumC52274PjgForNumber2 = EnumC52274Pjg.forNumber(devicePeripheralState2.deviceThermalState_);
                if (enumC52274PjgForNumber2 == null) {
                    enumC52274PjgForNumber2 = EnumC52274Pjg.UNRECOGNIZED;
                }
                if (enumC52274PjgForNumber == null || enumC52274PjgForNumber != enumC52274PjgForNumber2) {
                    int iOrdinal = enumC52274PjgForNumber2.ordinal();
                    String str6 = iOrdinal != 4 ? iOrdinal != 5 ? iOrdinal != 6 ? "" : "DEVICE_THERMAL_STATE_SHUTDOWN" : "DEVICE_THERMAL_STATE_CRITICAL" : "DEVICE_THERMAL_STATE_SEVERE";
                    if (str6.length() > 0 && (str4 = this.currentCallId) != null && str4.length() != 0) {
                        handleSystemErrorMessage(str, str6, null);
                    }
                }
            }
            if (devicePeripheralState == null || (devicePeripheralState.bitField0_ & 1) == 0) {
                enumC52265PjXForNumber = null;
            } else {
                enumC52265PjXForNumber = EnumC52265PjX.forNumber(devicePeripheralState.glassesHingeState_);
                if (enumC52265PjXForNumber == null) {
                    enumC52265PjXForNumber = EnumC52265PjX.UNRECOGNIZED;
                }
            }
            if ((devicePeripheralState2.bitField0_ & 1) != 0) {
                EnumC52265PjX enumC52265PjXForNumber2 = EnumC52265PjX.forNumber(devicePeripheralState2.glassesHingeState_);
                if (enumC52265PjXForNumber2 == null) {
                    enumC52265PjXForNumber2 = EnumC52265PjX.UNRECOGNIZED;
                }
                if (enumC52265PjXForNumber == null || enumC52265PjXForNumber2 != enumC52265PjXForNumber) {
                    int iOrdinal2 = enumC52265PjXForNumber2.ordinal();
                    if (iOrdinal2 == 2) {
                        str5 = "GLASSES_HINGE_STATE_CLOSED";
                    } else if (iOrdinal2 == 1) {
                        str5 = "GLASSES_HINGE_STATE_OPENED";
                    }
                    if (str5.length() <= 0 || (str3 = this.currentCallId) == null || str3.length() == 0) {
                        return;
                    }
                    handleCallEventMessage(buildCallEventMessage(EnumC51196OmQ.A0z, str5, null, null, str), null);
                }
            }
        }
    }

    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraHostEventLogger
    public void handleFirstVideoFrameReceived(String str, String str2, String str3) {
        handleCallEventMessage(buildCallEventMessage(EnumC51196OmQ.A0v, str2, str3, null, str), null);
    }

    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraHostEventLogger
    public void handleFirstVideoFrameSentToPeer(String str, String str2, String str3) {
        handleCallEventMessage(buildCallEventMessage(EnumC51196OmQ.A0x, str2, str3, null, str), null);
    }

    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraHostEventLogger
    public void handleLoggingEventMessage(int i, ByteBuffer byteBuffer) {
        C24750yX.A0G(byteBuffer, 1);
        try {
            LogMessage from = LogMessage.parseFrom(byteBuffer);
            C24750yX.A0F(from);
            EnumC52263PjV enumC52263PjVForNumber = EnumC52263PjV.forNumber(from.logType_);
            if (enumC52263PjVForNumber == null) {
                enumC52263PjVForNumber = EnumC52263PjV.UNRECOGNIZED;
            }
            int iOrdinal = enumC52263PjVForNumber.ordinal();
            if (iOrdinal == 1) {
                ConsoleMessage consoleMessage = from.payloadCase_ == 2 ? (ConsoleMessage) from.payload_ : ConsoleMessage.DEFAULT_INSTANCE;
                C24750yX.A0C(consoleMessage);
                handleConsoleEventMessage(i, consoleMessage);
            } else {
                if (iOrdinal != 2) {
                    C18960nH.A0F("HeraMSGHostEventLogger", "Unsupported message type");
                    return;
                }
                CallEventMessage callEventMessage = from.payloadCase_ == 3 ? (CallEventMessage) from.payload_ : CallEventMessage.DEFAULT_INSTANCE;
                String str = (String) AbstractC93744aC.A0h(this.remoteNodeIdToDeviceIdMap, i);
                C24750yX.A0F(callEventMessage);
                handleCallEventMessage(callEventMessage, str);
            }
        } catch (Pd4 e) {
            C18960nH.A0H("HeraMSGHostEventLogger", "Failed to parse log message", e);
        }
    }

    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraHostEventLogger
    public void handleMediaStreamEndEventMessage(String str, String str2, String str3) {
        handleCallEventMessage(buildCallEventMessage(EnumC51196OmQ.A1D, str2, str3, null, str), null);
    }

    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraHostEventLogger
    public void handleNotifyClientsStartMessage(String str, String str2, String str3) {
        String strA0e;
        if (str2 == null) {
            strA0e = C18O.A0e();
            this.currentCallId = strA0e;
        } else {
            this.currentCallId = str2;
            strA0e = str2;
        }
        this.lastCallId = strA0e;
        this.currentCallRole = EnumC52262PjU.PARTICIPANT;
        handleCallEventMessage(buildCallEventMessage(EnumC51196OmQ.A1I, str, str3, null, str2), null);
    }

    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraHostEventLogger
    @Deprecated(message = "Use [coreTelemetryProxy] instead")
    public void handlePeerAnswerMessage(String str, String str2) {
        handleCallEventMessage(buildCallEventMessage(EnumC51196OmQ.A0O, str, str2, null, null), null);
    }

    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraHostEventLogger
    @Deprecated(message = "Use [coreTelemetryProxy] instead")
    public void handlePeerNoAnswerMessage(String str, String str2) {
        handleCallEventMessage(buildCallEventMessage(EnumC51196OmQ.A0P, str, str2, null, null), null);
    }

    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraHostEventLogger
    @Deprecated(message = "Use [coreTelemetryProxy] instead")
    public void handlePeerRejectedMessage(String str, String str2) {
        handleCallEventMessage(buildCallEventMessage(EnumC51196OmQ.A0Q, str, str2, null, null), null);
    }

    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraHostEventLogger
    public void handleSoftErrorMessage(String str, String str2, String str3) {
        C24750yX.A0G(str, 0);
        handleCallEventMessage(buildCallEventMessage(EnumC51196OmQ.A0U, str2, str3, null, str), null);
    }

    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraHostEventLogger
    public void handleSystemErrorMessage(String str, String str2, String str3) {
        C24750yX.A0G(str, 0);
        handleCallEventMessage(buildCallEventMessage(EnumC51196OmQ.A0B, str2, str3, null, str), null);
    }

    @Override // p000X.InterfaceC56011RuG
    public void handleTransportStart(String str, String str2, String str3) {
        C24750yX.A0G(str, 0);
        handleCallEventMessage(buildCallEventMessage(EnumC51196OmQ.A1V, str, str2, null, str3), null);
    }

    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraHostEventLogger
    public void handleUserActionEventMessage(String str, String str2, String str3) {
        C24750yX.A0G(str, 0);
        handleCallEventMessage(buildCallEventMessage(EnumC51196OmQ.A1a, str2, str3, null, str), null);
    }

    @Deprecated(message = "Use [handleCallInstanceAdded] instead")
    public final void handleUserInitiatedCall(String str, String str2, String str3, EnumC51196OmQ enumC51196OmQ) {
        String strA0e;
        C24750yX.A0G(enumC51196OmQ, 3);
        if (str2 == null) {
            handleCallEventMessage(buildCallEventMessage(EnumC51196OmQ.A0U, "callId is null at handleUserInitiatedCall", null, null, null), null);
            strA0e = C18O.A0e();
            this.currentCallId = strA0e;
        } else {
            this.currentCallId = str2;
            strA0e = str2;
        }
        this.lastCallId = strA0e;
        this.currentCallRole = EnumC52262PjU.CREATOR;
        handleCallEventMessage(buildCallEventMessage(enumC51196OmQ, str, str3, null, str2), null);
    }

    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraHostEventLogger
    @Deprecated(message = "Use [handleCallInstanceAdded] instead")
    public void handleUserInitiatedCallFromAssistant(String str, String str2, String str3) {
        handleUserInitiatedCall(str, str2, str3, EnumC51196OmQ.A1c);
    }

    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraHostEventLogger
    @Deprecated(message = "Use [handleCallInstanceAdded] instead")
    public void handleUserInitiatedCallFromUi(String str, String str2, String str3) {
        handleUserInitiatedCall(str, str2, str3, EnumC51196OmQ.A1d);
    }

    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraHostEventLogger
    @Deprecated(message = "Use [coreTelemetryProxy] instead")
    public void handleUserNoAnswerMessage(String str, String str2) {
        handleCallEventMessage(buildCallEventMessage(EnumC51196OmQ.A1f, str, str2, null, null), null);
    }

    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraHostEventLogger
    @Deprecated(message = "Use [coreTelemetryProxy] instead")
    public void handleUserRejectedMessage(String str, String str2) {
        handleCallEventMessage(buildCallEventMessage(EnumC51196OmQ.A1g, str, str2, null, null), null);
    }

    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraHostEventLogger
    public void handleVideoActionEventMessage(String str, String str2, String str3) {
        String str4;
        C24750yX.A0G(str, 0);
        CallEventMessage callEventMessageBuildCallEventMessage = buildCallEventMessage(EnumC51196OmQ.A1N, str2, str3, null, str);
        String str5 = this.activeWearableDeviceIdentifier;
        if (str5 == null) {
            str5 = "";
        }
        WearableDeviceInfo wearableDeviceInfo = (WearableDeviceInfo) this.wearableDevices.get(str5);
        if (wearableDeviceInfo == null || (str4 = wearableDeviceInfo.deviceType) == null) {
            str4 = this.defaultUnknown;
        }
        if (str4.equals("hammerhead")) {
            return;
        }
        handleCallEventMessage(callEventMessageBuildCallEventMessage, str5);
    }

    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraHostEventLogger
    public void handleVideoFrameEventMessage(String str, String str2, String str3) {
        C24750yX.A0G(str, 0);
        handleCallEventMessage(buildCallEventMessage(EnumC51196OmQ.A0w, str2, str3, null, str), null);
    }

    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraHostEventLogger
    public void linkCallIdWithRemoteId(String str, String str2) {
        C24750yX.A0I(str, str2);
        Map map = this.callIdToRemoteIdMap;
        C24750yX.A0B(map);
        map.put(str, str2);
    }

    public final void logCallEventMessage(CallEventMessage callEventMessage, String str) {
        C24750yX.A0G(callEventMessage, 0);
        Object objBuildLogByCallEventMessage = buildLogByCallEventMessage(callEventMessage, str);
        if (objBuildLogByCallEventMessage != null) {
            postLogEvent(objBuildLogByCallEventMessage);
        }
    }

    @Override // p000X.InterfaceC56011RuG
    public void onAppLinkConnectedStateChanged(String str, String str2, boolean z, String str3) {
        C24750yX.A0G(str2, 1);
        handleCallEventMessage(buildCallEventMessage(z ? EnumC51196OmQ.A1n : EnumC51196OmQ.A1o, str3, null, null, str), str2);
    }

    @Override // p000X.InterfaceC56011RuG
    public void onWearableConnected(String str, String str2, Integer num, String str3, String str4, String str5, String str6, String str7) {
        CallEventMessage callEventMessageBuildCallEventMessage;
        String str8 = str2;
        if (str2 == null) {
            C18960nH.A0F("HeraMSGHostEventLogger", "wearable device connected but serial or deviceIdentifier is null");
            str8 = null;
            callEventMessageBuildCallEventMessage = buildCallEventMessage(EnumC51196OmQ.A0U, "wearable device connected but deviceIdentifier is null", null, null, str);
        } else {
            if (num != null) {
                this.remoteNodeIdToDeviceIdMap.put(num, str8);
            }
            this.activeWearableDeviceIdentifier = str8;
            this.wearableDevices.put(str8, new WearableDeviceInfo(C18P.A0i(), str4, str5, str7, str3, str6, str8, null, null, -1));
            String str9 = this.lastUsedWearableDeviceIdentifier;
            if (str9 == null || !str9.equals(this.activeWearableDeviceIdentifier)) {
                String str10 = this.activeWearableDeviceIdentifier;
                this.lastUsedWearableDeviceIdentifier = str10;
                this.lastUsedWearableDeviceInfo = (WearableDeviceInfo) this.wearableDevices.get(str10);
            }
            callEventMessageBuildCallEventMessage = buildCallEventMessage(EnumC51196OmQ.A1p, AbstractC10760Rg.A0k("deviceType: ", str6, " connected"), null, null, str);
        }
        handleCallEventMessage(callEventMessageBuildCallEventMessage, str8);
    }

    @Override // p000X.InterfaceC56011RuG
    public void onWearableDeviceInfoUpdated(String str, String str2, String str3, String str4, String str5, String str6) {
        C24750yX.A0G(str, 0);
        WearableDeviceInfo wearableDeviceInfo = (WearableDeviceInfo) this.wearableDevices.get(str);
        if (wearableDeviceInfo != null) {
            if (str2 != null && str2.length() != 0) {
                wearableDeviceInfo.deviceSerial = str2;
            }
            if (str3 != null && str3.length() != 0) {
                wearableDeviceInfo.deviceFirmwareVersion = str3;
            }
            if (str4 != null && str4.length() != 0) {
                wearableDeviceInfo.deviceOSBuildFlavor = str4;
            }
            if (str5 != null && str5.length() != 0) {
                wearableDeviceInfo.deviceType = str5;
            }
            if (str6 == null || str6.length() == 0) {
                return;
            }
            wearableDeviceInfo.socVersion = str6;
        }
    }

    @Override // p000X.InterfaceC56011RuG
    public void onWearableDisconnected(String str, String str2, String str3) {
        C24750yX.A0G(str2, 1);
        handleCallEventMessage(buildCallEventMessage(EnumC51196OmQ.A1q, null, null, null, str), str2);
        this.activeWearableDeviceIdentifier = null;
        this.wearableDevices.remove(str2);
        Set setEntrySet = this.remoteNodeIdToDeviceIdMap.entrySet();
        C03441 c03441 = new C03441(str2);
        C24750yX.A0G(setEntrySet, 0);
        AbstractC11850Vz.A07(setEntrySet, c03441, true);
    }

    @Override // p000X.InterfaceC56011RuG
    public void onWearableDiscovered(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        String str8;
        C24750yX.A0G(str2, 1);
        this.activeWearableDeviceIdentifier = str2;
        this.wearableDevices.put(str2, new WearableDeviceInfo(C18P.A0i(), str4, str5, str7, str3, str6, str2, null, null, -1));
        String str9 = this.lastUsedWearableDeviceIdentifier;
        if (str9 == null || !str9.equals(this.activeWearableDeviceIdentifier)) {
            String str10 = this.activeWearableDeviceIdentifier;
            this.lastUsedWearableDeviceIdentifier = str10;
            this.lastUsedWearableDeviceInfo = (WearableDeviceInfo) this.wearableDevices.get(str10);
        }
        WearableDeviceInfo wearableDeviceInfo = this.lastUsedWearableDeviceInfo;
        if (wearableDeviceInfo == null || (str8 = wearableDeviceInfo.deviceType) == null) {
            str8 = "";
        }
        handleCallEventMessage(buildCallEventMessage(EnumC51196OmQ.A1r, str8, null, null, str), str2);
    }

    @Override // p000X.InterfaceC56011RuG
    public void onWearableIneligible(String str, String str2, String str3, String str4, String str5, String str6) {
        C24750yX.A0G(str2, 1);
        handleCallEventMessage(buildCallEventMessage(EnumC51196OmQ.A1w, str5, AbstractC10760Rg.A0k(str6, ", deviceType: ", str4), null, str), str2);
    }

    @Override // p000X.InterfaceC56011RuG
    public void onWearableNotReady(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        C24750yX.A0G(str2, 1);
        if (this.wearableDevices.get(str2) == null) {
            this.wearableDevices.put(str2, new WearableDeviceInfo(C18P.A0i(), str4, str5, str7, str3, str6, str2, null, null, -1));
        }
        handleCallEventMessage(buildCallEventMessage(EnumC51196OmQ.A1x, str8, AbstractC10760Rg.A0Z("deviceType: ", str6), null, str), str2);
    }

    @Override // p000X.InterfaceC56011RuG
    public void onWearableReady(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        C24750yX.A0G(str2, 1);
        if (this.wearableDevices.get(str2) == null) {
            this.wearableDevices.put(str2, new WearableDeviceInfo(C18P.A0i(), str4, str5, str7, str3, str6, str2, null, null, -1));
        }
        handleCallEventMessage(buildCallEventMessage(EnumC51196OmQ.A1y, AbstractC10760Rg.A0Z("deviceType: ", str6), null, null, str), str2);
    }

    @Override // p000X.InterfaceC56011RuG
    public void onWifiDirectConnectedStateChanged(String str, String str2, boolean z, String str3) {
        C24750yX.A0G(str2, 1);
        handleCallEventMessage(buildCallEventMessage(z ? EnumC51196OmQ.A1z : EnumC51196OmQ.A21, str3, null, null, str), str2);
    }

    @Override // p000X.InterfaceC56011RuG
    public void onWifiDirectConnecting(String str, String str2, String str3) {
        C24750yX.A0G(str2, 1);
        handleCallEventMessage(buildCallEventMessage(EnumC51196OmQ.A20, str3, null, null, str), str2);
    }

    public abstract void postLogEvent(Object obj);

    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraHostEventLogger
    public void setCallTypeVideo(String str, boolean z) {
        this.currentCallType = z ? "Video" : "Audio";
    }

    public final void setCurrentCallId(String str) {
        this.currentCallId = str;
    }

    public final void setCurrentCallRole(EnumC52262PjU enumC52262PjU) {
        C24750yX.A0G(enumC52262PjU, 0);
        this.currentCallRole = enumC52262PjU;
    }

    public final void setMediaStreamSessionCache(String str) {
        if (str == null || AbstractC18130li.A0Q(str)) {
            return;
        }
        this.currentMediaStreamSessionId = str;
    }

    @Override // com.facebook.wearable.common.comms.hera.host.intf.IHeraHostEventLogger
    public void unlinkRemoteId(String str) {
        C24750yX.A0G(str, 0);
        this.callIdToRemoteIdMap.remove(str);
    }

    public final class WearableDeviceInfo extends C0JW {
        public String appBuildNumber;
        public String appVersion;
        public int callEngineVersion;
        public String deviceFirmwareVersion;
        public String deviceId;
        public String deviceOSBuildFlavor;
        public String deviceSerial;
        public String deviceType;
        public final String sessionId;
        public String socVersion;

        public /* synthetic */ WearableDeviceInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : str5, (i2 & 32) != 0 ? null : str6, (i2 & 64) != 0 ? null : str7, (i2 & 128) != 0 ? null : str8, (i2 & 256) != 0 ? null : str9, (i2 & 512) != 0 ? -1 : i);
        }

        public static /* synthetic */ WearableDeviceInfo copy$default(WearableDeviceInfo wearableDeviceInfo, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = wearableDeviceInfo.sessionId;
            }
            if ((i2 & 2) != 0) {
                str2 = wearableDeviceInfo.deviceFirmwareVersion;
            }
            if ((i2 & 4) != 0) {
                str3 = wearableDeviceInfo.deviceOSBuildFlavor;
            }
            if ((i2 & 8) != 0) {
                str4 = wearableDeviceInfo.socVersion;
            }
            if ((i2 & 16) != 0) {
                str5 = wearableDeviceInfo.deviceSerial;
            }
            if ((i2 & 32) != 0) {
                str6 = wearableDeviceInfo.deviceType;
            }
            if ((i2 & 64) != 0) {
                str7 = wearableDeviceInfo.deviceId;
            }
            if ((i2 & 128) != 0) {
                str8 = wearableDeviceInfo.appBuildNumber;
            }
            if ((i2 & 256) != 0) {
                str9 = wearableDeviceInfo.appVersion;
            }
            if ((i2 & 512) != 0) {
                i = wearableDeviceInfo.callEngineVersion;
            }
            return wearableDeviceInfo.copy(str, str2, str3, str4, str5, str6, str7, str8, str9, i);
        }

        public final String component1() {
            return this.sessionId;
        }

        public final int component10() {
            return this.callEngineVersion;
        }

        public final String component2() {
            return this.deviceFirmwareVersion;
        }

        public final String component3() {
            return this.deviceOSBuildFlavor;
        }

        public final String component4() {
            return this.socVersion;
        }

        public final String component5() {
            return this.deviceSerial;
        }

        public final String component6() {
            return this.deviceType;
        }

        public final String component7() {
            return this.deviceId;
        }

        public final String component8() {
            return this.appBuildNumber;
        }

        public final String component9() {
            return this.appVersion;
        }

        public final WearableDeviceInfo copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i) {
            C24750yX.A0G(str, 0);
            return new WearableDeviceInfo(str, str2, str3, str4, str5, str6, str7, str8, str9, i);
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                if (obj instanceof WearableDeviceInfo) {
                    WearableDeviceInfo wearableDeviceInfo = (WearableDeviceInfo) obj;
                    if (!C24750yX.areEqual(this.sessionId, wearableDeviceInfo.sessionId) || !C24750yX.areEqual(this.deviceFirmwareVersion, wearableDeviceInfo.deviceFirmwareVersion) || !C24750yX.areEqual(this.deviceOSBuildFlavor, wearableDeviceInfo.deviceOSBuildFlavor) || !C24750yX.areEqual(this.socVersion, wearableDeviceInfo.socVersion) || !C24750yX.areEqual(this.deviceSerial, wearableDeviceInfo.deviceSerial) || !C24750yX.areEqual(this.deviceType, wearableDeviceInfo.deviceType) || !C24750yX.areEqual(this.deviceId, wearableDeviceInfo.deviceId) || !C24750yX.areEqual(this.appBuildNumber, wearableDeviceInfo.appBuildNumber) || !C24750yX.areEqual(this.appVersion, wearableDeviceInfo.appVersion) || this.callEngineVersion != wearableDeviceInfo.callEngineVersion) {
                    }
                }
                return false;
            }
            return true;
        }

        public final String getAppBuildNumber() {
            return this.appBuildNumber;
        }

        public final String getAppVersion() {
            return this.appVersion;
        }

        public final int getCallEngineVersion() {
            return this.callEngineVersion;
        }

        public final String getDeviceFirmwareVersion() {
            return this.deviceFirmwareVersion;
        }

        public final String getDeviceId() {
            return this.deviceId;
        }

        public final String getDeviceOSBuildFlavor() {
            return this.deviceOSBuildFlavor;
        }

        public final String getDeviceSerial() {
            return this.deviceSerial;
        }

        public final String getDeviceType() {
            return this.deviceType;
        }

        public final String getSessionId() {
            return this.sessionId;
        }

        public final String getSocVersion() {
            return this.socVersion;
        }

        public int hashCode() {
            return ((((((((((((((((AbstractC93734aB.A03(this.sessionId) + C18P.A05(this.deviceFirmwareVersion)) * 31) + C18P.A05(this.deviceOSBuildFlavor)) * 31) + C18P.A05(this.socVersion)) * 31) + C18P.A05(this.deviceSerial)) * 31) + C18P.A05(this.deviceType)) * 31) + C18P.A05(this.deviceId)) * 31) + C18P.A05(this.appBuildNumber)) * 31) + AbstractC93734aB.A04(this.appVersion)) * 31) + this.callEngineVersion;
        }

        public final void setAppBuildNumber(String str) {
            this.appBuildNumber = str;
        }

        public final void setAppVersion(String str) {
            this.appVersion = str;
        }

        public final void setCallEngineVersion(int i) {
            this.callEngineVersion = i;
        }

        public final void setDeviceFirmwareVersion(String str) {
            this.deviceFirmwareVersion = str;
        }

        public final void setDeviceId(String str) {
            this.deviceId = str;
        }

        public final void setDeviceOSBuildFlavor(String str) {
            this.deviceOSBuildFlavor = str;
        }

        public final void setDeviceSerial(String str) {
            this.deviceSerial = str;
        }

        public final void setDeviceType(String str) {
            this.deviceType = str;
        }

        public final void setSocVersion(String str) {
            this.socVersion = str;
        }

        public String toString() {
            return super.toString();
        }

        public WearableDeviceInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i) {
            C24750yX.A0G(str, 1);
            this.sessionId = str;
            this.deviceFirmwareVersion = str2;
            this.deviceOSBuildFlavor = str3;
            this.socVersion = str4;
            this.deviceSerial = str5;
            this.deviceType = str6;
            this.deviceId = str7;
            this.appBuildNumber = str8;
            this.appVersion = str9;
            this.callEngineVersion = i;
        }
    }
}
