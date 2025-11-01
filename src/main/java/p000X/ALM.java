package p000X;

import com.facebook.xapp.messaging.reactions.multi.model.MessageReactionsCount;
import java.util.List;

/* loaded from: classes5.dex */
public final class ALM implements InterfaceC22059Aev {
    public final /* synthetic */ C169677wM A00;
    public final /* synthetic */ InterfaceC21908AcS A01;

    public ALM(C169677wM c169677wM, InterfaceC21908AcS interfaceC21908AcS) {
        this.A00 = c169677wM;
        this.A01 = interfaceC21908AcS;
    }

    @Override // p000X.InterfaceC22059Aev
    public void Bna(C41681s6 c41681s6, String str) {
        List list;
        InterfaceC22221Ahy interfaceC22221Ahy = this.A00.A01;
        InterfaceC21908AcS interfaceC21908AcS = this.A01;
        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
        C24750yX.A0G(interfaceC164647mX, 0);
        MessageReactionsCount messageReactionsCount = (MessageReactionsCount) interfaceC164647mX.B09(C6EO.A00);
        if (messageReactionsCount == null || (list = messageReactionsCount.A01) == null) {
            list = C17700kr.A00;
        }
        interfaceC22221Ahy.BoL(interfaceC21908AcS, list);
    }
}
