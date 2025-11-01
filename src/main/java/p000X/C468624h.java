package p000X;

import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.24h */
/* loaded from: classes2.dex */
public final class C468624h {
    public boolean A00;
    public boolean A01;
    public final C273418w A05 = C273318u.A00(82133);
    public final C273418w A03 = C273518x.A00(67219);
    public final C273418w A02 = C273518x.A00(131160);
    public final C273418w A04 = C273318u.A00(67914);
    public final Map A06 = new LinkedHashMap();

    public static final C61632qs A00(C468624h c468624h) {
        C61632qs c61632qs;
        Map map = c468624h.A06;
        synchronized (map) {
            String str = ((FbUserSessionImpl) ((C19p) C272118f.A01(66011)).A02()).A00;
            Object c61632qs2 = map.get(str);
            if (c61632qs2 == null) {
                c61632qs2 = new C61632qs();
                map.put(str, c61632qs2);
            }
            c61632qs = (C61632qs) c61632qs2;
        }
        return c61632qs;
    }

    public static final void A01(C61632qs c61632qs, C468624h c468624h) {
        Map map = c468624h.A06;
        synchronized (map) {
            map.put(((FbUserSessionImpl) C18P.A0K()).A00, c61632qs);
        }
    }

    public final void A02() {
        if (!C18N.A1V(AbstractC62132rj.A03(), AnonymousClass223.A01(this.A03.A00), 2342158735829051430L)) {
            A03();
            return;
        }
        C61632qs c61632qsA00 = A00(this);
        A01(new C61632qs((CKW) c61632qsA00.A00, Long.valueOf(C273418w.A00(this.A02)), false), this);
    }

    public final void A03() {
        if (C18N.A1V(AbstractC62132rj.A03(), AnonymousClass223.A01(this.A03.A00), 2342158735827544093L)) {
            C61632qs c61632qsA00 = A00(this);
            A01(new C61632qs((CKW) c61632qsA00.A00, (Long) c61632qsA00.A01, true), this);
        }
    }
}
