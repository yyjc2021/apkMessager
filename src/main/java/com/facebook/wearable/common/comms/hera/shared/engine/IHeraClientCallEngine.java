package com.facebook.wearable.common.comms.hera.shared.engine;

import kotlin.jvm.functions.Function2;
import p000X.C0Es;
import p000X.C0WF;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC12090Wz;
import p000X.InterfaceC55849Rr0;
import p000X.InterfaceC55927Rsd;

/* loaded from: classes10.dex */
public interface IHeraClientCallEngine extends InterfaceC55927Rsd, InterfaceC55849Rr0 {

    public abstract class DefaultImpls {
        public static Function2 getImmediateStateFlowChangeCallback(IHeraClientCallEngine iHeraClientCallEngine) {
            return null;
        }

        public static C0WF getStateFlowOpt(IHeraClientCallEngine iHeraClientCallEngine) {
            return iHeraClientCallEngine.getStateFlow();
        }

        public static InterfaceC12090Wz getStateFlowOptNonConflated(IHeraClientCallEngine iHeraClientCallEngine) {
            return iHeraClientCallEngine.getStateFlowOpt();
        }

        public static Object init(IHeraClientCallEngine iHeraClientCallEngine, InterfaceC09350Kg interfaceC09350Kg) {
            return C0Es.A00;
        }

        public static Object reset(IHeraClientCallEngine iHeraClientCallEngine, InterfaceC09350Kg interfaceC09350Kg) {
            return C0Es.A00;
        }

        public static void setImmediateStateFlowChangeCallback(IHeraClientCallEngine iHeraClientCallEngine, Function2 function2) {
        }
    }

    void registerCameras();

    void registerDevice();
}
