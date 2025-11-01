package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.base.Function;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;

/* renamed from: X.8LM, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8LM implements C4AN {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C8LD A03;
    public AnonymousClass469 A04;
    public HashMap A05;
    public ConcurrentMap A06;
    public boolean A07;

    public static final ListenableFuture A00(C8LM c8lm, Function function) {
        boolean z = ((C125145uo) c8lm.A02.A00.get()).A01;
        C8LD c8ld = c8lm.A03;
        return !z ? C1E6.A09(function.apply(c8ld.A00())) : C2AA.A02(function, c8ld.A00, c8lm.A04);
    }

    public static final ListenableFuture A01(C8LM c8lm, InterfaceC878647k interfaceC878647k) {
        ListenableFuture listenableFutureA0h;
        if (((C125145uo) C273418w.A0D(c8lm.A02)).A01) {
            listenableFutureA0h = C2AA.A00(interfaceC878647k, c8lm.A03.A00, c8lm.A04);
        } else {
            try {
                listenableFutureA0h = interfaceC878647k.A8o(c8lm.A03.A00());
                if (listenableFutureA0h == null) {
                    throw AnonymousClass001.A0O();
                }
            } catch (Exception e) {
                listenableFutureA0h = AbstractC165617oR.A0h(e);
            }
        }
        C24750yX.A0F(listenableFutureA0h);
        return listenableFutureA0h;
    }

    @Override // p000X.C4AN
    public Map Cih() {
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        linkedHashMapA10.put("Conference Call Ended", String.valueOf(false));
        return linkedHashMapA10;
    }
}
