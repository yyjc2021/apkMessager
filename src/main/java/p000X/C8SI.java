package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rsys.call.gen.CallModel;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8SI, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C8SI {
    public static Function1 A00 = C8SJ.A01;
    public static Function1 A01 = C8SJ.A00;

    public static final void A00(FbUserSession fbUserSession, CallModel callModel, InterfaceC186928qq interfaceC186928qq, Function1 function1) {
        C24750yX.A0G(interfaceC186928qq, 0);
        C24750yX.A0G(callModel, 1);
        C174218Bn c174218Bn = (C174218Bn) C1C7.A02(null, fbUserSession, 66400);
        if (!c174218Bn.A08) {
            AbstractC165617oR.A1Z(function1, true);
            return;
        }
        boolean z = callModel.inviteRequestedVideo;
        c174218Bn.A08(C8R2.A01(callModel), new AG7(interfaceC186928qq, function1), interfaceC186928qq.Awk(), z);
    }
}
