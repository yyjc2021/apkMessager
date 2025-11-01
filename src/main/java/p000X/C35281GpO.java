package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;
import java.util.Map;
import java.util.Set;

/* renamed from: X.GpO */
/* loaded from: classes7.dex */
public final class C35281GpO implements HRY {
    public int A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C4BO A05;
    public C4I1 A06;
    public C4H8 A07;
    public Map A08;
    public Map A09;
    public Set A0A;

    public static final void A00(C35281GpO c35281GpO) {
        for (FQZ fqz : c35281GpO.A0A) {
            if (fqz instanceof F39) {
                ((F39) fqz).A00.ClA();
            } else {
                ((F38) fqz).A00.ClA();
            }
        }
    }

    public static final void A01(C35281GpO c35281GpO) {
        C4GG c4ggA0e = C18N.A0e(C18N.A0d(C8R2.A04(AbstractC186988qx.A00(c35281GpO.A01.A00))));
        boolean z = false;
        while (c4ggA0e.hasNext()) {
            Object next = c4ggA0e.next();
            C24750yX.A0F(next);
            Number number = (Number) c35281GpO.A09.put(next, 3);
            if (number == null || number.intValue() != 3) {
                z = true;
            }
        }
        if (z) {
            A00(c35281GpO);
        }
        if (AbstractC165637oT.A0m(c35281GpO.A03).A05 != null) {
            ThreadKey threadKey = AbstractC165637oT.A0m(c35281GpO.A03).A05;
            C24750yX.A0F(threadKey);
            c35281GpO.Cxd(threadKey, 3);
        }
    }

    @NeverInline
    public static final void A02(C35281GpO c35281GpO) {
        Map map = c35281GpO.A09;
        boolean zIsEmpty = map.isEmpty();
        map.clear();
        if (!zIsEmpty) {
            A00(c35281GpO);
        }
        Map map2 = c35281GpO.A08;
        boolean zIsEmpty2 = map2.isEmpty();
        map2.clear();
        if (zIsEmpty2) {
            return;
        }
        A00(c35281GpO);
    }

    @Override // p000X.HRY
    public void Cxd(ThreadKey threadKey, int i) {
        C24750yX.A0G(threadKey, 0);
        String strA0g = C18O.A0g(threadKey);
        Map map = this.A09;
        Number number = (Number) (i == 1 ? map.remove(strA0g) : map.put(strA0g, Integer.valueOf(i)));
        if (number == null || number.intValue() != i) {
            A00(this);
        }
    }
}
