package p000X;

import com.facebook.rsys.callmanager.gen.CallApi;
import com.facebook.rsys.state.gen.State;

/* renamed from: X.Czo */
/* loaded from: classes6.dex */
public abstract class AbstractC27679Czo {
    public static final void A00() {
        String str;
        InterfaceC186928qq interfaceC186928qq;
        CallApi callApiAZD;
        C80113nm c80113nmA00 = AbstractC79973nY.A00();
        if (c80113nmA00 == null || (str = c80113nmA00.A04) == null || (interfaceC186928qq = (InterfaceC186928qq) C8S7.A01.invoke(str)) == null || (callApiAZD = interfaceC186928qq.AZD()) == null) {
            return;
        }
        callApiAZD.end(1, "clicked_dialog_to_end_ongoing_call_to_start_ai_bot_voice_call", true);
    }

    public static final boolean A01() {
        int i;
        C80113nm c80113nmA00 = AbstractC79973nY.A00();
        if (c80113nmA00 != null) {
            State state = (State) AbstractC165607oQ.A0u(c80113nmA00).A00(State.class);
            if (state != null && ((i = state.callState) == 0 || i == 4)) {
                InterfaceC09250Jq interfaceC09250JqACl = C18P.A0X().ACl("Stale call found in the active call store", 337326474);
                interfaceC09250JqACl.A8a(C18M.A00(337), state.callState);
                interfaceC09250JqACl.report();
            }
            Object objA00 = AbstractC165607oQ.A0u(c80113nmA00).A00(AbstractC26570Cft.class);
            if (objA00 == null) {
                objA00 = C22701Aq1.A00;
            }
            if (C24750yX.areEqual(objA00, C22701Aq1.A00) && state != null && state.callState == 2 && state.isActive) {
                return true;
            }
        }
        return false;
    }
}
