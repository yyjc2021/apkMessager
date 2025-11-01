package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class D4A {
    public static C1XH A00;
    public static final D4A A01 = new D4A();

    public final ArrayList A00(FbUserSession fbUserSession, ThreadKey threadKey, EAK eak, List list) {
        ListenableFuture listenableFutureA09;
        C24750yX.A0I(list, threadKey);
        A00 = (C1XH) C1C7.A05(fbUserSession, 67913);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            C2AH c2ahAjp = eak.Ajp(fbUserSession, threadKey, strA0h);
            C1XH c1xh = A00;
            if (c1xh != null) {
                if (C18N.A1X(c1xh.A00, 36315726624729201L)) {
                    C1XH c1xh2 = A00;
                    if (c1xh2 != null) {
                        listenableFutureA09 = eak.B0c(fbUserSession, strA0h, C18N.A1X(c1xh2.A00, 36316727349423604L));
                    }
                } else {
                    listenableFutureA09 = C1E6.A09(ImmutableList.m410of());
                }
                C24750yX.A0F(listenableFutureA09);
                C2AH c2ahA02 = C2AA.A02(new C28510Dc0((Function1) E0J.A00, 12), C1E6.A03(c2ahAjp, listenableFutureA09), AbstractC93734aB.A1F(16427));
                C24750yX.A0F(c2ahA02);
                arrayListA0t.add(c2ahA02);
            }
            C24750yX.A0O("ebMinosGatingUtil");
            throw C0RU.createAndThrow();
        }
        return arrayListA0t;
    }
}
