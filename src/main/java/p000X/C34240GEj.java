package p000X;

import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.GEj */
/* loaded from: classes7.dex */
public final class C34240GEj {
    public static final C30431EMu A00(FbUserSession fbUserSession, EnumC28201Db enumC28201Db, ThreadKey threadKey, String str, boolean z, boolean z2) {
        MutableLiveData c30459EOh;
        boolean zA0V = C24750yX.A0V(threadKey, str);
        AbstractC272018e.A05(99362);
        Context contextA00 = FbInjector.A00();
        C24750yX.A0G(contextA00, zA0V ? 1 : 0);
        C17700kr c17700kr = C17700kr.A00;
        C30431EMu c30431EMu = new C30431EMu(new S1V(c17700kr));
        c30431EMu.A00 = contextA00;
        c30431EMu.A0J = threadKey;
        c30431EMu.A0I = enumC28201Db;
        c30431EMu.A03 = fbUserSession;
        c30431EMu.A0Q = z;
        c30431EMu.A0P = z2;
        c30431EMu.A0B = AbstractC22354AkF.A0F();
        c30431EMu.A05 = C273518x.A00(82551);
        c30431EMu.A04 = C273518x.A00(67864);
        c30431EMu.A0G = AbstractC165607oQ.A0J();
        c30431EMu.A0E = AbstractC22354AkF.A0J();
        c30431EMu.A0F = AbstractC29061Hl.A00(contextA00, fbUserSession, 16585);
        c30431EMu.A0A = AbstractC29061Hl.A02(fbUserSession, 99364);
        c30431EMu.A0C = AbstractC29061Hl.A00(contextA00, fbUserSession, 65699);
        c30431EMu.A0K = new C114295Yt(fbUserSession);
        C34077G3o c34077G3o = (C34077G3o) C273418w.A0D(c30431EMu.A0A);
        if (C24750yX.areEqual(c34077G3o.A04.getAndSet(str), str)) {
            c30459EOh = c34077G3o.A00;
        } else {
            c30459EOh = new C30459EOh(c34077G3o, str);
            c34077G3o.A00 = c30459EOh;
        }
        c30431EMu.A01 = c30459EOh;
        c30431EMu.A0M = new AtomicBoolean(false);
        c30431EMu.A08 = AbstractC29061Hl.A00(contextA00, fbUserSession, 99146);
        c30431EMu.A07 = AbstractC29061Hl.A02(fbUserSession, 99145);
        c30431EMu.A09 = C273518x.A00(99147);
        c30431EMu.A06 = C273318u.A01(contextA00, 68415);
        c30431EMu.A0D = C273518x.A00(99992);
        c30431EMu.A0O = AnonymousClass016.A00(C0RG.A01, new C22475AmF(c30431EMu, 44));
        c30431EMu.A0L = new C30260EFn(c30431EMu, 4);
        c30431EMu.A02 = C34569Gbg.A00;
        c30431EMu.A0N = new AtomicReference(c17700kr);
        c30431EMu.A0H = new C30435EMy(c30431EMu);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c30431EMu;
    }
}
