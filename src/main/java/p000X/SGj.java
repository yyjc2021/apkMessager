package p000X;

import android.content.Context;
import com.facebook.messaging.lockbox.LockBoxStorageManager;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class SGj extends AbstractC878046y {
    public static final THD A00(Object obj) {
        AnonymousClass473 anonymousClass473 = (AnonymousClass473) obj;
        C24750yX.A0G(anonymousClass473, 0);
        Context contextA0D = C18N.A0D();
        C22A c22a = (C22A) C1C7.A05(anonymousClass473, 66213);
        AnonymousClass223 anonymousClass223 = (AnonymousClass223) C272118f.A01(67219);
        T9r t9r = new T9r((C48456N5w) AbstractC272018e.A05(132732));
        InterfaceC90164Io interfaceC90164IoA06 = anonymousClass223.A06();
        C1DO c1do = C1DO.A07;
        C24750yX.A0D(c1do);
        boolean zA1V = C18N.A1V(c1do, interfaceC90164IoA06, 2342158735821711353L);
        C24750yX.A0G(c22a, 1);
        C33801cn c33801cn = new C33801cn(new C069008k(AbstractC067307s.A00(contextA0D)));
        LockBoxStorageManager lockBoxStorageManager = LockBoxStorageManager.INSTANCE;
        LockBoxStorageManager.initialize(contextA0D);
        C27425Cus c27425Cus = new C27425Cus(c22a);
        THD thd = new THD();
        thd.A02 = c33801cn;
        thd.A04 = lockBoxStorageManager;
        thd.A00 = c27425Cus;
        thd.A01 = t9r;
        thd.A06 = zA1V;
        thd.A05 = new C58959Tfi(thd);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return thd;
    }
}
