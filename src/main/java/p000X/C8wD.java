package p000X;

import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.ended.gen.EndedModel;
import com.facebook.rsys.state.gen.State;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* renamed from: X.8wD, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8wD extends C0RQ implements Function3 {
    public static final C8wD A00 = new C8wD();

    public C8wD() {
        super(3);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        Function1 function1;
        Object obj4;
        C78333kU c78333kU;
        Throwable th;
        String str;
        String strA0b;
        CallModel callModelA01;
        InterfaceC44594KzE interfaceC44594KzE = (InterfaceC44594KzE) obj;
        Function1 function12 = (Function1) obj2;
        C24750yX.A0G(interfaceC44594KzE, 0);
        C24750yX.A0G(function12, 1);
        C24750yX.A0G(obj3, 2);
        C80113nm c80113nm = (C80113nm) interfaceC44594KzE;
        AbstractC191518zv abstractC191518zvA00 = AbstractC185198nO.A00(c80113nm);
        if (!abstractC191518zvA00.A00 && (obj3 instanceof AbstractC186988qx)) {
            AbstractC186988qx abstractC186988qx = (AbstractC186988qx) obj3;
            State stateA00 = C8QV.A00(abstractC186988qx);
            if (stateA00.callState == 4) {
                C24750yX.A0G(abstractC186988qx, 0);
                EndedModel endedModel = (EndedModel) AbstractC186988qx.A04(EndedModel.CONVERTER, abstractC186988qx);
                function1 = c80113nm.A00;
                final boolean z = false;
                if (endedModel != null && endedModel.reason == 0) {
                    z = true;
                }
                obj4 = new AbstractC191518zv(z) { // from class: X.9Tv
                    public final boolean A00;

                    {
                        super(true);
                        this.A00 = z;
                    }

                    public boolean equals(Object obj5) {
                        return this == obj5 || ((obj5 instanceof C197649Tv) && this.A00 == ((C197649Tv) obj5).A00);
                    }

                    public int hashCode() {
                        return AbstractC56782gY.A02(this.A00);
                    }

                    public String toString() {
                        return AbstractC10760Rg.A0T("Ended(wasDeclined=", ')', this.A00);
                    }
                };
            } else if (stateA00.isActive && (callModelA01 = C8QN.A01(abstractC186988qx)) != null && callModelA01.inCallState == 2 && (abstractC191518zvA00 instanceof C184768mZ)) {
                function1 = c80113nm.A00;
                obj4 = C197659Tw.A00;
            } else if (abstractC191518zvA00 instanceof C93H) {
                State stateA002 = C8QV.A00(abstractC186988qx);
                if (stateA002.isActive) {
                    function1 = c80113nm.A00;
                    obj4 = C8Po.A00;
                } else if (stateA002.callState == 2) {
                    CallModel callModelA012 = C8QN.A01(abstractC186988qx);
                    if (callModelA012 == null || callModelA012.inCallState != 2) {
                        c78333kU = C78333kU.A00;
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("Received inactive IN_CALL models that aren't incoming ringing. InCallState: ");
                        strA0b = AnonymousClass001.A0b(callModelA012 != null ? Integer.valueOf(callModelA012.inCallState) : null, sbA0k);
                        th = null;
                        str = "MultiCallMiddleware";
                        c78333kU.A04(str, strA0b, th);
                    } else {
                        function1 = c80113nm.A00;
                        obj4 = C184768mZ.A00;
                    }
                }
            } else if ((abstractC191518zvA00 instanceof C184768mZ) || (abstractC191518zvA00 instanceof C184798mc)) {
                CallModel callModelA013 = C8QN.A01(abstractC186988qx);
                if (callModelA013 == null) {
                    if (abstractC191518zvA00 instanceof C184798mc) {
                        c78333kU = C78333kU.A00;
                        th = null;
                        str = "MultiCallMiddleware";
                        strA0b = "MultiCallState.Answering with null CallModel";
                        c78333kU.A04(str, strA0b, th);
                    }
                } else if (callModelA013.inCallState > 2) {
                    function1 = c80113nm.A00;
                    final boolean z2 = callModelA013.inviteRequestedVideo;
                    obj4 = new AbstractC191518zv(z2) { // from class: X.8n0
                        public final boolean A00;

                        {
                            super(true);
                            this.A00 = z2;
                        }

                        public boolean equals(Object obj5) {
                            return this == obj5 || ((obj5 instanceof C185008n0) && this.A00 == ((C185008n0) obj5).A00);
                        }

                        public int hashCode() {
                            return AbstractC56782gY.A02(this.A00);
                        }

                        public String toString() {
                            return AbstractC10760Rg.A0T("Answered(withVideo=", ')', this.A00);
                        }
                    };
                }
            } else {
                C78333kU.A00.A05("MultiCallMiddleware", AnonymousClass001.A0Z(abstractC191518zvA00, "Unhandled MultiCallState: ", AnonymousClass001.A0k()), null);
            }
            function1.invoke(obj4);
        }
        return function12.invoke(obj3);
    }
}
