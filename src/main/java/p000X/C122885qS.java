package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.5qS */
/* loaded from: classes4.dex */
public final class C122885qS {
    public FbUserSession A00;
    public C273418w A01;

    /* JADX WARN: Multi-variable type inference failed */
    public final InterfaceC164237lo A00() {
        C122895qT c122895qT;
        C273418w.A0G(this.A01);
        boolean zA1X = C18N.A1X(C1CO.A05(this.A00), 72341444133985197L);
        C122895qT c122895qT2 = new C122895qT();
        c122895qT2.A01 = zA1X;
        c122895qT2.A00 = new C122905qU();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C273418w.A0G(this.A01);
        if (C18N.A1X(C1CO.A03(), 72341444133919660L)) {
            C158947cp c158947cp = new C158947cp();
            c158947cp.A00 = c122895qT2;
            c158947cp.A01 = new Object();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c122895qT = c158947cp;
        } else {
            c122895qT = c122895qT2;
        }
        return c122895qT;
    }
}
