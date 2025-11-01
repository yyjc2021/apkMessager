package com.facebook.wearable.common.comms.hera.shared.engine;

import kotlin.jvm.functions.Function2;
import p000X.C0Es;
import p000X.C0WF;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC12090Wz;
import p000X.InterfaceC55782RpU;
import p000X.InterfaceC55849Rr0;
import p000X.InterfaceC55927Rsd;

/* loaded from: classes10.dex */
public interface IHeraCallEngine extends InterfaceC55927Rsd, InterfaceC55782RpU, InterfaceC55849Rr0 {

    public abstract class DefaultImpls {
        public static Function2 getImmediateStateFlowChangeCallback(IHeraCallEngine iHeraCallEngine) {
            return null;
        }

        public static C0WF getStateFlowOpt(IHeraCallEngine iHeraCallEngine) {
            return iHeraCallEngine.getStateFlow();
        }

        public static InterfaceC12090Wz getStateFlowOptNonConflated(IHeraCallEngine iHeraCallEngine) {
            return iHeraCallEngine.getStateFlowOpt();
        }

        public static Object init(IHeraCallEngine iHeraCallEngine, InterfaceC09350Kg interfaceC09350Kg) {
            return C0Es.A00;
        }

        public static Object reset(IHeraCallEngine iHeraCallEngine, InterfaceC09350Kg interfaceC09350Kg) {
            return C0Es.A00;
        }

        public static void setImmediateStateFlowChangeCallback(IHeraCallEngine iHeraCallEngine, Function2 function2) {
        }
    }
}
