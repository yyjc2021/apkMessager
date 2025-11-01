package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.LinkedHashMap;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.96p */
/* loaded from: classes5.dex */
public final class C1926696p extends AbstractC1926596o {
    public Map A00;
    public final FbUserSession A01;
    public final C273418w A02;

    public C1926696p(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = fbUserSession;
        this.A00 = C05A.A0E();
        this.A02 = AbstractC29061Hl.A02(fbUserSession, 69473);
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r2v0 X.96p) */
    public static final synchronized void A02(C1926696p c1926696p, C9YH c9yh, String str) {
        synchronized (c1926696p) {
            LinkedHashMap linkedHashMapA04 = C05A.A04(c1926696p.A00);
            linkedHashMapA04.put(str, c9yh);
            c1926696p.A00 = linkedHashMapA04;
            C197479Rv c197479Rv = new C197479Rv();
            c197479Rv.A00 = linkedHashMapA04;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c1926696p.A06(c197479Rv);
            c1926696p.A03();
        }
    }

    @Override // p000X.AbstractC1926596o
    public void A07() {
        this.A00 = C05A.A0E();
        super.A07();
    }

    public final synchronized void A08(C9YH c9yh, String str) {
        A02(this, c9yh, str);
    }
}
