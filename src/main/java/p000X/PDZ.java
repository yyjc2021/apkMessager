package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class PDZ extends C79333mP {
    public static final long serialVersionUID = 1;
    public C52866Pum _roid;
    public List _unresolvedIds;

    public void A09() {
        super.fillInStackTrace();
    }

    @NeverInline
    public void A0A(C83703uc c83703uc, Class cls, Object obj) {
        List list = this._unresolvedIds;
        C52769Pt5 c52769Pt5 = new C52769Pt5();
        c52769Pt5.A02 = obj;
        c52769Pt5.A01 = cls;
        c52769Pt5.A00 = c83703uc;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        list.add(c52769Pt5);
    }

    @Override // java.lang.Throwable
    public /* bridge */ /* synthetic */ Throwable fillInStackTrace() {
        synchronized (this) {
        }
        return this;
    }

    @Override // p000X.C79333mP, p000X.AbstractC79203mA, java.lang.Throwable
    public String getMessage() {
        String strA04 = C79333mP.A04(this);
        List list = this._unresolvedIds;
        if (list == null) {
            return strA04;
        }
        StringBuilder sbA0o = AnonymousClass001.A0o(strA04);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AnonymousClass001.A1H(sbA0o, it.next());
            if (it.hasNext()) {
                AnonymousClass001.A1G(sbA0o);
            }
        }
        return AnonymousClass001.A0g(sbA0o, '.');
    }
}
