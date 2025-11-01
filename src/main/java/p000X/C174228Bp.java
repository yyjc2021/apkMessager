package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import java.util.concurrent.ExecutorService;
import redex.C$StoreFenceHelper;

/* renamed from: X.8Bp */
/* loaded from: classes5.dex */
public final class C174228Bp {
    public final C1Ae A00;
    public final C174238Bq A01;

    public C174228Bp(C1Ae c1Ae) {
        this.A00 = c1Ae;
        this.A01 = (C174238Bq) AbstractC272018e.A09(c1Ae.A00.A00, 66367);
    }

    public static final AG0 A00() {
        InterfaceC22218Ahv interfaceC22218Ahv = (InterfaceC22218Ahv) C272118f.A01(66365);
        C24750yX.A0G(interfaceC22218Ahv, 1);
        AG0 ag0 = new AG0();
        ag0.A00 = interfaceC22218Ahv;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ag0;
    }

    public final C9U0 A01(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        Context contextA00 = FbInjector.A00();
        C174248Br c174248Br = (C174248Br) AbstractC93744aC.A0f(this.A00, 66370);
        InterfaceC22218Ahv interfaceC22218Ahv = (InterfaceC22218Ahv) C272118f.A01(66365);
        InterfaceC22175Ah3 interfaceC22175Ah3 = (InterfaceC22175Ah3) C272118f.A01(66424);
        C174278Bu c174278Bu = (C174278Bu) C272118f.A01(66450);
        C24750yX.A0F(contextA00);
        C174238Bq c174238Bq = this.A01;
        ExecutorService executorService = (ExecutorService) C273418w.A0D(c174238Bq.A00);
        Integer num = C0RG.A00;
        return AbstractC203689lE.A00(contextA00, AbstractC203719ls.A00(contextA00, c174278Bu, c174238Bq, interfaceC22175Ah3, interfaceC22218Ahv, c174248Br, num, executorService, AbstractC43031uk.A02(num)), c174238Bq, interfaceC22218Ahv, C210439zu.A00, null, false, false);
    }
}
