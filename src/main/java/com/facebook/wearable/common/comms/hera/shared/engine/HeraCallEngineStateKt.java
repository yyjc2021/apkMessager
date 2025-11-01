package com.facebook.wearable.common.comms.hera.shared.engine;

import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.wearable.common.comms.rtc.callengine2.callcore.proto.Call;
import com.facebook.wearable.common.comms.rtc.callengine2.callcore.proto.CallCoreState;
import com.meta.warp.core.api.engine.camera.CallCameraState;
import com.meta.warp.core.api.engine.camera.CameraState;
import com.meta.wearable.comms.calling.hera.engine.base.EngineState;
import java.util.Iterator;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import p000X.AbstractC07350Aj;
import p000X.AbstractC12100Xa;
import p000X.AbstractC44810L6p;
import p000X.AbstractC51201Oma;
import p000X.AbstractC51247OoR;
import p000X.AnonymousClass001;
import p000X.C07320Ag;
import p000X.C0AK;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0M7;
import p000X.C0WF;
import p000X.C24750yX;
import p000X.C4D0;
import p000X.EnumC51294Oph;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC17470kT;
import p000X.InterfaceC17500kW;
import p000X.InterfaceC56206RyA;

/* loaded from: classes10.dex */
public abstract class HeraCallEngineStateKt {
    public static final C0WF getCurrentCallCameraStateFlow(final InterfaceC17500kW interfaceC17500kW, C4D0 c4d0) {
        C24750yX.A0I(interfaceC17500kW, c4d0);
        return AbstractC07350Aj.A02(null, c4d0, new InterfaceC17500kW() { // from class: com.facebook.wearable.common.comms.hera.shared.engine.HeraCallEngineStateKt$getCurrentCallCameraStateFlow$$inlined$map$1

            /* renamed from: com.facebook.wearable.common.comms.hera.shared.engine.HeraCallEngineStateKt$getCurrentCallCameraStateFlow$$inlined$map$1$2, reason: invalid class name */
            public final class AnonymousClass2 implements InterfaceC17470kT {
                public final /* synthetic */ InterfaceC17470kT $this_unsafeFlow;

                @DebugMetadata(m488c = "com.facebook.wearable.common.comms.hera.shared.engine.HeraCallEngineStateKt$getCurrentCallCameraStateFlow$$inlined$map$1$2", m489f = "HeraCallEngineState.kt", i = {}, m490l = {UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP}, m491m = "emit", n = {}, s = {})
                /* renamed from: com.facebook.wearable.common.comms.hera.shared.engine.HeraCallEngineStateKt$getCurrentCallCameraStateFlow$$inlined$map$1$2$1, reason: invalid class name */
                public final class AnonymousClass1 extends C0M7 {
                    public Object L$0;
                    public int label;
                    public /* synthetic */ Object result;

                    public AnonymousClass1(InterfaceC09350Kg interfaceC09350Kg) {
                        super(interfaceC09350Kg);
                    }

                    @Override // p000X.AbstractC09620Lt
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(InterfaceC17470kT interfaceC17470kT) {
                    this.$this_unsafeFlow = interfaceC17470kT;
                }

                /* JADX WARN: Removed duplicated region for block: B:35:0x0070  */
                @Override // p000X.InterfaceC17470kT
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
                    AnonymousClass1 anonymousClass1;
                    InterfaceC56206RyA interfaceC56206RyA;
                    Call call;
                    CameraState cameraStateA00;
                    InterfaceC56206RyA interfaceC56206RyA2;
                    if (interfaceC09350Kg instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) interfaceC09350Kg;
                        int i = anonymousClass1.label;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(interfaceC09350Kg);
                        }
                    }
                    Object obj2 = anonymousClass1.result;
                    C0AY c0ay = C0AY.A02;
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        if (obj2 instanceof C0AK) {
                            C0AX.A01(obj2);
                        }
                        InterfaceC17470kT interfaceC17470kT = this.$this_unsafeFlow;
                        EngineState engineState = (EngineState) obj;
                        CallCoreState callCoreStateA00 = AbstractC51201Oma.A00(engineState);
                        Object obj3 = null;
                        if (callCoreStateA00 != null && (interfaceC56206RyA = callCoreStateA00.calls_) != null && (call = (Call) AbstractC12100Xa.A0V(interfaceC56206RyA)) != null && (cameraStateA00 = AbstractC51247OoR.A00(engineState)) != null && (interfaceC56206RyA2 = cameraStateA00.cameraStates_) != null) {
                            Iterator<E> it = interfaceC56206RyA2.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                Object next = it.next();
                                if (C24750yX.areEqual(((CallCameraState) next).callId_, call.id_)) {
                                    obj3 = next;
                                    break;
                                }
                            }
                        }
                        anonymousClass1.label = 1;
                        if (interfaceC17470kT.emit(obj3, anonymousClass1) == c0ay) {
                            return c0ay;
                        }
                    } else {
                        if (i2 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj2);
                    }
                    return C0Es.A00;
                }
            }

            @Override // p000X.InterfaceC17500kW
            public Object collect(InterfaceC17470kT interfaceC17470kT, InterfaceC09350Kg interfaceC09350Kg) {
                Object objCollect = interfaceC17500kW.collect(new AnonymousClass2(interfaceC17470kT), interfaceC09350Kg);
                return objCollect != C0AY.A02 ? C0Es.A00 : objCollect;
            }
        }, C07320Ag.A00);
    }

    public static final C0WF getCurrentCallFlow(final InterfaceC17500kW interfaceC17500kW, C4D0 c4d0) {
        C24750yX.A0I(interfaceC17500kW, c4d0);
        return AbstractC07350Aj.A02(null, c4d0, new InterfaceC17500kW() { // from class: com.facebook.wearable.common.comms.hera.shared.engine.HeraCallEngineStateKt$getCurrentCallFlow$$inlined$map$1

            /* renamed from: com.facebook.wearable.common.comms.hera.shared.engine.HeraCallEngineStateKt$getCurrentCallFlow$$inlined$map$1$2 */
            public final class C03042 implements InterfaceC17470kT {
                public final /* synthetic */ InterfaceC17470kT $this_unsafeFlow;

                @DebugMetadata(m488c = "com.facebook.wearable.common.comms.hera.shared.engine.HeraCallEngineStateKt$getCurrentCallFlow$$inlined$map$1$2", m489f = "HeraCallEngineState.kt", i = {}, m490l = {UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP}, m491m = "emit", n = {}, s = {})
                /* renamed from: com.facebook.wearable.common.comms.hera.shared.engine.HeraCallEngineStateKt$getCurrentCallFlow$$inlined$map$1$2$1, reason: invalid class name */
                public final class AnonymousClass1 extends C0M7 {
                    public Object L$0;
                    public int label;
                    public /* synthetic */ Object result;

                    public AnonymousClass1(InterfaceC09350Kg interfaceC09350Kg) {
                        super(interfaceC09350Kg);
                    }

                    @Override // p000X.AbstractC09620Lt
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C03042.this.emit(null, this);
                    }
                }

                public C03042(InterfaceC17470kT interfaceC17470kT) {
                    this.$this_unsafeFlow = interfaceC17470kT;
                }

                /* JADX WARN: Removed duplicated region for block: B:22:0x0043  */
                @Override // p000X.InterfaceC17470kT
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
                    AnonymousClass1 anonymousClass1;
                    InterfaceC56206RyA interfaceC56206RyA;
                    if (interfaceC09350Kg instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) interfaceC09350Kg;
                        int i = anonymousClass1.label;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(interfaceC09350Kg);
                        }
                    }
                    Object obj2 = anonymousClass1.result;
                    C0AY c0ay = C0AY.A02;
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        C0AX.A01(obj2);
                        InterfaceC17470kT interfaceC17470kT = this.$this_unsafeFlow;
                        CallCoreState callCoreStateA00 = AbstractC51201Oma.A00((EngineState) obj);
                        Object objA0V = (callCoreStateA00 == null || (interfaceC56206RyA = callCoreStateA00.calls_) == null) ? null : AbstractC12100Xa.A0V(interfaceC56206RyA);
                        anonymousClass1.label = 1;
                        if (interfaceC17470kT.emit(objA0V, anonymousClass1) == c0ay) {
                            return c0ay;
                        }
                    } else {
                        if (i2 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj2);
                    }
                    return C0Es.A00;
                }
            }

            @Override // p000X.InterfaceC17500kW
            public Object collect(InterfaceC17470kT interfaceC17470kT, InterfaceC09350Kg interfaceC09350Kg) {
                Object objCollect = interfaceC17500kW.collect(new C03042(interfaceC17470kT), interfaceC09350Kg);
                return objCollect != C0AY.A02 ? C0Es.A00 : objCollect;
            }
        }, C07320Ag.A00);
    }

    public static final boolean isOn(EnumC51294Oph enumC51294Oph) {
        C24750yX.A0G(enumC51294Oph, 0);
        return enumC51294Oph == EnumC51294Oph.VIDEO_STREAM_STATE_STREAMING_OFF || enumC51294Oph == EnumC51294Oph.VIDEO_STREAM_STATE_ENABLED || enumC51294Oph == EnumC51294Oph.VIDEO_STREAM_STATE_PAUSED;
    }

    public static final boolean isSwitchCameraInProgress(CallCameraState callCameraState) {
        C24750yX.A0G(callCameraState, 0);
        return (C24750yX.areEqual(callCameraState.cameraIdDesired_, callCameraState.activeCameraId_) && C24750yX.areEqual(callCameraState.deviceIdDesired_, callCameraState.activeDeviceId_)) ? false : true;
    }

    public static final boolean isWearableCameraActive(CallCameraState callCameraState) {
        C24750yX.A0G(callCameraState, 0);
        String str = callCameraState.activeDeviceId_;
        return (str == null || str.equals(ConstantsKt.DEVICE_ID_HOST) || callCameraState.activeCameraId_ == null) ? false : true;
    }

    public static final boolean isWearableCameraEnabled(CallCameraState callCameraState) {
        C24750yX.A0G(callCameraState, 0);
        return ((callCameraState.bitField0_ & 4) == 0 || AbstractC44810L6p.A01(callCameraState.deviceIdDesired_) <= 0 || C24750yX.areEqual(callCameraState.deviceIdDesired_, ConstantsKt.DEVICE_ID_HOST)) ? false : true;
    }
}
