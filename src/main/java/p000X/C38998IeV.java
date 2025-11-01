package p000X;

import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.netobject.gen.NetObjectSession;
import com.facebook.rsys.netobject.gen.NetObjectSessionCallback;
import java.util.Queue;
import kotlin.jvm.functions.Function1;

/* renamed from: X.IeV, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38998IeV extends NetObjectSessionCallback {
    public final /* synthetic */ C36556HYj A00;

    public C38998IeV(C36556HYj c36556HYj) {
        this.A00 = c36556HYj;
    }

    @Override // com.facebook.rsys.netobject.gen.NetObjectSessionCallback
    public void onCreated(NetObjectSession netObjectSession) {
        C24750yX.A0G(netObjectSession, 0);
        C36556HYj c36556HYj = this.A00;
        c36556HYj.A00 = netObjectSession;
        C78333kU.A00.A04("LmsRtssController", "created carouselItems session", null);
        EnumC78313kS enumC78313kS = EnumC78313kS.A14;
        C80113nm c80113nm = c36556HYj.A05;
        String str = c80113nm.A04;
        CallModel callModel = (CallModel) HTN.A00(c80113nm).A00(CallModel.class);
        AbstractC78323kT.A00(enumC78313kS, null, str, callModel != null ? callModel.sharedCallId : null, null);
        netObjectSession.start(new C38999IeW(netObjectSession, c36556HYj), AbstractC16250gj.A1D(JY6.A05, JTB.A04));
        NetObjectSession netObjectSession2 = c36556HYj.A00;
        if (netObjectSession2 != null) {
            netObjectSession2.setRawDataListener(new C39000IeX(c36556HYj));
        }
        Queue queue = c36556HYj.A0D;
        synchronized (queue) {
            while (!queue.isEmpty()) {
                Function1 function1 = (Function1) queue.poll();
                if (function1 != null) {
                    function1.invoke(netObjectSession);
                }
            }
        }
    }

    @Override // com.facebook.rsys.netobject.gen.NetObjectSessionCallback
    public void onError() {
        C78333kU.A00.A04("LmsRtssController", "error creating session", null);
        EnumC78313kS enumC78313kS = EnumC78313kS.A13;
        C80113nm c80113nm = this.A00.A05;
        String str = c80113nm.A04;
        CallModel callModel = (CallModel) HTN.A00(c80113nm).A00(CallModel.class);
        AbstractC78323kT.A00(enumC78313kS, null, str, callModel != null ? callModel.sharedCallId : null, null);
    }
}
