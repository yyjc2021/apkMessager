package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.QiE, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53898QiE {
    public C130476Cb A00 = new C130476Cb(false, false, false, false);
    public C61Y A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public final Set A05;

    public C53898QiE() {
        Set setA16 = ECH.A16();
        C24750yX.A0C(setA16);
        this.A05 = setA16;
    }

    public static final void A00(C53898QiE c53898QiE) {
        C61Y c61y = c53898QiE.A01;
        if (c61y != null) {
            c61y.A00(c53898QiE.A00);
        }
        Iterator it = c53898QiE.A05.iterator();
        while (it.hasNext()) {
            ((C144366oi) it.next()).A00(c53898QiE.A00.A00());
        }
    }

    public static final void A01(C53898QiE c53898QiE, boolean z) {
        if (c53898QiE.A03 != z) {
            c53898QiE.A03 = z;
            Iterator it = c53898QiE.A05.iterator();
            while (it.hasNext()) {
                ((C144366oi) it.next()).A01(c53898QiE.A03);
            }
        }
    }

    @NeverInline
    public final void A02(boolean z) {
        C130476Cb c130476Cb = this.A00;
        this.A00 = new C130476Cb(c130476Cb.A00, c130476Cb.A03, z, c130476Cb.A01);
        A00(this);
    }
}
