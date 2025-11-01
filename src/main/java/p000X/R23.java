package p000X;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes10.dex */
public final class R23 implements InterfaceC22253AiZ {
    public R7O A00;
    public QPv A01;

    public static List A00(List list, int i) {
        if (list == null || list.isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList arrayListA0r = C18O.A0r(list);
        for (int i2 = 0; i2 < list.size(); i2++) {
            C53992Qki c53992Qki = (C53992Qki) list.get(i2);
            if (C53992Qki.A00(c53992Qki) <= i) {
                arrayListA0r.add(new C174378Ce(c53992Qki.A02, c53992Qki.A01));
            }
        }
        return Collections.unmodifiableList(arrayListA0r);
    }

    @Override // p000X.InterfaceC22253AiZ
    public List Ap1() {
        List listA13;
        QYE qyeA01 = this.A01.A01();
        if (qyeA01 == null || (listA13 = AbstractC50863Ofy.A13(QYE.A0y, qyeA01)) == null) {
            return Collections.emptyList();
        }
        ArrayList arrayListA0r = C18O.A0r(listA13);
        for (int i = 0; i < listA13.size(); i++) {
            Object obj = AbstractC53359QDr.A01.get(listA13.get(i));
            if (obj != null) {
                arrayListA0r.add(obj);
            }
        }
        return arrayListA0r;
    }

    @Override // p000X.InterfaceC22253AiZ
    public List ApD() {
        List listA13;
        QYE qyeA01 = this.A01.A01();
        if (qyeA01 == null || (listA13 = AbstractC50863Ofy.A13(QYE.A0z, qyeA01)) == null) {
            return Collections.emptyList();
        }
        ArrayList arrayListA0r = C18O.A0r(listA13);
        for (int i = 0; i < listA13.size(); i++) {
            Object obj = AbstractC53359QDr.A03.get(listA13.get(i));
            if (obj != null) {
                arrayListA0r.add(obj);
            }
        }
        return arrayListA0r;
    }

    @Override // p000X.InterfaceC22253AiZ
    public int Ay9() {
        QYE qyeA01 = this.A01.A01();
        if (qyeA01 == null) {
            return 0;
        }
        return AbstractC50864Ofz.A09(QYE.A0o, qyeA01);
    }

    @Override // p000X.InterfaceC22253AiZ
    public Integer AyC() {
        List listA13;
        QYE qyeA01 = this.A01.A01();
        if (qyeA01 == null || (listA13 = AbstractC50863Ofy.A13(QYE.A10, qyeA01)) == null || listA13.isEmpty()) {
            return null;
        }
        return (Integer) AbstractC50864Ofz.A0y(listA13);
    }

    @Override // p000X.InterfaceC22253AiZ
    public Integer B0Z() {
        List listA13;
        QYE qyeA01 = this.A01.A01();
        if (qyeA01 == null || (listA13 = AbstractC50863Ofy.A13(QYE.A10, qyeA01)) == null || listA13.isEmpty()) {
            return null;
        }
        return (Integer) C18N.A0p(listA13);
    }

    @Override // p000X.InterfaceC22253AiZ
    public List B5a() {
        QYE qyeA01 = this.A01.A01();
        return A00(qyeA01 == null ? null : AbstractC50863Ofy.A13(QYE.A12, qyeA01), Integer.MAX_VALUE);
    }

    @Override // p000X.InterfaceC22253AiZ
    public List B6z() {
        QYE qyeA01 = this.A01.A01();
        return qyeA01 == null ? Collections.emptyList() : AbstractC50863Ofy.A13(QYE.A14, qyeA01);
    }

    @Override // p000X.InterfaceC22253AiZ
    public List B78() {
        QYE qyeA01 = this.A01.A01();
        return A00(qyeA01 == null ? null : AbstractC50863Ofy.A13(QYE.A16, qyeA01), Integer.MAX_VALUE);
    }

    @Override // p000X.InterfaceC22253AiZ
    public int BD3() {
        try {
            return this.A01.A02.BD3();
        } catch (RuntimeException unused) {
            return 0;
        }
    }

    @Override // p000X.InterfaceC22253AiZ
    public List BNY() {
        QYE qyeA01 = this.A01.A01();
        return A00(qyeA01 == null ? null : AbstractC50863Ofy.A13(QYE.A1C, qyeA01), Integer.MAX_VALUE);
    }

    @Override // p000X.InterfaceC22253AiZ
    public boolean BXJ() {
        QYE qyeA01 = this.A01.A01();
        return qyeA01 != null && AbstractC50864Ofz.A1a(QYE.A0L, qyeA01);
    }

    @Override // p000X.InterfaceC22253AiZ
    public boolean BYr() {
        QYE qyeA01 = this.A01.A01();
        return qyeA01 != null && AbstractC50864Ofz.A1a(QYE.A0A, qyeA01);
    }

    @Override // p000X.InterfaceC22253AiZ
    public boolean BbN() {
        QYE qyeA01 = this.A01.A01();
        if (qyeA01 == null) {
            return false;
        }
        if (AbstractC50864Ofz.A1a(QYE.A0b, qyeA01)) {
            return true;
        }
        return AbstractC50864Ofz.A1a(QYE.A0a, qyeA01) && AbstractC50864Ofz.A1a(QYE.A0A, qyeA01);
    }

    @Override // p000X.InterfaceC22253AiZ
    public boolean Bcm() {
        QYE qyeA01 = this.A01.A01();
        return qyeA01 != null && AbstractC50864Ofz.A1a(QYE.A0k, qyeA01);
    }

    @Override // p000X.InterfaceC22253AiZ
    public boolean isLockExposureAndFocusSupported() {
        QYE qyeA01 = this.A01.A01();
        return qyeA01 != null && AbstractC50864Ofz.A1a(QYE.A0A, qyeA01) && AbstractC50864Ofz.A1a(QYE.A08, qyeA01) && AbstractC50864Ofz.A1a(QYE.A0B, qyeA01);
    }
}
